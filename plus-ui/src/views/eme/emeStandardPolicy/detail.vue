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
      <el-form ref="emeStandardPolicyFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标题" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入标题" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主题分类" prop="theme">
              <el-select v-model="form.theme" :disabled="!isEdit" placeholder="请选择主题分类" class="w-full">
                <el-option v-for="dict in eme_eme_standard_policy_theme" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="现行法规" prop="currentLaw">
              <el-select v-model="form.currentLaw" :disabled="!isEdit" placeholder="请选择现行法规" class="w-full">
                <el-option v-for="dict in eme_eme_standard_policy_current_law" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发布机关" prop="publishOffice">
              <el-input v-model="form.publishOffice" :disabled="!isEdit" placeholder="请输入发布机关" />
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
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入备注信息"
                maxlength="500"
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
<script setup name="EmeStandardPolicyDetail" lang="ts">
import { getEmeStandardPolicy, addEmeStandardPolicy, updateEmeStandardPolicy } from '@/api/eme/emeStandardPolicy';
import { EmeStandardPolicyVO, EmeStandardPolicyForm } from '@/api/eme/emeStandardPolicy/types';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_standard_policy_theme, eme_eme_standard_policy_current_law } = toRefs<any>(
  proxy?.useDict('eme_eme_standard_policy_theme', 'eme_eme_standard_policy_current_law')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeStandardPolicyFormRef = ref<ElFormInstance>();
const initFormData: EmeStandardPolicyForm = {
  id: undefined,
  name: undefined,
  theme: undefined,
  currentLaw: undefined,
  publishOffice: undefined,
  publishNo: undefined,
  publishDate: undefined,
  identifyDate: undefined,
  reviewDate: undefined,
  remark: undefined,
  content: undefined,
  file: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    name: [{ required: true, message: '标题不能为空', trigger: 'blur' }],
    theme: [{ required: true, message: '主题分类不能为空', trigger: 'change' }],
    publishOffice: [{ required: true, message: '发布机关不能为空', trigger: 'blur' }],
    file: [{ required: true, message: '法律文件不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeStandardPolicy(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/repository/emeStandardPolicy' });
};
/** 提交按钮 */
const submitForm = () => {
  emeStandardPolicyFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeStandardPolicy(form.value);
        } else {
          await addEmeStandardPolicy(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeStandardPolicy:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改政策文件' : '政策文件详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加政策文件';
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