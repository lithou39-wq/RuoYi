<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="tiktCheckRecordFormRef" :model="form" :rules="rules" label-width="160px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="作业类型" prop="ticketType">
              <el-select v-model="form.ticketType" :disabled="!isEdit" placeholder="请选择作业类型" class="w-full" @change="handleTicketTypeChange">
                <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联票据" prop="ticketId">
              <el-select
                v-model="form.ticketId"
                :disabled="!isEdit || !form.ticketType"
                placeholder="请先选择作业类型"
                filterable
                clearable
                class="w-full"
              >
                <el-option v-for="item in ticketOptions" :key="item.id" :label="`${item.ticketNo} - ${item.workContent || ''}`" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="抽查人员" prop="checker">
              <el-input v-model="form.checker" :disabled="!isEdit" placeholder="请输入抽查人员" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检查位置" prop="checkPosition">
              <el-input v-model="form.checkPosition" :disabled="!isEdit" placeholder="请输入检查位置" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否必须现场监督" prop="xcjd">
              <el-radio-group v-model="form.xcjd" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险辨识结果准确度" prop="riskResult">
              <el-select v-model="form.riskResult" :disabled="!isEdit" placeholder="请选择风险辨识准确度" class="w-full">
                <el-option v-for="dict in tikt_tikt_check_record_risk_result" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全措施落实情况" prop="measureResult">
              <el-select v-model="form.measureResult" :disabled="!isEdit" placeholder="请选择安全措施落实情况" class="w-full">
                <el-option
                  v-for="dict in tikt_tikt_check_record_measure_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检查结果" prop="tiktResult">
              <el-select v-model="form.tiktResult" :disabled="!isEdit" placeholder="请选择特殊作业结果" class="w-full">
                <el-option
                  v-for="dict in tikt_tikt_gas_analysis_analytic_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有无违章" prop="isViolation">
              <el-radio-group v-model="form.isViolation" :disabled="!isEdit">
                <el-radio v-for="dict in base_warehouse_firewall_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有无隐患" prop="isDanger">
              <el-radio-group v-model="form.isDanger" :disabled="!isEdit">
                <el-radio v-for="dict in base_warehouse_firewall_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <template v-if="form.isViolation === 1">
            <el-col :span="12">
              <el-form-item label="违章人员" prop="violationPerson">
                <el-input v-model="form.violationPerson" :disabled="!isEdit" placeholder="请输入违章人员" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="违章类型" prop="violationType">
                <el-select
                  v-model="form.violationType"
                  :disabled="!isEdit"
                  placeholder="请选择违章类型"
                  multiple
                  collapse-tags
                  collapse-tags-tooltip
                  class="w-full"
                >
                  <el-option v-for="dict in tikt_tikt_check_record_violation_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
              </el-form-item>
            </el-col>
          </template>
          <template v-if="form.isDanger === 1">
            <el-col :span="24">
              <el-form-item label="隐患名称" prop="dangerName">
                <el-input
                  v-model="form.dangerName"
                  :disabled="!isEdit"
                  placeholder="请输入隐患名称"
                  type="textarea"
                  :rows="2"
                  maxlength="200"
                  show-word-limit
                />
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="隐患描述" prop="dangerContent">
                <el-input
                  v-model="form.dangerContent"
                  :disabled="!isEdit"
                  type="textarea"
                  :rows="3"
                  maxlength="500"
                  show-word-limit
                  placeholder="请输入隐患描述"
                />
              </el-form-item>
            </el-col>
          </template>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="TiktCheckRecordDetail" lang="ts">
