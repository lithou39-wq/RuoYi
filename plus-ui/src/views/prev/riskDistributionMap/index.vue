<template>
  <div class="p-2 risk-map-container">
    <!-- 页面标题栏 -->
    <div class="header-section">
      <div class="title-group">
        <el-icon class="title-icon"><Picture /></el-icon>
        <span class="page-title">风险分布图</span>
      </div>
      <div class="action-group">
        <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['prev:riskDistributionMap:add']">新增分布图</el-button>
      </div>
    </div>
    <el-row :gutter="20" class="content-section">
      <!-- 左侧：名称列表 -->
      <el-col :span="6" :xs="24" class="aside-list-wrapper">
        <el-card shadow="hover" class="aside-card">
          <template #header>
            <div class="card-header">
              <span>图层列表</span>
              <el-tag type="info" size="small" effect="plain">{{ total }}</el-tag>
            </div>
          </template>
          <el-scrollbar height="calc(100vh - 240px)">
            <div v-loading="loading">
              <div
                v-for="item in riskDistributionMapList"
                :key="item.id"
                class="map-item"
                :class="{ active: currentItem?.id === item.id }"
                @click="handleSelect(item)"
              >
                <span class="map-name">{{ item.distributionMapName }}</span>
                <div class="item-actions">
                  <el-button link type="primary" icon="Edit" @click.stop="handleUpdate(item)" v-hasPermi="['prev:riskDistributionMap:edit']" />
                  <el-button link type="danger" icon="Delete" @click.stop="handleDelete(item)" v-hasPermi="['prev:riskDistributionMap:remove']" />
                </div>
              </div>
              <el-empty v-if="!loading && riskDistributionMapList.length === 0" description="暂无分布图数据" :image-size="60" />
            </div>
          </el-scrollbar>
        </el-card>
      </el-col>
      <!-- 右侧：图片展示 -->
      <el-col :span="18" :xs="24" class="main-preview-wrapper">
        <el-card shadow="hover" class="preview-card">
          <div v-if="currentItem" class="preview-container" v-loading="previewLoading">
            <div class="info-bar">
              <span class="current-name">{{ currentItem.distributionMapName }}</span>
            </div>
            <div class="image-wrapper">
              <el-image v-if="currentImageUrl" :src="currentImageUrl" fit="contain" :preview-src-list="[currentImageUrl]" class="main-image">
                <template #error>
                  <div class="image-slot">
                    <el-icon><Picture /></el-icon>
                    <span>图片加载失败</span>
                  </div>
                </template>
              </el-image>
              <div v-else class="image-slot">
                <el-icon><Picture /></el-icon>
                <span>未配置分布图图片</span>
              </div>
            </div>
          </div>
          <div v-else class="empty-preview">
            <el-empty description="请从左侧选择一个分布图进行查看" :image-size="120" />
          </div>
        </el-card>
      </el-col>
    </el-row>
    <!-- 添加或修改风险分布图对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="600px" append-to-body>
      <el-form ref="riskDistributionMapFormRef" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="分布图名称" prop="distributionMapName">
          <el-input v-model="form.distributionMapName" placeholder="请输入分布图名称" />
        </el-form-item>
        <el-form-item label="分布图图片" prop="distributionMapPic">
          <image-upload v-model="form.distributionMapPic" :limit="1" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>
