<template>
  <div class="editor-wrapper-outer" :style="styles">
    <div>
      <el-upload
        v-if="type && !props.readOnly"
        action=""
        :before-upload="handleBeforeUpload"
        :http-request="handleUploadRequest"
        class="editor-img-uploader"
        name="file"
        :show-file-list="false"
      >
        <i ref="uploadRef"></i>
      </el-upload>
    </div>
    <div :class="['editor-wrapper', { 'is-readonly': props.readOnly }]">
      <!-- 编辑模式：显示 Quill 编辑器 -->
      <div v-if="!props.readOnly" class="editor">
        <quill-editor
          ref="quillEditorRef"
          :options="options"
          :style="{ height: '100%' }"
          @ready="handleReady"
        />
      </div>
      <!-- 只读模式：直接显示 HTML 内容 -->
      <div v-else class="ql-snow readonly-container">
        <div class="editor-view ql-editor" v-html="modelValue"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import '@vueup/vue-quill/dist/vue-quill.snow.css';

import { QuillEditor } from '@vueup/vue-quill';
import Quill from 'quill';

// --- Quill 2.0 Scroll.prototype.query 兼容性 Polyfill (修复 quill-table-better 报错) ---
const Scroll = Quill.import('blots/scroll') as any;
if (Scroll && !Scroll.prototype.query) {
  Scroll.prototype.query = function (nameOrNode: any, scope?: any) {
    return this.registry ? this.registry.query(nameOrNode, scope) : null;
  };
}

// --- Quill 2.0 Quill.prototype.scrollSelectionIntoView 兼容性 Polyfill (修复 quill-table-better 报错) ---
if (Quill && !Quill.prototype.scrollSelectionIntoView) {
  Quill.prototype.scrollSelectionIntoView = function () {
    if (typeof this.scrollIntoView === 'function') {
      this.scrollIntoView();
    }
  };
}


import QuillTableBetter from 'quill-table-better';
import 'quill-table-better/dist/quill-table-better.css';
import { propTypes } from '@/utils/propTypes';
import type { UploadRequestHandler, UploadRequestOptions } from 'element-plus';
import BlotFormatter from 'quill-blot-formatter';

// --- Quill 2.0 表格增强插件注册 ---
Quill.register({ 'modules/table-better': QuillTableBetter }, true);

// --- Quill 2.0 TableClipboard 兼容性 Polyfill (终极修复粘贴表格报错与数据丢失) ---
const Clipboard = Quill.import('modules/clipboard') as any;
if (Clipboard && Clipboard.prototype) {
  const originalOnCapturePaste = Clipboard.prototype.onCapturePaste;
  const originalOnPaste = Clipboard.prototype.onPaste;
  // 核心：通过 JS 标准原型链，安全、100% 精确地获取到被 TableClipboard 继承并覆盖前的 Quill 原生 Clipboard.prototype.onPaste 方法！
  const nativeOnPaste = Object.getPrototypeOf(Clipboard.prototype)?.onPaste;

  // 1. 抢先拦截捕获入口：捕获原生的剪贴板内容并缓存在当前 Clipboard 实例上，防止下游分发时参数被意外洗空
  if (originalOnCapturePaste) {
    Clipboard.prototype.onCapturePaste = function (e: ClipboardEvent, ...args: any[]) {
      try {
        const html = e.clipboardData?.getData('text/html');
        const text = e.clipboardData?.getData('text/plain');
        this._lastPasteContent = { html, text };
      } catch (err) {
        console.warn('[Quill onCapturePaste Cache Warn]', err);
      }
      return originalOnCapturePaste.call(this, e, ...args);
    };
  }

  // 2. 拦截分发入口：处理实际的粘贴逻辑
  if (originalOnPaste) {
    Clipboard.prototype.onPaste = function (range: any, pasteContent: any, ...args: any[]) {
      // 核心保底：如果传入的 pasteContent 为空，则用我们在入口处抢先捕获的真实剪贴板数据还原！
      const realPasteContent = pasteContent || this._lastPasteContent || {};
      
      // 终极表格特征码匹配：涵盖外部标准 HTML表格(<table>)、编辑器内扁平表格类名(ql-table/ql-table-block)和单元格特征属性(data-cell)
      const isTablePaste = realPasteContent && typeof realPasteContent.html === 'string' && (
        realPasteContent.html.toLowerCase().includes('<table') ||
        realPasteContent.html.toLowerCase().includes('ql-table') ||
        realPasteContent.html.includes('data-cell')
      );

      console.log('[Quill Table-Polyfill Debug] isTablePaste:', isTablePaste, 'realPasteContent:', realPasteContent);
      
      if (!isTablePaste && nativeOnPaste) {
        // 降级闪退：非表格（普通文字、图片等）粘贴，直接退回给 Quill 原生的 clipboard.onPaste，100% 顺畅，无任何副作用与报错
        return nativeOnPaste.call(this, range, realPasteContent, ...args);
      }
      
      try {
        const finalRange = (range && typeof range.index === 'number')
          ? range
          : (this.quill.getSelection() || { index: 0, length: 0 }); // 用 0 作为保底绝对安全，防止 getLength() 越界抛出 addRange 错误
        
        return originalOnPaste.call(this, finalRange, realPasteContent, ...args);
      } catch (err) {
        console.warn('[Quill TableClipboard Paste Warn]', err);
        // 注意：这里绝对不能再去调用 nativeOnPaste，因为表格其实已通过 updateContents 插入成功，二次调用原生会把表格强行覆盖成普通文字！
      }
    };
  }
}
// --- Quill 内容格式化插件注册 (支持图片、视频缩放) ---
Quill.register('modules/blotFormatter', BlotFormatter);
// ----------------------------------------------


