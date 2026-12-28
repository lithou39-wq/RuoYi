<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="sensorFormRef" :model="form" :rules="rules" label-width="130px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :disabled="!isEdit"
                :data="enabledDeptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择重大危险源" class="w-full" clearable filterable>
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="String(item.id)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="点位名称" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入点位名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺位号" prop="num">
              <el-input v-model="form.num" :disabled="!isEdit" placeholder="请输入工艺位号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="系统位号" prop="sysNum">
              <el-input v-model="form.sysNum" :disabled="!isEdit" placeholder="请输入系统位号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联设备" prop="poiId">
              <poi-select
                v-model="form.poiId"
                v-model:poiName="form.poiName"
                v-model:poiType="form.poiType"
                :disabled="!isEdit"
                placeholder="请选择关联设备"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="厂家" prop="manufacturer">
              <el-input v-model="form.manufacturer" :disabled="!isEdit" placeholder="请输入厂家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格型号" prop="norms">
              <el-input v-model="form.norms" :disabled="!isEdit" placeholder="请输入规格型号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运行状态" prop="runningStatus">
              <el-radio-group v-model="form.runningStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_sensor_running_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">监测信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="传感器类别" prop="sensorType">
              <el-select v-model="form.sensorType" :disabled="!isEdit" placeholder="请选择传感器类别" class="w-full">
                <el-option v-for="dict in base_sensor_sensor_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="监测项" prop="indicatorType">
              <el-select v-model="form.indicatorType" :disabled="!isEdit" placeholder="请选择监测项" class="w-full">
                <el-option v-for="dict in base_sensor_indicator_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参数单位" prop="indicatorUnit">
              <el-select v-model="form.indicatorUnit" :disabled="!isEdit" placeholder="请选择参数单位" class="w-full">
                <el-option v-for="dict in base_sensor_indicator_unit" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="信号类型" prop="signalType">
              <el-select v-model="form.signalType" :disabled="!isEdit" placeholder="请选择信号类型" class="w-full">
                <el-option v-for="dict in base_sensor_signal_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="量程上限" prop="rangeTop">
              <el-input-number
                v-model="form.rangeTop"
                :disabled="!isEdit"
                placeholder="请输入量程上限"
                class="w-full"
                :controls="false"
                align="left"
                :precision="10"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="量程下限" prop="rangeBottom">
              <el-input-number
                v-model="form.rangeBottom"
                :disabled="!isEdit"
                placeholder="请输入量程下限"
                class="w-full"
                :controls="false"
                align="left"
                :precision="10"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采集器编码" prop="collectorId">
              <el-input v-model="form.collectorId" :disabled="!isEdit" placeholder="请输入采集器编码" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">阈值配置</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="阈值高高" prop="highHigh">
              <el-input-number
                v-model="form.highHigh"
                :disabled="!isEdit"
                placeholder="请输入阈值高高"
                class="w-full"
                :controls="false"
                align="left"
                :precision="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="阈值高" prop="high">
              <el-input-number
                v-model="form.high"
                :disabled="!isEdit"
                placeholder="请输入阈值高"
                class="w-full"
                :controls="false"
                align="left"
                :precision="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="阈值低" prop="low">
              <el-input-number
                v-model="form.low"
                :disabled="!isEdit"
                placeholder="请输入阈值低"
                class="w-full"
                :controls="false"
                align="left"
                :precision="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="阈值低低" prop="lowLow">
              <el-input-number
                v-model="form.lowLow"
                :disabled="!isEdit"
                placeholder="请输入阈值低低"
                class="w-full"
                :controls="false"
                align="left"
                :precision="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">坐标配置</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="传感器坐标" prop="geo">
              <div style="width: 100%; height: 600px">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="SensorDetail" lang="ts">
import { useRoute } from 'vue-router';
import { getSensor, addSensor, updateSensor } from '@/api/base/sensor';
import { SensorForm } from '@/api/base/sensor/types';
import userApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
import PoiSelect from '@/components/PoiSelect/index.vue';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_sensor_signal_type,
  base_sensor_poi_type,
  base_sensor_sensor_type,
  base_sensor_indicator_type,
  base_sensor_indicator_unit,
  base_sensor_running_status
} = toRefs<any>(
  proxy?.useDict(
    'base_sensor_signal_type',
    'base_sensor_poi_type',
    'base_sensor_sensor_type',
    'base_sensor_indicator_type',
    'base_sensor_indicator_unit',
    'base_sensor_running_status'
  )
);
const loading = ref(false);
const buttonLoading = ref(false);
const sensorFormRef = ref<ElFormInstance>();
const id = ref<string | number>('');
const isEdit = ref(false);
const title = ref('查看传感器基础详情');
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const initFormData: SensorForm = {
  id: undefined,
  name: undefined,
  num: undefined,
  sysNum: undefined,
  poiId: undefined,
  poiType: undefined,
  poiName: undefined,
  sensorType: undefined,
  indicatorType: undefined,
  indicatorUnit: undefined,
  runningStatus: undefined,
  rangeTop: undefined,
  rangeBottom: undefined,
  norms: undefined,
  collectorId: undefined,
  manufacturer: undefined,
  signalType: undefined,
  highHigh: undefined,
  high: undefined,
  low: undefined,
  lowLow: undefined,
  deptId: undefined,
  dangerId: undefined,
  geo: undefined
};
const form = ref<SensorForm>({ ...initFormData });
const rules = reactive({
  name: [{ required: true, message: '点位名称不能为空', trigger: 'blur' }],
  num: [{ required: true, message: '工艺位号不能为空', trigger: 'blur' }],
  sysNum: [{ required: true, message: '系统位号不能为空', trigger: 'blur' }],
  poiId: [{ required: true, message: '设备设施不能为空', trigger: 'blur' }],
  poiType: [{ required: true, message: '设备类型不能为空', trigger: 'change' }],
  sensorType: [{ required: true, message: '传感器类别不能为空', trigger: 'change' }],
  indicatorType: [{ required: true, message: '监测项不能为空', trigger: 'change' }],
  indicatorUnit: [{ required: true, message: '参数单位不能为空', trigger: 'change' }],
  runningStatus: [{ required: true, message: '运行状态不能为空', trigger: 'change' }],
  signalType: [{ required: true, message: '信号类型不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '部门不能为空', trigger: 'change' }],
  dangerId: [{ required: true, message: '所属重大危险源不能为空', trigger: 'change' }],
  rangeTop: [{ required: true, message: '量程上限不能为空', trigger: 'blur' }],
  rangeBottom: [{ required: true, message: '量程下限不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '传感器坐标不能为空', trigger: 'blur' }]
});
/** 查询危险源清单 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 获取部门树 */
const getDeptTree = async () => {
  const res = await userApi.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getSensor(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  sensorFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateSensor(form.value);
        } else {
          await addSensor(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/danger/sensor' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(async () => {
  await getDeptTree();
  await getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:sensor:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改传感器基础' : '查看传感器基础详情';
    isEdit.value = isEditMode;
    await getDetail(routeId);
  } else {
    title.value = '添加传感器基础';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped lang="scss">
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
.w-full {
  width: 100%;
}
.mt-8 {
  margin-top: 2rem;
}
</style>