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
      <el-form ref="emeMedicalOrgFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="医院名称" prop="hospitalName">
              <el-input v-model="form.hospitalName" :disabled="!isEdit" placeholder="请输入医院全称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入所属行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构类别" prop="hospitalType">
              <el-select v-model="form.hospitalType" :disabled="!isEdit" placeholder="请选择类别" class="w-full">
                <el-option v-for="dict in eme_eme_medical_org_hospital_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构等级" prop="institutionLevel">
              <el-select v-model="form.institutionLevel" :disabled="!isEdit" placeholder="请选择等阶" class="w-full">
                <el-option
                  v-for="dict in eme_eme_medical_org_institution_level"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="床位数" prop="bedsNum">
              <el-input-number
                v-model="form.bedsNum"
                :disabled="!isEdit"
                :precision="0"
                :controls="false"
                placeholder="床位总数"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="救护车数" prop="ambulancesNum">
              <el-input-number
                v-model="form.ambulancesNum"
                :disabled="!isEdit"
                :precision="0"
                :controls="false"
                placeholder="配置数量"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">联系方式与位置</div>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="负责人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="联系手机" prop="leaderTel">
              <el-input v-model="form.leaderTel" :disabled="!isEdit" placeholder="负责人手机号" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="固定电话" prop="landline">
              <el-input v-model="form.landline" :disabled="!isEdit" placeholder="值班电话" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="医院简介" prop="introduction">
              <el-input
                v-model="form.introduction"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="医院基本情况及救援能力描述"
                maxlength="2000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="详细地址" prop="address">
              <el-input
                v-model="form.address"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="医疗机构详细地址"
                maxlength="100"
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
<script setup name="EmeMedicalOrgDetail" lang="ts">
import { getEmeMedicalOrg, addEmeMedicalOrg, updateEmeMedicalOrg } from '@/api/eme/emeMedicalOrg';
import { EmeMedicalOrgForm } from '@/api/eme/emeMedicalOrg/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_medical_org_institution_level, eme_eme_medical_org_hospital_type } = toRefs<any>(
  proxy?.useDict('eme_eme_medical_org_institution_level', 'eme_eme_medical_org_hospital_type')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeMedicalOrgFormRef = ref<ElFormInstance>();
const initFormData: EmeMedicalOrgForm = {
  id: undefined,
  hospitalName: undefined,
  areaCode: undefined,
  hospitalType: undefined,
  institutionLevel: undefined,
  leader: undefined,
  leaderTel: undefined,
  landline: undefined,
  bedsNum: undefined,
  ambulancesNum: undefined,
  introduction: undefined,
  address: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    hospitalName: [{ required: true, message: '医院名称不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '所属行政区划不能为空', trigger: 'blur' }],
    hospitalType: [{ required: true, message: '机构类别不能为空', trigger: 'change' }],
    institutionLevel: [{ required: true, message: '机构等级不能为空', trigger: 'change' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    landline: [
      { required: true, message: '固定电话不能为空', trigger: 'blur' },
      { pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }
    ],
    address: [{ required: true, message: '地址不能为空', trigger: 'blur' }],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeMedicalOrg(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeMedicalOrg' });
};
/** 提交按钮 */
const submitForm = () => {
  emeMedicalOrgFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeMedicalOrg(form.value);
        } else {
          await addEmeMedicalOrg(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeMedicalOrg:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改医疗救援机构' : '医疗救援机构详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加救援机构';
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