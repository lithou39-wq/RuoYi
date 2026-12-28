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
      <el-form ref="dangerFormRef" :model="form" :rules="rules" label-width="150px" :disabled="!isEdit">
        <!-- 核心区块1：基本信息 -->
        <h3 class="font-bold border-l-4 border-blue-500 pl-2 mb-4">隐患基本信息</h3>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="隐患名称" prop="dangerName">
              <el-input v-model="form.dangerName" placeholder="请输入隐患名称" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患等级" prop="dangerLevel">
              <el-select v-model="form.dangerLevel" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in prev_danger_investigation_danger_level"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" placeholder="请选择重大危险源" filterable class="w-full" @change="handleDangerChange">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="危险源编码" prop="hazardCode">
              <el-input v-model="form.hazardCode" disabled placeholder="选择危险源后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="管控措施" prop="riskMeasureId">
              <el-select v-model="form.riskMeasureId" placeholder="请选择管控措施" disabled filterable class="w-full">
                <el-option v-for="item in measureOptions" :key="item.id" :label="item.riskMeasureDesc" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患排查记录" prop="checkRecordId">
              <el-select v-model="form.checkRecordId" placeholder="请选择排查记录" filterable class="w-full" @change="handleRecordChange">
                <el-option v-for="item in recordOptions" :key="item.id" :label="`${item.checkPersonName} (${item.checkTime})`" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患类型" prop="hazardDangerType">
              <el-select v-model="form.hazardDangerType" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in prev_danger_investigation_hazard_danger_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患来源" prop="dangerSrc">
              <el-select v-model="form.dangerSrc" placeholder="请选择" class="w-full">
                <el-option v-for="dict in prev_danger_investigation_danger_src" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患类别" prop="hazardCategory">
              <el-select v-model="form.hazardCategory" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in prev_danger_investigation_hazard_category"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="登记人" prop="registrantId">
              <el-select
                v-model="form.registrantId"
                placeholder="选择人员"
                clearable
                filterable
                @change="(val) => handlePersonChange(val, 'registrant')"
              >
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="登记人姓名" prop="registrant">
              <el-input v-model="form.registrant" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="登记时间" prop="registTime">
              <el-date-picker v-model="form.registTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="隐患描述" prop="dangerDesc">
              <el-input v-model="form.dangerDesc" type="textarea" :rows="2" placeholder="请输入隐患描述" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="隐患照片" prop="dangerPic">
              <image-upload v-model="form.dangerPic" :limit="5" />
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 核心区块2：治理信息 -->
        <h3 class="font-bold border-l-4 border-blue-500 pl-2 mb-4 mt-6">治理与整改信息</h3>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="治理类型" prop="dangerManageType">
              <el-select v-model="form.dangerManageType" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in prev_danger_investigation_danger_manage_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患状态" prop="dangerState">
              <el-select v-model="form.dangerState" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in prev_danger_investigation_danger_state"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="隐患治理期限" prop="dangerManageDeadline">
              <el-date-picker
                v-model="form.dangerManageDeadline"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="资金（单位：万元）" prop="cost">
              <el-input-number v-model="form.cost" placeholder="请输入资金" :controls="false" :precision="2" align="left" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择部门"
                check-strictly
                filterable
                clearable
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="隐患产生原因" prop="dangerReason">
              <el-input v-model="form.dangerReason" type="textarea" :rows="2" placeholder="请输入产生原因" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="控制措施" prop="controlMeasures">
              <el-input v-model="form.controlMeasures" type="textarea" :rows="2" placeholder="请输入控制措施" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="整改责任人" prop="liablePersonId">
              <el-select
                v-model="form.liablePersonId"
                placeholder="选择人员"
                clearable
                filterable
                @change="(val) => handlePersonChange(val, 'liable')"
              >
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="整改责任人姓名" prop="liablePerson">
              <el-input v-model="form.liablePerson" />
            </el-form-item>
          </el-col>
          <el-col :span="8"></el-col>
          <el-col :span="8">
            <el-form-item label="验收人" prop="checkAcceptPersonId">
              <el-select
                v-model="form.checkAcceptPersonId"
                placeholder="选择人员"
                clearable
                filterable
                @change="(val) => handlePersonChange(val, 'accept')"
              >
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="验收人姓名" prop="checkAcceptPerson">
              <el-input v-model="form.checkAcceptPerson" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="验收时间" prop="checkAcceptTime">
              <el-date-picker v-model="form.checkAcceptTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="验收情况" prop="checkAcceptComment">
              <el-input v-model="form.checkAcceptComment" type="textarea" :rows="2" placeholder="请输入验收评审意见" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="整改后照片" prop="dangerRectPic">
              <image-upload v-model="form.dangerRectPic" :limit="5" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标" prop="geo">
              <div style="width: 100%; height: 600px">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DangerInvestigationDetail" lang="ts">
