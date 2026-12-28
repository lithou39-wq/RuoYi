<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="equipmentFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备编号" prop="equipmentCode">
              <el-input v-model="form.equipmentCode" placeholder="请输入设备编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="equipmentName">
              <el-input v-model="form.equipmentName" placeholder="请输入设备名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备类型" prop="equipmentType">
              <el-select v-model="form.equipmentType" placeholder="请选择设备类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in utilities_equipment_equipment_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备厂家" prop="equipmentFactory">
              <el-input v-model="form.equipmentFactory" placeholder="请输入设备厂家" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备型号" prop="equipmentModel">
              <el-input v-model="form.equipmentModel" placeholder="请输入设备型号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">位置与状态</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备状态" prop="equipmentStatus">
              <el-select v-model="form.equipmentStatus" placeholder="请选择设备状态" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in utilities_equipment_equipment_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备位置" prop="equipmentLocation">
              <el-input
                v-model="form.equipmentLocation"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入设备位置"
                :disabled="!isEdit"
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
          <el-col :span="24">
            <div class="form-section-title">责任信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人" prop="leaderPerson">
              <el-input v-model="form.leaderPerson" placeholder="请输入责任人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="leaderTel">
              <el-input v-model="form.leaderTel" placeholder="请输入联系方式" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EquipmentDetail" lang="ts">
import { getEquipment, addEquipment, updateEquipment } from '@/api/utilities/equipment';
import { EquipmentForm } from '@/api/utilities/equipment/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { utilities_equipment_equipment_type, utilities_equipment_equipment_status } = toRefs<any>(
  proxy?.useDict('utilities_equipment_equipment_type', 'utilities_equipment_equipment_status')
);
const title = ref('设备详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const equipmentFormRef = ref<ElFormInstance>();
const initFormData: EquipmentForm = {
  id: undefined,
  equipmentCode: undefined,
  equipmentName: undefined,
  equipmentType: undefined,
  equipmentLocation: undefined,
  equipmentStatus: undefined,
  equipmentFactory: undefined,
  equipmentModel: undefined,
  leaderPerson: undefined,
  leaderTel: undefined,
  geo: undefined
};
const form = ref<EquipmentForm>({ ...initFormData });
const rules = reactive({
  equipmentCode: [{ required: true, message: '设备编号不能为空', trigger: 'blur' }],
  equipmentName: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }],
  equipmentType: [{ required: true, message: '设备类型不能为空', trigger: 'change' }],
  equipmentLocation: [{ required: true, message: '设备位置不能为空', trigger: 'blur' }],
  equipmentStatus: [{ required: true, message: '设备状态不能为空', trigger: 'change' }],
  equipmentFactory: [{ required: true, message: '设备厂家不能为空', trigger: 'blur' }],
  equipmentModel: [{ required: true, message: '设备型号不能为空', trigger: 'blur' }],
  leaderPerson: [{ required: true, message: '责任人不能为空', trigger: 'blur' }],
  leaderTel: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEquipment(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  equipmentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEquipment(form.value);
        } else {
          await addEquipment(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/utilities/equipment' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改设备信息' : '查看设备详情';
    isEdit.value = editParam;
    getDetail(routeId);
  } else {
    title.value = '添加设备信息';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
</style>