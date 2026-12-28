<template>
  <div class="p-2 tikt-count-container">
    <el-row :gutter="20">
      <!-- 左侧企业树 (仅当开关开启且是超级租户 000000 时渲染) -->
      <el-col v-if="showCompanyTree && isSuperTenant" :lg="4" :xs="24" class="mb-[10px]">
        <CompanyTree @tenant-change="handleTenantChange" />
      </el-col>
      <!-- 右侧纵向上下结构 (上面搜索栏，下面列表) -->
      <el-col :lg="showCompanyTree && isSuperTenant ? 20 : 24" :xs="24">
        <!-- 搜索区域 -->
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
          <div class="mb-[10px]">
            <el-card shadow="hover">
              <template #header>
                <div class="flex justify-between items-center">
                  <span class="text-lg font-bold">特殊作业票证统计报表</span>
                </div>
              </template>
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="80px">
                <el-form-item label="时间范围" prop="dateRange">
                  <el-date-picker
                    v-model="queryParams.dateRange"
                    type="daterange"
                    range-separator="-"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                    value-format="YYYY-MM-DD"
                    style="width: 260px"
                  />
                </el-form-item>
                <el-form-item label="时间粒度" prop="type">
                  <el-radio-group v-model="queryParams.type" @change="handleTimeRangeChange">
                    <el-radio-button value="近一周">近一周</el-radio-button>
                    <el-radio-button value="近一月">近一月</el-radio-button>
                    <el-radio-button value="近三月">近三月</el-radio-button>
                    <el-radio-button value="近半年">近半年</el-radio-button>
                    <el-radio-button value="近一年">近一年</el-radio-button>
                  </el-radio-group>
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
                  <el-button icon="Refresh" @click="resetQuery">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </div>
        </transition>
        <!-- 一、作业票状态统计 -->
        <el-card shadow="never" class="mb-3" v-loading="loading">
          <template #header>
            <div class="flex justify-between items-center">
              <span class="font-bold text-sm">作业状态统计</span>
            </div>
          </template>
          <el-row :gutter="16">
            <el-col :span="4" v-for="(item, idx) in statusCards" :key="idx">
              <div class="status-card" :style="{ background: item.bgColor }">
                <div class="status-icon" :style="{ background: item.iconBg }">
                  <el-icon :size="20" color="#fff"><component :is="item.icon" /></el-icon>
                </div>
                <div class="status-info">
                  <span class="status-num">{{ item.value }}</span>
                  <span class="status-label">{{ item.label }}</span>
                </div>
              </div>
            </el-col>
          </el-row>
        </el-card>
        <!-- 二、进行中作业统计 -->
        <el-card shadow="never" class="mb-3" v-loading="loading">
          <template #header><span class="font-bold text-sm">进行中作业统计</span></template>
          <el-row :gutter="16">
            <el-col :span="6" v-for="(item, idx) in typeCards" :key="idx" class="mb-3">
              <div class="type-card" :style="{ background: item.bgColor }">
                <div class="type-left">
                  <span class="type-num">{{ item.value }}</span>
                  <span class="type-label">{{ item.label }}</span>
                </div>
                <svg-icon :icon-class="item.iconSvg" className="type-icon" />
              </div>
            </el-col>
          </el-row>
        </el-card>
        <!-- 三、作业趋势分析 -->
        <el-card shadow="never" class="mb-3" v-loading="loading">
          <template #header><span class="font-bold text-sm">作业趋势分析</span></template>
          <el-row :gutter="24">
            <el-col :span="12">
              <div ref="lineChartRef" style="width: 100%; height: 360px"></div>
            </el-col>
            <el-col :span="12">
              <div ref="typeTrendRef" style="width: 100%; height: 360px"></div>
            </el-col>
          </el-row>
        </el-card>
        <!-- 四、作业票据信息表格 -->
        <el-card shadow="never" v-loading="loading">
          <template #header>
            <div class="flex justify-between items-center">
              <span class="font-bold text-sm">作业票证信息</span>
              <el-button type="primary" link @click="handleExport">导出</el-button>
            </div>
          </template>
          <el-table :data="paginatedTicketList" border stripe size="small" :header-cell-style="{ background: '#f5f7fa' }">
            <el-table-column label="序号" type="index" width="60" align="center" :index="getPageIndex" />
            <el-table-column label="作业类型" prop="ticketType" min-width="120" align="center">
              <template #default="scope">
                <dict-tag :options="prev_risk_unit_special_work_type" :value="scope.row.ticketType" />
              </template>
            </el-table-column>
            <el-table-column label="票号" prop="ticketNo" min-width="120" align="center" show-overflow-tooltip />
            <el-table-column label="申请单位" prop="applicantDeptName" min-width="120" align="center" show-overflow-tooltip />
            <el-table-column label="作业者" prop="workerName" min-width="180" align="center" show-overflow-tooltip />
            <el-table-column label="作业内容" prop="workContent" min-width="180" show-overflow-tooltip />
            <el-table-column label="作业地点" prop="workLocation" min-width="180" show-overflow-tooltip />
          </el-table>
          <div class="flex justify-end mt-3">
            <pagination
              v-show="total > 0"
              v-model:page="queryParams.pageNum"
              v-model:limit="queryParams.pageSize"
              :total="total"
              :auto-scroll="false"
            />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>
