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
      <el-form ref="emeProtectionPlaceFormRef" :model="form" :rules="rules" label-width="130px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="防护目标编码" prop="placeCode">
              <el-input v-model="form.placeCode" :disabled="!isEdit" placeholder="请输入防护目标编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="防护目标名称" prop="placeName">
              <el-input v-model="form.placeName" :disabled="!isEdit" placeholder="请输入防护目标名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入所属行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="防护目标类型" prop="placeType">
              <el-select v-model="form.placeType" :disabled="!isEdit" placeholder="请选择目标类型" class="w-full">
                <el-option v-for="dict in eme_eme_protection_place_place_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人口密度" prop="populationDensity">
              <el-select v-model="form.populationDensity" :disabled="!isEdit" placeholder="请选择人口密度" class="w-full">
                <el-option
                  v-for="dict in eme_eme_protection_place_population_density"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否高敏感场所" prop="isKeyPlace">
              <el-radio-group v-model="form.isKeyPlace" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">负责人与位置</div>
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
          <el-col :span="24">
            <el-form-item label="地址" prop="address">
              <el-input
                v-model="form.address"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="请输入地址"
                maxlength="500"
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
<script setup name="EmeProtectionPlaceDetail" lang="ts">
import { getEmeProtectionPlace, addEmeProtectionPlace, updateEmeProtectionPlace } from '@/api/eme/emeProtectionPlace';
import { EmeProtectionPlaceForm } from '@/api/eme/emeProtectionPlace/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_protection_place_population_density, eme_eme_protection_place_place_type, bus_yes_no } = toRefs<any>(
  proxy?.useDict('eme_eme_protection_place_population_density', 'eme_eme_protection_place_place_type', 'bus_yes_no')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeProtectionPlaceFormRef = ref<ElFormInstance>();
const initFormData: EmeProtectionPlaceForm = {
  id: undefined,
  placeCode: undefined,
  placeName: undefined,
  areaCode: undefined,
  placeType: undefined,
  populationDensity: undefined,
  isKeyPlace: undefined,
  leader: undefined,
  leaderTel: undefined,
  address: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    placeCode: [{ required: true, message: '目标编码不能为空', trigger: 'blur' }],
    placeName: [{ required: true, message: '目标名称不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '所属行政区划不能为空', trigger: 'blur' }],
    placeType: [{ required: true, message: '目标类型不能为空', trigger: 'change' }],
    populationDensity: [{ required: true, message: '人口密度不能为空', trigger: 'change' }],
    isKeyPlace: [{ required: true, message: '请选择是否高敏感场所', trigger: 'change' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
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
    const res = await getEmeProtectionPlace(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeProtectionPlace' });
};
/** 提交按钮 */
const submitForm = () => {
  emeProtectionPlaceFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeProtectionPlace(form.value);
        } else {
          await addEmeProtectionPlace(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeProtectionPlace:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改重点防护目标' : '重点防护目标详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加重点防护目标';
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