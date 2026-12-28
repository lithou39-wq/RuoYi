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
      <el-form ref="routePlanningFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="路线名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入路线名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="车辆时速限制(km/h)" prop="speedLimit">
              <el-input-number
                type="number"
                v-model="form.speedLimit"
                placeholder="请输入车辆时速限制"
                :disabled="!isEdit"
                :controls="false"
                align="left"
                :precision="0"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="路线颜色" prop="color">
              <el-input v-model="form.color" placeholder="请输入路线颜色" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否开启路线偏移" prop="isRouteOffset">
              <el-radio-group v-model="form.isRouteOffset" :disabled="!isEdit">
                <el-radio v-for="dict in closed_route_planning_is_route_offset" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="路线偏移时间(分钟)" prop="offsetTime">
              <el-input v-model="form.offsetTime" placeholder="请输入路线偏移时间" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="路线状态" prop="status">
              <el-radio-group v-model="form.status" :disabled="!isEdit">
                <el-radio v-for="dict in closed_route_planning_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标面" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="line" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>

<script setup name="RoutePlanningDetail" lang="ts">
import { ref, reactive, onMounted, getCurrentInstance, ComponentInternalInstance, toRefs } from 'vue';
import { checkPermi } from '@/utils/permission';
import { getRoutePlanning, addRoutePlanning, updateRoutePlanning } from '@/api/closed/routePlanning';
import { RoutePlanningForm } from '@/api/closed/routePlanning/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';

const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { closed_route_planning_status, closed_route_planning_is_route_offset } = toRefs<any>(
  proxy?.useDict('closed_route_planning_status', 'closed_route_planning_is_route_offset')
);

const title = ref('路线规划详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const routePlanningFormRef = ref<ElFormInstance>();

const initFormData: RoutePlanningForm = {
  id: undefined,
  name: undefined,
  speedLimit: undefined,
  color: undefined,
  isRouteOffset: undefined,
  offsetTime: undefined,
  geo: '',
  status: undefined,
  deptId: undefined
};

const form = ref<RoutePlanningForm>({ ...initFormData });

const rules = reactive({
  name: [{ required: true, message: '路线名称不能为空', trigger: 'blur' }],
  speedLimit: [{ required: true, message: '车辆时速限制不能为空', trigger: 'blur' }],
  color: [{ required: true, message: '路线颜色不能为空', trigger: 'blur' }],
  isRouteOffset: [{ required: true, message: '是否开启路线偏移不能为空', trigger: 'change' }],
  status: [{ required: true, message: '路线状态不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标面不能为空', trigger: 'blur' }]
});

/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getRoutePlanning(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};

/** 提交按钮 */
const submitForm = () => {
  routePlanningFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRoutePlanning(form.value);
        } else {
          await addRoutePlanning(form.value);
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
  const obj = { path: '/close/cardOrAccess/routePlanning', query: { t: Date.now().toString() } };
  proxy?.$tab.closeOpenPage(obj);
};

onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['closed:routePlanning:edit']);
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改路线规划信息' : '查看路线规划详情';
    isEdit.value = editParam && hasEditPermi;
    getDetail(routeId);
  } else {
    title.value = '添加路线规划信息';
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
.w-full {
  width: 100%;
}
</style>
