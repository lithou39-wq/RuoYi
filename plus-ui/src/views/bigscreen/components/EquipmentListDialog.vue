<template>
  <el-dialog
    v-model="visible"
    :title="`<< ${dialogTitle}列表 >>`"
    width="1200px"
    append-to-body
    class="bs-alarm-dialog"
    :before-close="handleClose"
  >
    <!-- 🔮 科幻检索条 -->
    <div class="alarm-filter-bar flex items-center gap-4 mb-5">
      <div class="flex items-center gap-2">
        <span>检索过滤:</span>
        <el-input
          v-model="keyword"
          placeholder="请输入检索关键词"
          clearable
          style="width: 250px"
          @input="handleSearch"
        />
      </div>
      <span class="text-xs text-cyan-glow opacity-75">共检索到 {{ filteredList.length }} 条记录</span>
    </div>

    <!-- 🔮 科幻表格 -->
    <el-table v-loading="loading" :data="pageList" border style="width: 100%">
      <el-table-column label="序号" align="center" width="70">
        <template #default="scope">
          <span class="font-number">{{ (currentPage - 1) * pageSize + scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      
      <el-table-column
        v-for="col in columns"
        :key="col.prop"
        :label="col.label"
        :align="col.prop.includes('Name') || col.prop === 'name' ? 'left' : 'center'"
        :prop="col.prop"
        :width="col.width"
      >
        <template #default="scope">
          <!-- 特殊字段的科幻级渲染 -->
          <span v-if="col.prop === 'companyName'" class="text-cyan font-bold ellipsis">
            {{ scope.row.companyName || scope.row.tenantId || '--' }}
          </span>
          <span v-else-if="col.prop === 'riskLevel' || col.prop === 'level'" class="val">
            <dict-tag :options="base_tank_area_risk_level" :value="scope.row.riskLevel || scope.row.level" />
          </span>
          <span v-else-if="col.prop === 'judgmentMethod'" class="ellipsis">
            {{ scope.row.judgmentMethod === 1 ? 'LS法' : scope.row.judgmentMethod === 2 ? 'LEC法' : '自定义' }}
          </span>
          <span v-else-if="col.prop === 'controlLevel'" class="ellipsis">
            {{ scope.row.controlLevel === 1 ? '公司级' : scope.row.controlLevel === 2 ? '车间级' : scope.row.controlLevel === 3 ? '班组级' : scope.row.controlLevel === 4 ? '岗位级' : '--' }}
          </span>
          <span v-else-if="col.prop === 'dataSrc'" class="ellipsis">
            {{ scope.row.dataSrc === 1 ? '自动化监控' : scope.row.dataSrc === 2 ? '隐患排查' : '--' }}
          </span>
          <span v-else-if="col.prop === 'classify1'" class="ellipsis">
            {{ scope.row.classify1 === 1 ? '工程技术' : scope.row.classify1 === 2 ? '维护保养' : scope.row.classify1 === 3 ? '操作行为' : scope.row.classify1 === 4 ? '应急设施' : '--' }}
          </span>
          <span v-else-if="col.prop === 'ticketStatus'" class="ellipsis">
            <span v-if="scope.row.ticketStatus === 0" class="tikt-status-tag status-draft">未签发</span>
            <span v-else-if="scope.row.ticketStatus === 1" class="tikt-status-tag status-issued">已签发</span>
            <span v-else-if="scope.row.ticketStatus === 3" class="tikt-status-tag status-accepted">已验收</span>
            <span v-else-if="scope.row.ticketStatus === 4" class="tikt-status-tag status-deactivated">已作废</span>
            <span v-else-if="scope.row.ticketStatus === 5" class="tikt-status-tag status-cancelled">已撤销</span>
            <span v-else class="tikt-status-tag status-unknown">--</span>
          </span>
          <span v-else-if="col.prop === 'operationStatus'" class="ellipsis">
            <span v-if="scope.row.operationStatus === 1" class="tikt-status-tag status-issued">进行中</span>
            <span v-else-if="scope.row.operationStatus === 2" class="tikt-status-tag status-accepted">已完成</span>
            <span v-else class="tikt-status-tag status-unknown">--</span>
          </span>
          <span v-else-if="col.prop === 'startStopType'" class="ellipsis">
            <span v-if="scope.row.startStopType === 1" class="tikt-status-tag status-draft">开车</span>
            <span v-else-if="scope.row.startStopType === 2" class="tikt-status-tag status-cancelled">停车</span>
            <span v-else class="tikt-status-tag status-unknown">--</span>
          </span>
          <span v-else-if="col.prop === 'whetherRemove'" class="ellipsis">
            {{ scope.row.whetherRemove === 1 ? '是' : '否' }}
          </span>
          <span v-else-if="col.prop === 'isValid'" class="ellipsis">
            <span v-if="scope.row.isValid === 1 || scope.row.isValid === '1'" class="tikt-status-tag status-issued">有效</span>
            <span v-else-if="scope.row.isValid === 0 || scope.row.isValid === '0'" class="tikt-status-tag status-deactivated">无效</span>
            <span v-else class="tikt-status-tag status-unknown">--</span>
          </span>
          <!-- 🔮 在线监控新增字段全息发光 Badge 翻译 -->
          <span v-else-if="col.prop === 'onLine' || col.prop === 'runningStatus'" class="ellipsis">
            <span v-if="scope.row.onLine === 1 || scope.row.runningStatus === 1" class="tikt-status-tag status-issued">在线</span>
            <span v-else class="tikt-status-tag status-offline">离线</span>
          </span>
          <span v-else-if="col.prop === 'alarmStatus' || col.prop === 'alarmState'" class="ellipsis">
            <span v-if="scope.row.alarmStatus === 0 || scope.row.alarmState === 0" class="tikt-status-tag status-offline">正在报警</span>
            <span v-else class="tikt-status-tag status-issued">已恢复</span>
          </span>
          <span v-else-if="col.prop === 'dealStatus'" class="ellipsis">
            <span v-if="scope.row.dealStatus === 1 || scope.row.dealStatus === '1'" class="tikt-status-tag status-accepted">已处理</span>
            <span v-else class="tikt-status-tag status-deactivated">未处理</span>
          </span>
          <span v-else-if="col.prop === 'videoType'" class="ellipsis">
            {{ scope.row.videoType === 1 ? '中控室' : scope.row.videoType === 2 ? '办公室' : scope.row.videoType === 3 ? '装置区' : scope.row.videoType === 4 ? '罐区' : scope.row.videoType === 5 ? '库区' : scope.row.videoType === 6 ? '装卸区' : '其他' }}
          </span>
          <span v-else-if="col.prop === 'indicatorUnit'" class="ellipsis">
            {{ scope.row.indicatorUnit === 1 ? '℃' : scope.row.indicatorUnit === 2 ? 'MPa' : scope.row.indicatorUnit === 3 ? 'mm' : scope.row.indicatorUnit === 4 ? '%' : scope.row.indicatorUnit === 5 ? 'ppm' : scope.row.indicatorUnit === 6 ? '%LEL' : scope.row.indicatorUnit === 7 ? 'm' : 'ppm' }}
          </span>
          <span v-else-if="col.prop === 'alarmType'" class="ellipsis">
            <dict-tag v-if="props.moduleKey === 'videoAlarmRecord'" :options="alarm_video_alarm_record_alarm_type" :value="scope.row.alarmType" />
            <dict-tag v-else :options="alarm_sensor_alarm_record_alarm_type" :value="scope.row.alarmType" />
          </span>
          <span v-else-if="col.prop === 'ticketType'" class="ellipsis">
            <dict-tag :options="prev_risk_unit_special_work_type" :value="scope.row.ticketType" />
          </span>
          <span v-else class="ellipsis">
            {{ scope.row[col.prop] ?? '--' }}
          </span>
        </template>
      </el-table-column>
    </el-table>

    <!-- 🔮 高科技暗蓝色分页器 -->
    <div class="pagination-container flex justify-end mt-4">
      <el-pagination
        v-show="filteredList.length > 0"
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 30, 50]"
        :total="filteredList.length"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch, getCurrentInstance, toRefs } from 'vue';

