<template>
  <div class="dept-or-unit-select">
    <!-- 单选模式 -->
    <el-tree-select
      v-if="!multiple"
      ref="treeSelectRef"
      v-model="internalValue"
      :disabled="disabled"
      :data="mergedOptions"
      :props="treeProps"
      value-key="id"
      :placeholder="placeholder || '请选择'"
      check-strictly
      filterable
      clearable
      style="min-width: 200px;"
    />

    <!-- 多选模式（支持"包含下级"开关） -->
    <div v-else class="multi-select-wrapper">
      <el-popover
        trigger="click"
        placement="bottom-start"
        :width="300"
        popper-class="dept-or-unit-popper"
        @show="onPopShow"
      >
        <template #reference>
          <el-select
            ref="selectRef"
            :model-value="internalValue"
            :disabled="disabled"
            multiple
            filterable
            clearable
            collapse-tags
            collapse-tags-tooltip
            style="min-width: 200px;"
            :placeholder="placeholder || '请选择'"
          >
            <el-option
              v-for="item in selectedLabels"
              :key="item.value"
              :label="item.label"
              :value="item.value"
              class="hidden-option"
            />
          </el-select>
        </template>

        <div class="pop-content">
          <!-- 控制栏：包含下级开关 -->
          <div class="control-bar">
            <span class="control-label">部门/单位选择</span>
            <label class="switch-wrapper">
              <input type="checkbox" v-model="internalIncludeChildren" @change="onIncludeChildrenChange" />
              <span>包含下级</span>
            </label>
          </div>

          <!-- 树形多选 -->
          <el-tree
            ref="treeRef"
            :data="mergedOptions"
            :props="treeProps"
            show-checkbox
            node-key="id"
            :default-checked-keys="(modelValue as any) || []"
            :check-strictly="!internalIncludeChildren"
            highlight-current
            :expand-on-click-node="false"
            :filter-node-method="filterNode"
            @check="onTreeCheck"
          >
            <template #default="{ node, data }">
              <span class="custom-tree-node" :class="{ 'is-unit': !!data.isUnit }">
                <span>{{ data.isUnit ? '🏢 ' : '' }}{{ node.label }}</span>
              </span>
            </template>
          </el-tree>

          <!-- 搜索框 -->
          <div class="search-input">
            <el-input
              v-model="filterText"
              placeholder="搜索部门/单位..."
              prefix-icon="Search"
              size="small"
              clearable
            />
          </div>
        </div>
      </el-popover>
    </div>
  </div>
</template>

<script setup lang="ts" name="DeptOrUnitSelect">
import { listAllUnits } from '@/api/third/units';
import { UnitsVO } from '@/api/third/units/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';

interface MergedNode {
  id: string | number;
  label: string;
  children?: MergedNode[];
  /** 标记为第三方单位 */
  isUnit?: boolean;
}

const props = withDefaults(defineProps<{
  /** [v-model] 绑定值 */
  modelValue?: string | number | (string | number)[];
  /** 是否多选，默认 false */
  multiple?: boolean;
  /** 默认是否包含下级（仅多选有效），默认 false */
  defaultIncludeChildren?: boolean;
  /** 是否禁用，默认 false */
  disabled?: boolean;
  /** 占位文本 */
  placeholder?: string;
}>(), {
  multiple: false,
  defaultIncludeChildren: false,
  disabled: false,
});

const emit = defineEmits<{
  (e: 'update:modelValue', val: string | number | (string | number)[]): void;
  (e: 'change', val: string | number | (string | number)[] | undefined): void;
  (e: 'includeChildrenChange', val: boolean): void;
}>();

// ========== 内部状态 ==========
const treeSelectRef = ref();
const treeRef = ref();
const selectRef = ref();
const internalValue = ref<string | number | (string | number)[]>(props.multiple ? [] : '');
const internalIncludeChildren = ref(props.defaultIncludeChildren);
const filterText = ref('');
const deptOptions = ref<DeptTreeVO[]>([]);
const unitOptions = ref<UnitsVO[]>([]);

const treeProps = {
  value: 'id',
  label: 'label',
  children: 'children',
};

// ========== 合并选项 ==========

/** 将部门树转换为统一格式 */
const convertDeptNodes = (nodes: DeptTreeVO[]): MergedNode[] => {
  return nodes.map((node) => ({
    id: node.id,
    label: node.label,
    children: node.children?.length ? convertDeptNodes(node.children) : undefined,
  }));
};

/** 合并选项：部门树 + 第三方单位作为虚拟分组 */
const mergedOptions = computed<MergedNode[]>(() => {
  const deptNodes = convertDeptNodes(deptOptions.value);
  if (unitOptions.value.length > 0) {
    const unitGroup: MergedNode = {
      id: '__units_group__',
      label: '第三方单位',
      isUnit: true,
      children: unitOptions.value.map((u) => ({
        id: u.id,
        label: u.unitName,
        isUnit: true,
      })),
    };
    return [...deptNodes, unitGroup as any];
  }
  return deptNodes;
});

