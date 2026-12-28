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
      <el-form ref="unitsPersonQualificationFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">证书信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方人员" prop="thirdUnitsPersonId">
              <el-select v-model="form.thirdUnitsPersonId" :disabled="!isEdit" placeholder="请选择人员" class="w-full" filterable>
                <el-option v-for="item in personOptions" :key="item.id" :label="item.personName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书类型" prop="qualificationType">
              <el-select v-model="form.qualificationType" :disabled="!isEdit" placeholder="请选择证书类型" class="w-full">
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
            <el-form-item label="证书名称" prop="certificateName">
              <el-input v-model="form.certificateName" :disabled="!isEdit" placeholder="请输入证书名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书编号" prop="certificateNo">
              <el-input v-model="form.certificateNo" :disabled="!isEdit" placeholder="请输入证书编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发证机关" prop="licenceIssuingAuthority">
              <el-input v-model="form.licenceIssuingAuthority" :disabled="!isEdit" placeholder="请输入发证机关" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资质等级" prop="qualificationGrade">
              <el-input v-model="form.qualificationGrade" :disabled="!isEdit" placeholder="请输入资质等级" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">日期/附件</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="初领时间" prop="initialCollectionTime">
              <el-date-picker
                clearable
                v-model="form.initialCollectionTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择初领时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下次复审日期" prop="nextReviewDate">
              <el-date-picker
                clearable
                v-model="form.nextReviewDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择下次复审日期"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书有效期起" prop="fromCertificateValidity">
              <el-date-picker
                clearable
                v-model="form.fromCertificateValidity"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择证书有效期起"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书有效期止" prop="endValidityCertificate">
              <el-date-picker
                clearable
                v-model="form.endValidityCertificate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择证书有效期止"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="证书文件" prop="certFile">
              <file-upload v-model="form.certFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsPersonQualificationDetail" lang="ts">
import { getUnitsPersonQualification, addUnitsPersonQualification, updateUnitsPersonQualification } from '@/api/third/unitsPersonQualification';
import { UnitsPersonQualificationForm } from '@/api/third/unitsPersonQualification/types';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_person_certificate_certificate_type } = toRefs<any>(proxy?.useDict('base_person_certificate_certificate_type'));
const title = ref('第三方人员资质详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsPersonQualificationFormRef = ref<ElFormInstance>();
const personOptions = ref<any[]>([]);
const initFormData: UnitsPersonQualificationForm = {
  id: undefined,
  thirdUnitsPersonId: undefined,
  qualificationType: undefined,
  certificateName: undefined,
  certificateNo: undefined,
  licenceIssuingAuthority: undefined,
  initialCollectionTime: undefined,
  nextReviewDate: undefined,
  fromCertificateValidity: undefined,
  endValidityCertificate: undefined,
  qualificationGrade: undefined,
  certFile: undefined
};
const form = ref<UnitsPersonQualificationForm>({ ...initFormData });
const rules = reactive({
  thirdUnitsPersonId: [{ required: true, message: '第三方人员不能为空', trigger: 'change' }],
  qualificationType: [{ required: true, message: '证书类型不能为空', trigger: 'change' }],
  certificateName: [{ required: true, message: '证书名称不能为空', trigger: 'blur' }],
  certificateNo: [{ required: true, message: '证书编号不能为空', trigger: 'blur' }],
  initialCollectionTime: [{ required: true, message: '初领时间不能为空', trigger: 'blur' }],
  nextReviewDate: [{ required: true, message: '下次复审日期不能为空', trigger: 'blur' }],
  fromCertificateValidity: [{ required: true, message: '证书有效期起不能为空', trigger: 'blur' }],
  endValidityCertificate: [{ required: true, message: '证书有效期止不能为空', trigger: 'blur' }]
});
/** 查询人员列表 */
const getPersonList = async () => {
  const res = await listAllUnitsPerson();
  personOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsPersonQualificationFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsPersonQualification(form.value);
        } else {
          await addUnitsPersonQualification(form.value);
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
  const obj = { path: '/third/unitsPersonQualification' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsPersonQualification(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getPersonList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsPersonQualification:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改第三方人员资质' : '查看第三方人员资质详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加第三方人员资质';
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