const props = defineProps<{
  visible: boolean;
  moduleKey: string;
  moduleName: string;
  apiMethod: () => Promise<any>;
}>();

const emit = defineEmits<{
  (e: 'update:visible', val: boolean): void;
}>();

const visible = ref(props.visible);
const loading = ref(false);
const rawList = ref<any[]>([]);
const keyword = ref('');
const currentPage = ref(1);
const pageSize = ref(10);

// 🔮 获取全局大屏业务字典代理
const { proxy } = getCurrentInstance() as any;
const { 
  base_tank_area_risk_level,
  alarm_video_alarm_record_alarm_type,
  alarm_sensor_alarm_record_alarm_type,
  prev_risk_unit_special_work_type
} = toRefs(proxy.useDict(
  'base_tank_area_risk_level',
  'alarm_video_alarm_record_alarm_type',
  'alarm_sensor_alarm_record_alarm_type',
  'prev_risk_unit_special_work_type'
));

// 🔮 列配置映射库 (高精自适应，拒绝多表冗余字段)
const columnConfig: Record<string, Array<{ label: string, prop: string, width?: string }>> = {
  tankArea: [
    { label: '罐区名称', prop: 'tankAreaName' },
    { label: '罐区编码', prop: 'tankAreaCode', width: '160' },
    { label: '占地面积(㎡)', prop: 'area', width: '130' },
    { label: '风险等级', prop: 'riskLevel', width: '130' },
    { label: '所属企业', prop: 'companyName' }
  ],
  tank: [
    { label: '储罐名称', prop: 'tankName' },
    { label: '储罐编码', prop: 'tankCode', width: '160' },
    { label: '容积(m³)', prop: 'volume', width: '120' },
    { label: '储罐介质', prop: 'medium', width: '150' },
    { label: '所属罐区', prop: 'tankAreaName' },
    { label: '所属企业', prop: 'companyName' }
  ],
  warehouseArea: [
    { label: '库区名称', prop: 'warehouseAreaName' },
    { label: '库区编码', prop: 'warehouseAreaCode', width: '160' },
    { label: '所属企业', prop: 'companyName' }
  ],
  warehouse: [
    { label: '仓库名称', prop: 'warehouseName' },
    { label: '仓库编码', prop: 'warehouseCode', width: '160' },
    { label: '所属库区', prop: 'warehouseAreaName' },
    { label: '所属企业', prop: 'companyName' }
  ],
  loadingPlatform: [
    { label: '装卸台名称', prop: 'loadingPlatformName' },
    { label: '装卸台编码', prop: 'loadingPlatformCode', width: '160' },
    { label: '所属企业', prop: 'companyName' }
  ],
  productionFacility: [
    { label: '生产装置名称', prop: 'productionFacilityName' },
    { label: '生产装置编码', prop: 'productionFacilityCode', width: '160' },
    { label: '所属企业', prop: 'companyName' }
  ],
  equipmentRecord: [
    { label: '设备名称', prop: 'name' },
    { label: '设备编码', prop: 'code', width: '160' },
    { label: '规格型号', prop: 'model', width: '150' },
    { label: '所属企业', prop: 'companyName' }
  ],
  // 🔮 双重预防模块的高科技字段列绑定支持
  riskObject: [
    { label: '风险分析对象名称', prop: 'riskObjectName' },
    { label: '重大危险源编码', prop: 'hazardCode', width: '180' },
    { label: '风险等级', prop: 'riskLevel', width: '130' },
    { label: '所属企业', prop: 'companyName' }
  ],
  riskUnit: [
    { label: '风险分析单元名称', prop: 'riskUnitName' },
    { label: '判定方式', prop: 'judgmentMethod', width: '130' },
    { label: '设备名称', prop: 'deviceName' },
    { label: '所属企业', prop: 'companyName' }
  ],
  riskEvent: [
    { label: '风险事件名称', prop: 'riskEventName' },
    { label: '风险级别', prop: 'level', width: '130' },
    { label: '管控层级', prop: 'controlLevel', width: '130' },
    { label: '管控负责人', prop: 'controlPerson', width: '130' },
    { label: '所属企业', prop: 'companyName' }
  ],
  riskEventMeasures: [
    { label: '管控措施描述', prop: 'riskMeasureDesc' },
    { label: '管控方式', prop: 'dataSrc', width: '140' },
    { label: '管控措施分类', prop: 'classify1', width: '150' },
    { label: '所属企业', prop: 'companyName' }
  ],
  // 🔮 特殊作业八大作业票的统一全息字段配置映射
  titkFire: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkSpace: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkHigh: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkElectric: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkLift: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkBlind: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkGround: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  titkBreaker: [
    { label: '作业票编号', prop: 'ticketNo', width: '180' },
    { label: '作业负责人', prop: 'workCharge', width: '120' },
    { label: '作业地点', prop: 'workLocation' },
    { label: '开始时间', prop: 'startTime', width: '160' },
    { label: '结束时间', prop: 'endTime', width: '160' },
    { label: '作业状态', prop: 'ticketStatus', width: '120' }
  ],
  deviceMaintenanceInfo: [
    { label: '装置名称', prop: 'productionFacilityName' },
    { label: '检修名称', prop: 'maintenanceName' },
    { label: '检修开始时间', prop: 'maintenanceStartTime', width: '160' },
    { label: '检修计划结束', prop: 'maintenanceExpireTime', width: '160' },
    { label: '责任人', prop: 'maintenanceResponsiblePerson', width: '130' },
    { label: '状态', prop: 'operationStatus', width: '120' }
  ],
  deviceStartStopInfo: [
    { label: '装置名称', prop: 'productionFacilityName' },
    { label: '开停车类型', prop: 'startStopType', width: '130' },
    { label: '是否摘除联锁', prop: 'whetherRemove', width: '130' },
    { label: '责任人', prop: 'responsiblePerson', width: '130' },
    { label: '状态', prop: 'operationStatus', width: '120' }
  ],
  companyCertificate: [
    { label: '证照名称', prop: 'certName' },
    { label: '证书编号', prop: 'certCode', width: '180' },
    { label: '发证机构', prop: 'issuingAuthority' },
    { label: '发放日期', prop: 'sendTime', width: '150' },
    { label: '有效日期', prop: 'overTime', width: '150' },
    { label: '是否有效', prop: 'isValid', width: '120' }
  ],
  companyPromise: [
    { label: '承诺人', prop: 'commitment', width: '150' },
    { label: '承诺日期', prop: 'createDate', width: '160' },
    { label: '承诺时间', prop: 'promiseTime', width: '160' },
    { label: '承诺公告', prop: 'promiseNotice' }
  ],
  video: [
    { label: '摄像头名称', prop: 'videoName' },
    { label: '摄像头编码', prop: 'videoCode', width: '160' },
    { label: '摄像头类型', prop: 'videoType', width: '130' },
    { label: '关联设备', prop: 'poiName' },
    { label: '布控区域', prop: 'distributionControlArea' },
    { label: '是否在线', prop: 'onLine', width: '120' }
  ],
  videoAlarmRecord: [
    { label: '摄像头编码', prop: 'videoCode' },
    { label: '报警类型', prop: 'alarmType', width: '150' },
    { label: '报警状态', prop: 'alarmStatus', width: '130' },
    { label: '处置状态', prop: 'dealStatus', width: '130' },
    { label: '开始时间', prop: 'alarmStartTime', width: '160' },
    { label: '结束时间', prop: 'alarmEndTime', width: '160' }
  ],
  sensor: [
    { label: '点位名称', prop: 'name' },
    { label: '工艺位号', prop: 'num', width: '130' },
    { label: '关联设备', prop: 'poiName' },
    { label: '参数单位', prop: 'indicatorUnit', width: '120' },
    { label: '运行状态', prop: 'runningStatus', width: '120' },
    { label: '采集器编码', prop: 'collectorId', width: '150' }
  ],
  sensorAlarmRecord: [
    { label: '传感器名称', prop: 'indicatorName' },
    { label: '报警触发值', prop: 'indicatorValue', width: '120' },
    { label: '参数单位', prop: 'indicatorUnit', width: '120' },
    { label: '报警类型', prop: 'alarmType', width: '130' },
    { label: '报警状态', prop: 'alarmState', width: '130' },
    { label: '处置状态', prop: 'dealStatus', width: '130' },
    { label: '开始时间', prop: 'alarmStartTime', width: '160' }
  ],
  workTicketCount: [
    { label: '作业类型', prop: 'ticketType', width: '150' },
    { label: '票号', prop: 'ticketNo', width: '180' },
    { label: '申请单位', prop: 'applicantDeptName' },
    { label: '作业者', prop: 'workerName', width: '150' },
    { label: '作业内容', prop: 'workContent' },
    { label: '作业地点', prop: 'workLocation' }
  ]
};