<script setup lang="ts" name="TiktCount">
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { getCurrentInstance, ref, reactive, computed, onMounted, nextTick, toRefs } from 'vue';
import * as echarts from 'echarts';
import { getTiktCountStatistics } from '@/api/tikt/tiktCount';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_unit_special_work_type } = toRefs<any>(proxy?.useDict('prev_risk_unit_special_work_type'));
// ========== 查询参数 ==========
const queryFormRef = ref();
/** 根据时间粒度计算日期范围 */
const getDateRangeByTimeRange = (range: string): string[] => {
  const end = new Date();
  const start = new Date();
  switch (range) {
    case '近一周':
      start.setDate(start.getDate() - 7);
      break;
    case '近一月':
      start.setMonth(start.getMonth() - 1);
      break;
    case '近三月':
      start.setMonth(start.getMonth() - 3);
      break;
    case '近半年':
      start.setMonth(start.getMonth() - 6);
      break;
    case '近一年':
      start.setFullYear(start.getFullYear() - 1);
      break;
    default:
      start.setMonth(start.getMonth() - 1);
  }
  const fmt = (d: Date) => d.toISOString().slice(0, 10);
  return [fmt(start), fmt(end)];
};
const data = reactive({
  queryParams: {
    dateRange: getDateRangeByTimeRange('近一月'),
    type: '近一月',
    pageNum: 1,
    pageSize: 10
  }
});
const { queryParams } = toRefs(data);
// ========== 数据 ==========
const loading = ref(false);
const total = ref(0);
/** 作业状态统计（对应接口 statusCount 字段） */
const statusCards = ref([
  { label: '已开票', key: '已开票', value: 0, icon: 'CircleCheck', bgColor: '#e8f0fe', iconBg: '#409eff' },
  { label: '作业前', key: '作业前', value: 0, icon: 'Timer', bgColor: '#e8f0fe', iconBg: '#409eff' },
  { label: '作业中', key: '作业中', value: 0, icon: 'Clock', bgColor: '#e8f0fe', iconBg: '#409eff' },
  { label: '已关票', key: '已关票', value: 0, icon: 'CircleClose', bgColor: '#e8f0fe', iconBg: '#67c23a' },
  { label: '超期未关票', key: '超期未关票', value: 0, icon: 'Warning', bgColor: '#e8f0fe', iconBg: '#e6a23c' }
]);
const typeCards = ref([
  { label: '动火作业', key: '动火作业', value: 0, bgColor: '#4a90ff', iconSvg: 'fireIcon' },
  { label: '受限空间作业', key: '受限空间作业', value: 0, bgColor: '#a87afc', iconSvg: 'spaceIcon' },
  { label: '盲板抽堵作业', key: '盲板抽堵作业', value: 0, bgColor: '#4ecdc4', iconSvg: 'blindIcon' },
  { label: '高处作业', key: '高处作业', value: 0, bgColor: '#1abc9c', iconSvg: 'heightIcon' },
  { label: '吊装作业', key: '吊装作业', value: 0, bgColor: '#9b59b6', iconSvg: 'liftIcon' },
  { label: '临时用电作业', key: '临时用电作业', value: 0, bgColor: '#f5a623', iconSvg: 'electricIcon' },
  { label: '动土作业', key: '动土作业', value: 0, bgColor: '#7b88cc', iconSvg: 'digIcon' },
  { label: '断路作业', key: '断路作业', value: 0, bgColor: '#e07a5f', iconSvg: 'roadIcon' }
]);
/** 图表系列配置（对应 trendIndividual 中各类型字段名，按字典序排列） */
const barChartSeriesConfig = [
  { name: '动火作业', field: '动火作业', color: '#4a90ff' },
  { name: '受限空间作业', field: '受限空间作业', color: '#a87afc' },
  { name: '盲板抽堵作业', field: '盲板抽堵作业', color: '#4ecdc4' },
  { name: '高处作业', field: '高处作业', color: '#1abc9c' },
  { name: '吊装作业', field: '吊装作业', color: '#9b59b6' },
  { name: '临时用电作业', field: '临时用电作业', color: '#f5a623' },
  { name: '动土作业', field: '动土作业', color: '#7b88cc' },
  { name: '断路作业', field: '断路作业', color: '#e07a5f' }
];
/** 票据全量列表（接口返回） */
const ticketList = ref<any[]>([]);
/** 前端分页：当前页数据 */
const paginatedTicketList = computed(() => {
  const page = queryParams.value.pageNum || 1;
  const size = queryParams.value.pageSize || 10;
  const start = (page - 1) * size;
  return ticketList.value.slice(start, start + size);
});
/** 前端分页：序号计算 */
const getPageIndex = (index: number) => {
  const page = queryParams.value.pageNum || 1;
  const size = queryParams.value.pageSize || 10;
  return (page - 1) * size + index + 1;
};
/** 分页切换 */
const handlePageChange = () => {
  // 前端分页，无需重新请求
};
// ========== 图表 ==========
const lineChartRef = ref<HTMLDivElement>();
const typeTrendRef = ref<HTMLDivElement>();
let lineChartInstance: echarts.ECharts | null = null;
let typeTrendInstance: echarts.ECharts | null = null;
/** 初始化折线图 - 作业趋势变化（对应 trendCombined）- 左侧 */
const initLineChart = (trendCombined?: any[]) => {
  if (!lineChartRef.value) return;
  if (lineChartInstance) lineChartInstance.dispose();
  lineChartInstance = echarts.init(lineChartRef.value);
  const xAxisData = trendCombined ? trendCombined.map((item: any) => item.date) : [];
  const countData = trendCombined ? trendCombined.map((item: any) => item.count ?? 0) : [];
  const option = {
    tooltip: { trigger: 'axis' },
    legend: { data: ['开票数'], top: 0 },
    grid: { left: '2%', right: '2%', bottom: 60, top: '12%', containLabel: true },
    xAxis: { type: 'category', boundaryGap: false, data: xAxisData, axisLine: { lineStyle: { color: '#ddd' } }, axisLabel: { fontSize: 10 } },
    yAxis: { type: 'value', splitLine: { lineStyle: { type: 'dashed' } } },
    dataZoom: [
      { type: 'slider', show: true, xAxisIndex: [0], start: 0, end: 100, height: 20, bottom: 10, left: 65, right: 65 },
      { type: 'inside', xAxisIndex: [0] }
    ],
    series: [
      {
        name: '开票数',
        type: 'line',
        smooth: true,
        symbol: 'circle',
        symbolSize: 6,
        data: countData,
        lineStyle: { width: 2.5 },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(64,158,255,0.25)' },
            { offset: 1, color: 'rgba(64,158,255,0.02)' }
          ])
        },
        itemStyle: { color: '#409eff' }
      }
    ]
  };
  lineChartInstance.setOption(option);
};
/** 初始化折线图 - 各类型作业票数量趋势（对应 trendIndividual）- 右侧 */
const initTypeTrendChart = (trendIndividual?: any[]) => {
  if (!typeTrendRef.value) return;
  if (typeTrendInstance) typeTrendInstance.dispose();
  typeTrendInstance = echarts.init(typeTrendRef.value);
  const xAxisData = trendIndividual ? trendIndividual.map((item: any) => item.date) : [];
  const option = {
    tooltip: { trigger: 'axis' },
    legend: {
      data: barChartSeriesConfig.map((s) => s.name),
      top: 0,
      textStyle: { fontSize: 11 },
      itemWidth: 12,
      itemHeight: 8
    },
    grid: { left: '2%', right: '2%', bottom: 60, top: '14%', containLabel: true },
    xAxis: { type: 'category', boundaryGap: false, data: xAxisData, axisLine: { lineStyle: { color: '#ddd' } }, axisLabel: { fontSize: 10 } },
    yAxis: { type: 'value', splitLine: { lineStyle: { type: 'dashed' } } },
    dataZoom: [
      { type: 'slider', show: true, xAxisIndex: [0], start: 0, end: 100, height: 20, bottom: 10, left: 65, right: 65 },
      { type: 'inside', xAxisIndex: [0] }
    ],
    series: barChartSeriesConfig.map((cfg) => ({
      name: cfg.name,
      type: 'line',
      smooth: true,
      symbol: 'circle',
      symbolSize: 4,
      data: trendIndividual ? trendIndividual.map((item: any) => item[cfg.field] ?? 0) : [],
      lineStyle: { width: 2 },
      itemStyle: { color: cfg.color }
    }))
  };
  typeTrendInstance.setOption(option);
};
/** 窗口 resize 时重新渲染图表 */
const handleChartResize = () => {
  lineChartInstance?.resize();
  typeTrendInstance?.resize();
};
// ========== API 方法 ==========
/** 构建查询参数（pageNum/pageSize 不传后端，前端分页） */
const buildQueryParams = () => {
  const params: any = { ...queryParams.value };
  if (params.dateRange && params.dateRange.length === 2) {
    params.beginTime = params.dateRange[0];
    params.endTime = params.dateRange[1];
  }
  delete params.dateRange;
  delete params.pageNum;
  delete params.pageSize;
  return params;
};
/** 时间粒度切换时自动更新日期范围 */
const handleTimeRangeChange = (val: string) => {
  queryParams.value.dateRange = getDateRangeByTimeRange(val);
};
/**
 * 获取统计数据并分发到各区域
 * 接口返回字段: statusCount, inWorkStats, trendCombined, trendIndividual, ticketDetails
 */
