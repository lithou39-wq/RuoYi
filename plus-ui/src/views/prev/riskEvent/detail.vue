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
      <el-form ref="riskEventFormRef" :model="form" :rules="rules" label-width="140px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="风险分析单元" prop="riskUnitId">
              <el-select
                v-model="form.riskUnitId"
                :disabled="!isEdit"
                placeholder="请选择风险分析单元"
                class="w-full"
                filterable
                @change="handleUnitChange"
              >
                <el-option v-for="item in riskUnitOptions" :key="item.id" :label="item.riskUnitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险事件名称" prop="riskEventName">
              <el-input v-model="form.riskEventName" :disabled="!isEdit" placeholder="请输入风险事件名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事件类型" prop="eventType">
              <el-select v-model="form.eventType" multiple collapse-tags-indicator :disabled="!isEdit" placeholder="请选择事件类型" class="w-full">
                <el-option v-for="dict in prev_risk_event_event_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事故后果" prop="accidentConsequence">
              <el-select
                v-model="form.accidentConsequence"
                multiple
                collapse-tags-indicator
                :disabled="!isEdit"
                placeholder="请选择事故后果"
                class="w-full"
              >
                <el-option v-for="dict in prev_risk_event_accident_consequence" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                placeholder="请选择部门"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                class="w-full"
                filterable
                check-strictly
              />
            </el-form-item>
          </el-col>
          <template v-if="currentJudgmentMethod === 1">
            <el-col :span="24" class="table-col-indent mb-6">
              <el-table :data="prev_risk_event_ls_l" border stripe :header-row-style="(p) => getHeaderRowStyle(p, 'lsL')">
                <el-table-column :label="ratingTableLabels.lsL.title" align="left">
                  <el-table-column label="选择" width="60" align="center">
                    <template #default="scope">
                      <el-radio v-model="form.lsL" :value="Number(scope.row.value)" :disabled="!isEdit" @change="calculateRisk">&nbsp;</el-radio>
                    </template>
                  </el-table-column>
                  <el-table-column label="等级" prop="label" width="80" align="center" />
                  <el-table-column
                    v-for="colIndex in getMaxCols(prev_risk_event_ls_l)"
                    :key="colIndex"
                    :label="ratingTableLabels.lsL.subs[colIndex - 1] || '准则描述' + colIndex"
                  >
                    <template #default="scope">
                      {{ splitRemark(scope.row.remark)[colIndex - 1] }}
                    </template>
                  </el-table-column>
                </el-table-column>
              </el-table>
            </el-col>
            <el-col :span="24" class="table-col-indent mb-6">
              <el-table :data="prev_risk_event_ls_s" border stripe :header-row-style="(p) => getHeaderRowStyle(p, 'lsS')">
                <el-table-column :label="ratingTableLabels.lsS.title" align="left">
                  <el-table-column label="选择" width="60" align="center">
                    <template #default="scope">
                      <el-radio v-model="form.lsS" :value="Number(scope.row.value)" :disabled="!isEdit" @change="calculateRisk">&nbsp;</el-radio>
                    </template>
                  </el-table-column>
                  <el-table-column label="等级" prop="label" width="80" align="center" />
                  <el-table-column
                    v-for="colIndex in getMaxCols(prev_risk_event_ls_s)"
                    :key="colIndex"
                    :label="ratingTableLabels.lsS.subs[colIndex - 1] || '准则描述' + colIndex"
                  >
                    <template #default="scope">
                      {{ splitRemark(scope.row.remark)[colIndex - 1] }}
                    </template>
                  </el-table-column>
                </el-table-column>
              </el-table>
            </el-col>
          </template>
          <template v-if="currentJudgmentMethod === 2">
            <el-col :span="24" class="table-col-indent mb-6">
              <el-table :data="prev_risk_event_lec_l" border stripe :header-row-style="(p) => getHeaderRowStyle(p, 'lecL')">
                <el-table-column :label="ratingTableLabels.lecL.title" align="left">
                  <el-table-column label="选择" width="60" align="center">
                    <template #default="scope">
                      <el-radio v-model="form.lecL" :value="Number(scope.row.value)" :disabled="!isEdit" @change="calculateRisk">&nbsp;</el-radio>
                    </template>
                  </el-table-column>
                  <el-table-column label="等级" prop="label" width="80" align="center" />
                  <el-table-column
                    v-for="colIndex in getMaxCols(prev_risk_event_lec_l)"
                    :key="colIndex"
                    :label="ratingTableLabels.lecL.subs[colIndex - 1] || '准则描述' + colIndex"
                  >
                    <template #default="scope">
                      {{ splitRemark(scope.row.remark)[colIndex - 1] }}
                    </template>
                  </el-table-column>
                </el-table-column>
              </el-table>
            </el-col>
            <el-col :span="24" class="table-col-indent mb-6">
              <el-table :data="prev_risk_event_lec_e" border stripe :header-row-style="(p) => getHeaderRowStyle(p, 'lecE')">
                <el-table-column :label="ratingTableLabels.lecE.title" align="left">
                  <el-table-column label="选择" width="60" align="center">
                    <template #default="scope">
                      <el-radio v-model="form.lecE" :value="Number(scope.row.value)" :disabled="!isEdit" @change="calculateRisk">&nbsp;</el-radio>
                    </template>
                  </el-table-column>
                  <el-table-column label="等级" prop="label" width="80" align="center" />
                  <el-table-column
                    v-for="colIndex in getMaxCols(prev_risk_event_lec_e)"
                    :key="colIndex"
                    :label="ratingTableLabels.lecE.subs[colIndex - 1] || '准则描述' + colIndex"
                  >
                    <template #default="scope">
                      {{ splitRemark(scope.row.remark)[colIndex - 1] }}
                    </template>
                  </el-table-column>
                </el-table-column>
              </el-table>
            </el-col>
            <el-col :span="24" class="table-col-indent mb-6">
              <el-table :data="prev_risk_event_lec_c" border stripe :header-row-style="(p) => getHeaderRowStyle(p, 'lecC')">
                <el-table-column :label="ratingTableLabels.lecC.title" align="left">
                  <el-table-column label="选择" width="60" align="center">
                    <template #default="scope">
                      <el-radio v-model="form.lecC" :value="Number(scope.row.value)" :disabled="!isEdit" @change="calculateRisk">&nbsp;</el-radio>
                    </template>
                  </el-table-column>
                  <el-table-column label="等级" prop="label" width="80" align="center" />
                  <el-table-column
                    v-for="colIndex in getMaxCols(prev_risk_event_lec_c)"
                    :key="colIndex"
                    :label="ratingTableLabels.lecC.subs[colIndex - 1] || '准则描述' + colIndex"
                  >
                    <template #default="scope">
                      {{ splitRemark(scope.row.remark)[colIndex - 1] }}
                    </template>
                  </el-table-column>
                </el-table-column>
              </el-table>
            </el-col>
          </template>
          <el-col :span="12">
            <el-form-item label="风险级别" prop="level">
              <div class="flex items-center w-full">
                <el-select v-model="form.level" :disabled="true" placeholder="自动计算风险级别" class="flex-1">
                  <el-option v-for="dict in base_tank_area_risk_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
                </el-select>
                <RiskMatrix
                  :method="currentJudgmentMethod"
                  :active-l="currentJudgmentMethod === 1 ? form.lsL : form.lecL"
                  :active-s="currentJudgmentMethod === 1 ? form.lsS : undefined"
                  :active-e="currentJudgmentMethod === 2 ? form.lecE : undefined"
                  :active-c="currentJudgmentMethod === 2 ? form.lecC : undefined"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管控层级" prop="controlLevel">
              <el-select v-model="form.controlLevel" :disabled="!isEdit" placeholder="请选择管控层级" class="w-full">
                <el-option v-for="dict in prev_risk_event_control_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管控负责人" prop="controlPerson">
              <el-input v-model="form.controlPerson" :disabled="!isEdit" placeholder="请输入管控负责人" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskEventDetail" lang="ts">
