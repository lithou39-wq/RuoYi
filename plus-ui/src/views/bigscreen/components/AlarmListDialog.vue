<template>
  <el-dialog
    title="报警列表"
    :model-value="visible"
    @update:model-value="updateVisible"
    width="1100px"
    append-to-body
    class="bs-alarm-dialog"
  >
    <div class="alarm-filter-bar mb-4 flex items-center gap-3">
      <span style="color: #7eb8d4;">传感器名称：</span>
      <el-input
        v-model="alarmQueryParams.indicatorName"
        placeholder="请输入传感器名称"
        clearable
        style="width: 200px;"
        @keyup.enter="handleAlarmQuery"
      />
      <span style="color: #7eb8d4;" class="ml-2">报警类型：</span>
      <el-select
        v-model="alarmQueryParams.alarmType"
        placeholder="请选择报警类型"
        clearable
        style="width: 180px;"
      >
        <el-option
          v-for="dict in alarm_sensor_alarm_record_alarm_type"
          :key="dict.value"
          :label="dict.label"
          :value="dict.value"
        />
      </el-select>
      <span style="color: #7eb8d4;" class="ml-2">处理结果：</span>
      <el-select
        v-model="alarmQueryParams.dealStatus"
        placeholder="请选择处理结果"
        clearable
        style="width: 180px;"
      >
        <el-option
          v-for="dict in alarm_sensor_alarm_record_deal_status"
          :key="dict.value"
          :label="dict.label"
          :value="dict.value"
        />
      </el-select>
      <el-button class="btn-query" type="primary" @click="handleAlarmQuery">查询</el-button>
      <el-button class="btn-reset" @click="resetAlarmQuery">重置</el-button>
    </div>

    <el-table v-loading="alarmLoading" :data="alarmList" border>
      <el-table-column label="报警开始时间" align="center" prop="alarmStartTime" width="180" />
      <el-table-column label="工艺位号" align="center" prop="num" width="160">
        <template #default="scope">
          <div :title="scope.row.num || ''" style="overflow: hidden; text-overflow: ellipsis; white-space: nowrap; width: 100%; display: block;">
            {{ scope.row.num || '--' }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="点位名称" align="center" prop="indicatorName" width="160">
        <template #default="scope">
          <div :title="scope.row.indicatorName || ''" style="overflow: hidden; text-overflow: ellipsis; white-space: nowrap; width: 100%; display: block;">
            {{ scope.row.indicatorName || '--' }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="报警触发值" align="center" prop="indicatorValue" width="120">
        <template #default="scope">
          <span>{{ scope.row.indicatorValue }}</span>
        </template>
      </el-table-column>
      <el-table-column label="参数单位" align="center" prop="indicatorUnit" width="100">
        <template #default="scope">
          <dict-tag :options="alarm_sensor_alarm_record_indicator_unit" :value="scope.row.indicatorUnit" />
        </template>
      </el-table-column>
      <el-table-column label="采集器ID" align="center" prop="collectorId" width="120" />
      <el-table-column label="报警类型" align="center" prop="alarmType" width="120">
        <template #default="scope">
          <dict-tag :options="alarm_sensor_alarm_record_alarm_type" :value="scope.row.alarmType" />
        </template>
      </el-table-column>
      <el-table-column label="报警状态" align="center" prop="alarmState" width="120">
        <template #default="scope">
          <dict-tag :options="alarm_sensor_alarm_record_alarm_state" :value="scope.row.alarmState" />
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" width="120">
        <template #default="scope">
          <span class="deal-status-tag" :class="scope.row.dealStatus === '1' ? 'is-handled' : 'is-pending'">
            {{ scope.row.dealStatus === '1' ? '已处理' : '未处理' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="100">
        <template #default="scope">
          <span class="btn-action-view" @click="handleActionView(scope.row)">查看</span>
        </template>
      </el-table-column>
    </el-table>

    <div class="flex justify-end mt-4">
      <pagination
        v-show="alarmTotal > 0"
        :total="alarmTotal"
        v-model:page="alarmQueryParams.pageNum"
        v-model:limit="alarmQueryParams.pageSize"
        @pagination="getAlarmList"
      />
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, toRefs, getCurrentInstance, watch } from 'vue';
import { listSensorAlarmRecord } from '@/api/alarm/sensorAlarmRecord/index';

const props = defineProps<{
  visible: boolean;
}>();

const emit = defineEmits<{
  (e: 'update:visible', val: boolean): void;
}>();

const updateVisible = (val: boolean) => {
  emit('update:visible', val);
};

// ---------------- 字典数据获取 ----------------
const { proxy } = getCurrentInstance() as any;
const { 
  alarm_sensor_alarm_record_alarm_type,
  alarm_sensor_alarm_record_indicator_unit,
  alarm_sensor_alarm_record_alarm_state,
  alarm_sensor_alarm_record_deal_status
} = toRefs<any>(
  proxy?.useDict(
    'alarm_sensor_alarm_record_alarm_type',
    'alarm_sensor_alarm_record_indicator_unit',
    'alarm_sensor_alarm_record_alarm_state',
    'alarm_sensor_alarm_record_deal_status'
  )
);

const alarmLoading = ref(false);
const alarmList = ref<any[]>([]);
const alarmTotal = ref(0);

const alarmQueryParams = ref({
  pageNum: 1,
  pageSize: 10,
  indicatorName: undefined,
  alarmType: undefined,
  dealStatus: undefined
});

const getAlarmList = async () => {
  alarmLoading.value = true;
  try {
    const res = await listSensorAlarmRecord(alarmQueryParams.value);
    alarmList.value = res.rows || [];
    alarmTotal.value = res.total || 0;
  } catch (err) {
    console.error('获取传感器报警列表失败：', err);
  } finally {
    alarmLoading.value = false;
  }
};

const handleAlarmQuery = () => {
  alarmQueryParams.value.pageNum = 1;
  getAlarmList();
};

const resetAlarmQuery = () => {
  alarmQueryParams.value = {
    pageNum: 1,
    pageSize: 10,
    indicatorName: undefined,
    alarmType: undefined,
    dealStatus: undefined
  };
  handleAlarmQuery();
};

const handleActionView = (row: any) => {
  window.open(`/alarm/sensorAlarmRecord/${row?.id}?edit=false`, '_blank');
};

// 监听弹窗可见性，打开时自动拉取数据
watch(() => props.visible, (newVal) => {
  if (newVal) {
    getAlarmList();
  }
});
</script>