const emit = defineEmits(['update:modelValue']);

const quillEditorRef = ref();

const currentQuillInstance = ref<any>(null);

// --- 外部 HTML 表格高精度解析转 Delta 函数 (终极解决 Quill 2.0 外部表格粘贴格式丢失与排版错乱) ---
const parseHtmlToDelta = (html: string, quill: any) => {
  const Delta = Quill.import('delta');
  
  const parser = new DOMParser();
  const doc = parser.parseFromString(html, 'text/html');
  const body = doc.body;

  // 1. 核心表格解析器：将 <table> 标签及其子行、子单元格 100% 精确映射为 quill-table-better 支持的扁平 Delta 结构
  const convertTableNodeToDelta = (table: HTMLTableElement): any => {
    let tableDelta = new Delta();
    
    // 1.1. 插入 table-temporary 标识块，承载表格样式、类名、边框等属性
    const style = table.getAttribute('style') || 'width: 100%';
    const temporaryFormats: any = { style };
    if (table.getAttribute('class')) temporaryFormats['data-class'] = table.getAttribute('class');
    if (table.getAttribute('border')) temporaryFormats['border'] = table.getAttribute('border');
    if (table.getAttribute('cellspacing')) temporaryFormats['cellspacing'] = table.getAttribute('cellspacing');
    
    tableDelta = tableDelta.insert('\n', { 'table-temporary': temporaryFormats });
    
    // 1.2. 处理 <col> 宽度定义块
    const cols = table.querySelectorAll('col');
    if (cols && cols.length > 0) {
      cols.forEach(col => {
        const width = col.getAttribute('width') || '72';
        tableDelta = tableDelta.insert('\n', { 'table-col': { width } });
      });
    }
    
    // 1.3. 逐行处理单元格，构建扁平的 table-cell/table-cell-block 数据流
    const rows = table.querySelectorAll('tr');
    rows.forEach(tr => {
      // 每一行分配一个随机唯一的 row-xxxx 标识
      const rowId = 'row-' + Math.random().toString(36).slice(2, 6);
      
      const cells = tr.querySelectorAll('td, th');
      cells.forEach(cell => {
        const isTh = cell.tagName === 'TH' || tr.parentElement?.tagName === 'THEAD';
        const cellId = 'cell-' + Math.random().toString(36).slice(2, 6);
        
        const blotName = isTh ? 'table-th' : 'table-cell';
        const childBlotName = isTh ? 'table-th-block' : 'table-cell-block';
        
        // 提取单元格属性，完美支持跨行跨列、尺寸对齐等
        const cellAttributes: any = {
          'data-row': rowId
        };
        const attributesToCopy = ['colspan', 'rowspan', 'style', 'class', 'width', 'height', 'align', 'valign'];
        attributesToCopy.forEach(attr => {
          const val = cell.getAttribute(attr);
          if (val) {
            cellAttributes[attr] = val;
          }
        });
        
        // 转换单元格内容：递归复用 quill 的原生转换器以完美支持单元格内的加粗、超链接、颜色等富文本
        let cellDelta = new Delta();
        const cellHtml = cell.innerHTML.trim();
        if (cellHtml) {
          cellDelta = quill.clipboard.convert({ html: cellHtml });
        }
        
        // 单元格数据流以换行符结尾保底
        if (cellDelta.length() === 0) {
          cellDelta = cellDelta.insert('\n');
        } else {
          const lastOp = cellDelta.ops[cellDelta.ops.length - 1];
          if (typeof lastOp.insert !== 'string' || !lastOp.insert.endsWith('\n')) {
            cellDelta = cellDelta.insert('\n');
          }
        }
        
        // 核心格式重构：将单元格内所有的块格式（如 list, header 等）重新映射为 quill-table-better 兼容的表格专有块结构
        const formattedCellDelta = new Delta();
        cellDelta.ops.forEach((op: any) => {
          const newAttributes = {
            ...op.attributes,
            [childBlotName]: cellId,
            [blotName]: cellAttributes
          };
          
          if (op.attributes && op.attributes.list) {
            newAttributes['table-list'] = op.attributes.list;
            delete newAttributes.list;
          }
          if (op.attributes && op.attributes.header) {
            newAttributes['table-header'] = { cellId, value: op.attributes.header };
            delete newAttributes.header;
          }
          
          formattedCellDelta.insert(op.insert, newAttributes);
        });
        
        tableDelta = tableDelta.concat(formattedCellDelta);
      });
    });
    
    return tableDelta;
  };

  // 2. 查找所有的 table，提取并生成对应的 Delta 缓存，并在原 HTML 中替换为占位符
  const tableDeltas: any[] = [];
  const tables = doc.querySelectorAll('table');
  tables.forEach((table, index) => {
    // 生成该 table 对应的 Delta
    const tableDelta = convertTableNodeToDelta(table as HTMLTableElement);
    tableDeltas.push(tableDelta);
    
    // 用行内 span 占位符无损替换表格元素，确保其在各种块级元素中均合法有效且不打乱正常文本排版
    const placeholder = doc.createElement('span');
    placeholder.className = 'quill-table-placeholder';
    placeholder.setAttribute('data-index', String(index));
    placeholder.textContent = `__TABLE_PLACEHOLDER_${index}__`;
    table.replaceWith(placeholder);
  });

  // 3. 将没有表格的干净 HTML（只包含文本及占位符）交给 Quill 原生 clipboard 转换一次性处理，完美保留所有非表格排版样式
  const sanitizedHtml = doc.body.innerHTML;
  const nativeDelta = quill.clipboard.convert({ html: sanitizedHtml });

  // 4. 遍历 nativeDelta 所有的 ops，精确还原并拼接占位符对应的表格 Delta
  const finalDelta = new Delta();
  nativeDelta.ops.forEach((op: any) => {
    if (typeof op.insert === 'string' && op.insert.includes('__TABLE_PLACEHOLDER_')) {
      const regex = /__TABLE_PLACEHOLDER_(\d+)__/g;
      let lastIndex = 0;
      let match;
      const text = op.insert;
      
      while ((match = regex.exec(text)) !== null) {
        const matchIndex = match.index;
        const tableIndex = parseInt(match[1], 10);
        
        // 插入占位符前的文本
        const beforeText = text.substring(lastIndex, matchIndex);
        if (beforeText) {
          finalDelta.insert(beforeText, op.attributes);
        }
        
        // 拼接真实的表格 Delta
        const tableDelta = tableDeltas[tableIndex];
        if (tableDelta) {
          finalDelta.concat(tableDelta);
        }
        
        lastIndex = regex.lastIndex;
      }
      
      // 插入占位符后的文本（通常是换行符 '\n'）
      const afterText = text.substring(lastIndex);
      if (afterText) {
        finalDelta.insert(afterText, op.attributes);
      }
    } else {
      // 非占位符的内容，直接完美保留
      finalDelta.push(op);
    }
  });

  return finalDelta;
};

