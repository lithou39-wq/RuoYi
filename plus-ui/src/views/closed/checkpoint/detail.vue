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
      <el-form ref="checkpointFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <!-- 基础信息 -->
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="卡口名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入卡口名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="卡口编码" prop="code">
              <el-input v-model="form.code" placeholder="请输入卡口编码【唯一】" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择设备类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in base_sensor_poi_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="进出类型" prop="inOut">
              <el-select v-model="form.inOut" placeholder="请选择进出类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in close_car_access_record_in_or_out"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入区域负责人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域负责人电话" prop="leaderTel">
              <el-input v-model="form.leaderTel" placeholder="请输入区域负责人电话" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <!-- 位置信息 -->
          <el-col :span="24">
            <div class="form-section-title">位置信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="h-[500px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
          <!-- 状态信息 -->
          <el-col :span="24">
            <div class="form-section-title">状态信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备状态" prop="status">
              <el-radio-group v-model="form.status" :disabled="!isEdit">
                <el-radio
                  v-for="dict in base_equipment_record_equipment_status"
                  :key="dict.value"
                  :value="dict.value"
                >{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>

<script setup name="CheckpointDetail" lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance, type ComponentInternalInstance } from 'vue';
import { getCheckpoint, addCheckpoint, updateCheckpoint } from '@/api/closed/checkpoint';
import { CheckpointForm } from '@/api/closed/checkpoint/types';
import { useRoute, useRouter } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
import type { ElFormInstance } from 'element-plus';

const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_sensor_poi_type, base_equipment_record_equipment_status, close_car_access_record_in_or_out } = toRefs<any>(
  proxy?.useDict('base_sensor_poi_type', 'base_equipment_record_equipment_status', 'close_car_access_record_in_or_out')
);

const title = ref('卡口详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const checkpointFormRef = ref<ElFormInstance>();

const initFormData: CheckpointForm = {
  id: undefined,
  name: undefined,
  code: undefined,
  type: undefined,
  inOut: undefined,
  leader: undefined,
  leaderTel: undefined,
  geo: undefined,
  status: undefined
};

const form = ref<CheckpointForm>({ ...initFormData });

const rules = reactive({
  name: [{ required: true, message: '卡口名称不能为空', trigger: 'blur' }],
  code: [{ required: true, message: '卡口编码不能为空', trigger: 'blur' }],
  type: [{ required: true, message: '设备类型不能为空', trigger: 'change' }],
  leader: [{ required: true, message: '区域负责人不能为空', trigger: 'blur' }],
  leaderTel: [
    { required: true, message: '手机号不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码格式', trigger: 'blur' }
  ],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '设备状态不能为空', trigger: 'change' }]
});

/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getCheckpoint(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};

/** 提交按钮 */
const submitForm = () => {
  checkpointFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateCheckpoint(form.value);
        } else {
          await addCheckpoint(form.value);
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
  const obj = { path: '/close/cardOrAccess/checkpoint' };
  proxy?.$tab.closeOpenPage(obj);
};

onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改卡口管理' : '卡口管理详情';
    isEdit.value = editParam;
    getDetail(routeId);
  } else {
    title.value = '添加卡口管理';
    isEdit.value = true;
  }
});
</script>

<style scoped>
.form-section-title {
  font-weight: 600;
  color: #303133;
  margin-bottom: 12px;
  padding-left: 8px;
  border-left: 4px solid #409eff;
}
</style>
