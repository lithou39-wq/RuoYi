<template>
  <div class="company-tree-wrapper">
    <el-card shadow="hover" class="company-tree-card">
      <!-- Search Input -->
      <div class="search-box">
        <el-input
          v-model="filterText"
          placeholder="请输入企业名称搜索"
          clearable
          size="default"
          class="filter-input"
        />
      </div>

      <!-- Tree Component -->
      <div class="tree-container" v-loading="loading">
        <el-scrollbar>
          <el-tree
            ref="treeRef"
            :data="treeData"
            node-key="id"
            :props="defaultProps"
            :expand-on-click-node="false"
            :filter-node-method="filterNode"
            highlight-current
            default-expand-all
            class="custom-company-tree"
            @node-click="handleNodeClick"
          >
            <template #default="{ node, data }">
              <span class="custom-tree-node" :class="{ 'is-company-node': data.isCompany }">
                <!-- Icon Decorator -->
                <el-icon v-if="!data.isCompany" class="folder-icon">
                  <FolderOpened v-if="node.expanded" />
                  <Folder v-else />
                </el-icon>
                <el-icon v-else class="company-icon">
                  <OfficeBuilding />
                </el-icon>
                <span class="node-label">{{ node.label }}</span>
              </span>
            </template>
          </el-tree>
        </el-scrollbar>
      </div>
    </el-card>
  </div>
</template>

<script setup name="CompanyTree" lang="ts">
import { ref, watch, onMounted, nextTick } from 'vue';
import { Folder, FolderOpened, OfficeBuilding } from '@element-plus/icons-vue';
import { ElTree } from 'element-plus';
import { listAllCompany } from '@/api/base/company';
import { CompanyVO } from '@/api/base/company/types';

// ======================= Interface 定义 =======================
interface TreeNode {
  id: string | number;
  label: string;
  children?: TreeNode[];
  isCompany?: boolean;
  raw?: CompanyVO;
}

// ======================= Props & Emits =======================
const props = defineProps<{
  /** 绑定的企业ID (支持 v-model) */
  modelValue?: string | number;
  /** 默认选中的企业ID */
  defaultSelectId?: string | number;
}>();

const emit = defineEmits<{
  (e: 'update:modelValue', val: string | number | undefined): void;
  /** 选中企业时触发，带上完整的企业数据以及租户 ID */
  (e: 'change', company: CompanyVO | undefined, tenantId: string | undefined): void;
  /** 专门将选中企业对应的租户ID传出来 */
  (e: 'tenant-change', tenantId: string | undefined): void;
  /** 树数据加载完成时触发 */
  (e: 'loaded', list: CompanyVO[]): void;
}>();

// ======================= 状态定义 =======================
const loading = ref(false);
const filterText = ref('');
const treeRef = ref<InstanceType<typeof ElTree>>();
const treeData = ref<TreeNode[]>([]);
const rawCompanyList = ref<CompanyVO[]>([]);

const defaultProps = {
  children: 'children',
  label: 'label',
};

// ======================= 智能归类算法 =======================
const buildCompanyTree = (list: CompanyVO[]): TreeNode[] => {
  const rootNode: TreeNode = {
    id: 'root-regulatory',
    label: '监管企业列表',
    children: list.map((c) => ({
      id: c.id,
      label: c.companyName,
      isCompany: true,
      raw: c,
    })),
  };
  return [rootNode];
};

// ======================= 数据加载 =======================
const loadCompanyData = async () => {
  loading.value = true;
  try {
    const res = await listAllCompany();
    const list = res.data || [];
    rawCompanyList.value = list;
    treeData.value = buildCompanyTree(list);
    emit('loaded', list);

    // 处理默认选中项
    const selectId = props.modelValue || props.defaultSelectId;
    if (selectId) {
      nextTick(() => {
        treeRef.value?.setCurrentKey(selectId);
        const matchNode = list.find((c) => c.id.toString() === selectId.toString());
        if (matchNode) {
          emit('change', matchNode, matchNode.tenantId);
          emit('tenant-change', matchNode.tenantId);
        }
      });
    }
  } catch (error) {
    console.error('[CompanyTree] Failed to load company data:', error);
  } finally {
    loading.value = false;
  }
};