const handleReady = (quill: any) => {
  if (currentQuillInstance.value === quill) return;
  currentQuillInstance.value = quill;

  // 初次加载无损直通写入（防止三方包装层过滤表格）
  const initialV = props.modelValue || '<p></p>';
  if (quill.root.innerHTML !== initialV) {
    quill.root.innerHTML = initialV;
  }

  // 1. 同源复制拦截：监听 copy 事件，向剪贴板追加保存高保真 Delta 数据（包含复杂的 table-block 自定义 Blot）
  quill.root.addEventListener('copy', (e: ClipboardEvent) => {
    const range = quill.getSelection();
    if (range && range.length > 0) {
      try {
        const delta = quill.getContents(range.index, range.length);
        e.clipboardData?.setData('application/x-quill-delta', JSON.stringify(delta));
      } catch (err) {
        console.warn('[Quill Copy Delta Error]', err);
      }
    }
  });

  // 2. 同源剪切拦截：监听 cut 事件，向剪贴板追加保存高保真 Delta 数据
  quill.root.addEventListener('cut', (e: ClipboardEvent) => {
    const range = quill.getSelection();
    if (range && range.length > 0) {
      try {
        const delta = quill.getContents(range.index, range.length);
        e.clipboardData?.setData('application/x-quill-delta', JSON.stringify(delta));
      } catch (err) {
        console.warn('[Quill Cut Delta Error]', err);
      }
    }
  });

  // 3. 终极同源与异源粘贴拦截：在捕获阶段（true）监听 paste 事件，进行同源/非同源数据的安全且高精度还原
  quill.root.addEventListener('paste', (e: ClipboardEvent) => {
    const deltaStr = e.clipboardData?.getData('application/x-quill-delta');
    if (deltaStr) {
      e.preventDefault(); // 强力截断：阻止默认 DOM 转译，直接从 Delta 级无损还原
      try {
        const delta = JSON.parse(deltaStr);
        const range = quill.getSelection() || { index: 0, length: 0 };
        const Delta = Quill.import('delta');
        
        // 构造真正的 Delta 实例以正常调用 length() 方法
        const restoredDelta = new Delta(delta);
        
        // 构造完美的还原 Delta，替换原有选区内容
        const updateDelta = new Delta()
          .retain(range.index)
          .delete(range.length)
          .concat(restoredDelta);
        
        quill.updateContents(updateDelta, 'user');
        
        // 重置光标到粘贴内容的最末尾，使用 restoredDelta.length()
        quill.setSelection(range.index + restoredDelta.length(), 'silent');
        quill.scrollSelectionIntoView();
        
        // 立即触发 Vue modelValue 响应式同步
        const html = quill.root.innerHTML;
        if (html !== props.modelValue) {
          emit('update:modelValue', html);
        }
      } catch (err) {
        console.error('[Quill Paste Delta Restore Error]', err);
      }
    } else {
      // 外部粘贴拦截：如果是表格粘贴，进行标准的外部 HTML 表格高精度 Delta 解析插入
      const html = e.clipboardData?.getData('text/html');
      const isTablePaste = html && (
        html.toLowerCase().includes('<table') ||
        html.toLowerCase().includes('ql-table') ||
        html.includes('data-cell')
      );
      
      if (isTablePaste) {
        e.preventDefault();
        try {
          const range = quill.getSelection() || { index: 0, length: 0 };
          const Delta = Quill.import('delta');
          
          const restoredDelta = parseHtmlToDelta(html, quill);
          
          const updateDelta = new Delta()
            .retain(range.index)
            .delete(range.length)
            .concat(restoredDelta);
            
          quill.updateContents(updateDelta, 'user');
          
          quill.setSelection(range.index + restoredDelta.length(), 'silent');
          quill.scrollSelectionIntoView();
          
          const newHtml = quill.root.innerHTML;
          if (newHtml !== props.modelValue) {
            emit('update:modelValue', newHtml);
          }
        } catch (err) {
          console.error('[Quill External Paste Table Restore Error]', err);
        }
      }
    }
  }, true);

  quill.on('text-change', () => {
    // 强制使用 quill.root.innerHTML。
    // 因为 quill-table-better 使用了自定义的 table blots，
    // 原生的 getSemanticHTML() 不认识这些自定义结构并会将它们作为未知节点过滤掉，导致返回的 HTML 里丢失了表格。
    const html = quill.root.innerHTML;
    if (html !== props.modelValue) {
      emit('update:modelValue', html);
    }
  });
};

