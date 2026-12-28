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
      <el-form ref="emeWarehouseFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="仓库编码" prop="warehouseCode">
              <el-input v-model="form.warehouseCode" :disabled="!isEdit" placeholder="请输入物资仓库编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库名称" prop="warehouseName">
              <el-input v-model="form.warehouseName" :disabled="!isEdit" placeholder="请输入物资仓库名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="火灾危险性" prop="fireRisk">
              <el-select v-model="form.fireRisk" :disabled="!isEdit" placeholder="请选择火灾危险性" class="w-full">
                <el-option v-for="dict in base_warehouse_fire_risk" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储量(m³)" prop="capacity">
              <el-input-number
                v-model="form.capacity"
                :disabled="!isEdit"
                placeholder="请输入储量"
                :controls="false"
                align="left"
                :precision="2"
                class="w-full"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">负责人与联络</div>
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
            <el-form-item label="详细地址" prop="address">
              <el-input
                v-model="form.address"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入详细地址"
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
<script setup name="EmeWarehouseDetail" lang="ts">
import { getEmeWarehouse, addEmeWarehouse, updateEmeWarehouse } from '@/api/eme/emeWarehouse';
import { EmeWarehouseForm } from '@/api/eme/emeWarehouse/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { base_warehouse_fire_risk } = toRefs<any>(proxy?.useDict('base_warehouse_fire_risk'));
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeWarehouseFormRef = ref<ElFormInstance>();
const initFormData: EmeWarehouseForm = {
  id: undefined,
  warehouseCode: undefined,
  warehouseName: undefined,
  areaCode: undefined,
  fireRisk: undefined,
  capacity: undefined,
  leader: undefined,
  leaderTel: undefined,
  address: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    warehouseCode: [{ required: true, message: '仓库编码不能为空', trigger: 'blur' }],
    warehouseName: [{ required: true, message: '仓库名称不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '所属行政区划不能为空', trigger: 'blur' }],
    fireRisk: [{ required: true, message: '火灾危险性不能为空', trigger: 'change' }],
    capacity: [{ required: true, message: '储量不能为空', trigger: 'blur' }],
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
    const res = await getEmeWarehouse(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeWarehouse' });
};
/** 提交按钮 */
const submitForm = () => {
  emeWarehouseFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeWarehouse(form.value);
        } else {
          await addEmeWarehouse(form.value);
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
  const hasEditPermi = checkPermi(['eme:emeWarehouse:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急救储备库' : '查看应急救储备库详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急救储备库';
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