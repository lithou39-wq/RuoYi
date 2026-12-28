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
      <el-form ref="certificateFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="证照类型" prop="certType">
              <el-select v-model="form.certType" :disabled="!isEdit" placeholder="请选择证照类型" class="w-full">
                <el-option v-for="dict in base_company_certificate_cert_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证照名称" prop="certName">
              <el-input v-model="form.certName" :disabled="!isEdit" placeholder="请输入证照名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书编号" prop="certCode">
              <el-input v-model="form.certCode" :disabled="!isEdit" placeholder="请输入证书编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书等级" prop="certLevel">
              <el-input v-model="form.certLevel" :disabled="!isEdit" placeholder="请输入证书等级" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发证机构" prop="issuingAuthority">
              <el-input v-model="form.issuingAuthority" :disabled="!isEdit" placeholder="请输入发证机构" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发放日期" prop="sendTime">
              <el-date-picker
                clearable
                v-model="form.sendTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择发放日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效日期" prop="overTime">
              <el-date-picker
                clearable
                v-model="form.overTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择有效日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否有效" prop="isValid">
              <el-radio-group v-model="form.isValid" disabled>
                <el-radio v-for="dict in base_company_certificate_is_valid" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下次审核时间" prop="nextChecktime">
              <el-date-picker
                clearable
                v-model="form.nextChecktime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择下次审核时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="证书文件" prop="ssoId">
              <file-upload v-model="form.ssoId" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="CompanyCertificateDetail" lang="ts">
import { getCompanyCertificate, addCompanyCertificate, updateCompanyCertificate } from '@/api/base/companyCertificate';
import { CompanyCertificateForm } from '@/api/base/companyCertificate/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_company_certificate_cert_type, base_company_certificate_is_valid } = toRefs<any>(
  proxy?.useDict('base_company_certificate_cert_type', 'base_company_certificate_is_valid')
);
const title = ref('企业资质信息');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const certificateFormRef = ref<ElFormInstance>();
const initFormData: CompanyCertificateForm = {
  id: undefined,
  certType: undefined,
  certName: undefined,
  certCode: undefined,
  certLevel: undefined,
  issuingAuthority: undefined,
  sendTime: undefined,
  overTime: undefined,
  isValid: undefined,
  nextChecktime: undefined,
  ssoId: undefined
};
const form = ref<CompanyCertificateForm>({ ...initFormData });
const rules = reactive({
  certType: [{ required: true, message: '证照类型不能为空', trigger: 'change' }],
  certName: [{ required: true, message: '证照名称不能为空', trigger: 'blur' }],
  certCode: [{ required: true, message: '证书编号不能为空', trigger: 'blur' }],
  issuingAuthority: [{ required: true, message: '发证机构不能为空', trigger: 'blur' }],
  sendTime: [{ required: true, message: '发放日期不能为空', trigger: 'blur' }],
  overTime: [{ required: true, message: '有效日期不能为空', trigger: 'blur' }],
  isValid: [{ required: true, message: '是否有效不能为空', trigger: 'change' }],
  nextChecktime: [{ required: true, message: '下次审核时间不能为空', trigger: 'blur' }],
  ssoId: [{ required: true, message: '证书文件不能为空', trigger: 'blur' }]
});
watch(
  () => form.value.overTime,
  (newVal) => {
    if (!newVal) {
      form.value.isValid = undefined;
      return;
    }
    const d = new Date();
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const date = String(d.getDate()).padStart(2, '0');
    const todayStr = `${year}-${month}-${date}`;
    form.value.isValid = newVal >= todayStr ? 1 : 0;
    nextTick(() => {
      certificateFormRef.value?.validateField('isValid').catch(() => {});
    });
  }
);
/** 提交按钮 */
const submitForm = () => {
  certificateFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateCompanyCertificate(form.value);
        } else {
          await addCompanyCertificate(form.value);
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
  const obj = { path: '/base/companyCertificate' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getCompanyCertificate(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:companyCertificate:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改企业资质信息' : '查看企业资质详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加企业资质信息';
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