const columns = computed(() => {
  return columnConfig[props.moduleKey] || [
    { label: '名称', prop: 'name' },
    { label: '编码', prop: 'code' },
    { label: '企业', prop: 'companyName' }
  ];
});

const dialogTitle = computed(() => props.moduleName || '重要检测设备');

// 🔮 关键词本地高效联动过滤
const filteredList = computed(() => {
  const list = rawList.value || [];
  const kw = keyword.value?.trim().toLowerCase();
  if (!kw) return list;
  
  return list.filter((item: any) => {
    // 动态搜索当前配置的所有可见列字段
    return columns.value.some(col => {
      const val = String(item[col.prop] || '').toLowerCase();
      return val.includes(kw);
    });
  });
});

// 🔮 纯前端高性能分页截取
const pageList = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value;
  const end = start + pageSize.value;
  return filteredList.value.slice(start, end);
});

const getList = async () => {
  if (!props.apiMethod) return;
  loading.value = true;
  try {
    const res = await props.apiMethod();
    rawList.value = res.data || res.rows || [];
    currentPage.value = 1;
  } catch (e) {
    console.error(`加载${props.moduleName}设备列表失败：`, e);
  } finally {
    loading.value = false;
  }
};

const handleSearch = () => {
  currentPage.value = 1;
};

