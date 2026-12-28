<template>
  <div class="p-2">
    <el-card>
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="personFormRef" :model="form" :rules="rules" label-width="200px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="人员名称" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入人员名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工号" prop="jobCode">
              <el-input v-model="form.jobCode" :disabled="!isEdit" placeholder="请输入工号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员类型" prop="personType">
              <el-select v-model="form.personType" :disabled="!isEdit" placeholder="请选择人员类型" class="w-full">
                <el-option v-for="dict in base_person_record_person_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出生日期" prop="birthDate">
              <el-date-picker
                clearable
                v-model="form.birthDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择出生日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证件类型" prop="idType">
              <el-select v-model="form.idType" :disabled="!isEdit" placeholder="请选择证件类型" class="w-full">
                <el-option v-for="dict in base_person_record_id_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证件号码" prop="idCard">
              <el-input v-model="form.idCard" :disabled="!isEdit" placeholder="请输入证件号码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号码" prop="mobile">
              <el-input v-model="form.mobile" :disabled="!isEdit" placeholder="请输入手机号码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-radio-group v-model="form.gender" :disabled="!isEdit">
                <el-radio v-for="dict in sys_user_sex" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                @change="handleDeptChange"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属岗位" prop="positionId">
              <el-select v-model="form.positionId" :disabled="!isEdit" placeholder="请选择所属岗位" clearable class="w-full">
                <el-option
                  v-for="item in postOptions"
                  :key="item.postId"
                  :label="item.postName"
                  :value="item.postId"
                  :disabled="item.status == '1'"
                ></el-option>
              </el-select>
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
            <el-form-item
              label="最后毕业院校"
              prop="lastGradCollege"
              :rules="isEducationRequired ? [{ required: true, message: '最后毕业院校不能为空', trigger: 'blur' }] : []"
            >
              <el-input v-model="form.lastGradCollege" :disabled="!isEdit" placeholder="请输入最后毕业院校" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所学专业" prop="majorType">
              <el-select v-model="form.majorType" :disabled="!isEdit" placeholder="请选择所学专业" class="w-full">
                <el-option v-for="dict in base_person_record_major_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item
              label="专业名称"
              prop="majorName"
              :rules="isEducationRequired ? [{ required: true, message: '专业名称不能为空', trigger: 'blur' }] : []"
            >
              <el-input v-model="form.majorName" :disabled="!isEdit" placeholder="请输入专业名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职务" prop="duties">
              <el-input v-model="form.duties" :disabled="!isEdit" placeholder="请输入职务" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入职时间" prop="entryDate">
              <el-date-picker
                clearable
                v-model="form.entryDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择入职时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否具备化工学历背景" prop="chemicalDiploma">
              <el-select v-model="form.chemicalDiploma" :disabled="!isEdit" placeholder="请选择是否具备化工学历背景" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否专职安全人员" prop="isSafetyProduceManagePeople">
              <el-select v-model="form.isSafetyProduceManagePeople" :disabled="!isEdit" placeholder="请选择是否专职安全人员" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否特种作业人员" prop="isSecurityBuilderPeople">
              <el-select v-model="form.isSecurityBuilderPeople" :disabled="!isEdit" placeholder="请选择是否特种作业人员" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否注册安全工程师" prop="isRegisterSecurityPeople">
              <el-select v-model="form.isRegisterSecurityPeople" :disabled="!isEdit" placeholder="请选择是否注册安全工程师" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师资格类型" prop="securityQualicationType">
              <el-select v-model="form.securityQualicationType" :disabled="!isEdit" placeholder="请选择注册安全工程师资格类型" class="w-full">
                <el-option
                  v-for="dict in base_person_record_security_qualication_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师证书名称" prop="securityCertiName">
              <el-input v-model="form.securityCertiName" :disabled="!isEdit" placeholder="请输入注册安全工程师证书名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师证书编号" prop="securityCertiNum">
              <el-input v-model="form.securityCertiNum" :disabled="!isEdit" placeholder="请输入注册安全工程师证书编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师初领时间" prop="securityFirstIssuDate">
              <el-date-picker
                clearable
                v-model="form.securityFirstIssuDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择注册安全工程师初领时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师证书有效期起" prop="securityEffStime">
              <el-date-picker
                clearable
                v-model="form.securityEffStime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择注册安全工程师证书有效期起"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册安全工程师证书有效期止" prop="securityEffEtime">
              <el-date-picker
                clearable
                v-model="form.securityEffEtime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择注册安全工程师证书有效期止"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员状态" prop="status">
              <el-select v-model="form.status" :disabled="!isEdit" placeholder="请选择人员状态" class="w-full">
                <el-option v-for="dict in base_person_record_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PersonDetail" lang="ts">