const getStatisticsData = async () => {
  loading.value = true;
  try {
    const params = buildQueryParams();
    const res = await getTiktCountStatistics(params);
    const d = res.data;
    // 1. 填充状态统计卡片（statusCount：已开票/作业前/作业中/已关票/超期未关票）
    if (d.statusCount) {
      statusCards.value.forEach((card) => {
        card.value = d.statusCount[card.key] ?? 0;
      });
    }
    // 2. 填充进行中作业类型统计卡片（inWorkStats：按 key 匹配）
    if (d.inWorkStats) {
      typeCards.value.forEach((card) => {
        card.value = d.inWorkStats[card.key] ?? 0;
      });
    }
    // 3. 填充票据列表（ticketDetails 全量返回，前端分页）
    ticketList.value = d.ticketDetails || [];
    total.value = ticketList.value.length;
    // 4. 渲染图表（trendIndividual → 柱状图，trendCombined → 折线图）
    await renderCharts(d.trendIndividual, d.trendCombined);
  } finally {
    loading.value = false;
  }
};
/** 渲染图表 */
const renderCharts = async (trendIndividual?: any[], trendCombined?: any[]) => {
  await nextTick();
  initLineChart(trendCombined);
  initTypeTrendChart(trendIndividual);
};
/** 导出报表 */
const handleExport = () => {
  const params = buildQueryParams();
  proxy?.download('tikt/tiktCount/export', params, `特殊作业票证统计报表${new Date().getTime()}.xlsx`);
};
// ========== 操作方法 ==========
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  loadAllData();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (!showCompanyTree.value || !queryParamsObj?.value?.tenantId) {
    if (queryParamsObj && queryParamsObj.value) {
      queryParamsObj.value.tenantId = undefined;
    }
  }
  queryFormRef.value?.resetFields();
  queryParams.value.pageNum = 1;
  loadAllData();
};
/** 加载全部数据 */
const loadAllData = async () => {
  await getStatisticsData();
};
onMounted(() => {
  loadAllData();
  window.addEventListener('resize', handleChartResize);
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const userStore = useUserStore();
const isSuperTenant = computed(() => userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj && queryParamsObj.value) {
    queryParamsObj.value.tenantId = tenantId;
  }
  if (typeof handleQuery === 'function') {
    handleQuery();
  } else if (typeof loadAllData === 'function') {
    loadAllData();
  }
};
</script>
<style scoped lang="scss">
.tikt-count-container {
  background-color: var(--el-bg-color-page);
  min-height: calc(100vh - 84px);
}
.status-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 18px 20px;
  border-radius: 8px;
  transition:
    transform 0.2s,
    box-shadow 0.2s;
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
  }
  .status-icon {
    width: 44px;
    height: 44px;
    border-radius: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
  }
  .status-info {
    display: flex;
    flex-direction: column;
    .status-num {
      font-size: 24px;
      font-weight: 800;
      color: #303133;
      line-height: 1.2;
    }
    .status-label {
      font-size: 13px;
      color: #909399;
      margin-top: 2px;
    }
  }
}
.type-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 22px 24px;
  border-radius: 10px;
  color: #fff;
  cursor: pointer;
  transition:
    transform 0.2s,
    box-shadow 0.2s;
  &:hover {
    transform: translateY(-3px);
    box-shadow: 0 6px 20px rgba(0, 0, 0, 0.15);
  }
  .type-left {
    display: flex;
    flex-direction: column;
    .type-num {
      font-size: 28px;
      font-weight: 800;
      line-height: 1.2;
    }
    .type-label {
      font-size: 13px;
      opacity: 0.9;
      margin-top: 4px;
    }
  }
  .type-icon {
    opacity: 0.7;
    flex-shrink: 0;
    line-height: 0;
    width: 48px;
    height: 48px;
  }
}
</style>