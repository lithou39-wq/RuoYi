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
      <el-form ref="emeOrgFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="机构编码" prop="institutionCode">
              <el-input v-model="form.institutionCode" :disabled="!isEdit" placeholder="请输入机构编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构名称" prop="institutionName">
              <el-input v-model="form.institutionName" :disabled="!isEdit" placeholder="请输入机构名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构类型" prop="type">
              <el-select v-model="form.type" :disabled="!isEdit" placeholder="请选择机构类型" class="w-full">
                <el-option v-for="dict in eme_eme_org_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构级别" prop="leve">
              <el-select v-model="form.leve" :disabled="!isEdit" placeholder="请选择机构级别" class="w-full">
                <el-option v-for="dict in eme_eme_expert_export_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">负责人与职责</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人电话" prop="leaderTel">
              <el-input v-model="form.leaderTel" :disabled="!isEdit" placeholder="请输入负责人手机号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="组织职责" prop="duty">
              <el-input
                v-model="form.duty"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入组织职责"
                maxlength="1000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeOrgDetail" lang="ts">
import { getEmeOrg, addEmeOrg, updateEmeOrg } from '@/api/eme/emeInstitution';
import { EmeOrgForm } from '@/api/eme/emeInstitution/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_org_type, eme_eme_expert_export_level } = toRefs<any>(proxy?.useDict('eme_eme_org_type', 'eme_eme_expert_export_level'));
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeOrgFormRef = ref<ElFormInstance>();
const initFormData: EmeOrgForm = {
  id: undefined,
  institutionCode: undefined,
  institutionName: undefined,
  type: undefined,
  leve: undefined,
  duty: undefined,
  leader: undefined,
  leaderTel: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    institutionCode: [{ required: true, message: '机构编码不能为空', trigger: 'blur' }],
    institutionName: [{ required: true, message: '机构名称不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '机构类型不能为空', trigger: 'change' }],
    leve: [{ required: true, message: '机构级别不能为空', trigger: 'change' }],
    duty: [{ required: true, message: '组织职责不能为空', trigger: 'blur' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '负责人手机号不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeOrg(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeInstitution' });
};
/** 提交按钮 */
const submitForm = () => {
  emeOrgFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeOrg(form.value);
        } else {
          await addEmeOrg(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeInstitution:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急机构' : '应急机构详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急机构';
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