<script setup name="RiskDistributionMap" lang="ts">
import {
  listRiskDistributionMap,
  getRiskDistributionMap,
  delRiskDistributionMap,
  addRiskDistributionMap,
  updateRiskDistributionMap
} from '@/api/prev/riskDistributionMap';
import { RiskDistributionMapVO, RiskDistributionMapQuery, RiskDistributionMapForm } from '@/api/prev/riskDistributionMap/types';
import { listByIds } from '@/api/system/oss';
import { Picture } from '@element-plus/icons-vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const riskDistributionMapList = ref<RiskDistributionMapVO[]>([]);
const currentItem = ref<RiskDistributionMapVO | null>(null);
const currentImageUrl = ref('');
const buttonLoading = ref(false);
const loading = ref(true);
const previewLoading = ref(false);
const total = ref(0);
const riskDistributionMapFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: RiskDistributionMapForm = {
  id: undefined,
  distributionMapName: undefined,
  distributionMapPic: undefined
};
const data = reactive<PageData<RiskDistributionMapForm, RiskDistributionMapQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 100,
    params: {}
  },
  rules: {
    distributionMapName: [{ required: true, message: '分布图名称不能为空', trigger: 'blur' }],
    distributionMapPic: [{ required: true, message: '请上传分布图图片', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询风险分布图列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRiskDistributionMap(queryParams.value);
  riskDistributionMapList.value = res.rows;
  total.value = res.total;
  // 默认选中第一个
  if (riskDistributionMapList.value.length > 0) {
    if (!currentItem.value || !riskDistributionMapList.value.find((i) => i.id === currentItem.value?.id)) {
      handleSelect(riskDistributionMapList.value[0]);
    }
  }
  loading.value = false;
};
/** 选择分布图并解析图片 URL */
const handleSelect = async (item: RiskDistributionMapVO) => {
  currentItem.value = item;
  currentImageUrl.value = '';
  if (!item.distributionMapPic) return;
  // 如果已经是 URL (http[s]://)
  if (item.distributionMapPic.startsWith('http')) {
    currentImageUrl.value = item.distributionMapPic;
    return;
  }
  // 否则视为 OSS ID，进行解析
  previewLoading.value = true;
  try {
    const res = await listByIds(item.distributionMapPic);
    if (res.data && res.data.length > 0) {
      currentImageUrl.value = res.data[0].url;
    }
  } catch (err) {
    console.error('解析图片ID失败:', err);
  } finally {
    previewLoading.value = false;
  }
};
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  riskDistributionMapFormRef.value?.resetFields();
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加风险分布图';
};
/** 修改按钮操作 */
const handleUpdate = async (item: RiskDistributionMapVO) => {
  reset();
  const _id = item.id;
  const res = await getRiskDistributionMap(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改风险分布图';
};
/** 提交按钮 */
const submitForm = () => {
  riskDistributionMapFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRiskDistributionMap(form.value);
        } else {
          await addRiskDistributionMap(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        dialog.visible = false;
        await getList();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (item: RiskDistributionMapVO) => {
  const _id = item.id;
  await proxy?.$modal.confirm('是否确认删除名称为"' + item.distributionMapName + '"的记录？');
  loading.value = true;
  await delRiskDistributionMap(_id).finally(() => (loading.value = false));
  proxy?.$modal.msgSuccess('删除成功');
  if (currentItem.value?.id === _id) {
    currentItem.value = null;
    currentImageUrl.value = '';
  }
  await getList();
};
onMounted(() => {
  getList();
});
</script>
<style scoped lang="scss">
.risk-map-container {
  height: calc(100vh - 84px);
  display: flex;
  flex-direction: column;
  .header-section {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 10px 20px;
    background: #fff;
    border-radius: 8px;
    margin-bottom: 15px;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
    .title-group {
      display: flex;
      align-items: center;
      gap: 10px;
      .title-icon {
        font-size: 24px;
        color: var(--el-color-primary);
      }
      .page-title {
        font-size: 20px;
        font-weight: 600;
        color: #303133;
      }
    }
  }
  .content-section {
    flex: 1;
    overflow: hidden;
    .aside-list-wrapper {
      height: 100%;
      .aside-card {
        height: 100%;
        display: flex;
        flex-direction: column;
        :deep(.el-card__body) {
          padding: 10px;
          flex: 1;
          overflow: hidden;
        }
      }
      .card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        font-weight: bold;
      }
      .map-item {
        padding: 12px 15px;
        margin-bottom: 8px;
        border-radius: 6px;
        cursor: pointer;
        display: flex;
        justify-content: space-between;
        align-items: center;
        transition: all 0.3s;
        border: 1px solid transparent;
        background: #f8f9fb;
        &:hover {
          background: #ecf5ff;
          .item-actions {
            opacity: 1;
          }
        }
        &.active {
          background: var(--el-color-primary-light-9);
          border-color: var(--el-color-primary-light-5);
          color: var(--el-color-primary);
          font-weight: 600;
        }
        .map-name {
          flex: 1;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        .item-actions {
          display: flex;
          gap: 4px;
          opacity: 0;
          transition: opacity 0.2s;
        }
      }
    }
    .main-preview-wrapper {
      height: 100%;
      .preview-card {
        height: 100%;
        :deep(.el-card__body) {
          height: 100%;
          padding: 0;
        }
      }
      .preview-container {
        height: 100%;
        display: flex;
        flex-direction: column;
        .info-bar {
          padding: 15px 20px;
          border-bottom: 1px solid #ebeef5;
          .current-name {
            font-size: 18px;
            font-weight: bold;
            color: #409eff;
          }
        }
        .image-wrapper {
          flex: 1;
          background: #f0f2f5;
          display: flex;
          justify-content: center;
          align-items: center;
          overflow: hidden;
          padding: 20px;
          .main-image {
            max-width: 100%;
            max-height: 100%;
            border-radius: 4px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
          }
          .image-slot {
            display: flex;
            flex-direction: column;
            align-items: center;
            color: #909399;
            gap: 10px;
            .el-icon {
              font-size: 40px;
            }
          }
        }
      }
      .empty-preview {
        height: 100%;
        display: flex;
        justify-content: center;
        align-items: center;
      }
    }
  }
}
</style>