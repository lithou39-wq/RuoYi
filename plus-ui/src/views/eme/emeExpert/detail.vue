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
      <el-form ref="emeExpertFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="专家编码" prop="expertCode">
              <el-input v-model="form.expertCode" :disabled="!isEdit" placeholder="请输入专家编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专家姓名" prop="expertName">
              <el-input v-model="form.expertName" :disabled="!isEdit" placeholder="请输入专家姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区域" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入专家所在行政区域" />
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
            <el-form-item label="身份证号" prop="idCard">
              <el-input v-model="form.idCard" :disabled="!isEdit" placeholder="请输入身份证号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出生年月" prop="birthDate">
              <el-date-picker
                v-model="form.birthDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择出生年月"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学历" prop="degree">
              <el-select v-model="form.degree" :disabled="!isEdit" placeholder="请选择学历" class="w-full">
                <el-option v-for="dict in eme_eme_expert_degree" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专家类型" prop="expertType">
              <el-select v-model="form.expertType" :disabled="!isEdit" placeholder="请选择专家类型" class="w-full">
                <el-option v-for="dict in eme_eme_expert_expert_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">专业与职称</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="专家级别" prop="exportLevel">
              <el-select v-model="form.exportLevel" :disabled="!isEdit" placeholder="请选择专家级别" class="w-full">
                <el-option v-for="dict in eme_eme_expert_export_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="擅长事故类型" prop="goodAccidentType">
              <el-select v-model="form.goodAccidentType" :disabled="!isEdit" placeholder="请选择擅长事故类型" class="w-full">
                <el-option v-for="dict in eme_eme_expert_good_accident_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="擅长工作类型" prop="goodWorkType">
              <el-select v-model="form.goodWorkType" :disabled="!isEdit" placeholder="请选择擅长工作类型" class="w-full">
                <el-option v-for="dict in eme_eme_expert_good_work_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职称" prop="title">
              <el-select v-model="form.title" :disabled="!isEdit" placeholder="请选择职称" class="w-full">
                <el-option v-for="dict in eme_eme_expert_title" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专业" prop="major">
              <el-input v-model="form.major" :disabled="!isEdit" placeholder="请输入专业" />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">联系方式与经验</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="联系方式" prop="phone">
              <el-input v-model="form.phone" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="电子邮箱" prop="email">
              <el-input v-model="form.email" :disabled="!isEdit" placeholder="请输入电子邮箱" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="工作经验" prop="experience">
              <el-input
                v-model="form.experience"
                :disabled="!isEdit"
                type="textarea"
                maxlength="2000"
                show-word-limit
                :rows="3"
                placeholder="请输入工作经验"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标" prop="geo">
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
<script setup name="EmeExpertDetail" lang="ts">
import { getEmeExpert, addEmeExpert, updateEmeExpert } from '@/api/eme/emeExpert';
import { EmeExpertForm } from '@/api/eme/emeExpert/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const {
  eme_eme_expert_expert_type,
  eme_eme_expert_good_work_type,
  eme_eme_expert_title,
  eme_eme_expert_export_level,
  sys_user_sex,
  eme_eme_expert_good_accident_type,
  eme_eme_expert_degree
} = toRefs<any>(
  proxy?.useDict(
    'eme_eme_expert_expert_type',
    'eme_eme_expert_good_work_type',
    'eme_eme_expert_title',
    'eme_eme_expert_export_level',
    'sys_user_sex',
    'eme_eme_expert_good_accident_type',
    'eme_eme_expert_degree'
  )
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeExpertFormRef = ref<ElFormInstance>();
const initFormData: EmeExpertForm = {
  id: undefined,
  expertCode: undefined,
  expertName: undefined,
  areaCode: undefined,
  gender: undefined,
  idCard: undefined,
  birthDate: undefined,
  degree: undefined,
  expertType: undefined,
  exportLevel: undefined,
  goodAccidentType: undefined,
  goodWorkType: undefined,
  major: undefined,
  title: undefined,
  phone: undefined,
  email: undefined,
  experience: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    expertCode: [{ required: true, message: '专家编码不能为空', trigger: 'blur' }],
    expertName: [{ required: true, message: '专家姓名不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '行政区域不能为空', trigger: 'blur' }],
    gender: [{ required: true, message: '性别不能为空', trigger: 'change' }],
    idCard: [{ required: true, message: '身份证号不能为空', trigger: 'blur' }],
    birthDate: [{ required: true, message: '出生年月不能为空', trigger: 'blur' }],
    degree: [{ required: true, message: '学历不能为空', trigger: 'change' }],
    expertType: [{ required: true, message: '专家类型不能为空', trigger: 'change' }],
    exportLevel: [{ required: true, message: '专家级别不能为空', trigger: 'change' }],
    goodAccidentType: [{ required: true, message: '擅长事故类型不能为空', trigger: 'change' }],
    goodWorkType: [{ required: true, message: '擅长工作类型不能为空', trigger: 'change' }],
    major: [{ required: true, message: '专业不能为空', trigger: 'blur' }],
    title: [{ required: true, message: '职称不能为空', trigger: 'change' }],
    phone: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }],
    email: [{ pattern: /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/, message: '请输入正确的邮箱地址', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeExpert(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeExpert' });
};
/** 提交按钮 */
const submitForm = () => {
  emeExpertFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeExpert(form.value);
        } else {
          await addEmeExpert(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeExpert:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急专家' : '查看应急专家详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急专家';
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