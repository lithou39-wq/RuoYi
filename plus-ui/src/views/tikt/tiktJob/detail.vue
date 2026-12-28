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
      <el-form ref="tiktJobFormRef" :model="form" :rules="rules" label-width="230px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="申请人" prop="applicantId">
              <el-select v-model="form.applicantId" :disabled="!isEdit" placeholder="请选择申请人" filterable clearable class="w-full">
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业类型" prop="ticketType">
              <el-select
                v-model="form.ticketType"
                :disabled="!isEdit"
                multiple
                collapse-tags
                collapse-tags-tooltip
                placeholder="请选择"
                class="w-full"
              >
                <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业实际开始" prop="startTime">
              <el-date-picker
                clearable
                v-model="form.startTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业结束时间" prop="endTime">
              <el-date-picker
                clearable
                v-model="form.endTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">作业内容</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="作业地点" prop="ticketPosition">
              <el-input
                v-model="form.ticketPosition"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="作业内容" prop="ticketContent">
              <el-input v-model="form.ticketContent" :disabled="!isEdit" type="textarea" :rows="3" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">风险与防护</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险辨识结果" prop="riskResult">
              <el-select
                v-model="form.riskResult"
                :disabled="!isEdit"
                multiple
                collapse-tags
                collapse-tags-tooltip
                placeholder="请选择"
                class="w-full"
              >
                <el-option v-for="dict in tikt_tike_job_risk_result" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="防护用品" prop="fhyp">
              <el-select v-model="form.fhyp" :disabled="!isEdit" multiple collapse-tags collapse-tags-tooltip placeholder="请选择" class="w-full">
                <el-option v-for="dict in tikt_tike_job_fhyp" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">人员信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="监护人员" prop="supervisorId">
              <el-select v-model="form.supervisorId" :disabled="!isEdit" placeholder="请选择监护人员" filterable clearable class="w-full">
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="监护人证书编号" prop="supervisorCertificate">
              <el-input v-model="form.supervisorCertificate" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业负责人" prop="workCharge">
              <el-input v-model="form.workCharge" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人联系方式" prop="workChargeTel">
              <el-input v-model="form.workChargeTel" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否承包商作业" prop="isContractorWork">
              <el-radio-group v-model="form.isContractorWork" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="施工单位" prop="workDepartmentId">
              <template v-if="form.isContractorWork === 1">
                <el-select
                  v-model="form.workDepartmentId"
                  :disabled="!isEdit"
                  placeholder="请选择承包商"
                  filterable
                  clearable
                  class="w-full"
                  @change="handleContractorChange"
                >
                  <el-option v-for="item in contractorOptions" :key="item.id" :label="item.unitName" :value="item.id" />
                </el-select>
              </template>
              <template v-else>
                <el-tree-select
                  v-model="form.workDepartmentId"
                  :disabled="!isEdit"
                  :data="enabledDeptOptions"
                  :props="{ value: 'id', label: 'label', children: 'children' } as any"
                  value-key="id"
                  placeholder="请选择所属部门"
                  check-strictly
                  clearable
                  class="w-full"
                />
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="施工人员" prop="workerIds">
              <template v-if="form.isContractorWork === 1">
                <el-select
                  v-model="form.workerIds"
                  :disabled="!isEdit"
                  placeholder="请选择承包商人员"
                  filterable
                  clearable
                  multiple
                  collapse-tags
                  collapse-tags-tooltip
                  class="w-full"
                  @change="handleContractorWorkerChange"
                >
                  <el-option v-for="item in contractorPersonOptions" :key="item.id" :label="item.personName" :value="item.id" />
                </el-select>
              </template>
              <template v-else>
                <el-select
                  v-model="form.workerIds"
                  :disabled="!isEdit"
                  placeholder="请选择施工人员"
                  filterable
                  clearable
                  multiple
                  collapse-tags
                  collapse-tags-tooltip
                  class="w-full"
                  @change="handleWorkerChange"
                >
                  <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </template>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="施工人员姓名" prop="workerName">
              <el-input v-model="form.workerName" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="施工单位统一社会信用代码" prop="socialCreditCode">
              <el-input v-model="form.socialCreditCode" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :disabled="!isEdit"
                :data="enabledDeptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                clearable
                class="w-full"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="TiktJobDetail" lang="ts">
