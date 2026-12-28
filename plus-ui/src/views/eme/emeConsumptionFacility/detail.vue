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
      <el-form ref="emeConsumptionFacilityFormRef" :model="form" :rules="rules" label-width="120px" :disabled="!isEdit">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设施编码" prop="facilityCode">
              <el-input v-model="form.facilityCode" :disabled="!isEdit" placeholder="请输入设施编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设施名称" prop="facilityName">
              <el-input v-model="form.facilityName" :disabled="!isEdit" placeholder="请输入设施名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设施类型" prop="facilityType">
              <el-select v-model="form.facilityType" placeholder="请选择设施类型" class="w-full">
                <el-option
                  v-for="dict in eme_eme_consumption_facility_facility_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产厂家" prop="manufacturer">
              <el-input v-model="form.manufacturer" :disabled="!isEdit" placeholder="请输入生产厂家" maxlength="200" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="详细地址" prop="address">
              <el-input v-model="form.address" :disabled="!isEdit" placeholder="请输入详细地址" maxlength="200" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数量" prop="number">
              <el-input-number v-model="form.number" class="w-full" :controls="false" :precision="0" align="left" placeholder="请输入数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-select v-model="form.unit" placeholder="请选择单位" class="w-full">
                <el-option v-for="dict in eme_eme_consumption_facility_unit" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">负责管理</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="leaderTel">
              <el-input v-model="form.leaderTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">日期与坐标</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="出厂日期" prop="manufacturingDate">
              <el-date-picker v-model="form.manufacturingDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择出厂日期" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="使用期限" prop="validityDate">
              <el-date-picker v-model="form.validityDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择使用期限" class="w-full" />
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
<script setup name="EmeConsumptionFacilityDetail" lang="ts">
import { getEmeConsumptionFacility, addEmeConsumptionFacility, updateEmeConsumptionFacility } from '@/api/eme/emeConsumptionFacility';
import { EmeConsumptionFacilityForm } from '@/api/eme/emeConsumptionFacility/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_consumption_facility_facility_type, eme_eme_consumption_facility_unit } = toRefs<any>(
  proxy?.useDict('eme_eme_consumption_facility_facility_type', 'eme_eme_consumption_facility_unit')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeConsumptionFacilityFormRef = ref<ElFormInstance>();
const initFormData: EmeConsumptionFacilityForm = {
  id: undefined,
  facilityCode: undefined,
  facilityName: undefined,
  facilityType: undefined,
  number: undefined,
  unit: undefined,
  leader: undefined,
  leaderTel: undefined,
  manufacturingDate: undefined,
  validityDate: undefined,
  manufacturer: undefined,
  address: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    facilityCode: [{ required: true, message: '设施编码不能为空', trigger: 'blur' }],
    facilityName: [{ required: true, message: '设施名称不能为空', trigger: 'blur' }],
    facilityType: [{ required: true, message: '设施类型不能为空', trigger: 'change' }],
    number: [{ required: true, message: '数量不能为空', trigger: 'blur' }],
    unit: [{ required: true, message: '单位不能为空', trigger: 'change' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    address: [{ required: true, message: '详细地址不能为空', trigger: 'blur' }],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeConsumptionFacility(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeConsumptionFacility' });
};
/** 提交按钮 */
const submitForm = () => {
  emeConsumptionFacilityFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeConsumptionFacility(form.value);
        } else {
          await addEmeConsumptionFacility(form.value);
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
  // 权限决策
  const hasEditPermi = checkPermi(['eme:emeConsumptionFacility:edit']);
  isEdit.value = editParam === 'true' && hasEditPermi;
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急消防设施' : '查看应急消防设施详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急消防设施';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
</style>