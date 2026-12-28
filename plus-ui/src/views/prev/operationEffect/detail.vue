<template>
  <div class="p-2 detail-container">
    <el-card shadow="hover" v-loading="loading" class="main-card">
      <template #header>
        <div class="flex justify-between items-center">
          <span class="text-lg font-bold">运行效果评估详情报告</span>
          <el-button @click="handleCancel" icon="Back">返回</el-button>
        </div>
      </template>
      <!-- 第一行：三大指标版块 -->
      <el-row :gutter="15" class="mb-1">
        <!-- 1. 风险分级管控 (左) -->
        <el-col :span="8">
          <div class="biz-card">
            <div class="biz-header">
              <span>风险分级管控</span>
            </div>
            <div class="biz-content flex flex-col gap-3">
              <div class="flex items-center justify-between pb-3 border-b border-gray-100/50">
                <div class="eval-badge">
                  <span class="lab">运行效果</span>
                  <span class="score-val font-bold !text-[15px]" :class="getLevelColor(displayData.evaluateLevel)">{{
                    displayData.evaluateLevel || '-'
                  }}</span>
                </div>
                <div class="eval-badge">
                  <span class="lab">综合得分</span>
                  <span class="score-val font-bold !text-[15px] text-blue-600"
                    >{{ displayData.scoreE || 0 }}<small class="font-normal ml-0.5 opacity-70">分</small></span
                  >
                </div>
              </div>
              <div class="indicator-list">
                <div class="item">
                  <span class="label">风险分析完成率</span>
                  <el-progress :percentage="Number(displayData.riskAnalysisRate || 0)" :stroke-width="8" color="#409eff" />
                </div>
                <div class="item">
                  <span class="label">排查任务完成率</span>
                  <el-progress :percentage="Number(displayData.taskCompletionRate || 0)" :stroke-width="8" color="#67c23a" />
                </div>
                <div class="item">
                  <span class="label">隐患整改率</span>
                  <el-progress :percentage="Number(displayData.dangerRectificationRate || 0)" :stroke-width="8" color="#e6a23c" />
                </div>
              </div>
              <el-button link type="primary" class="!px-0" @click="handleDiagnosis">运行情况诊断</el-button>
            </div>
          </div>
        </el-col>
        <!-- 2. 风险管控清单 (中) -->
        <el-col :span="8">
          <div class="biz-card">
            <div class="biz-header">风险管控清单</div>
            <div class="biz-content !p-0">
              <div class="stat-grid-v2">
                <div class="grid-item">
                  <span class="lab"
                    ><el-icon class="mr-1 opacity-60"><Location /></el-icon>生产装置/罐区</span
                  >
                  <span class="val">{{ dashboardData.facilityCount || 0 }}<small>个</small></span>
                </div>
                <div class="grid-item">
                  <span class="lab"
                    ><el-icon class="mr-1 opacity-60"><Grid /></el-icon>分析单元</span
                  >
                  <span class="val text-blue-500">{{ dashboardData.analysisUnitCount || 0 }}<small>个</small></span>
                </div>
                <div class="grid-item">
                  <span class="lab"
                    ><el-icon class="mr-1 opacity-60"><List /></el-icon>排查任务</span
                  >
                  <span class="val">{{ dashboardData.taskCount || 0 }}<small>个</small></span>
                </div>
                <div class="grid-item">
                  <span class="lab"
                    ><el-icon class="mr-1 opacity-60"><Warning /></el-icon>风险事件数</span
                  >
                  <span class="val text-orange-500">{{ dashboardData.riskEventCount || 0 }}<small>个</small></span>
                </div>
                <div class="grid-item col-span-2 !bg-blue-50/10">
                  <span class="lab font-bold text-blue-800/80"
                    ><el-icon class="mr-1"><Memo /></el-icon>管控措施</span
                  >
                  <span class="val text-blue-600 !text-lg">{{ dashboardData.measureCount || 0 }}<small>条</small></span>
                </div>
              </div>
            </div>
          </div>
        </el-col>
        <!-- 3. 岗位排查情况 (右) -->
        <el-col :span="8">
          <div class="biz-card">
            <div class="biz-header">重大危险源包保责任人排查情况</div>
            <div class="biz-content">
              <div class="flex items-center justify-center gap-4">
                <div class="flex flex-col items-center flex-shrink-0">
                  <div class="relative">
                    <el-progress
                      type="circle"
                      :percentage="Number(displayData.dutyPersonCompletionRate || 0)"
                      :width="110"
                      :stroke-width="8"
                      :show-text="false"
                      color="var(--el-color-primary)"
                    />
                    <div class="absolute inset-0 flex flex-col items-center justify-center pointer-events-none">
                      <span class="text-[20px] font-bold text-blue-600 leading-tight">{{ displayData.dutyPersonCompletionRate || 0 }}%</span>
                      <span class="text-[11px] text-gray-400 mt-0.5">排查完成率</span>
                    </div>
                  </div>
                  <div
                    class="mt-2 px-3 py-0.5 bg-gray-50/80 border border-gray-100 rounded-full text-[12px] text-gray-500 flex items-center shadow-sm"
                  >
                    <i class="w-1.5 h-1.5 rounded-full bg-orange-400 mr-2 animate-pulse"></i>
                    隐患总数: <span class="ml-1 font-bold text-orange-600">{{ dashboardData.dutyDangerCount || 0 }}</span>
                  </div>
                </div>
                <div class="flex-none w-[160px] cursor-pointer hover:opacity-80 transition-opacity" @click="handleHazardDialog">
                  <p class="flex justify-between items-center border-b border-gray-100/30 py-0.5">
                    <span class="text-[12px] text-gray-500">主要负责人完成率</span
                    ><span class="font-bold text-blue-500 text-[13px]">{{ displayData.dutyMajorRate || 0 }}%</span>
                  </p>
                  <p class="flex justify-between items-center border-b border-gray-100/30 py-0.5">
                    <span class="text-[12px] text-gray-500">技术负责人完成率</span
                    ><span class="font-bold text-blue-500 text-[13px]">{{ displayData.dutyTechRate || 0 }}%</span>
                  </p>
                  <p class="flex justify-between items-center py-0.5">
                    <span class="text-[12px] text-gray-500">操作负责人完成率</span
                    ><span class="font-bold text-blue-500 text-[13px]">{{ displayData.dutyOpRate || 0 }}%</span>
                  </p>
                </div>
              </div>
              <div
                class="bg-blue-accent flex justify-between items-center px-4 py-2.5 rounded-lg border border-blue-100 shadow-inner"
                @click="handleMajorHazardListDialog"
              >
                <span class="lab font-bold text-blue-800 flex items-center"
                  ><el-icon class="mr-1.5"><Document /></el-icon>安全包保公示牌</span
                >
                <div class="flex items-center">
                  <span class="val text-lg font-black text-blue-600 mr-2">{{ dashboardData.majorHazardList?.length || 0 }}</span>
                  <el-icon class="text-blue-400"><ArrowRightBold /></el-icon>
                </div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
      <!-- 第二行：隐患治理与趋势图 -->
      <el-row :gutter="15" class="stretch-row">
        <el-col :span="10">
          <div class="biz-card">
            <div class="biz-header">隐患治理</div>
            <div class="biz-content !p-0">
              <div class="danger-report-grid">
                <!-- Row 1: 3 items (主核心指标) -->
                <el-row :gutter="0" class="row-border">
                  <el-col :span="8" class="grid-col !bg-orange-50/10">
                    <span class="lab flex items-center font-bold text-orange-700/80"
                      ><el-icon class="mr-1"><Compass /></el-icon>隐患整改率</span
                    >
                    <span class="val text-orange-600 !text-xl">{{ dashboardData.dangerRectificationRate || 0 }}<small>%</small></span>
                  </el-col>
                  <el-col :span="8" class="grid-col">
                    <span class="lab flex items-center opacity-70"
                      ><el-icon class="mr-1"><PieChart /></el-icon>隐患总数</span
                    >
                    <span class="val">{{ dashboardData.totalDangerCount || 0 }}</span>
                  </el-col>
                  <el-col :span="8" class="grid-col border-r-0 !bg-green-50/10">
                    <span class="lab flex items-center font-bold text-green-700/80"
                      ><el-icon class="mr-1"><SuccessFilled /></el-icon>已验收</span
                    >
                    <span class="val text-green-600">{{ dashboardData.acceptedDangerCount || 0 }}</span>
                  </el-col>
                </el-row>
                <!-- Row 2: 2 items (隐患分类) -->
                <el-row :gutter="0" class="row-border">
                  <el-col :span="12" class="grid-col">
                    <span class="lab text-gray-500">一般隐患数</span>
                    <span class="val text-blue-600/80">{{ dashboardData.generalDangerCount || 0 }}</span>
                  </el-col>
                  <el-col :span="12" class="grid-col border-r-0 !bg-red-50/5">
                    <span class="lab text-red-700 font-bold flex items-center"
                      ><i class="w-1.5 h-1.5 rounded-full bg-red-500 mr-2 animate-pulse"></i>重大隐患数</span
                    >
                    <span class="val text-red scale-110 !text-xl">{{ dashboardData.majorDangerCount || 0 }}</span>
                  </el-col>
                </el-row>
                <!-- Row 3: 4 items (状态追踪) -->
                <el-row :gutter="0" class="row-border border-b-0 text-center">
                  <el-col :span="6" class="grid-col flex-col !justify-center gap-0.5">
                    <span class="lab !m-0 opacity-60 !text-[12px]">本月新增隐患</span>
                    <span class="val text-blue-500 !text-[15px]">{{ dashboardData.thisMonthDangerCount || 0 }}</span>
                  </el-col>
                  <el-col :span="6" class="grid-col flex-col !justify-center gap-0.5">
                    <span class="lab !m-0 opacity-60 !text-[12px]">待整改</span>
                    <span class="val !text-[15px] font-bold">{{ dashboardData.pendingRectificationCount || 0 }}</span>
                  </el-col>
                  <el-col :span="6" class="grid-col flex-col !justify-center gap-0.5 !bg-red-50/20">
                    <span class="lab !m-0 text-red-600/70 !text-[12px] font-bold">待整改重大隐患</span>
                    <span class="val text-red !text-[15px] font-black">{{ dashboardData.pendingMajorDangerCount || 0 }}</span>
                  </el-col>
                  <el-col :span="6" class="grid-col border-r-0 flex-col !justify-center gap-0.5 !bg-red-100/30">
                    <span class="lab !m-0 text-red-700 !text-[12px] font-black">超期未整改</span>
                    <span class="val text-red font-black !text-[17px]">{{ dashboardData.overdueDangerCount || 0 }}</span>
                  </el-col>
                </el-row>
              </div>
            </div>
          </div>
        </el-col>
        <!-- 隐患治理趋势 (右) -->
        <el-col :span="14">
          <div class="biz-card">
            <div class="biz-header">隐患治理趋势</div>
            <div class="biz-content">
              <div ref="chartRef" style="width: 100%; height: 100%; min-height: 220px"></div>
            </div>
          </div>
        </el-col>
      </el-row>
    </el-card>
    <!-- 运行情况诊断详情弹窗 -->
    <el-dialog v-model="diagnosisVisible" title="运行情况诊断分析" width="800px" append-to-body>
      <el-table :data="diagnosisData" border stripe>
        <el-table-column label="序号" type="index" align="center" width="60" />
        <el-table-column label="得分类型" align="center" prop="type" width="200" />
        <el-table-column label="分数" align="center" prop="score" width="100">
          <template #default="scope">
            <span class="font-bold text-blue-600">{{ scope.row.score }}</span>
          </template>
        </el-table-column>
        <el-table-column label="扣分分析" align="left" prop="analysis" show-overflow-tooltip>
          <template #default="scope">
            <span class="text-red-500">{{ scope.row.analysis || '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="整改措施" align="left" prop="measure" show-overflow-tooltip>
          <template #default="scope">
            <span class="text-green-600">{{ scope.row.measure || '-' }}</span>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
    <!-- 1. 包保责任排查详情弹窗 (解析自 JSON) -->
    <el-dialog v-model="hazardVisible" title="重大危险源包保责任人排查明细" width="1100px" append-to-body>
      <el-table :data="hazardDetailsList" border stripe>
        <el-table-column label="序号" type="index" align="center" width="55" />
        <el-table-column label="重大危险源名称" prop="riskObjectName" align="left" min-width="130" show-overflow-tooltip />
        <!-- 总排查任务 -->
        <el-table-column label="总排查任务" align="center">
          <el-table-column label="进度(已办/总数)" align="center" width="120">
            <template #default="scope">
              <span class="font-bold underline decoration-blue-200">{{ scope.row.totalCompleted || 0 }}</span>
              <span class="mx-0.5 text-gray-300">/</span>
              <span class="text-gray-500">{{ scope.row.totalPlanned || 0 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="完成率" align="center" width="95">
            <template #default="scope">
              <span class="text-blue-600 font-black">{{ scope.row.totalRate }}</span>
            </template>
          </el-table-column>
        </el-table-column>
        <!-- 主要负责人 -->
        <el-table-column label="主要负责人" align="center">
          <el-table-column label="进度(已办/总数)" align="center" width="120">
            <template #default="scope">
              <span class="text-gray-700">{{ scope.row.mainCompleted || 0 }}<small class="mx-0.5">/</small>{{ scope.row.mainPlanned || 0 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="完成率" align="center" width="90">
            <template #default="scope">
              <span class="text-blue-500 font-bold">{{ scope.row.mainRate }}</span>
            </template>
          </el-table-column>
        </el-table-column>
        <!-- 技术负责人 -->
        <el-table-column label="技术负责人" align="center">
          <el-table-column label="进度(已办/总数)" align="center" width="120">
            <template #default="scope">
              <span class="text-gray-700">{{ scope.row.techCompleted || 0 }}<small class="mx-0.5">/</small>{{ scope.row.techPlanned || 0 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="完成率" align="center" width="90">
            <template #default="scope">
              <span class="text-blue-500 font-bold">{{ scope.row.techRate }}</span>
            </template>
          </el-table-column>
        </el-table-column>
        <!-- 操作负责人 -->
        <el-table-column label="操作负责人" align="center">
          <el-table-column label="进度(已办/总数)" align="center" width="120">
            <template #default="scope">
              <span class="text-gray-700">{{ scope.row.opCompleted || 0 }}<small class="mx-0.5">/</small>{{ scope.row.opPlanned || 0 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="完成率" align="center" width="90">
            <template #default="scope">
              <span class="text-blue-500 font-bold">{{ scope.row.opRate }}</span>
            </template>
          </el-table-column>
        </el-table-column>
      </el-table>
    </el-dialog>
    <!-- 2. 重大危险源公示名单弹窗 -->
    <el-dialog v-model="majorListVisible" title="重大危险源公示名单" width="1000px" append-to-body>
      <el-table :data="displayData.majorHazardList" border stripe>
        <el-table-column label="序号" type="index" align="center" width="60" />
        <el-table-column label="重大危险源名称" prop="hazardName" align="left" min-width="180" show-overflow-tooltip />
        <el-table-column label="重大危险源等级" prop="levelName" align="center" width="150" />
        <el-table-column label="主要负责人" prop="responsible" align="center" width="140" />
        <el-table-column label="技术负责人" prop="technical" align="center" width="140" />
        <el-table-column label="操作负责人" prop="operation" align="center" width="140" />
      </el-table>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { getOperationEffect, getRealTimeDashboard } from '@/api/prev/operationEffect';
import { OperationEffectVO } from '@/api/prev/operationEffect/types';
import { getCurrentInstance, ref, onMounted, computed, nextTick } from 'vue';
import { useRoute } from 'vue-router';
import * as echarts from 'echarts';
import { Back, Location, Grid, List, Warning, Memo, Document, ArrowRightBold, Compass, PieChart, SuccessFilled } from '@element-plus/icons-vue';
const { proxy } = getCurrentInstance() as any;
const route = useRoute();
const id = ref(route.params.id as string);
const loading = ref(false);
const chartRef = ref<HTMLDivElement>();
/** 基础详情数据 */
const detailData = ref<Partial<OperationEffectVO>>({});
/** 实时看板数据 */
const dashboardData = ref<OperationEffectVO>({} as OperationEffectVO);
/** 合并展示数据 (优先使用实时看板数据覆盖) */
const displayData = computed(() => {
  return { ...detailData.value, ...dashboardData.value };
});
/** 获取数据 */
const getData = async () => {
  if (!id.value) return;
  loading.value = true;
  try {
    const res = await getOperationEffect(id.value);
    detailData.value = res.data;
    // 获取详情成功后，根据 tenantId 获取实时看板数据
    if (detailData.value.tenantId) {
      const dbRes = await getRealTimeDashboard({ tenantId: detailData.value.tenantId } as any);
      dashboardData.value = dbRes.data;
      // 数据准备好后初始化图表
      initChart();
    }
  } finally {
    loading.value = false;
  }
};
/** 初始化趋势图 */
const initChart = () => {
  if (!chartRef.value || !dashboardData.value.trendList) return;
  nextTick(() => {
    const myChart = echarts.init(chartRef.value);
    // 从 trendList 中提取数据
    const xAxisData = dashboardData.value.trendList.map((item) => item.month || '');
    const newDangerData = dashboardData.value.trendList.map((item) => item.newCount || 0);
    const rectifyDangerData = dashboardData.value.trendList.map((item) => item.acceptedCount || 0);
    const option = {
      tooltip: { trigger: 'axis' },
      legend: { data: ['新增隐患数', '已整改隐患数'], bottom: 0 },
      grid: { left: '3%', right: '4%', bottom: '10%', containLabel: true },
      xAxis: {
        type: 'category',
        boundaryGap: false,
        data: xAxisData
      },
      yAxis: { type: 'value' },
      series: [
        {
          name: '新增隐患数',
          type: 'line',
          smooth: true,
          data: newDangerData,
          color: '#409eff'
        },
        {
          name: '已整改隐患数',
          type: 'line',
          smooth: true,
          data: rectifyDangerData,
          color: '#e6a23c'
        }
      ]
    };
    myChart.setOption(option);
    window.addEventListener('resize', () => myChart.resize());
  });
};
const diagnosisVisible = ref(false);
const diagnosisData = ref<any[]>([]);
/** 开启诊断分析 */
const handleDiagnosis = () => {
  const d = displayData.value;
  diagnosisData.value = [
    {
      type: '排查任务完成情况',
      score: d.scoreA ?? 0,
      analysis: d.deductionAnalysisA,
      measure: d.rectificationMeasuresA
    },
    {
      type: '隐患治理情况',
      score: d.scoreB ?? 0,
      analysis: d.deductionAnalysisB,
      measure: d.rectificationMeasuresB
    },
    {
      type: '否决项',
      score: d.alpha == 1 ? '否' : '是',
      analysis: d.vetoReason,
      measure: ''
    }
  ];
  diagnosisVisible.value = true;
};
const hazardVisible = ref(false);
const hazardDetailsList = ref<any[]>([]);
/** 开启责任人详情弹窗 (解析 JSON) */
const handleHazardDialog = () => {
  try {
    const jsonStr = displayData.value.dutyPersonDetails;
    if (jsonStr) {
      hazardDetailsList.value = JSON.parse(jsonStr);
      hazardVisible.value = true;
    } else {
      proxy?.$modal.msgWarning('暂无详细明细数据');
    }
  } catch (e) {
    console.error('解析明细JSON失败', e);
    proxy?.$modal.msgError('明细数据格式异常');
  }
};
const majorListVisible = ref(false);
/** 开启公示牌详情弹窗 */
const handleMajorHazardListDialog = () => {
  majorListVisible.value = true;
};
/** 获取评价等级颜色 */
const getLevelColor = (level: string) => {
  if (level === '优') return 'text-green-500';
  if (level === '良') return 'text-blue-500';
  if (level === '中') return 'text-orange-500';
  if (level === '差') return 'text-red-500';
  return 'text-gray-500';
};
const handleCancel = () => {
  const obj = { path: '/prev/operationEffect' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getData();
});
</script>
<style scoped lang="scss">
@use '@/assets/styles/variables.module.scss' as *;
.detail-container {
  background-color: var(--el-bg-color-page);
  height: calc(100vh - 84px); /* 固定视口高度 */
  overflow: auto; /* 关键：作为滚动容器 */
  padding: 8px;
  color: var(--el-text-color-primary);
  display: flex;
  flex-direction: column;
}
.main-card {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 750px; /* 移动到此：作为物理内容撑开容器 */
  min-width: 1300px; /* 移动到此：作为物理内容撑开容器 */
  border-radius: var(--app-radius-lg);
  box-shadow: var(--app-shadow-sm);
  border: 1px solid var(--el-border-color-lighter);
  background: linear-gradient(180deg, var(--el-bg-color) 0%, var(--el-bg-color-page) 100%);
  :deep(.el-card__header) {
    background-color: transparent;
    padding: 10px 15px;
    border-bottom: 1px solid var(--el-border-color-extra-light);
    flex-shrink: 0;
  }
  :deep(.el-card__body) {
    padding: 8px;
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;
  }
}
.stretch-row {
  flex: 1; /* 使第二行能够拉伸填满空隙 */
  overflow: hidden;
  .el-col {
    height: 100%;
  }
}
/* 高端业务卡片 */
.biz-card {
  height: 100%;
  border-radius: var(--app-radius-md);
  border: 1px solid var(--el-border-color-light);
  background: var(--el-bg-color-overlay);
  display: flex;
  flex-direction: column;
  transition: all 0.4s cubic-bezier(0.165, 0.84, 0.44, 1);
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.02);
  overflow: hidden;
  &:hover {
    box-shadow: var(--app-shadow-md);
    transform: translateY(-2px);
    border-color: var(--el-color-primary-light-5);
  }
  .biz-header {
    background: linear-gradient(90deg, var(--el-fill-color-light) 0%, transparent 100%);
    padding: 8px 12px;
    font-size: 14px;
    font-weight: 700;
    letter-spacing: 0.5px;
    color: var(--el-text-color-primary);
    border-bottom: 1px solid var(--el-border-color-extra-light);
    display: flex;
    align-items: center;
    flex-shrink: 0;
    &::before {
      content: '';
      width: 4px;
      height: 14px;
      border-radius: 4px;
      background: linear-gradient(180deg, var(--el-color-primary) 0%, var(--el-color-primary-light-3) 100%);
      margin-right: 10px;
      box-shadow: 0 0 8px var(--el-color-primary-light-5);
    }
  }
  .biz-content {
    flex: 1;
    padding: 12px;
    overflow-y: auto;
    /* 运行评估 Badge */
    .eval-badge {
      display: inline-flex;
      align-items: center;
      padding: 4px 12px;
      border-radius: 20px;
      background: var(--el-fill-color-light);
      border: 1px solid var(--el-border-color-lighter);
      .lab {
        font-size: 12px;
        color: var(--el-text-color-secondary);
        margin-right: 8px;
      }
      .score-val {
        font-family: 'PingFang SC', sans-serif;
      }
    }
    .bg-blue-accent {
      background: linear-gradient(135deg, var(--el-color-primary-light-9) 0%, var(--el-color-primary-light-8) 100%);
      border: 1px solid var(--el-color-primary-light-7);
      border-radius: var(--app-radius-sm);
      margin-top: 8px;
      transition: all 0.3s;
      cursor: pointer;
      &:hover {
        background: var(--el-color-primary-light-7);
        filter: brightness(1.02);
      }
    }
  }
}
/* 结构化网格系统 (仅限中间模块) */
.stat-grid-v2 {
  display: grid;
  grid-template-columns: repeat(12, 1fr);
  width: 100%;
  border-left: 1px solid var(--el-border-color-extra-light);
  border-top: 1px solid var(--el-border-color-extra-light);
  .grid-item {
    grid-column: span 6;
    border-right: 1px solid var(--el-border-color-extra-light);
    border-bottom: 1px solid var(--el-border-color-extra-light);
    padding: 8px 12px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    min-height: 42px;
    transition: background-color 0.2s;
    &:hover {
      background-color: var(--el-fill-color-lighter);
    }
    .lab {
      font-size: 13px;
      color: var(--el-text-color-regular);
      font-weight: 500;
    }
    .val {
      font-size: 15px;
      font-weight: 800;
      color: var(--el-text-color-primary);
      text-shadow: 0 1px 0 #fff;
      &.text-blue {
        color: var(--el-color-primary);
      }
      &.text-orange {
        color: var(--el-color-warning);
      }
      small {
        font-weight: 500;
        font-size: 11px;
        margin-left: 2px;
        color: var(--el-text-color-placeholder);
      }
    }
  }
}
/* 隐患治理详情 (Flex 兼容模式) */
.danger-report-grid {
  border-left: 1px solid var(--el-border-color-extra-light);
  border-top: 1px solid var(--el-border-color-extra-light);
  height: auto; /* 不再强制填满，保持紧凑 */
  display: flex;
  flex-direction: column;
  .row-border {
    border-bottom: 1px solid var(--el-border-color-extra-light);
    /* flex: 1;  移除强制拉伸 */
  }
  .grid-col {
    padding: 8px 12px;
    border-right: 1px solid var(--el-border-color-extra-light);
    display: flex;
    align-items: center;
    justify-content: space-between;
    min-height: 42px;
    height: 100%;
    transition: background-color 0.2s;
    &:hover {
      background-color: var(--el-fill-color-lighter);
    }
    .lab {
      font-size: 13px;
      color: var(--el-text-color-regular);
      font-weight: 500;
    }
    .val {
      font-size: 15px;
      font-weight: 800;
      color: var(--el-text-color-primary);
      text-shadow: 0 1px 0 #fff;
      &.text-orange {
        color: var(--el-color-warning);
      }
      &.text-red {
        color: var(--el-color-danger);
      }
      &.text-blue {
        color: var(--el-color-primary);
      }
    }
    &.item-highlight {
      background: linear-gradient(to right, var(--el-color-warning-light-9), transparent);
    }
  }
}
.indicator-list {
  .item {
    margin-bottom: 8px;
    &:last-child {
      margin-bottom: 0;
    }
    .label {
      font-size: 12px;
      color: var(--el-text-color-secondary);
      margin-bottom: 4px;
      display: block;
    }
    :deep(.el-progress-bar__outer) {
      background-color: var(--el-fill-color-darker);
    }
  }
}
/* 弹窗高级定制 */
:deep(.el-dialog) {
  border-radius: var(--app-radius-lg);
  overflow: hidden;
  .el-dialog__header {
    margin-right: 0;
    padding: 20px;
    background: var(--el-fill-color-light);
  }
  .el-table {
    --el-table-header-bg-color: #{$table-header-bg};
    th {
      font-weight: 800;
    }
  }
}
</style>