import { getTiktJob, addTiktJob, updateTiktJob } from '@/api/tikt/tiktJob';
import { TiktJobForm } from '@/api/tikt/tiktJob/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import { listAllUnits } from '@/api/third/units';
import { UnitsVO } from '@/api/third/units/types';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
import { UnitsPersonVO } from '@/api/third/unitsPerson/types';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_unit_special_work_type, tikt_tike_job_fhyp, tikt_tike_job_risk_result, bus_yes_no } = toRefs<any>(
  proxy?.useDict('prev_risk_unit_special_work_type', 'tikt_tike_job_fhyp', 'tikt_tike_job_risk_result', 'bus_yes_no')
);
const title = ref('特殊作业详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const tiktJobFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const personOptions = ref<PersonVO[]>([]);
const contractorOptions = ref<UnitsVO[]>([]);
const contractorPersonOptions = ref<UnitsPersonVO[]>([]);
/** 是否正在加载详情（用于防止 watch 误清空回显数据） */
const isDetailLoading = ref(false);
const initFormData: TiktJobForm = {
  id: undefined,
  applicantId: undefined,
  ticketType: undefined,
  startTime: undefined,
  endTime: undefined,
  ticketPosition: undefined,
  ticketContent: undefined,
  riskResult: undefined,
  fhyp: undefined,
  geo: undefined,
  supervisorId: undefined,
  supervisorCertificate: undefined,
  workCharge: undefined,
  workChargeTel: undefined,
  isContractorWork: undefined,
  workDepartmentId: undefined,
  workerIds: undefined,
  workerName: undefined,
  socialCreditCode: undefined,
  deptId: undefined
};
const form = ref<TiktJobForm>({ ...initFormData });
const rules = reactive({
  applicantId: [{ required: true, message: '申请人不能为空', trigger: 'change' }],
  ticketType: [{ required: true, message: '作业类型不能为空', trigger: 'change' }],
  startTime: [{ required: true, message: '作业实际开始不能为空', trigger: 'blur' }],
  endTime: [{ required: true, message: '作业结束时间不能为空', trigger: 'blur' }],
  ticketPosition: [{ required: true, message: '作业地点不能为空', trigger: 'blur' }],
  ticketContent: [{ required: true, message: '作业内容不能为空', trigger: 'blur' }],
  riskResult: [{ required: true, message: '风险辨识结果不能为空', trigger: 'change' }],
  fhyp: [{ required: true, message: '防护用品不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }],
  supervisorId: [{ required: true, message: '监护人员不能为空', trigger: 'change' }],
  supervisorCertificate: [{ required: true, message: '监护人证书编号不能为空', trigger: 'blur' }],
  workCharge: [{ required: true, message: '作业负责人不能为空', trigger: 'blur' }],
  workChargeTel: [
    { required: true, message: '负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  isContractorWork: [{ required: true, message: '是否承包商作业不能为空', trigger: 'change' }],
  workDepartmentId: [{ required: true, message: '施工单位不能为空', trigger: 'change' }],
  workerIds: [{ required: true, message: '施工人员不能为空', trigger: 'change' }],
  // workerName: [{ required: true, message: "施工人员姓名，通过英文逗号隔开不能为空", trigger: "blur" }],
  deptId: [{ required: true, message: '部门不能为空', trigger: 'change' }]
});
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 查询人员选项列表 */
const getPersonOptions = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
};
/** 查询承包商选项列表 */
const getContractorOptions = async () => {
  const res = await listAllUnits();
  contractorOptions.value = res.data || [];
};
/** 查询承包商人员选项列表 */
const getContractorPersonOptions = async (unitsId?: string | number) => {
  if (unitsId) {
    const res = await listAllUnitsPerson({ thirdUnitsId: unitsId } as any);
    contractorPersonOptions.value = res.data || [];
  } else {
    contractorPersonOptions.value = [];
  }
};
/** 承包商切换时，清空施工人员并重新加载该承包商下的人员 */
const handleContractorChange = (val: string | number) => {
  form.value.workerIds = undefined;
  form.value.workerName = undefined;
  form.value.socialCreditCode = undefined;
  getContractorPersonOptions(val);
};
/** 承包商施工人员切换时，自动拼接姓名 */
const handleContractorWorkerChange = (val: (string | number)[]) => {
  if (val && val.length) {
    const names = val.map((id) => contractorPersonOptions.value.find((p) => p.id === id)?.personName).filter(Boolean);
    form.value.workerName = names.join(',');
    // 自动填充社会信用代码
    if (form.value.workDepartmentId) {
      const selectedContractor = contractorOptions.value.find((c) => c.id === form.value.workDepartmentId);
      if (selectedContractor && 'reportUnitCreditIdentifier' in selectedContractor) {
        form.value.socialCreditCode = (selectedContractor as any).reportUnitCreditIdentifier;
      }
    }
  } else {
    form.value.workerName = undefined;
  }
};
/** 企业施工人员切换时，自动拼接姓名 */
const handleWorkerChange = (val: (string | number)[]) => {
  if (val && val.length) {
    const names = val.map((id) => personOptions.value.find((p) => p.id === id)?.name).filter(Boolean);
    form.value.workerName = names.join(',');
  } else {
    form.value.workerName = undefined;
  }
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
/** 查询详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  isDetailLoading.value = true;
  try {
    const res = await getTiktJob(idValue);
    const data: any = { ...res.data };
    // ====== 字典多选字段：保持字符串数组 ======
    const dictFields = ['ticketType', 'riskResult', 'fhyp'];
    dictFields.forEach((key) => {
      if (typeof data[key] === 'string' && data[key]) {
        data[key] = data[key].split(',');
      }
    });
    // ====== 施工人员：逗号分隔 → 统一转为 string 数组（最安全）======
    if (typeof data.workerIds === 'string' && data.workerIds) {
      // 去除空格后按逗号分割，保持原始格式不强制转 number
      data.workerIds = data.workerIds
        .split(',')
        .map((id: string) => id.trim())
        .filter(Boolean);
    }
    // ====== 根据 isContractorWork 分模式处理回显 ======
    if (data.isContractorWork === 1) {
      // --- 承包商模式 ---
      // 承包商：从选项中查找匹配项并取其真实 id 类型
      if (data.workDepartmentId !== undefined && data.workDepartmentId !== null && contractorOptions.value.length > 0) {
        const matched = contractorOptions.value.find(
          (c) => String(c.id) === String(data.workDepartmentId) || Number(c.id) === Number(data.workDepartmentId)
        );
        if (matched) {
          data.workDepartmentId = matched.id; // 使用选项中的原始 id 类型
        }
      }
      // 加载该承包商的人员列表
      if (data.workDepartmentId) {
        await getContractorPersonOptions(data.workDepartmentId);
      }
      // 施工人员：从人员选项中逐个匹配，取其真实 id 类型
      if (Array.isArray(data.workerIds) && contractorPersonOptions.value.length > 0) {
        const rawIds: any[] = [];
        data.workerIds.forEach((wid: any) => {
          const matched = contractorPersonOptions.value.find((p) => String(p.id) === String(wid) || Number(p.id) === Number(wid));
          if (matched) {
            rawIds.push(matched.id); // 使用选项中的原始 id 类型
          } else {
            rawIds.push(wid); // 匹配不到则保留原值
          }
        });
        data.workerIds = rawIds;
      }
    } else {
      // --- 非承包商（企业内部）模式 ---
      // 施工单位(部门)：从部门树中匹配
      if (data.workDepartmentId !== undefined && data.workDepartmentId !== null && enabledDeptOptions.value.length > 0) {
        const matched = findDeptById(enabledDeptOptions.value, data.workDepartmentId);
        if (matched) {
          data.workDepartmentId = matched.id;
        }
      }
      // 施工人员：从人员选项中逐个匹配（增强匹配策略）
      if (Array.isArray(data.workerIds) && data.workerIds.length > 0 && personOptions.value.length > 0) {
        const rawIds: any[] = [];
        data.workerIds.forEach((wid: any) => {
          const trimmedWid = String(wid).trim();
          // 策略1: 严格等号（原类型）
          let matched = personOptions.value.find((p) => p.id === wid);
          // 策略2: 字符串 trim 后比较
          if (!matched) {
            matched = personOptions.value.find((p) => String(p.id).trim() === trimmedWid);
          }
          // 策略3: Number 双向比较（处理 "100" vs 100）
          if (!matched && !isNaN(Number(wid)) && !isNaN(Number(trimmedWid))) {
            matched = personOptions.value.find((p) => !isNaN(Number(p.id)) && Number(p.id) === Number(wid));
          }
          if (matched) {
            rawIds.push(matched.id);
          } else {
            rawIds.push(wid);
          }
        });
        data.workerIds = rawIds;
      }
    }
    // 最终一次性赋值
    Object.assign(form.value, data);
    // 等待 Vue 更新 DOM 后确保下拉组件正确渲染选中值
    await nextTick();
  } finally {
    loading.value = false;
    isDetailLoading.value = false;
  }
};
/** 递归在部门树中按 id 查找节点（兼容 string/number 类型） */
const findDeptById = (deptList: DeptTreeVO[], targetId: any): DeptTreeVO | null => {
  for (const dept of deptList) {
    if (String(dept.id) === String(targetId) || Number(dept.id) === Number(targetId)) {
      return dept;
    }
    if (dept.children?.length) {
      const found = findDeptById(dept.children, targetId);
      if (found) return found;
    }
  }
  return null;
};
/** 提交按钮 */
const submitForm = () => {
  tiktJobFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const submitData = { ...form.value };
        // 将所有数组类型的字段转为逗号分隔字符串
        const arrayFields = ['ticketType', 'riskResult', 'fhyp', 'workerIds'];
        arrayFields.forEach((key) => {
          if (Array.isArray((submitData as any)[key])) {
            (submitData as any)[key] = ((submitData as any)[key] as any[]).join(',');
          }
        });
        if (form.value.id) {
          await updateTiktJob(submitData);
        } else {
          await addTiktJob(submitData);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/tikt/tiktJob' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 是否承包商作业切换时，清空关联字段（详情加载期间不触发） */
watch(
  () => form.value.isContractorWork,
  () => {
    if (isDetailLoading.value) return;
    form.value.workDepartmentId = undefined;
    form.value.workerIds = undefined;
    form.value.workerName = undefined;
    form.value.socialCreditCode = undefined;
    contractorPersonOptions.value = [];
  }
);
onMounted(async () => {
  await Promise.all([getDeptTree(), getPersonOptions(), getContractorOptions()]);
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['tikt:tiktJob:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改特殊作业活动信息' : '查看特殊作业详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加特殊作业活动信息';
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
.w-full {
  width: 100%;
}
</style>