const handleSizeChange = (val: number) => {
  pageSize.value = val;
  currentPage.value = 1;
};

const handleCurrentChange = (val: number) => {
  currentPage.value = val;
};

const handleClose = () => {
  emit('update:visible', false);
};

watch(
  () => props.visible,
  (newVal) => {
    visible.value = newVal;
    if (newVal) {
      keyword.value = '';
      rawList.value = [];
      getList();
    }
  }
);

watch(
  () => visible.value,
  (newVal) => {
    emit('update:visible', newVal);
  }
);
</script>

<style scoped>
/* 🔮 特殊作业票状态全息发光 Badge */
.tikt-status-tag {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: bold;
  text-shadow: 0 0 4px currentColor;
  box-shadow: inset 0 0 8px currentColor;
  border: 1px solid currentColor;
  transition: all 0.3s ease;
}
.status-draft {
  color: #00d5ff; /* 霓虹青 */
  background: rgba(0, 213, 255, 0.15);
}
.status-issued {
  color: #52c41a; /* 荧光绿 */
  background: rgba(82, 196, 26, 0.15);
  animation: breathe-green 2s infinite alternate;
}
.status-accepted {
  color: #1890ff; /* 科技蓝 */
  background: rgba(24, 144, 255, 0.15);
}
.status-voided {
  color: #8c8c8c; /* 金属灰 */
  background: rgba(140, 140, 140, 0.15);
}
.status-cancelled {
  color: #fa8c16; /* 警告橙 */
  background: rgba(250, 140, 22, 0.15);
}
.status-offline {
  color: #ff4d4f; /* 警示红 */
  background: rgba(255, 77, 79, 0.15);
  animation: breathe-red 2s infinite alternate;
}
.status-deactivated {
  color: #fa8c16; /* 警告/停用橙 */
  background: rgba(250, 140, 22, 0.15);
}
.status-unknown {
  color: #d9d9d9;
  background: rgba(217, 217, 217, 0.15);
}

@keyframes breathe-green {
  0% {
    box-shadow: inset 0 0 4px rgba(82, 196, 26, 0.3);
    border-color: rgba(82, 196, 26, 0.5);
  }
  100% {
    box-shadow: inset 0 0 10px rgba(82, 196, 26, 0.8), 0 0 4px rgba(82, 196, 26, 0.4);
    border-color: rgba(82, 196, 26, 1);
  }
}
@keyframes breathe-red {
  0% {
    box-shadow: inset 0 0 4px rgba(255, 77, 79, 0.3);
    border-color: rgba(255, 77, 79, 0.5);
  }
  100% {
    box-shadow: inset 0 0 10px rgba(255, 77, 79, 0.8), 0 0 4px rgba(255, 77, 79, 0.4);
    border-color: rgba(255, 77, 79, 1);
  }
}
</style>