// ======================= 交互方法 =======================
/** 过滤搜索节点 */
const filterNode = (value: string, data: TreeNode) => {
  if (!value) return true;
  return data.label.toLowerCase().includes(value.toLowerCase());
};

/** 节点点击事件隔离 */
const handleNodeClick = (data: TreeNode) => {
  if (data.isCompany && data.raw) {
    emit('update:modelValue', data.raw.id);
    emit('change', data.raw, data.raw.tenantId);
    emit('tenant-change', data.raw.tenantId);
  } else if (data.id === 'root-regulatory') {
    // 点击虚拟根节点 “监管企业列表”，则传递空值以查询所有数据
    emit('update:modelValue', undefined);
    emit('change', undefined, undefined);
    emit('tenant-change', undefined);
  }
};

// ======================= 监听器 =======================
watch(filterText, (val) => {
  treeRef.value?.filter(val);
});

watch(
  () => props.modelValue,
  (newVal) => {
    if (newVal !== undefined) {
      treeRef.value?.setCurrentKey(newVal);
    } else {
      treeRef.value?.setCurrentKey('');
    }
  }
);

onMounted(() => {
  loadCompanyData();
});
</script>

<style scoped lang="scss">
.company-tree-wrapper {
  width: 100%;
  height: 100%;
  
  .company-tree-card {
    height: 100%;
    display: flex;
    flex-direction: column;
    border: 1px solid var(--el-border-color-light);
    border-radius: var(--app-radius-lg, 8px);
    
    :deep(.el-card__body) {
      padding: 12px;
      height: 100%;
      display: flex;
      flex-direction: column;
      overflow: hidden;
    }
  }

  .search-box {
    margin-bottom: 12px;
    flex-shrink: 0;

    .filter-input {
      :deep(.el-input__wrapper) {
        border-radius: 4px;
        background-color: var(--el-fill-color-blank);
        box-shadow: 0 0 0 1px var(--el-border-color-light) inset;
        
        &.is-focus {
          box-shadow: 0 0 0 1px var(--el-color-primary) inset;
        }
      }
    }
  }

  .tree-container {
    flex-grow: 1;
    overflow: hidden;
    min-height: 200px;
    height: calc(100vh - 220px); // 自适应撑开滚动容器

    .custom-company-tree {
      background: transparent;
      
      :deep(.el-tree-node__content) {
        height: 36px;
        border-radius: 4px;
        margin-bottom: 2px;
        transition: all 0.2s ease;
        padding-right: 8px;

        &:hover {
          background-color: var(--el-fill-color-light);
        }
      }

      :deep(.el-tree-node.is-current > .el-tree-node__content) {
        background-color: var(--el-color-primary-light-9) !important;
        color: var(--el-color-primary);
        font-weight: 600;
        
        .company-icon {
          color: var(--el-color-primary) !important;
        }
      }
    }

    .custom-tree-node {
      display: flex;
      align-items: center;
      font-size: 13.5px;
      color: var(--el-text-color-primary);
      width: 100%;
      overflow: hidden;
      white-space: nowrap;
      text-overflow: ellipsis;

      .folder-icon {
        margin-right: 6px;
        font-size: 15px;
        color: var(--el-color-warning);
        flex-shrink: 0;
      }

      .company-icon {
        margin-right: 6px;
        font-size: 14px;
        color: var(--el-text-color-secondary);
        flex-shrink: 0;
      }

      .node-label {
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }

      &.is-company-node {
        color: var(--el-text-color-regular);
        
        .node-label {
          font-size: 13px;
        }
      }
    }
  }
}
</style>