// 双保险挂载：利用 watch quillEditorRef 确保在 @ready 未触发或懒加载时 100% 绑定成功
watch(
  () => quillEditorRef.value,
  (newVal) => {
    if (newVal) {
      nextTick(() => {
        const quill = toRaw(newVal)?.getQuill();
        if (quill) {
          handleReady(quill);
        }
      });
    }
  },
  { immediate: true }
);

const props = defineProps({
  /* 编辑器的内容 */
  modelValue: propTypes.string,
  /* 高度 */
  height: propTypes.number.def(400),
  /* 最小高度 */
  minHeight: propTypes.number.def(400),
  /* 只读 */
  readOnly: propTypes.bool.def(false),
  /* 上传文件大小限制(MB) */
  fileSize: propTypes.number.def(5),
  /* 类型（base64格式、url格式） */
  type: propTypes.string.def('base64')
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const uploadRef = ref<HTMLDivElement>();

const options = ref<any>({
  theme: 'snow',
  bounds: document.body,
  debug: 'warn',
  modules: {
    // 工具栏配置
    toolbar: {
      container: [
        ['bold', 'italic', 'underline', 'strike'], // 加粗 斜体 下划线 删除线
        ['blockquote', 'code-block'], // 引用  代码块
        [{ list: 'ordered' }, { list: 'bullet' }], // 有序、无序列表
        [{ indent: '-1' }, { indent: '+1' }], // 缩进
        [{ size: ['small', false, 'large', 'huge'] }], // 字体大小
        [{ header: [1, 2, 3, 4, 5, 6, false] }], // 标题
        [{ color: [] }, { background: [] }], // 字体颜色、字体背景颜色
        [{ align: [] }], // 对齐方式
        ['clean'], // 清除文本格式
        ['link', 'image', 'video'], // 链接、图片、视频
        ['table-better'] // 高级表格插件按钮
      ],
      handlers: {
        image: (value: boolean) => {
          if (value) {
            // 调用element图片上传
            uploadRef.value.click();
          } else {
            Quill.format('image', true);
          }
        }
      }
    },
    'table-better': {
      columnMinWidth: 80,
      toolbarTable: true
    },
    blotFormatter: {}
  },
  placeholder: '请输入内容',
  readOnly: props.readOnly
});

const styles = computed(() => {
  const style: any = {};
  if (props.minHeight) {
    style.minHeight = `${props.minHeight}px`;
  }
  if (props.height) {
    style.height = `${props.height}px`;
  }
  return style;
});

const content = ref('');
watch(
  () => props.modelValue,
  (v: string) => {
    if (v !== content.value) {
      content.value = v || '<p></p>';
    }
  },
  { immediate: true }
);

// 监听只读状态变化，实时开启/禁用编辑器
watch(
  () => props.readOnly,
  (v: boolean) => {
    nextTick(() => {
      const quill = toRaw(quillEditorRef.value)?.getQuill();
      if (quill) {
        quill.enable(!v);
      }
    });
  }
);

// 图片上传前拦截
const handleBeforeUpload = (file: any) => {
  const type = ['image/jpeg', 'image/jpg', 'image/png', 'image/svg', 'image/svg+xml'];
  const isJPG = type.includes(file.type);
  //检验文件格式
  if (!isJPG) {
    proxy?.$modal.msgError(`图片格式错误!`);
    return false;
  }
  // 校检文件大小
  if (props.fileSize) {
    const isLt = file.size / 1024 / 1024 < props.fileSize;
    if (!isLt) {
      proxy?.$modal.msgError(`上传文件大小不能超过 ${props.fileSize} MB!`);
      return false;
    }
  }
  proxy?.$modal.loading('正在上传文件，请稍候...');
  return true;
};

// base64 模式插入图片
const handleUploadRequest: UploadRequestHandler = (options: UploadRequestOptions) => {
  return new Promise<void>((resolve, reject) => {
    const file = options.file as File;
    const quill = toRaw(quillEditorRef.value)?.getQuill();
    if (!quill) {
      proxy?.$modal.msgError('编辑器未就绪');
      proxy?.$modal.closeLoading();
      reject(new Error('editor not ready'));
      return;
    }
    const reader = new FileReader();
    reader.onload = () => {
      const base64 = reader.result as string;
      const range = quill.selection?.savedRange;
      const length = range ? range.index : quill.getLength();
      quill.insertEmbed(length, 'image', base64);
      quill.setSelection(length + 1);
      proxy?.$modal.closeLoading();
      options.onSuccess?.({ url: base64 });
      resolve();
    };
    reader.onerror = () => {
      proxy?.$modal.msgError('图片插入失败');
      proxy?.$modal.closeLoading();
      const err = Object.assign(new Error('read image failed'), {
        status: 0,
        method: 'POST',
        url: options.action || ''
      });
      options.onError?.(err as any);
      reject(err);
    };
    reader.readAsDataURL(file);
  });
};
</script>

<style>
.editor-img-uploader {
  display: none;
}

.editor-wrapper-outer {
  width: 100%;
  margin-bottom: 20px;
  overflow: hidden; /* 必须保留，防止内容溢出到组件外部 */
  display: flex;
  flex-direction: column;
}

.editor-wrapper {
  width: 100%;
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden; /* 确保子元素不溢出组件边界 */
  height: 100%;
}

.readonly-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
}

/* 增强表格显示样式 */
.ql-editor table,
.editor-view table {
  border-collapse: collapse;
  width: 100%;
  margin: 10px 0;
  word-break: break-all;
  table-layout: auto;
}

.ql-editor table th,
.ql-editor table td,
.editor-view table th,
.editor-view table td {
  border: 1px solid #dcdfe6 !important;
  padding: 8px 12px;
  min-width: 50px;
  height: auto;
  box-sizing: border-box;
}

.ql-editor table th,
.editor-view table th {
  background-color: #f5f7fa;
  font-weight: bold;
  text-align: left;
}

.ql-editor table tr:nth-child(2n),
.editor-view table tr:nth-child(2n) {
  background-color: #fafafa;
}

:deep(.ql-editor) {
  min-height: inherit;
  overflow-y: auto;
}

.editor {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: inherit;
  height: 100%;
}

.editor .ql-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 0;
  overflow: hidden; /* 容器本身不滚动，让内部 editor 滚动 */
}