/** 已选中的标签列表（用于多选 el-select 展示） */
const selectedLabels = computed(() => {
  const vals = internalValue.value as (string | number)[];
  if (!Array.isArray(vals) || !vals.length) return [];
  const labels: { value: string | number; label: string }[] = [];
  const collectLabels = (nodes: MergedNode[]) => {
    for (const n of nodes) {
      if (vals.includes(n.id)) {
        labels.push({ value: n.id, label: (n.isUnit ? '🏢 ' : '') + n.label });
      }
      if (n.children?.length) collectLabels(n.children);
    }
  };
  collectLabels(mergedOptions.value);
  return labels;
});

// ========== 初始化数据 ==========

const filterDisabledDept = (list: DeptTreeVO[]): DeptTreeVO[] => {
  return list.filter((dept) => {
    if (dept.disabled) return false;
    if (dept.children?.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};

const loadDeptTree = async () => {
  try {
    const res = await api.deptTreeSelect();
    deptOptions.value = filterDisabledDept(res.data || []);
  } catch (e) {
    console.error('[DeptOrUnitSelect] 加载部门树失败:', e);
    deptOptions.value = [];
  }
};

const loadUnitsList = async () => {
  try {
    const res = await listAllUnits();
    unitOptions.value = res.data || [];
  } catch (e) {
    console.error('[DeptOrUnitSelect] 加载第三方单位失败:', e);
    unitOptions.value = [];
  }
};

// ========== 多选模式逻辑 ==========

/** 树节点过滤 */
const filterNode = (value: string, data: MergedNode) => {
  if (!value) return true;
  return data.label.toLowerCase().includes(value.toLowerCase());
};

watch(filterText, (val) => {
  treeRef.value?.filter(val);
});

/** 包含下级切换时重置选中状态 */
const onIncludeChildrenChange = () => {
  // 切换模式后需要重新设置 checked-keys
  nextTick(() => {
    if (treeRef.value) {
      const currentKeys = (internalValue.value as (string | number)[]) || [];
      treeRef.value.setCheckedKeys(currentKeys);
    }
  });
  emit('includeChildrenChange', internalIncludeChildren.value);
};

/** 树勾选变化 */
const onTreeCheck = () => {
  if (!treeRef.value) return;
  const keys = treeRef.value.getCheckedKeys(false); // false = 不取半选节点
  internalValue.value = keys;
  emit('update:modelValue', keys);
  emit('change', keys);
};

/** popover 显示时同步状态 */
const onPopShow = () => {
  nextTick(() => {
    if (treeRef.value && Array.isArray(internalValue.value)) {
      treeRef.value.setCheckedKeys(internalValue.value as any[]);
    }
  });
};

// ========== 单选/通用事件处理 ==========

watch(() => props.modelValue, (val) => {
  if (JSON.stringify(val) !== JSON.stringify(internalValue.value)) {
    internalValue.value = val ?? (props.multiple ? [] : '');
  }
}, { immediate: true });

watch(internalValue, (val) => {
  emit('update:modelValue', val);
  emit('change', val);
});

// ========== 生命周期 ==========

onMounted(async () => {
  await Promise.all([loadDeptTree(), loadUnitsList()]);
});

// ========== 暴露方法 ==========

defineExpose({
  refresh: async () => {
    await Promise.all([loadDeptTree(), loadUnitsList()]);
  },
  getIncludeChildren: () => internalIncludeChildren.value,
});
</script>

<style scoped lang="scss">
.dept-or-unit-select {
  .multi-select-wrapper {
    display: inline-block;

    /* 隐藏 el-select 的下拉箭头区域，因为实际点击走 popover */
    :deep(.el-select__suffix) {
      display: none;
    }

    /* 隐藏 option（仅用于展示已选标签） */
    :deep(.hidden-option) {
      display: none !important;
    }
  }
}
</style>

<!-- 全局样式（用于 popover 面板） -->
<style lang="scss">
.dept-or-unit-popper {
  padding: 0 !important;

  .pop-content {
    .control-bar {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 8px 12px;
      border-bottom: 1px solid #e4e7ed;
      background-color: #f5f7fa;

      .control-label {
        font-size: 13px;
        color: #606266;
        font-weight: 600;
      }

      .switch-wrapper {
        display: flex;
        align-items: center;
        gap: 4px;
        cursor: pointer;
        font-size: 12px;
        color: #606266;

        input[type="checkbox"] {
          accent-color: #409eff;
          cursor: pointer;
        }

        &:hover span:not(input) {
          color: #409eff;
        }
      }
    }

    .search-input {
      padding: 6px 10px;
      border-top: 1px solid #ebeef5;
    }

    .el-tree {
      max-height: 300px;
      overflow-y: auto;

      .custom-tree-node {
        font-size: 13px;

        &.is-unit {
          color: #67c23a;
        }
      }
    }
  }
}
</style>
