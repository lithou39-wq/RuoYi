<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="emeProcessFormRef" :model="form" :rules="rules" label-width="140px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="监管工艺名称" prop="processName">
              <el-input v-model="form.processName" :disabled="!isEdit" placeholder="请输入工艺名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="反应类型编码" prop="reactionTypeCode">
              <el-input v-model="form.reactionTypeCode" :disabled="!isEdit" placeholder="请输入编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺状态" prop="processStatus">
              <el-radio-group v-model="form.processStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否预置数据" prop="presetDataStatus">
              <el-radio-group v-model="form.presetDataStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">技术指标与监控</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="重点监控单元" prop="keyMonitoringUnit">
              <el-input
                v-model="form.keyMonitoringUnit"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入监控单元"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="重点监管工艺参数" prop="keyMonitoringProcessParameters">
              <el-input
                v-model="form.keyMonitoringProcessParameters"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入工艺参数"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="控制方式" prop="acceptableControlMethod">
              <el-input
                v-model="form.acceptableControlMethod"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入宜采用的控制方式"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="安全控制基本要求" prop="basicRequiermentsForSafetyControl">
              <el-input
                v-model="form.basicRequiermentsForSafetyControl"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入基本要求"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">描述说明</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="工艺简介" prop="processIntroduction">
              <el-input
                v-model="form.processIntroduction"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入工艺简介"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="工艺危险特点" prop="processHazardInformation">
              <el-input
                v-model="form.processHazardInformation"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入危险特点"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="典型工艺" prop="typicalProcess">
              <el-input
                v-model="form.typicalProcess"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入典型工艺说明"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeProcessDetail" lang="ts">
import { getEmeProcess, addEmeProcess, updateEmeProcess } from '@/api/eme/emeProcess';
import { EmeProcessVO, EmeProcessForm } from '@/api/eme/emeProcess/types';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeProcessFormRef = ref<ElFormInstance>();
const initFormData: EmeProcessForm = {
  id: undefined,
  processName: undefined,
  reactionTypeCode: undefined,
  keyMonitoringUnit: undefined,
  processIntroduction: undefined,
  processHazardInformation: undefined,
  typicalProcess: undefined,
  keyMonitoringProcessParameters: undefined,
  basicRequiermentsForSafetyControl: undefined,
  acceptableControlMethod: undefined,
  processStatus: 0,
  presetDataStatus: 0
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    processName: [{ required: true, message: '工艺名称不能为空', trigger: 'blur' }],
    presetDataStatus: [{ required: true, message: '数据预置状态不能为空', trigger: 'change' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeProcess(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/repository/emeProcess' });
};
/** 提交按钮 */
const submitForm = () => {
  emeProcessFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeProcess(form.value);
        } else {
          await addEmeProcess(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeProcess:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急工艺' : '应急工艺详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急工艺';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>