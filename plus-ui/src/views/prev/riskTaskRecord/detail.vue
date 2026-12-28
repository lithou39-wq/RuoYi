<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="riskTaskRecordFormRef" :model="form" :rules="rules" label-width="150px" :disabled="!isEdit">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="隐患排查任务" prop="checkTaskId">
              <el-select v-model="form.checkTaskId" placeholder="请选择隐患排查任务" filterable class="w-full">
                <el-option v-for="item in taskOptions" :key="item.id" :label="item.troubleshootContent" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查人" prop="checkPersonId">
              <el-select v-model="form.checkPersonId" placeholder="请选择排查人" filterable class="w-full" @change="handlePersonChange">
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id.toString()" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查人姓名" prop="checkPersonName">
              <el-input v-model="form.checkPersonName" disabled placeholder="选择人员后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查人电话" prop="checkPersonTel">
              <el-input v-model="form.checkPersonTel" disabled placeholder="显示排查人电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查时间" prop="checkTime">
              <el-date-picker v-model="form.checkTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择排查时间" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机识别码 IMEI" prop="mobileMe">
              <el-input v-model="form.mobileMe" placeholder="请输入手机识别码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查结果" prop="checkStatus">
              <el-select v-model="form.checkStatus" placeholder="请选择排查结果" class="w-full">
                <el-option v-for="dict in prev_risk_task_record_check_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="包保责任人标识" prop="isDefend">
              <el-radio-group v-model="form.isDefend">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24"> </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskTaskRecordDetail" lang="ts">
import { getRiskTaskRecord, addRiskTaskRecord, updateRiskTaskRecord } from '@/api/prev/riskTaskRecord';
import { RiskTaskRecordForm } from '@/api/prev/riskTaskRecord/types';
import { listAllRiskTask } from '@/api/prev/riskTask';
import { RiskTaskVO } from '@/api/prev/riskTask/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_task_record_check_status, bus_yes_no } = toRefs<any>(proxy?.useDict('prev_risk_task_record_check_status', 'bus_yes_no'));
const title = ref('');
const isEdit = ref(false);
const loading = ref(false);
const buttonLoading = ref(false);
const riskTaskRecordFormRef = ref<ElFormInstance>();
const taskOptions = ref<RiskTaskVO[]>([]);
const personOptions = ref<PersonVO[]>([]);
const initFormData: RiskTaskRecordForm = {
  id: undefined,
  checkTaskId: undefined,
  checkPersonId: undefined,
  checkPersonName: undefined,
  checkPersonTel: undefined,
  checkTime: undefined,
  mobileMe: undefined,
  isDefend: undefined,
  checkStatus: undefined
};
const form = ref<RiskTaskRecordForm>({ ...initFormData });
const rules = reactive({
  checkTaskId: [{ required: true, message: '隐患排查任务不能为空', trigger: 'change' }],
  checkPersonId: [{ required: true, message: '排查人不能为空', trigger: 'change' }],
  checkPersonName: [{ required: true, message: '排查人名称不能为空', trigger: 'blur' }],
  checkPersonTel: [
    { required: true, message: '排查人电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  checkTime: [{ required: true, message: '排查时间不能为空', trigger: 'blur' }],
  mobileMe: [{ required: true, message: '手机识别码不能为空', trigger: 'blur' }],
  isDefend: [{ required: true, message: '包保职责标识不能为空', trigger: 'change' }],
  checkStatus: [{ required: true, message: '排查结果不能为空', trigger: 'change' }]
});
/** 查询基础数据 */
const getOptions = async () => {
  const [taskRes, personRes] = await Promise.all([listAllRiskTask(), listAllPerson()]);
  taskOptions.value = taskRes.data || [];
  personOptions.value = personRes.data || [];
};
/** 人员变动联动赋值 */
const handlePersonChange = (val: string | number) => {
  const selected = personOptions.value.find((item) => item.id.toString() === val.toString());
  if (selected) {
    form.value.checkPersonName = selected.name;
    form.value.checkPersonTel = (selected as any).mobile || '';
  }
};
/** 获取详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskTaskRecord(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  riskTaskRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRiskTaskRecord(form.value);
        } else {
          await addRiskTaskRecord(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
const handleCancel = () => {
  const obj = { path: '/prev/riskTaskRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(async () => {
  loading.value = true;
  await getOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskTaskRecord:edit']);
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    isEdit.value = isEditMode;
    title.value = isEditMode ? '修改隐患排查记录' : '查看隐患排查记录';
    await getDetail(routeId);
  } else {
    title.value = '新增隐患排查记录';
    isEdit.value = true;
    loading.value = false;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
</style>