import api from '@/api/system/user';
import { DeptTreeVO, DeptVO } from '@/api/system/dept/types';
import { getPerson, addPerson, updatePerson } from '@/api/base/person';
import { PersonForm } from '@/api/base/person/types';
import { optionselect } from '@/api/system/post';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_person_record_major_type,
  base_person_record_status,
  base_person_record_security_qualication_type,
  base_person_record_id_type,
  base_person_record_person_type,
  sys_user_sex,
  base_person_record_education,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'base_person_record_major_type',
    'base_person_record_status',
    'base_person_record_security_qualication_type',
    'base_person_record_id_type',
    'base_person_record_person_type',
    'sys_user_sex',
    'base_person_record_education',
    'bus_yes_no'
  )
);
const title = ref('人员基础信息');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const personFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const postOptions = ref<any[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: PersonForm = {
  id: undefined,
  name: undefined,
  jobCode: undefined,
  personType: undefined,
  birthDate: undefined,
  idType: undefined,
  idCard: undefined,
  mobile: undefined,
  gender: undefined,
  deptId: undefined,
  positionId: undefined,
  lastGradCollege: undefined,
  education: undefined,
  majorType: undefined,
  majorName: undefined,
  duties: undefined,
  entryDate: undefined,
  chemicalDiploma: undefined,
  isSafetyProduceManagePeople: undefined,
  isSecurityBuilderPeople: undefined,
  isRegisterSecurityPeople: undefined,
  securityQualicationType: undefined,
  securityCertiName: undefined,
  securityCertiNum: undefined,
  securityFirstIssuDate: undefined,
  securityEffStime: undefined,
  securityEffEtime: undefined,
  status: undefined
};
const form = ref<PersonForm>({ ...initFormData });
const isEducationRequired = computed(() => {
  const list = base_person_record_education?.value || [];
  console.log('学历字典数据:', list, '当前学历值:', form.value.education);
  if (form.value.education === undefined || form.value.education === null) {
    return false;
  }
  const matchedValues = list
    .filter((dict: any) => {
      const label = dict.label || '';
      return label.includes('研究生') || 
             label.includes('本科') || 
             label.includes('大专') || 
             label.includes('专科') ||
             label.includes('硕士') ||
             label.includes('博士');
    })
    .map((dict: any) => String(dict.value).trim());
  return matchedValues.includes(String(form.value.education).trim());
});

const rules = reactive<any>({
  name: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
  personType: [{ required: true, message: '人员类型不能为空', trigger: 'change' }],
  birthDate: [{ required: true, message: '出生日期不能为空', trigger: 'blur' }],
  idType: [{ required: true, message: '证件类型不能为空', trigger: 'change' }],
  idCard: [{ required: true, message: '证件号码不能为空', trigger: 'blur' }],
  mobile: [
    { required: true, message: '手机号码不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  gender: [{ required: true, message: '性别不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'blur' }],
  positionId: [{ required: true, message: '所属岗位不能为空', trigger: 'blur' }],
  majorType: [{ required: true, message: '所学专业不能为空', trigger: 'change' }],
  duties: [{ required: true, message: '职务不能为空', trigger: 'blur' }],
  entryDate: [{ required: true, message: '入职时间不能为空', trigger: 'blur' }],
  isSecurityBuilderPeople: [{ required: true, message: '是否特种作业人员不能为空', trigger: 'change' }]
});

watch(
  () => form.value.education,
  () => {
    if (!isEducationRequired.value) {
      personFormRef.value?.clearValidate(['lastGradCollege', 'majorName']);
    }
  }
);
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
async function handleDeptChange(value: number | string) {
  const response = await optionselect(value);
  postOptions.value = response.data;
  form.value.positionId = '';
}
/** 提交按钮 */
const submitForm = () => {
  personFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePerson(form.value);
        } else {
          await addPerson(form.value);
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
  const obj = { path: '/base/person' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getPerson(idValue);
    Object.assign(form.value, res.data);
    if (form.value.deptId) {
      const response = await optionselect(form.value.deptId);
      postOptions.value = response.data;
    }
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:person:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改人员信息' : '查看人员详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加人员基础信息';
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