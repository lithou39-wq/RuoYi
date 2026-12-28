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
      <el-form ref="unitsPersonFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitsId">
              <el-select v-model="form.thirdUnitsId" :disabled="!isEdit" placeholder="请选择第三方单位" class="w-full" filterable>
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名" prop="personName">
              <el-input v-model="form.personName" :disabled="!isEdit" placeholder="请输入姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员编码" prop="personCode">
              <el-input v-model="form.personCode" :disabled="!isEdit" placeholder="请输入人员编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="身份证号" prop="idCode">
              <el-input v-model="form.idCode" :disabled="!isEdit" placeholder="请输入身份证号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄" prop="ages">
              <el-input-number v-model="form.ages" :disabled="!isEdit" placeholder="请输入年龄" :controls="false" align="left" :precision="0" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-radio-group v-model="form.gender" :disabled="!isEdit">
                <el-radio v-for="dict in sys_user_sex" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学历" prop="education">
              <el-select v-model="form.education" :disabled="!isEdit" placeholder="请选择学历" class="w-full">
                <el-option v-for="dict in base_person_record_education" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="mobilePhone">
              <el-input v-model="form.mobilePhone" :disabled="!isEdit" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="籍贯" prop="nativePlace">
              <el-input v-model="form.nativePlace" :disabled="!isEdit" placeholder="请输入籍贯" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="民族" prop="nation">
              <el-input v-model="form.nation" :disabled="!isEdit" placeholder="请输入民族" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">工作/状态信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="岗位名称" prop="jobPosition">
              <el-input v-model="form.jobPosition" :disabled="!isEdit" placeholder="请输入岗位名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status" :disabled="!isEdit">
                <el-radio v-for="dict in third_units_unit_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="入园原因" prop="reason">
              <el-input v-model="form.reason" type="textarea" :disabled="!isEdit" placeholder="请输入入园原因" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="黑名单原因" prop="reasonForBlacklist">
              <el-input v-model="form.reasonForBlacklist" type="textarea" :disabled="!isEdit" placeholder="仅在状态为黑名单时填写" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">专项人员信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否高风险岗位" prop="whetherRisk">
              <el-radio-group v-model="form.whetherRisk" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否特种作业人员" prop="isSecurityBuilderPeople">
              <el-radio-group v-model="form.isSecurityBuilderPeople" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否注册安全工程师" prop="isRegisterSecurityPeople">
              <el-radio-group v-model="form.isRegisterSecurityPeople" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否专职安全人员" prop="isSafetyProduceManagePeople">
              <el-radio-group v-model="form.isSafetyProduceManagePeople" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsPersonDetail" lang="ts">
import { getUnitsPerson, addUnitsPerson, updateUnitsPerson } from '@/api/third/unitsPerson';
import { UnitsPersonForm } from '@/api/third/unitsPerson/types';
import { listAllUnits } from '@/api/third/units';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_unit_status, sys_user_sex, base_person_record_education, bus_yes_no } = toRefs<any>(
  proxy?.useDict('third_units_unit_status', 'sys_user_sex', 'base_person_record_education', 'bus_yes_no')
);
const title = ref('第三方单位人员详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsPersonFormRef = ref<ElFormInstance>();
const unitOptions = ref<any[]>([]);
const initFormData: UnitsPersonForm = {
  id: undefined,
  thirdUnitsId: undefined,
  personName: undefined,
  personCode: undefined,
  idCode: undefined,
  ages: undefined,
  gender: undefined,
  reason: undefined,
  status: undefined,
  education: undefined,
  nativePlace: undefined,
  nation: undefined,
  reasonForBlacklist: undefined,
  mobilePhone: undefined,
  jobPosition: undefined,
  whetherRisk: undefined,
  isSecurityBuilderPeople: undefined,
  isRegisterSecurityPeople: undefined,
  isSafetyProduceManagePeople: undefined
};
const form = ref<UnitsPersonForm>({ ...initFormData });
const rules = reactive({
  thirdUnitsId: [{ required: true, message: '第三方单位不能为空', trigger: 'change' }],
  personName: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
  mobilePhone: [
    { required: true, message: '联系电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  status: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  personCode: [{ required: true, message: '人员编码不能为空', trigger: 'blur' }],
  idCode: [{ required: true, message: '身份证号不能为空', trigger: 'blur' }],
  ages: [{ required: true, message: '年龄不能为空', trigger: 'blur' }],
  gender: [{ required: true, message: '性别不能为空', trigger: 'change' }],
  education: [{ required: true, message: '学历不能为空', trigger: 'change' }],
  nativePlace: [{ required: true, message: '籍贯不能为空', trigger: 'blur' }],
  nation: [{ required: true, message: '民族不能为空', trigger: 'blur' }],
  jobPosition: [{ required: true, message: '岗位名称不能为空', trigger: 'blur' }],
  whetherRisk: [{ required: true, message: '是否高风险岗位不能为空', trigger: 'change' }],
  isSecurityBuilderPeople: [{ required: true, message: '是否特种作业人员不能为空', trigger: 'change' }],
  isRegisterSecurityPeople: [{ required: true, message: '是否注册安全工程师不能为空', trigger: 'change' }],
  isSafetyProduceManagePeople: [{ required: true, message: '是否专职安全人员不能为空', trigger: 'change' }]
});
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsPersonFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsPerson(form.value);
        } else {
          await addUnitsPerson(form.value);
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
  const obj = { path: '/third/unitsPerson' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsPerson(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsPerson:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改第三方单位人员' : '查看第三方单位人员详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加第三方单位人员';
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