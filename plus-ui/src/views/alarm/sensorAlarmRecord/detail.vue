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
      <el-form ref="sensorAlarmRecordFormRef" :model="form" :rules="rules" label-width="130px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">报警基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="传感器" prop="indicatorId">
              <el-select
                v-model="form.indicatorId"
                :disabled="!isEdit"
                placeholder="请选择传感器"
                class="w-full"
                filterable
                @change="handleSensorChange"
              >
                <el-option v-for="item in sensorOptions" :key="item.id" :label="`${item.name} (${item.num})`" :value="item.id.toString()" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="传感器名称" prop="indicatorName">
              <el-input v-model="form.indicatorName" :disabled="!isEdit" placeholder="请输入传感器名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺位号" prop="num">
              <el-input v-model="form.num" :disabled="!isEdit" placeholder="请输入工艺位号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警触发值" prop="indicatorValue">
              <el-input-number
                v-model="form.indicatorValue"
                :disabled="!isEdit"
                :controls="false"
                align="left"
                class="w-full"
                placeholder="请输入报警触发值"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参数单位" prop="indicatorUnit">
              <el-select v-model="form.indicatorUnit" :disabled="!isEdit" placeholder="请选择参数单位" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_indicator_unit"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采集器ID" prop="collectorId">
              <el-input v-model="form.collectorId" :disabled="!isEdit" placeholder="请输入采集器ID" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警类型" prop="alarmType">
              <el-select v-model="form.alarmType" :disabled="!isEdit" placeholder="请选择报警类型" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_alarm_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警结束值" prop="indicatorLastValue">
              <el-input-number
                v-model="form.indicatorLastValue"
                :disabled="!isEdit"
                :controls="false"
                align="left"
                class="w-full"
                placeholder="请输入报警结束值"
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
          <el-col :span="24">
            <div class="form-section-title mt-[10px]">状态与时间</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警开始时间" prop="alarmStartTime">
              <el-date-picker
                clearable
                v-model="form.alarmStartTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择报警开始时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警结束时间" prop="alarmEndTime">
              <el-date-picker
                clearable
                v-model="form.alarmEndTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择报警结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警状态" prop="alarmState">
              <el-select v-model="form.alarmState" :disabled="!isEdit" placeholder="请选择报警状态" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_alarm_state"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="处置状态" prop="dealStatus">
              <el-select v-model="form.dealStatus" :disabled="true" placeholder="请选择处置状态" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_deal_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="SensorAlarmRecordDetail" lang="ts">
import { getSensorAlarmRecord, addSensorAlarmRecord, updateSensorAlarmRecord } from '@/api/alarm/sensorAlarmRecord';
import { SensorAlarmRecordForm } from '@/api/alarm/sensorAlarmRecord/types';
import { listAllSensor } from '@/api/base/sensor';
import { SensorVO } from '@/api/base/sensor/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
import PoiSelect from '@/components/PoiSelect/index.vue';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';

const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  alarm_sensor_alarm_record_alarm_state,
  alarm_sensor_alarm_record_indicator_unit,
  alarm_sensor_alarm_record_deal_status,
  alarm_sensor_alarm_record_alarm_type
} = toRefs<any>(
  proxy?.useDict(
    'alarm_sensor_alarm_record_alarm_state',
    'alarm_sensor_alarm_record_indicator_unit',
    'alarm_sensor_alarm_record_deal_status',
    'alarm_sensor_alarm_record_alarm_type'
  )
);
const sensorOptions = ref<SensorVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const title = ref('传感器报警记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const sensorAlarmRecordFormRef = ref<ElFormInstance>();
const initFormData: SensorAlarmRecordForm = {
  id: undefined,
  indicatorName: undefined,
  num: undefined,
  indicatorId: undefined,
  indicatorValue: undefined,
  indicatorUnit: undefined,
  collectorId: undefined,
  alarmType: undefined,
  alarmStartTime: undefined,
  alarmEndTime: undefined,
  alarmState: undefined,
  dealStatus: 0,
  indicatorLastValue: undefined,
  dangerId: undefined,
  poiId: undefined,
  poiName: undefined,
  poiType: undefined
};
const form = ref<SensorAlarmRecordForm>({ ...initFormData });
/** 查询传感器列表 */
const getSensorOptions = async () => {
  const res = await listAllSensor();
  sensorOptions.value = res.data || [];
};
/** 查询危险源清单 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 传感器选中值改变 */
const handleSensorChange = (val: string | number) => {
  const sensor = sensorOptions.value.find((s) => s.id.toString() === val.toString()) as any;
  if (sensor) {
    form.value.indicatorName = sensor.name;
    form.value.num = sensor.num;
    form.value.indicatorUnit = sensor.indicatorUnit || undefined;
    form.value.collectorId = sensor.collectorId || undefined;
    form.value.dangerId = sensor.dangerId ? String(sensor.dangerId) : undefined;
    form.value.poiId = sensor.poiId || undefined;
    form.value.poiName = sensor.poiName || undefined;
    form.value.poiType = sensor.poiType || undefined;
  }
};
const rules = reactive({
  id: [{ required: true, message: '不能为空', trigger: 'blur' }],
  indicatorName: [{ required: true, message: '传感器名称不能为空', trigger: 'blur' }],
  indicatorId: [{ required: true, message: '传感器不能为空', trigger: 'change' }],
  indicatorValue: [{ required: true, message: '报警触发值不能为空', trigger: 'blur' }],
  indicatorUnit: [{ required: true, message: '参数单位不能为空', trigger: 'change' }],
  collectorId: [{ required: true, message: '采集器ID不能为空', trigger: 'blur' }],
  alarmType: [{ required: true, message: '报警类型不能为空', trigger: 'change' }],
  alarmStartTime: [{ required: true, message: '报警开始时间不能为空', trigger: 'blur' }],
  alarmState: [{ required: true, message: '报警状态不能为空', trigger: 'change' }],
  dealStatus: [{ required: true, message: '处置状态不能为空', trigger: 'change' }],
  dangerId: [{ required: true, message: '所属重大危险源不能为空', trigger: 'change' }],
  poiId: [{ required: true, message: '关联设备不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  sensorAlarmRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateSensorAlarmRecord(form.value);
        } else {
          await addSensorAlarmRecord(form.value);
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
  const obj = { path: '/alarm/sensorAlarmRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getSensorAlarmRecord(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  await getSensorOptions();
  await getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['alarm:sensorAlarmRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改传感器报警记录' : '查看传感器报警记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加传感器报警记录';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped>
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.flex {
  display: flex;
}
.w-full {
  width: 100%;
}
.form-section-title {
  font-size: 14px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 15px;
  border-left: 4px solid #409eff;
  padding-left: 8px;
}
</style>