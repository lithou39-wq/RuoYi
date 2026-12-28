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
      <el-form ref="personCertificateFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">人员与部门</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员" prop="personId">
              <el-select v-model="form.personId" :disabled="!isEdit" placeholder="请选择人员" filterable class="w-full" @change="handlePersonChange">
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="true"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">证书基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书名称" prop="certificateName">
              <el-input v-model="form.certificateName" :disabled="!isEdit" placeholder="请输入证书名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书编号" prop="certificateCode">
              <el-input v-model="form.certificateCode" :disabled="!isEdit" placeholder="请输入证书编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书类型" prop="certificateType">
              <el-select v-model="form.certificateType" :disabled="!isEdit" placeholder="请选择证书类型" class="w-full">
                <el-option
                  v-for="dict in base_person_certificate_certificate_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发证机构" prop="issuingAuthority">
              <el-input v-model="form.issuingAuthority" :disabled="!isEdit" placeholder="请输入发证机构" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">时间信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发证时间" prop="issuingDate">
              <el-date-picker
                v-model="form.issuingDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效时间" prop="effectiveStartDate">
              <el-date-picker
                v-model="form.effectiveStartDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="过期时间" prop="effectiveEndDate">
              <el-date-picker
                v-model="form.effectiveEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="复审日期" prop="reviewExpirationDate">
              <el-date-picker
                v-model="form.reviewExpirationDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="证书附件" prop="attachments">
              <file-upload v-model="form.attachments" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PersonCertificateDetail" lang="ts">
import { getPersonCertificate, addPersonCertificate, updatePersonCertificate } from '@/api/base/personCertificate';
import { PersonCertificateForm } from '@/api/base/personCertificate/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_person_certificate_certificate_type } = toRefs<any>(proxy?.useDict('base_person_certificate_certificate_type'));
const title = ref('人员资质详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const personCertificateFormRef = ref<ElFormInstance>();
const personOptions = ref<PersonVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: PersonCertificateForm = {
  id: undefined,
  personId: undefined,
  certificateName: undefined,
  certificateCode: undefined,
  issuingAuthority: undefined,
  issuingDate: undefined,
  effectiveStartDate: undefined,
  effectiveEndDate: undefined,
  reviewExpirationDate: undefined,
  attachments: undefined,
  certificateType: undefined,
  deptId: undefined
};
const form = ref<PersonCertificateForm>({ ...initFormData });
const rules = reactive({
  personId: [{ required: true, message: '人员不能为空', trigger: 'change' }],
  certificateName: [{ required: true, message: '证书名称不能为空', trigger: 'blur' }],
  certificateCode: [{ required: true, message: '证书编号不能为空', trigger: 'blur' }],
  issuingAuthority: [{ required: true, message: '发证机构不能为空', trigger: 'blur' }],
  issuingDate: [{ required: true, message: '发证时间不能为空', trigger: 'blur' }],
  effectiveStartDate: [{ required: true, message: '有效时间不能为空', trigger: 'blur' }],
  effectiveEndDate: [{ required: true, message: '过期时间不能为空', trigger: 'blur' }],
  attachments: [{ required: true, message: '证书附件不能为空', trigger: 'blur' }],
  certificateType: [{ required: true, message: '证书类型不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 查询人员列表 */
const getPersonList = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
};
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
/** 人员选择变更，自动关联部门 */
const handlePersonChange = (personId: string | number) => {
  if (personId) {
    const person = personOptions.value.find((p) => p.id === personId);
    if (person && person.deptId) {
      form.value.deptId = person.deptId;
    }
  }
};
/** 提交按钮 */
const submitForm = () => {
  personCertificateFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePersonCertificate(form.value);
        } else {
          await addPersonCertificate(form.value);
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
  const obj = { path: '/base/personCertificate' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getPersonCertificate(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getPersonList();
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:personCertificate:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改人员资质信息' : '查看人员资质详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增人员资质';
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