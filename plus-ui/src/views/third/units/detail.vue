<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="unitsFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位编码" prop="unitCode">
              <el-input v-model="form.unitCode" :disabled="!isEdit" placeholder="请输入第三方单位编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位名称" prop="unitName">
              <el-input v-model="form.unitName" :disabled="!isEdit" placeholder="请输入第三方单位名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="统一社会信用代码" prop="reportUnitCreditIdentifier">
              <el-input v-model="form.reportUnitCreditIdentifier" :disabled="!isEdit" placeholder="请输入统一社会信用代码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位类型" prop="unitType">
              <el-select v-model="form.unitType" :disabled="!isEdit" placeholder="请选择类型" class="w-full">
                <el-option v-for="dict in third_units_unit_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位负责人" prop="thirdPartyUnitLeader">
              <el-input v-model="form.thirdPartyUnitLeader" :disabled="!isEdit" placeholder="请输入第三方单位负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位负责人联系方式" prop="thirdPartyUnitLeaderTel">
              <el-input v-model="form.thirdPartyUnitLeaderTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="法人" prop="legalPerson">
              <el-input v-model="form.legalPerson" :disabled="!isEdit" placeholder="请输入法人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                clearable
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="第三方单位地址" prop="unitAddress">
              <el-input v-model="form.unitAddress" type="textarea" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">服务信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="服务期限起" prop="startingServicePeriod">
              <el-date-picker
                clearable
                v-model="form.startingServicePeriod"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择服务期限起"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="服务期限止" prop="servicePeriodLimit">
              <el-date-picker
                clearable
                v-model="form.servicePeriodLimit"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择服务期限止"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="unitStatus">
              <el-select v-model="form.unitStatus" :disabled="!isEdit" placeholder="请选择状态" class="w-full">
                <el-option v-for="dict in third_units_unit_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区划编码" prop="administrativeDivisionCode">
              <el-input v-model="form.administrativeDivisionCode" :disabled="!isEdit" placeholder="请输入行政区划编码" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="黑名单原因" prop="blacklistReason">
              <el-input v-model="form.blacklistReason" type="textarea" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsDetail" lang="ts">
import { getUnits, addUnits, updateUnits } from '@/api/third/units';
import { UnitsForm } from '@/api/third/units/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_unit_type, third_units_unit_status } = toRefs<any>(proxy?.useDict('third_units_unit_type', 'third_units_unit_status'));
const title = ref('第三方单位详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: UnitsForm = {
  id: undefined,
  unitCode: undefined,
  unitName: undefined,
  reportUnitCreditIdentifier: undefined,
  unitType: undefined,
  thirdPartyUnitLeader: undefined,
  thirdPartyUnitLeaderTel: undefined,
  unitAddress: undefined,
  unitStatus: undefined,
  administrativeDivisionCode: undefined,
  blacklistReason: undefined,
  startingServicePeriod: undefined,
  servicePeriodLimit: undefined,
  legalPerson: undefined,
  deptId: undefined
};
const form = ref<UnitsForm>({ ...initFormData });
const rules = reactive({
  unitCode: [{ required: true, message: '第三方单位编码不能为空', trigger: 'blur' }],
  unitName: [{ required: true, message: '第三方单位名称不能为空', trigger: 'blur' }],
  reportUnitCreditIdentifier: [{ required: true, message: '统一社会信用代码不能为空', trigger: 'blur' }],
  unitType: [{ required: true, message: '第三方单位类型不能为空', trigger: 'change' }],
  thirdPartyUnitLeader: [{ required: true, message: '第三方单位负责人不能为空', trigger: 'blur' }],
  thirdPartyUnitLeaderTel: [
    { required: true, message: '单位负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  unitAddress: [{ required: true, message: '第三方单位地址不能为空', trigger: 'blur' }],
  unitStatus: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  startingServicePeriod: [{ required: true, message: '服务期限起不能为空', trigger: 'blur' }],
  servicePeriodLimit: [{ required: true, message: '服务期限止不能为空', trigger: 'blur' }],
  legalPerson: [{ required: true, message: '法人不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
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
  unitsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnits(form.value);
        } else {
          await addUnits(form.value);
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
  const obj = { path: '/third/units' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnits(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:units:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改第三方单位信息' : '查看第三方单位详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加第三方单位';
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