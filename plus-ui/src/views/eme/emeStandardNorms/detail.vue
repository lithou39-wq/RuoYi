<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="emeStandardNormsFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标准名称" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入标准名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准号" prop="no">
              <el-input v-model="form.no" :disabled="!isEdit" placeholder="请输入标准号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="修订/制定" prop="isRevise">
              <el-select v-model="form.isRevise" :disabled="!isEdit" placeholder="请选择修订/制定" class="w-full">
                <el-option v-for="dict in eme_eme_standard_norms_is_revise" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准类别" prop="type">
              <el-select v-model="form.type" :disabled="!isEdit" placeholder="请选择标准类别" class="w-full">
                <el-option v-for="dict in eme_eme_standard_norms_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="强制程度" prop="coerceDegree">
              <el-select v-model="form.coerceDegree" :disabled="!isEdit" placeholder="请选择强制程度" class="w-full">
                <el-option v-for="dict in eme_eme_standard_norms_coerce_degree" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准发布部门" prop="office">
              <el-input v-model="form.office" :disabled="!isEdit" placeholder="请输入批准发布部门" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="技术归口" prop="techDept">
              <el-input v-model="form.techDept" :disabled="!isEdit" placeholder="请输入技术归口" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="中国标准分类号" prop="chinaClassifyNo">
              <el-input v-model="form.chinaClassifyNo" :disabled="!isEdit" placeholder="请输入分类号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="国际标准分类号" prop="internationClassifyNo">
              <el-input v-model="form.internationClassifyNo" :disabled="!isEdit" placeholder="请输入分类号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发布日期" prop="publishDate">
              <el-date-picker
                v-model="form.publishDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择发布日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实施日期" prop="executeDate">
              <el-date-picker
                v-model="form.executeDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择实施日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="废止日期" prop="abolishDate">
              <el-date-picker
                v-model="form.abolishDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择废止日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="辨识日期" prop="identifyDate">
              <el-date-picker
                v-model="form.identifyDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择辨识日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="复查日期" prop="reviewDate">
              <el-date-picker
                v-model="form.reviewDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择复查日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="现行法规" prop="currentLaw">
              <el-select v-model="form.currentLaw" :disabled="!isEdit" placeholder="请选择现行法规" class="w-full">
                <el-option v-for="dict in eme_eme_standard_laws_current_law" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">起草与备案</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="起草单位" prop="draftOrg">
              <el-input
                v-model="form.draftOrg"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入起草单位"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="起草人" prop="draftPerson">
              <el-input v-model="form.draftPerson" :disabled="!isEdit" placeholder="请输入起草人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案号" prop="recordNo">
              <el-input v-model="form.recordNo" :disabled="!isEdit" placeholder="请输入备案号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案日期" prop="recordDate">
              <el-date-picker
                v-model="form.recordDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择备案日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案公告名称" prop="noticeName">
              <el-input v-model="form.noticeName" :disabled="!isEdit" placeholder="请输入公告名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备案公告地址" prop="noticeAddr">
              <el-input
                v-model="form.noticeAddr"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入公告地址"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">详情内容</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="法律文件" prop="file">
              <file-upload v-model="form.file" :disabled="!isEdit" :limit="5" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入备注信息"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="正文" prop="content">
              <editor v-model="form.content" :height="500" :min-height="192" :read-only="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeStandardNormsDetail" lang="ts">
import { getEmeStandardNorms, addEmeStandardNorms, updateEmeStandardNorms } from '@/api/eme/emeStandardNorms';
import { EmeStandardNormsVO, EmeStandardNormsForm } from '@/api/eme/emeStandardNorms/types';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_standard_norms_coerce_degree, eme_eme_standard_norms_type, eme_eme_standard_norms_is_revise, eme_eme_standard_laws_current_law } =
  toRefs<any>(
    proxy?.useDict(
      'eme_eme_standard_norms_coerce_degree',
      'eme_eme_standard_norms_type',
      'eme_eme_standard_norms_is_revise',
      'eme_eme_standard_laws_current_law'
    )
  );
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeStandardNormsFormRef = ref<ElFormInstance>();
const initFormData: EmeStandardNormsForm = {
  id: undefined,
  name: undefined,
  no: undefined,
  isRevise: undefined,
  type: undefined,
  coerceDegree: undefined,
  office: undefined,
  techDept: undefined,
  chinaClassifyNo: undefined,
  internationClassifyNo: undefined,
  publishDate: undefined,
  executeDate: undefined,
  abolishDate: undefined,
  identifyDate: undefined,
  reviewDate: undefined,
  currentLaw: undefined,
  draftOrg: undefined,
  draftPerson: undefined,
  recordNo: undefined,
  recordDate: undefined,
  noticeName: undefined,
  noticeAddr: undefined,
  remark: undefined,
  content: undefined,
  file: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    coerceDegree: [{ required: true, message: '强制程度不能为空', trigger: 'change' }],
    file: [{ required: true, message: '法律文件不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeStandardNorms(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/repository/emeStandardNorms' });
};
/** 提交按钮 */
const submitForm = () => {
  emeStandardNormsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeStandardNorms(form.value);
        } else {
          await addEmeStandardNorms(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeStandardNorms:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改标准规范' : '标准规范详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加标准规范';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>