.editor .ql-editor {
  flex: 1;
  overflow-y: auto !important;
}

.editor-view {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background-color: #f5f7fa;
  overflow-y: auto;
  color: #606266;
  font-size: 14px;
  line-height: 1.8;
  width: 100%;
  box-sizing: border-box;
  min-height: inherit;
  flex: 1;
  height: 100%; /* 强制填满父级高度以触发滚动 */
}

.editor-view.ql-editor {
  white-space: normal; /* 覆盖 ql-editor 的默认行为 */
}

.editor-view p { margin: 10px 0; }
.editor-view img,
.editor-view iframe,
.editor-view video {
  max-width: 100%;
  height: auto;
  display: block;
  margin: 10px auto;
}

.quill-img {
  display: none;
}
.ql-snow .ql-tooltip[data-mode='link']::before {
  content: '请输入链接地址:';
}
.ql-snow .ql-tooltip.ql-editing a.ql-action::after {
  border-right: 0;
  content: '保存';
  padding-right: 0;
}
.ql-snow .ql-tooltip[data-mode='video']::before {
  content: '请输入视频地址:';
}
.ql-snow .ql-picker.ql-size .ql-picker-label::before,
.ql-snow .ql-picker.ql-size .ql-picker-item::before {
  content: '14px';
}
.ql-snow .ql-picker.ql-size .ql-picker-label[data-value='small']::before,
.ql-snow .ql-picker.ql-size .ql-picker-item[data-value='small']::before {
  content: '10px';
}
.ql-snow .ql-picker.ql-size .ql-picker-label[data-value='large']::before,
.ql-snow .ql-picker.ql-size .ql-picker-item[data-value='large']::before {
  content: '18px';
}
.ql-snow .ql-picker.ql-size .ql-picker-label[data-value='huge']::before,
.ql-snow .ql-picker.ql-size .ql-picker-item[data-value='huge']::before {
  content: '32px';
}
.ql-snow .ql-picker.ql-header .ql-picker-label::before,
.ql-snow .ql-picker.ql-header .ql-picker-item::before {
  content: '文本';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='1']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='1']::before {
  content: '标题1';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='2']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='2']::before {
  content: '标题2';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='3']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='3']::before {
  content: '标题3';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='4']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='4']::before {
  content: '标题4';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='5']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='5']::before {
  content: '标题5';
}
.ql-snow .ql-picker.ql-header .ql-picker-label[data-value='6']::before,
.ql-snow .ql-picker.ql-header .ql-picker-item[data-value='6']::before {
  content: '标题6';
}
.ql-snow .ql-picker.ql-font .ql-picker-label::before,
.ql-snow .ql-picker.ql-font .ql-picker-item::before {
  content: '标准字体';
}
.ql-snow .ql-picker.ql-font .ql-picker-label[data-value='serif']::before,
.ql-snow .ql-picker.ql-font .ql-picker-item[data-value='serif']::before {
  content: '衬线字体';
}
.ql-snow .ql-picker.ql-font .ql-picker-label[data-value='monospace']::before,
.ql-snow .ql-picker.ql-font .ql-picker-item[data-value='monospace']::before {
  content: '等宽字体';
}
</style>
