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
      <el-form ref="emeShelterFormRef" :model="form" :rules="rules" label-width="140px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="避难场所编码" prop="shelterCode">
              <el-input v-model="form.shelterCode" :disabled="!isEdit" placeholder="请输入避难场所编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="避难场所名称" prop="shelterName">
              <el-input v-model="form.shelterName" :disabled="!isEdit" placeholder="请输入避难场所名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入所属行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="避难场所级别" prop="shelterLevel">
              <el-select v-model="form.shelterLevel" :disabled="!isEdit" placeholder="请选择避难场所级别" class="w-full">
                <el-option v-for="dict in eme_eme_shelter_shelter_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="避难场所类型" prop="shelterType">
              <el-select v-model="form.shelterType" :disabled="!isEdit" placeholder="请选择避难场所类型" class="w-full">
                <el-option v-for="dict in eme_eme_shelter_shelter_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">规模与容积</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="容纳人数" prop="capacity">
              <el-input-number
                v-model="form.capacity"
                :disabled="!isEdit"
                :controls="false"
                :precision="0"
                placeholder="请输入容纳人数"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效避难面积(㎡)" prop="area">
              <el-input-number
                v-model="form.area"
                :disabled="!isEdit"
                :controls="false"
                :precision="2"
                placeholder="请输入面积"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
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
            <el-form-item label="详细地址" prop="address">
              <el-input
                v-model="form.address"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="请输入详细地址"
                maxlength="200"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标位置" prop="geo">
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
<script setup name="EmeShelterDetail" lang="ts">
import { getEmeShelter, addEmeShelter, updateEmeShelter } from '@/api/eme/emeShelter';
import { EmeShelterForm } from '@/api/eme/emeShelter/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_shelter_shelter_level, eme_eme_shelter_shelter_type } = toRefs<any>(
  proxy?.useDict('eme_eme_shelter_shelter_level', 'eme_eme_shelter_shelter_type')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeShelterFormRef = ref<ElFormInstance>();
const initFormData: EmeShelterForm = {
  id: undefined,
  areaCode: undefined,
  shelterCode: undefined,
  shelterName: undefined,
  shelterLevel: undefined,
  shelterType: undefined,
  address: undefined,
  capacity: undefined,
  area: undefined,
  leader: undefined,
  leaderTel: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    shelterCode: [{ required: true, message: '避难场所编码不能为空', trigger: 'blur' }],
    shelterName: [{ required: true, message: '避难场所名称不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '所属行政区划不能为空', trigger: 'blur' }],
    shelterLevel: [{ required: true, message: '避难场所级别不能为空', trigger: 'change' }],
    shelterType: [{ required: true, message: '避难场所类型不能为空', trigger: 'change' }],
    address: [{ required: true, message: '地址不能为空', trigger: 'blur' }],
    capacity: [{ required: true, message: '容纳人数不能为空', trigger: 'blur' }],
    area: [{ required: true, message: '有效避难面积不能为空', trigger: 'blur' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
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
    const res = await getEmeShelter(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeShelter' });
};
/** 提交按钮 */
const submitForm = () => {
  emeShelterFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeShelter(form.value);
        } else {
          await addEmeShelter(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeShelter:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急避难场所' : '应急避难场所详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急避难场所';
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