import { getDangerInvestigation, addDangerInvestigation, updateDangerInvestigation } from '@/api/prev/dangerInvestigation';
import { DangerInvestigationForm } from '@/api/prev/dangerInvestigation/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { listAllRiskEventMeasures } from '@/api/prev/riskEventMeasures';
import { RiskEventMeasuresVO } from '@/api/prev/riskEventMeasures/types';
import { listAllRiskTaskRecord } from '@/api/prev/riskTaskRecord';
import { RiskTaskRecordVO } from '@/api/prev/riskTaskRecord/types';
import deptApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_danger_investigation_hazard_category,
  prev_danger_investigation_danger_level,
  prev_danger_investigation_danger_state,
  prev_danger_investigation_hazard_danger_type,
  prev_danger_investigation_danger_manage_type,
  prev_danger_investigation_danger_src
} = toRefs<any>(
  proxy?.useDict(
    'prev_danger_investigation_hazard_category',
    'prev_danger_investigation_danger_level',
    'prev_danger_investigation_danger_state',
    'prev_danger_investigation_hazard_danger_type',
    'prev_danger_investigation_danger_manage_type',
    'prev_danger_investigation_danger_src'
  )
);
const title = ref('');
const isEdit = ref(false);
const loading = ref(false);
const buttonLoading = ref(false);
const dangerFormRef = ref<ElFormInstance>();
const personOptions = ref<PersonVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const measureOptions = ref<RiskEventMeasuresVO[]>([]);
const recordOptions = ref<RiskTaskRecordVO[]>([]);
const initFormData: DangerInvestigationForm = {
  id: undefined,
  hazardCode: undefined,
  dangerId: undefined,
  riskMeasureId: undefined,
  checkRecordId: undefined,
  dangerName: undefined,
  dangerLevel: undefined,
  dangerSrc: undefined,
  dangerManageType: undefined,
  dangerDesc: undefined,
  dangerReason: undefined,
  controlMeasures: undefined,
  cost: undefined,
  dangerManageDeadline: undefined,
  dangerState: undefined,
  hazardDangerType: undefined,
  hazardCategory: undefined,
  registrantId: undefined,
  registrant: undefined,
  registTime: undefined,
  liablePersonId: undefined,
  liablePerson: undefined,
  checkAcceptPersonId: undefined,
  checkAcceptPerson: undefined,
  checkAcceptTime: undefined,
  checkAcceptComment: undefined,
  dangerPic: undefined,
  dangerRectPic: undefined,
  deptId: undefined,
  geo: undefined
};
const form = ref<DangerInvestigationForm>({ ...initFormData });
const rules = reactive({
  dangerName: [{ required: true, message: '隐患名称不能为空', trigger: 'blur' }],
  dangerLevel: [{ required: true, message: '隐患等级不能为空', trigger: 'change' }],
  dangerSrc: [{ required: true, message: '隐患来源不能为空', trigger: 'change' }],
  dangerManageType: [{ required: true, message: '治理类型不能为空', trigger: 'change' }],
  dangerDesc: [{ required: true, message: '隐患描述不能为空', trigger: 'blur' }],
  dangerManageDeadline: [{ required: true, message: '隐患治理期限不能为空', trigger: 'blur' }],
  hazardDangerType: [{ required: true, message: '隐患类型不能为空', trigger: 'change' }],
  hazardCategory: [{ required: true, message: '隐患类别不能为空', trigger: 'change' }],
  registrant: [{ required: true, message: '登记人姓名不能为空', trigger: 'blur' }],
  registTime: [{ required: true, message: '登记时间不能为空', trigger: 'blur' }],
  liablePerson: [{ required: true, message: '整改责任人姓名不能为空', trigger: 'blur' }],
  dangerPic: [{ required: true, message: '隐患照片不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标不能为空', trigger: 'change' }]
});
const getOptions = async () => {
  const [personRes, deptRes, dangerRes, measureRes, recordRes] = await Promise.all([
    listAllPerson(),
    deptApi.deptTreeSelect(),
    listAllDanger(),
    listAllRiskEventMeasures(),
    listAllRiskTaskRecord()
  ]);
  personOptions.value = personRes.data || [];
  deptOptions.value = filterDisabledDept(deptRes.data);
  dangerOptions.value = dangerRes.data || [];
  measureOptions.value = measureRes.data || [];
  recordOptions.value = recordRes.data || [];
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) return false;
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 人员变动联动逻辑 */
const handlePersonChange = (val: string | number, type: 'registrant' | 'liable' | 'accept') => {
  const selected = personOptions.value.find((item) => item.id === val);
  if (selected) {
    if (type === 'registrant') form.value.registrant = selected.name;
    if (type === 'liable') form.value.liablePerson = selected.name;
    if (type === 'accept') form.value.checkAcceptPerson = selected.name;
  }
};
/** 重大危险源变动联动逻辑 */
const handleRecordChange = async (val: string | number) => {
  const selected = recordOptions.value.find((item) => item.id === val);
  if (selected) {
    form.value.riskMeasureId = selected.riskMeasureId;
  }
};
/** 重大危险源变动联动逻辑 */
const handleDangerChange = (val: string | number) => {
  const selected = dangerOptions.value.find((item) => item.id === val);
  if (selected) {
    form.value.hazardCode = selected.hazardCode;
  }
};
/** 获取详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getDangerInvestigation(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  dangerFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateDangerInvestigation(form.value);
        } else {
          await addDangerInvestigation(form.value);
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
  const obj = { path: '/prev/dangerInvestigation' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(async () => {
  loading.value = true;
  await getOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:dangerInvestigation:edit']);
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    isEdit.value = isEditMode;
    title.value = isEditMode ? '修改隐患排查信息' : '查看隐患排查信息';
    await getDetail(routeId);
  } else {
    title.value = '新增隐患排查信息';
    isEdit.value = true;
    loading.value = false;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.w-32 {
  width: 8rem;
}
</style>