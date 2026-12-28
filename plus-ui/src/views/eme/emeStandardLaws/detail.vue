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
      <el-form ref="emeStandardLawsFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" :disabled="!isEdit" placeholder="请输入标题" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="编号" prop="code">
              <el-input v-model="form.code" :disabled="!isEdit" placeholder="请输入编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="类别" prop="type">
              <el-select v-model="form.type" :disabled="!isEdit" placeholder="请选择类别" class="w-full">
                <el-option v-for="dict in eme_eme_standard_laws_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发布机关" prop="office">
              <el-input v-model="form.office" :disabled="!isEdit" placeholder="请输入发布机关" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发布文号" prop="publishNo">
              <el-input v-model="form.publishNo" :disabled="!isEdit" placeholder="请输入发布文号" />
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
            <el-form-item label="施行日期" prop="executeDate">
              <el-date-picker
                v-model="form.executeDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择施行日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="强制程度" prop="coerceDegree">
              <el-select v-model="form.coerceDegree" :disabled="!isEdit" placeholder="请选择强制程度" class="w-full">
                <el-option v-for="dict in eme_eme_standard_laws_coerce_degree" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="现行法规" prop="currentLaw">
              <el-select v-model="form.currentLaw" :disabled="!isEdit" placeholder="请选择现行法规" class="w-full">
                <el-option v-for="dict in eme_eme_standard_laws_current_law" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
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
        </el-row>
        <div class="form-section-title">详情内容</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="法律文件" prop="file">
              <file-upload v-model="form.file" :disabled="!isEdit" :limit="5" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="摘要" prop="summary">
              <el-input
                v-model="form.summary"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入摘要信息"
                maxlength="2000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="note">
              <el-input
                v-model="form.note"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="请输入备注信息"
                maxlength="2000"
                show-word-limit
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
<script setup name="EmeStandardLawsDetail" lang="ts">
import { getEmeStandardLaws, addEmeStandardLaws, updateEmeStandardLaws } from '@/api/eme/emeStandardLaws';
import { EmeStandardLawsVO, EmeStandardLawsForm } from '@/api/eme/emeStandardLaws/types';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_standard_laws_type, eme_eme_standard_laws_coerce_degree, eme_eme_standard_laws_current_law } = toRefs<any>(
  proxy?.useDict('eme_eme_standard_laws_type', 'eme_eme_standard_laws_coerce_degree', 'eme_eme_standard_laws_current_law')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeStandardLawsFormRef = ref<ElFormInstance>();
const initFormData: EmeStandardLawsForm = {
  id: undefined,
  title: undefined,
  code: undefined,
  type: undefined,
  summary: undefined,
  office: undefined,
  publishNo: undefined,
  publishDate: undefined,
  executeDate: undefined,
  coerceDegree: undefined,
  currentLaw: undefined,
  abolishDate: undefined,
  identifyDate: undefined,
  reviewDate: undefined,
  note: undefined,
  content: undefined,
  file: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    title: [{ required: true, message: '标题不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '类别不能为空', trigger: 'change' }],
    office: [{ required: true, message: '发布机关不能为空', trigger: 'blur' }],
    publishDate: [{ required: true, message: '发布日期不能为空', trigger: 'blur' }],
    executeDate: [{ required: true, message: '施行日期不能为空', trigger: 'blur' }],
    coerceDegree: [{ required: true, message: '强制程度不能为空', trigger: 'change' }],
    file: [{ required: true, message: '法律文件不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeStandardLaws(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/repository/emeStandardLaws' });
};
/** 提交按钮 */
const submitForm = () => {
  emeStandardLawsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeStandardLaws(form.value);
        } else {
          await addEmeStandardLaws(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeStandardLaws:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改法律法规' : '法律法规详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加法律法规';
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