import { getTiktCheckRecord, addTiktCheckRecord, updateTiktCheckRecord } from '@/api/tikt/tiktCheckRecord';
import { listAllTitkFire } from '@/api/tikt/titkFire';
import { listAllTitkElectric } from '@/api/tikt/titkElectric';
import { listAllTitkHigh } from '@/api/tikt/titkHigh';
import { listAllTitkGround } from '@/api/tikt/titkGround';
import { listAllTitkBreaker } from '@/api/tikt/titkBreaker';
import { listAllTitkBlind } from '@/api/tikt/titkBlind';
import { listAllTitkLift } from '@/api/tikt/titkLift';
import { listAllTitkSpace } from '@/api/tikt/titkSpace';
import { TiktCheckRecordForm } from '@/api/tikt/tiktCheckRecord/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_risk_unit_special_work_type,
  base_warehouse_firewall_status,
  tikt_tikt_check_record_violation_type,
  tikt_tikt_check_record_risk_result,
  tikt_tikt_gas_analysis_analytic_result,
  tikt_tikt_check_record_measure_result,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'prev_risk_unit_special_work_type',
    'base_warehouse_firewall_status',
    'tikt_tikt_check_record_violation_type',
    'tikt_tikt_check_record_risk_result',
    'tikt_tikt_gas_analysis_analytic_result',
    'tikt_tikt_check_record_measure_result',
    'bus_yes_no'
  )
);
const title = ref('作业票抽查记录详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const tiktCheckRecordFormRef = ref<ElFormInstance>();
/** 关联票据下拉选项 */
const ticketOptions = ref<any[]>([]);
/**
 * ticketType → API 映射表
 * 对应字典 prev_risk_unit_special_work_type：
 * { value: '1', label: '动火作业' }       → listAllTitkFire
 * { value: '2', label: '受限空间作业' }     → listAllTitkSpace
 * { value: '3', label: '盲板抽堵作业' }     → listAllTitkBlind
 * { value: '4', label: '高处作业' }         → listAllTitkHigh
 * { value: '5', label: '吊装作业' }         → listAllTitkLift
 * { value: '6', label: '临时用电作业' }     → listAllTitkElectric
 * { value: '7', label: '动土作业' }         → listAllTitkGround
 * { value: '8', label: '断路作业' }         → listAllTitkBreaker
 */
const ticketApiMap: Record<number, (query?: any) => Promise<any>> = {
  1: listAllTitkFire,
  2: listAllTitkSpace,
  3: listAllTitkBlind,
  4: listAllTitkHigh,
  5: listAllTitkLift,
  6: listAllTitkElectric,
  7: listAllTitkGround,
  8: listAllTitkBreaker
};
/** 加载指定类型的票据下拉数据 */
const loadTicketOptions = async (ticketType: number) => {
  ticketOptions.value = [];
  const api = ticketApiMap[ticketType];
  if (!api) return;
  try {
    const res = await api();
    ticketOptions.value = res.data || [];
  } catch (e) {
    console.error('加载票据列表失败', e);
  }
};
/** 作业类型切换：清空已选票据 + 加载对应类型的票据列表 */
const handleTicketTypeChange = async (val: number | undefined) => {
  form.value.ticketId = undefined;
  ticketOptions.value = [];
  if (!val) return;
  await loadTicketOptions(val);
};
/** 表单初始值 */
const initFormData: TiktCheckRecordForm = {
  id: undefined,
  ticketType: undefined,
  ticketId: undefined,
  checker: undefined,
  checkPosition: undefined,
  xcjd: undefined,
  riskResult: undefined,
  measureResult: undefined,
  tiktResult: undefined,
  isViolation: undefined,
  violationPerson: undefined,
  violationType: undefined,
  isDanger: undefined,
  dangerName: undefined,
  dangerContent: undefined
};
const form = ref<TiktCheckRecordForm>({ ...initFormData });
const rules = reactive({
  ticketType: [{ required: true, message: '作业类型不能为空', trigger: 'change' }],
  ticketId: [{ required: true, message: '关联票据不能为空', trigger: 'change' }],
  checker: [{ required: true, message: '抽查人员不能为空', trigger: 'blur' }],
  checkPosition: [{ required: true, message: '检查位置不能为空', trigger: 'blur' }],
  xcjd: [{ required: true, message: '是否必须现场监督作业不能为空', trigger: 'change' }],
  riskResult: [{ required: true, message: '风险辨识准确度不能为空', trigger: 'change' }],
  measureResult: [{ required: true, message: '安全措施落实情况不能为空', trigger: 'change' }],
  tiktResult: [{ required: true, message: '检查结果不能为空', trigger: 'change' }],
  isViolation: [{ required: true, message: '有无违章不能为空', trigger: 'change' }],
  isDanger: [{ required: true, message: '有无隐患不能为空', trigger: 'change' }]
});
/** 查询详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getTiktCheckRecord(idValue);
    Object.assign(form.value, res.data);
    // violationType 字符串 → 数组（el-select multiple）
    if (typeof res.data.violationType === 'string' && res.data.violationType) {
      form.value.violationType = (res.data.violationType as string).split(',').filter(Boolean) as any;
    }
    // 回显时加载关联票据下拉选项
    if (form.value.ticketType) {
      await loadTicketOptions(form.value.ticketType as number);
    }
  } finally {
    loading.value = false;
  }
};
/** 提交表单 */
const submitForm = () => {
  tiktCheckRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        // violationType 数组 → 字符串
        const submitData = { ...form.value };
        if (Array.isArray(submitData.violationType)) {
          submitData.violationType = (submitData.violationType as any[]).join(',');
        }
        if (submitData.id) {
          await updateTiktCheckRecord(submitData);
        } else {
          await addTiktCheckRecord(submitData);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 返回/关闭 */
const handleCancel = () => {
  const obj = { path: '/tikt/tiktCheckRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['tikt:tiktCheckRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改作业票抽查记录' : '查看作业票抽查记录';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加作业票抽查记录';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped>
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.flex {
  display: flex;
}
.justify-center {
  justify-content: center;
}
.mt-6 {
  margin-top: 24px;
}
.w-full {
  width: 100%;
}
</style>