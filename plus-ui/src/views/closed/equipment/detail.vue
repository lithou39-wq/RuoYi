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
          <el-col :span="12">
            <el-form-item label="设备名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入设备名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备编码" prop="code">
              <el-input v-model="form.code" placeholder="请输入设备编码" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="在线状态" prop="onlineStatus">
              <el-radio-group v-model="form.onlineStatus" :disabled="!isEdit">
                <el-radio v-for="dict in closed_equipment_online_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择设备类型" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in closed_equipment_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属卡口" prop="checkpointId">
              <el-input v-model="form.checkpointId" placeholder="请输入所属卡口" :disabled="!isEdit" />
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
<script setup name="EquipmentDetail" lang="ts">
import { ref, reactive, onMounted, getCurrentInstance, ComponentInternalInstance, toRefs } from 'vue';
import { checkPermi } from '@/utils/permission';
import { getEquipment, addEquipment, updateEquipment } from '@/api/closed/equipment';
import { EquipmentForm } from '@/api/closed/equipment/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';

const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { closed_equipment_online_status, closed_equipment_type } = toRefs<any>(
  proxy?.useDict('closed_equipment_online_status', 'closed_equipment_type')
);

const title = ref('设备详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const equipmentFormRef = ref<ElFormInstance>();

const initFormData: EquipmentForm = {
  id: undefined,
  name: undefined,
  code: undefined,
  onlineStatus: undefined,
  checkpointId: undefined,
  type: undefined,
  geo: undefined,
  deptId: undefined
};

const form = ref<EquipmentForm>({ ...initFormData });

const rules = reactive({
  name: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }],
  code: [{ required: true, message: '设备编码不能为空', trigger: 'blur' }],
  onlineStatus: [{ required: true, message: '在线状态不能为空', trigger: 'change' }],
  type: [{ required: true, message: '设备类型不能为空', trigger: 'change' }],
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
  const obj = { path: '/close/cardOrAccess/closedEquipment' };
  proxy?.$tab.closeOpenPage(obj);
};

onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['closed:equipment:edit']);
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改设备信息' : '查看设备详情';
    isEdit.value = editParam && hasEditPermi;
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
</style>
