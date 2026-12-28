<template>
  <div class="app-container">
    <el-card shadow="never" class="detail-card">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="riskEventMeasuresFormRef" :model="form" :rules="rules" label-width="150px" :disabled="!isEdit" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="风险事件" prop="riskEventId">
              <el-select v-model="form.riskEventId" placeholder="请选择风险事件" filterable class="w-full">
                <el-option v-for="item in riskEventOptions" :key="item.id" :label="item.riskEventName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管控方式" prop="dataSrc">
              <el-select v-model="form.dataSrc" placeholder="请选择管控方式" class="w-full">
                <el-option
                  v-for="dict in prev_risk_event_measures_data_src"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="管控措施描述" prop="riskMeasureDesc">
              <el-input v-model="form.riskMeasureDesc" type="textarea" :rows="3" placeholder="请输入管控措施描述" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="隐患排查内容" prop="troubleshootContent">
              <el-input v-model="form.troubleshootContent" type="textarea" :rows="3" placeholder="请输入隐患排查内容" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="管控措施分类 1" prop="classify1">
              <el-select v-model="form.classify1" placeholder="请选择一级分类" class="w-full">
                <el-option
                  v-for="dict in prev_risk_event_measures_classify1"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="管控措施分类 2" prop="classify2">
              <el-select v-model="form.classify2" placeholder="请选择二级分类" class="w-full">
                <el-option v-for="dict in prev_risk_event_measures_classify2" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="管控措施分类 3" prop="classify3">
              <el-input v-model="form.classify3" placeholder="请输入三级分类" />
            </el-form-item>
          </el-col>
          <el-col :span="24"> </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskEventMeasuresDetail" lang="ts">
import { useRoute, useRouter } from 'vue-router';
import { getRiskEventMeasures, addRiskEventMeasures, updateRiskEventMeasures } from '@/api/prev/riskEventMeasures';
import { RiskEventMeasuresForm } from '@/api/prev/riskEventMeasures/types';
import { listAllRiskEvent } from '@/api/prev/riskEvent';
import { RiskEventVO } from '@/api/prev/riskEvent/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_event_measures_classify2, prev_risk_event_measures_data_src, prev_risk_event_measures_classify1 } = toRefs<any>(
  proxy?.useDict('prev_risk_event_measures_classify2', 'prev_risk_event_measures_data_src', 'prev_risk_event_measures_classify1')
);
const title = ref('');
const isEdit = ref(false);
const loading = ref(false);
const buttonLoading = ref(false);
const riskEventMeasuresFormRef = ref<ElFormInstance>();
const riskEventOptions = ref<RiskEventVO[]>([]);
const initFormData: RiskEventMeasuresForm = {
  id: undefined,
  riskEventId: undefined,
  dataSrc: undefined,
  riskMeasureDesc: undefined,
  troubleshootContent: undefined,
  classify1: undefined,
  classify2: undefined,
  classify3: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    riskEventId: [{ required: true, message: '风险事件 ID 不能为空', trigger: 'blur' }],
    dataSrc: [{ required: true, message: '管控方式不能为空', trigger: 'change' }],
    troubleshootContent: [{ required: true, message: '隐患排查内容不能为空', trigger: 'blur' }],
    riskMeasureDesc: [{ required: true, message: '管控措施描述不能为空', trigger: 'blur' }],
    classify1: [{ required: true, message: '一级分类不能为空', trigger: 'change' }],
    classify2: [{ required: true, message: '二级分类不能为空', trigger: 'change' }]
  }
});
const { form, rules } = toRefs(data);
/** 提交按钮 */
const submitForm = () => {
  riskEventMeasuresFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRiskEventMeasures(form.value);
        } else {
          await addRiskEventMeasures(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 关闭/返回 */
const handleCancel = () => {
  const obj = { path: '/prev/riskEventMeasures' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 查询风险事件列表 */
const getRiskEventList = async () => {
  const res = await listAllRiskEvent();
  riskEventOptions.value = res.data || [];
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskEventMeasures(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  loading.value = true;
  await Promise.all([getRiskEventList()]);
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskEventMeasures:edit']);
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    isEdit.value = isEditMode;
    title.value = isEditMode ? '修改风险管控措施' : '查看风险管控措施';
    await getDetail(routeId);
  } else {
    title.value = '新增风险管控措施';
    isEdit.value = true;
    loading.value = false;
  }
});
</script>
<style scoped lang="scss">
.detail-card {
  margin-bottom: 20px;
}
.w-full {
  width: 100%;
}
</style>