import { getRiskEvent, addRiskEvent, updateRiskEvent } from '@/api/prev/riskEvent';
import { RiskEventForm } from '@/api/prev/riskEvent/types';
import { listAllRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitVO } from '@/api/prev/riskUnit/types';
import { deptTreeSelect } from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
import RiskMatrix from '../components/RiskMatrix.vue';
/** 评级表格二级表头配置 (按需補充) */
const ratingTableLabels = {
  lsL: {
    title: '事故发生的可能性（L）判定准则',
    subs: ['防范控制措施'] as string[]
  },
  lsS: {
    title: '事件后果严重性（S）判定准则',
    subs: ['法律、法规及其他要求', '人员', '直接经济损失', '停工', '企业形象'] as string[]
  },
  lecL: {
    title: '',
    subs: ['事故事件发生的可能性（L）判定准则'] as string[]
  },
  lecE: {
    title: '',
    subs: ['暴露于危险环境的频繁程度（E）判定准则'] as string[]
  },
  lecC: {
    title: '发生事故事件偏差产生的后果严重性（C）判定准则',
    subs: ['法律、法规及其他要求', '人员伤亡', '直接经济损失', '停工', '企业形象'] as string[]
  }
};
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_risk_event_control_level,
  prev_risk_event_accident_consequence,
  prev_risk_event_ls_s,
  prev_risk_event_lec_l,
  prev_risk_event_lec_e,
  base_tank_area_risk_level,
  prev_risk_event_lec_c,
  prev_risk_event_event_type,
  prev_risk_event_ls_l
} = toRefs<any>(
  proxy?.useDict(
    'prev_risk_event_control_level',
    'prev_risk_event_accident_consequence',
    'prev_risk_event_ls_s',
    'prev_risk_event_lec_l',
    'prev_risk_event_lec_e',
    'base_tank_area_risk_level',
    'prev_risk_event_lec_c',
    'prev_risk_event_event_type',
    'prev_risk_event_ls_l'
  )
);
const title = ref('风险事件详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const loading = ref(false);
const buttonLoading = ref(false);
const riskEventFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const riskUnitOptions = ref<RiskUnitVO[]>([]);
const currentJudgmentMethod = ref<number>();
const initFormData: RiskEventForm = {
  id: undefined,
  riskUnitId: undefined,
  riskEventName: undefined,
  eventType: [],
  accidentConsequence: [],
  lsL: undefined,
  lsS: undefined,
  lecL: undefined,
  lecE: undefined,
  lecC: undefined,
  level: undefined,
  controlLevel: undefined,
  controlPerson: undefined,
  deptId: undefined
};
const form = ref<RiskEventForm>({ ...initFormData });
const rules = reactive({
  riskUnitId: [{ required: true, message: '风险分析单元不能为空', trigger: 'change' }],
  riskEventName: [{ required: true, message: '风险事件名称不能为空', trigger: 'blur' }],
  eventType: [{ required: true, message: '事件类型不能为空', trigger: 'change' }],
  accidentConsequence: [{ required: true, message: '事故后果不能为空', trigger: 'change' }],
  level: [{ required: true, message: '风险级别不能为空', trigger: 'change' }],
  controlLevel: [{ required: true, message: '管控层级不能为空', trigger: 'change' }],
  controlPerson: [{ required: true, message: '管控负责人不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 获取基础选项 */
const getOptions = async () => {
  const res = await listAllRiskUnit();
  riskUnitOptions.value = res.data || [];
};
/** 单元切换联动 */
const handleUnitChange = (val: string | number) => {
  const unit = riskUnitOptions.value.find((item) => item.id === val);
  currentJudgmentMethod.value = unit?.judgmentMethod;
  // 切换判定方式时清空另一套评价的值
  form.value.lecL = undefined;
  form.value.lecE = undefined;
  form.value.lecC = undefined;
  form.value.lsL = undefined;
  form.value.lsS = undefined;
  form.value.level = undefined;
};
/** 拆分 remark 文案 */
const splitRemark = (remark: string) => {
  return remark ? remark.split('^') : [];
};
/** 获取最大列数 */
const getMaxCols = (list: any[]) => {
  if (!list || list.length === 0) return 0;
  return Math.max(...list.map((item) => splitRemark(item.remark).length));
};
/** 获取 LS 风险级别 (根据表格转换) */
const getLSResultLevel = (l: number, s: number) => {
  // 映射修正：1:轻度, 2:显著, 3:高度, 4:极其 (适配后端字典顺序)
  if (l === 5) {
    if (s === 1) return 1;
    if (s === 2) return 2;
    if (s === 3) return 3;
    return 4;
  }
  if (l === 4) {
    if (s === 1 || s === 2) return 1;
    if (s === 3) return 2;
    if (s === 4) return 3;
    return 4;
  }
  if (l === 3) {
    if (s === 1 || s === 2) return 1;
    if (s === 3 || s === 4) return 2;
    return 3;
  }
  if (l === 2) {
    if (s === 5) return 2;
    return 1;
  }
  return 1; // L1 均为轻度危险
};
/** 计算风险值逻辑 */
const calculateRisk = () => {
  if (currentJudgmentMethod.value === 1) {
    // LS 判定
    const l = Number(form.value.lsL);
    const s = Number(form.value.lsS);
    if (!isNaN(l) && !isNaN(s) && l > 0 && s > 0) {
      form.value.level = getLSResultLevel(l, s);
    }
  } else if (currentJudgmentMethod.value === 2) {
    // LEC 判定
    const l = Number(form.value.lecL);
    const e = Number(form.value.lecE);
    const c = Number(form.value.lecC);
    if (!isNaN(l) && !isNaN(e) && !isNaN(c)) {
      const d = l * e * c;
      if (d > 320) {
        form.value.level = 4; // 极其危险
      } else if (d >= 160) {
        form.value.level = 3; // 高度危险
      } else if (d >= 70) {
        form.value.level = 2; // 显著危险
      } else {
        form.value.level = 1; // 轻度危险
      }
    }
  }
};
// 监听分数变化，实现自动判定风险级别
watch(
  () => [form.value.lsL, form.value.lsS, form.value.lecL, form.value.lecE, form.value.lecC],
  () => {
    calculateRisk();
  }
);
/** 动态隐藏空的一级表头样式 */
const getHeaderRowStyle = ({ rowIndex }: { rowIndex: number }, key: string) => {
  if (rowIndex === 0 && !ratingTableLabels[key as keyof typeof ratingTableLabels].title) {
    return { display: 'none' };
  }
  return {};
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 提交按钮 */
const submitForm = () => {
  riskEventFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const data = {
          ...form.value,
          eventType: Array.isArray(form.value.eventType) ? form.value.eventType.join(',') : form.value.eventType,
          accidentConsequence: Array.isArray(form.value.accidentConsequence)
            ? form.value.accidentConsequence.join(',')
            : form.value.accidentConsequence
        };
        if (form.value.id) {
          await updateRiskEvent(data);
        } else {
          await addRiskEvent(data);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/prev/riskEvent' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskEvent(idValue);
    Object.assign(form.value, res.data);
    // 回显判定方式
    const unit = riskUnitOptions.value.find((item) => item.id === form.value.riskUnitId);
    currentJudgmentMethod.value = unit?.judgmentMethod;
    // 处理多选字段
    form.value.eventType = form.value.eventType ? (form.value.eventType as any).split(',') : [];
    form.value.accidentConsequence = form.value.accidentConsequence ? (form.value.accidentConsequence as any).split(',') : [];
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  loading.value = true;
  await Promise.all([getDeptTree(), getOptions()]);
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskEvent:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改风险事件' : '查看风险事件详情';
    isEdit.value = isEditMode;
    await getDetail(routeId);
  } else {
    title.value = '新增风险事件';
    isEdit.value = true;
    form.value = { ...initFormData };
    currentJudgmentMethod.value = 1; // 默认展开 LS
    loading.value = false;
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
.items-center {
  align-items: center;
}
.justify-center {
  justify-content: center;
}
.font-bold {
  font-weight: bold;
}
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 24px;
}
.table-col-indent {
  padding-left: 152px !important;
}
:deep(.el-radio__label) {
  display: none;
}
</style>