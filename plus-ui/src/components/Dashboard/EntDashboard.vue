<template>
  <el-row :gutter="10" class="full-height">
    <!-- 左侧列 -->
    <el-col :span="6" class="side-col">
      <!-- 双重预防 -->
      <el-card class="panel-card risk-card">
        <div class="panel-header">
          <div class="title-wrap">
            <span class="bar"></span>
            <span class="title">双重预防</span>
          </div>
        </div>
        <div class="risk-stats-container">
          <!-- 汇总小盒子（5项指标） -->
          <div class="risk-summary-row">
            <div class="risk-summary-box">
              <span class="label">风险分析对象</span>
              <span class="val val-green">{{ riskData?.targetCount || 0 }}</span>
            </div>
            <div class="risk-summary-box">
              <span class="label">风险分析单元</span>
              <span class="val val-blue">{{ riskData?.unitCount || 0 }}</span>
            </div>
            <div class="risk-summary-box">
              <span class="label">风险事件</span>
              <span class="val val-orange">{{ riskData?.eventCount || 0 }}</span>
            </div>
            <div class="risk-summary-box">
              <span class="label">管控措施</span>
              <span class="val val-purple">{{ riskData?.measureCount || 0 }}</span>
            </div>
            <div class="risk-summary-box">
              <span class="label">排查任务</span>
              <span class="val val-cyan">{{ riskData?.taskCount || 0 }}</span>
            </div>
          </div>
          
          <!-- 四个半环进度盘 -->
          <div class="risk-circle-row">
            <div class="risk-circle-item" v-for="risk in riskData.list" :key="risk.name">
              <div class="risk-svg-wrapper">
                <svg viewBox="0 0 100 100" class="risk-svg">
                  <!-- 背景轨道 -->
                  <path d="M 23 77 A 38 38 0 1 1 77 77" fill="none" stroke="#f0f2f5" stroke-width="7" stroke-linecap="round" />
                  <!-- 进度高亮轨道 -->
                  <path d="M 23 77 A 38 38 0 1 1 77 77" fill="none" :stroke="risk.color" stroke-width="7" stroke-linecap="round" :stroke-dasharray="risk.percent * 1.79 + ' 179'" />
                </svg>
                <div class="risk-val-num">{{ risk.value }}</div>
              </div>
              <div class="risk-name-label">{{ risk.name }}</div>
            </div>
          </div>
        </div>
      </el-card>

      <!-- 隐患排查治理 -->
      <el-card class="panel-card">
        <div class="panel-header">
          <div class="title-wrap">
            <span class="bar"></span>
            <span class="title">隐患排查治理</span>
          </div>
        </div>
        <div class="chart-container" ref="hiddenDangerChartRef"></div>
      </el-card>
    </el-col>

    <!-- 中间列 -->
    <el-col :span="12" class="center-col">
      <!-- Cesium 地图容器 -->
      <div class="map-wrapper panel-card">
        <CesiumMap 
          ref="cesiumMapRef"
          class="cesium-container"
          :show-labels="showMapLabels"
          :geo="companyGeo"
          :load-boundary="false"
        />
      </div>

      <!-- 底部卡片横排：设备设施统计(span=8) + 实时系统巡查(span=16) -->
      <el-row :gutter="10" class="bottom-cards">
        <!-- 设备设施统计 -->
        <el-col :span="8">
          <el-card class="panel-card eq-stat-card">
            <div class="panel-header-new">
              <span class="bar-blue"></span>
              <span class="title">设备设施统计</span>
            </div>
            <div class="equipment-list">
              <div class="eq-item" v-for="eq in equipmentStats" :key="eq.name">
                <div class="eq-left">
                  <div class="eq-icon-circle" :style="{ backgroundColor: eq.color + '15', display: 'flex', alignItems: 'center', justifyContent: 'center' }">
                  <div 
                    class="eq-icon-mask"
                    :style="{ 
                      '--eq-color': eq.color, 
                      '--eq-icon': `url(${eq.icon})`
                    }"
                  ></div>
                </div>
                  <span class="eq-name">{{ eq.name }}</span>
                </div>
                <div class="eq-right">
                  <span class="eq-num" :style="{ color: eq.color }">{{ eq.value }}</span>
                  <span class="eq-unit">{{ eq.unit }}</span>
                </div>
              </div>
            </div>
          </el-card>
        </el-col>
        
        <!-- 实时系统巡查 -->
        <el-col :span="16">
          <el-card class="panel-card patrol-card">
            <div class="panel-header-new">
              <span class="bar-blue"></span>
              <span class="title">实时系统巡查</span>
            </div>
            <div class="patrol-main-content">
              <div class="patrol-charts-container-new">
                <!-- 巡查仪表盘 -->
                <div class="patrol-chart-item-new">
                  <div class="patrol-chart-dom-new" ref="patrolChartRef"></div>
                  <div class="patrol-chart-stats-new">
                    <div class="stat-p-new">
                      <span class="bullet red"></span>进行中
                      <span class="stat-val-new">{{ realtimePatrol.patrol.alarming }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet blue"></span>已结束
                      <span class="stat-val-new">{{ realtimePatrol.patrol.alarmEnd }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet orange"></span>未处理
                      <span class="stat-val-new">{{ realtimePatrol.patrol.untreated }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet green"></span>已处理
                      <span class="stat-val-new">{{ realtimePatrol.patrol.treated }}</span>
                    </div>
                  </div>
                </div>
                <!-- 中间立体分割线 -->
                <div class="patrol-center-divider-new"></div>
                <!-- 视频状态环 -->
                <div class="patrol-chart-item-new">
                  <div class="patrol-chart-dom-new" ref="videoChartRef"></div>
                  <div class="patrol-chart-stats-new">
                    <div class="stat-p-new">
                      <span class="bullet red"></span>进行中
                      <span class="stat-val-new">{{ realtimePatrol.video.alarming }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet blue"></span>已结束
                      <span class="stat-val-new">{{ realtimePatrol.video.alarmEnd }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet orange"></span>未处理
                      <span class="stat-val-new">{{ realtimePatrol.video.untreated }}</span>
                    </div>
                    <div class="stat-p-new">
                      <span class="bullet green"></span>已处理
                      <span class="stat-val-new">{{ realtimePatrol.video.treated }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </el-col>

    <!-- 右侧列 -->
    <el-col :span="6" class="side-col">
      <!-- 特殊作业 -->
      <el-card class="panel-card">
        <div class="panel-header">
          <div class="title-wrap">
            <span class="bar"></span>
            <span class="title">特殊作业</span>
          </div>
        </div>
        <div class="chart-container" ref="specialJobChartRef"></div>
      </el-card>

      <!-- 企业信息 -->
      <el-card class="panel-card">
        <div class="panel-header">
          <div class="title-wrap">
            <span class="bar"></span>
            <span class="title">企业信息</span>
          </div>
        </div>
        <div class="company-info-grid">
          <div class="company-item" v-for="(item, index) in companyInfos" :key="index">
            <div class="comp-title">{{ item.name }}</div>
            <div class="comp-val">{{ item.value }}</div>
          </div>
        </div>
      </el-card>

      <!-- 敏捷应急 -->
      <el-card class="panel-card">
        <div class="panel-header">
          <div class="title-wrap">
            <span class="bar"></span>
            <span class="title">敏捷应急</span>
          </div>
        </div>
        <div class="emergency-grid">
          <div class="emergency-item" v-for="(item, index) in emergencyStats" :key="index">
            <div class="em-title">{{ item.name }}</div>
            <div class="em-val">{{ item.value }}</div>
          </div>
        </div>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup name="OldDashboard" lang="ts">
import { ref, onMounted, onUnmounted, nextTick } from 'vue';
import * as Cesium from 'cesium';
import * as echarts from 'echarts';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { getHomeStatisticsEnt } from '@/api/dashboard';
import { listAllCompany, getCompany } from '@/api/base/company/index';
const serverData = ref<any>({});

// ======================= 大屏静态默认兜底值 =======================
const defaultRiskData = {
  targetCount: 0,
  unitCount: 0,
  eventCount: 0,
  measureCount: 0,
  taskCount: 0,
  list: [
    { name: '重大风险', value: 0, percent: 0, color: '#ff4d4f' },
    { name: '较大风险', value: 0, percent: 0, color: '#fa8c16' },
    { name: '一般风险', value: 0, percent: 0, color: '#fadb14' },
    { name: '低风险', value: 0, percent: 0, color: '#1890ff' }
  ]
};

const defaultHiddenDangerData = [
  { name: '整改中', value: 0 },
  { name: '待验收', value: 0 },
  { name: '已验收', value: 0 }
];

const defaultEquipmentStats = [
  { name: '储罐', value: 0, color: '#1890ff' },
  { name: '仓库', value: 0, color: '#1890ff' },
  { name: '罐区', value: 0, color: '#1890ff' },
  { name: '库区', value: 0, color: '#1890ff' },
  { name: '生产装置', value: 0, color: '#1890ff' }
];

const defaultRealtimePatrol = {
  patrol: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  video: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 }
};

const defaultSpecialJobData = [
  { name: '动火作业', value: 0 },
  { name: '受限空间作业', value: 0 },
  { name: '盲板抽堵作业', value: 0 },
  { name: '断路作业', value: 0 },
  { name: '临时用电作业', value: 0 },
  { name: '动土作业', value: 0 },
  { name: '高处作业', value: 0 },
  { name: '吊装作业', value: 0 }
];

const defaultCompanyInfos = [
  { name: '重大危险源', value: 0 },
  { name: '重点监管危险化工工艺', value: 0 },
  { name: '第三方单位', value: 0 },
  { name: '从业人员', value: 0 },
  { name: '安全工程师', value: 0 },
  { name: '重点监管危险化学品', value: 0 }
];

const defaultEmergencyStats = [
  { name: '应急专家', value: 0 },
  { name: '救援队伍', value: 0 },
  { name: '应急装备', value: 0 },
  { name: '应急预案', value: 0 },
  { name: '应急演练', value: 0 },
  { name: '应急物资', value: 0 }
];

// ======================= 响应式数据 =======================
const riskData = ref<any>({
  targetCount: 0,
  unitCount: 0,
  eventCount: 0,
  measureCount: 0,
  taskCount: 0,
  list: []
});
const equipmentStats = ref<any[]>([]);
const realtimePatrol = ref<any>({
  patrol: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  video: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 }
});
const companyInfos = ref<any[]>([]);
const emergencyStats = ref<any[]>([]);

// Refs for ECharts DOM
const hiddenDangerChartRef = ref<HTMLElement | null>(null);
const specialJobChartRef = ref<HTMLElement | null>(null);
const patrolChartRef = ref<HTMLElement | null>(null);
const videoChartRef = ref<HTMLElement | null>(null);

// ECharts 实例
let hiddenDangerChart: echarts.ECharts | null = null;
let specialJobChart: echarts.ECharts | null = null;
let patrolChart: echarts.ECharts | null = null;
let videoChart: echarts.ECharts | null = null;

// Cesium Map Component Ref
const cesiumMapRef = ref<InstanceType<typeof CesiumMap> | null>(null);
const showMapLabels = ref(true);
const companyGeo = ref<string>('');

// ======================= 图表初始化 =======================
const initHiddenDangerChart = async () => {
  if (!hiddenDangerChartRef.value) return;
  const data = serverData.value?.dangerRectifyingCount !== undefined ? [
    { name: '整改中', value: serverData.value.dangerRectifyingCount || 0 },
    { name: '待验收', value: serverData.value.dangerPendingAcceptCount || 0 },
    { name: '已验收', value: serverData.value.dangerAcceptedCount || 0 }
  ] : defaultHiddenDangerData;

  hiddenDangerChart = echarts.init(hiddenDangerChartRef.value);
  hiddenDangerChart.setOption({
    tooltip: { trigger: 'item' },
    legend: { top: '0%', left: 'center', icon: 'rect', itemWidth: 10, itemHeight: 10 },
    color: ['#ee6666', '#fac858', '#42b983'],
    series: [
      {
        name: '隐患排查',
        type: 'pie',
        radius: ['30%', '48%'],
        center: ['50%', '55%'],
        data: data,
        label: {
          show: true,
          formatter: '{b}\n{c}({d}%)',
          overflow: 'none'
        },
        labelLine: {
          length: 5,
          length2: 5
        }
      }
    ]
  });
};

const initSpecialJobChart = async () => {
  if (!specialJobChartRef.value) return;
  const data = serverData.value?.fireTicketCount !== undefined ? [
    { name: '动火作业', value: serverData.value.fireTicketCount || 0 },
    { name: '受限空间作业', value: serverData.value.spaceTicketCount || 0 },
    { name: '盲板抽堵作业', value: serverData.value.blindTicketCount || 0 },
    { name: '断路作业', value: serverData.value.breakerTicketCount || 0 },
    { name: '临时用电作业', value: serverData.value.electricTicketCount || 0 },
    { name: '动土作业', value: serverData.value.groundTicketCount || 0 },
    { name: '高处作业', value: serverData.value.highTicketCount || 0 },
    { name: '吊装作业', value: serverData.value.liftTicketCount || 0 }
  ] : defaultSpecialJobData;

  specialJobChart = echarts.init(specialJobChartRef.value);
  specialJobChart.setOption({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: '3%', right: '4%', bottom: '3%', top: '5%', containLabel: true },
    xAxis: { type: 'value', splitLine: { show: false }, minInterval: 1 },
    yAxis: { type: 'category', data: data.map((d: any) => d.name), axisTick: { show: false } },
    color: ['#409eff'],
    series: [
      {
        name: '数量',
        type: 'bar',
        barWidth: 6,
        data: data.map((d: any) => d.value),
        itemStyle: { borderRadius: [0, 3, 3, 0] },
        label: { show: true, position: 'right' }
      }
    ]
  });
};

const initPatrolCharts = () => {
  // 1. 巡查环形图
  if (patrolChartRef.value) {
    patrolChart = echarts.init(patrolChartRef.value);
    
    const alarming = realtimePatrol.value.patrol.alarming || 0;
    const alarmEnd = realtimePatrol.value.patrol.alarmEnd || 0;
    const untreated = realtimePatrol.value.patrol.untreated || 0;
    const treated = realtimePatrol.value.patrol.treated || 0;
    const total = realtimePatrol.value.patrol.total || 0;

    // 四态的真实数据总和，用于计算缺口占位
    const sumVal = (alarming + alarmEnd + untreated + treated) || 1;
    // 缺口占据 110 度（整个圆 360 度，马蹄占 250 度）
    const gapVal = sumVal * (110 / 250);

    patrolChart.setOption({
      title: {
        text: '{val|' + total + '}\n{label|点位总数}',
        left: 'center',
        top: '35%',
        textStyle: {
          rich: {
            val: { fontSize: 22, fontWeight: '800', color: '#1890ff', padding: [0, 0, 4, 0] },
            label: { fontSize: 11, color: '#8c8c8c' }
          }
        }
      },
      series: [
        // 1) 最外圈：密集的精密深蓝色科技刻度环（250度马蹄）
        {
          type: 'gauge',
          radius: '98%',
          startAngle: 215,
          endAngle: -35,
          splitNumber: 35, /* 密集刻度 */
          axisLine: { show: false },
          axisTick: {
            show: true,
            lineStyle: {
              color: '#1890ff',
              width: 1
            },
            length: 5,
            splitNumber: 1
          },
          splitLine: {
            show: true,
            length: 7,
            lineStyle: {
              color: '#096dd9',
              width: 1.5
            }
          },
          axisLabel: { show: false },
          pointer: { show: false },
          detail: { show: false }
        },
        // 2) 中间圈：4 态物理比例绝对精准的多彩马蹄环（完美杜绝比例失调）
        {
          type: 'pie',
          radius: ['68%', '82%'],
          center: ['50%', '50%'],
          startAngle: 215,
          avoidLabelOverlap: false,
          label: { show: false },
          silent: false,
          data: [
            { value: alarming, name: '进行中', itemStyle: { color: '#1890ff' } },
            { value: alarmEnd, name: '已结束', itemStyle: { color: '#00d5ff' } },
            { value: untreated, name: '未处理', itemStyle: { color: '#a87afc' } },
            { value: treated, name: '已处理', itemStyle: { color: '#52c41a' } },
            { value: gapVal, name: '__gap__', itemStyle: { color: 'rgba(0, 0, 0, 0)' } }
          ]
        },
        // 3) 最内侧：半透明渐变发光遮罩
        {
          type: 'pie',
          radius: ['0%', '64%'],
          center: ['50%', '50%'],
          silent: true,
          label: { show: false },
          data: [
            {
              value: 100,
              itemStyle: {
                color: {
                  type: 'radial',
                  x: 0.5,
                  y: 0.5,
                  r: 0.5,
                  colorStops: [
                    { offset: 0, color: 'rgba(24, 144, 255, 0)' },
                    { offset: 0.8, color: 'rgba(24, 144, 255, 0.02)' },
                    { offset: 1, color: 'rgba(24, 144, 255, 0.08)' }
                  ]
                }
              }
            }
          ]
        }
      ]
    });
  }

  // 2. 视频环形图
  if (videoChartRef.value) {
    videoChart = echarts.init(videoChartRef.value);
    
    const alarming = realtimePatrol.value.video.alarming || 0;
    const alarmEnd = realtimePatrol.value.video.alarmEnd || 0;
    const untreated = realtimePatrol.value.video.untreated || 0;
    const treated = realtimePatrol.value.video.treated || 0;
    const total = realtimePatrol.value.video.total || 0;

    const sumVal = (alarming + alarmEnd + untreated + treated) || 1;
    const gapVal = sumVal * (110 / 250);

    videoChart.setOption({
      title: {
        text: '{val|' + total + '}\n{label|视频总数}',
        left: 'center',
        top: '35%',
        textStyle: {
          rich: {
            val: { fontSize: 22, fontWeight: '800', color: '#1890ff', padding: [0, 0, 4, 0] },
            label: { fontSize: 11, color: '#8c8c8c' }
          }
        }
      },
      series: [
        // 1) 最外圈：密集的精密深蓝色科技刻度环
        {
          type: 'gauge',
          radius: '98%',
          startAngle: 215,
          endAngle: -35,
          splitNumber: 35,
          axisLine: { show: false },
          axisTick: {
            show: true,
            lineStyle: {
              color: '#1890ff',
              width: 1
            },
            length: 5,
            splitNumber: 1
          },
          splitLine: {
            show: true,
            length: 7,
            lineStyle: {
              color: '#096dd9',
              width: 1.5
            }
          },
          axisLabel: { show: false },
          pointer: { show: false },
          detail: { show: false }
        },
        // 2) 中间圈：4 态物理比例绝对精准的多彩马蹄环（完美杜绝比例失调）
        {
          type: 'pie',
          radius: ['68%', '82%'],
          center: ['50%', '50%'],
          startAngle: 215,
          avoidLabelOverlap: false,
          label: { show: false },
          silent: false,
          data: [
            { value: alarming, name: '进行中', itemStyle: { color: '#1890ff' } },
            { value: alarmEnd, name: '已结束', itemStyle: { color: '#00d5ff' } },
            { value: untreated, name: '未处理', itemStyle: { color: '#a87afc' } },
            { value: treated, name: '已处理', itemStyle: { color: '#52c41a' } },
            { value: gapVal, name: '__gap__', itemStyle: { color: 'rgba(0, 0, 0, 0)' } }
          ]
        },
        // 3) 最内侧：半透明渐变发光遮罩
        {
          type: 'pie',
          radius: ['0%', '64%'],
          center: ['50%', '50%'],
          silent: true,
          label: { show: false },
          data: [
            {
              value: 100,
              itemStyle: {
                color: {
                  type: 'radial',
                  x: 0.5,
                  y: 0.5,
                  r: 0.5,
                  colorStops: [
                    { offset: 0, color: 'rgba(24, 144, 255, 0)' },
                    { offset: 0.8, color: 'rgba(24, 144, 255, 0.02)' },
                    { offset: 1, color: 'rgba(24, 144, 255, 0.08)' }
                  ]
                }
              }
            }
          ]
        }
      ]
    });
  }
};

let resizeTimer: any = null;
const handleResize = () => {
  if (resizeTimer) clearTimeout(resizeTimer);
  resizeTimer = setTimeout(() => {
    hiddenDangerChart?.resize();
    specialJobChart?.resize();
    patrolChart?.resize();
    videoChart?.resize();
  }, 100);
};

const loadAllCompany = async () => {
  try {
    const res = await listAllCompany();
    const data = res.data || [];
    const cur = data[0];
    if (cur) {
      await loadCurrentCompany(cur.id);
    }
  } catch (error) {
    console.error('获取公司列表或当前公司空间地理位置失败', error);
  }
};

const loadCurrentCompany = async (id: string|number) => {
  try {
    const res = await getCompany(id);
    const data = res.data;
    if (data?.geo) {
      companyGeo.value = data.geo;
    }
  } catch (error) {
    console.error('获取当前公司详情空间数据失败', error);
  }
};

// ======================= 生命周期 =======================
onMounted(async () => {
  try {
    const res = await getHomeStatisticsEnt();
    const data = res.data || {};
    console.log('getHomeStatisticsEnt', data);
    serverData.value = data;

    // 1) 风险分析单元
    const riskTotal = (data.majorRiskCount || 0) + (data.largeRiskCount || 0) + (data.generalRiskCount || 0) + (data.lowRiskCount || 0);
    const safePercent = (val: number) => riskTotal > 0 ? Number(((val / riskTotal) * 100).toFixed(1)) : 0;
    riskData.value = {
      targetCount: data.riskObjectCount || 0,
      unitCount: data.riskUnitCount || 0,
      eventCount: data.riskEventCount || 0,
      measureCount: data.riskMeasureCount || 0,
      taskCount: data.riskTaskCount || 0,
      list: [
        { name: '重大风险', value: data.majorRiskCount || 0, percent: safePercent(data.majorRiskCount || 0), color: '#ff4d4f' },
        { name: '较大风险', value: data.largeRiskCount || 0, percent: safePercent(data.largeRiskCount || 0), color: '#fa8c16' },
        { name: '一般风险', value: data.generalRiskCount || 0, percent: safePercent(data.generalRiskCount || 0), color: '#fadb14' },
        { name: '低风险', value: data.lowRiskCount || 0, percent: safePercent(data.lowRiskCount || 0), color: '#1890ff' }
      ]
    };

    // 2) 设施设备统计
    equipmentStats.value = [
      { name: '储罐', value: data.tankCount || 0, unit: '个', color: '#1890ff', icon: new URL('../../assets/images/tank.svg', import.meta.url).href },
      { name: '仓库', value: data.warehouseCount || 0, unit: '个', color: '#2f54eb', icon: new URL('../../assets/images/warehouse.svg', import.meta.url).href },
      { name: '罐区', value: data.tankAreaCount || 0, unit: '个', color: '#722ed1', icon: new URL('../../assets/images/tankArea.svg', import.meta.url).href },
      { name: '库区', value: data.warehouseAreaCount || 0, unit: '个', color: '#13c2c2', icon: new URL('../../assets/images/warehouseArea.svg', import.meta.url).href },
      { name: '生产装置', value: data.productionFacilityCount || 0, unit: '套', color: '#52c41a', icon: new URL('../../assets/images/productionFacility.svg', import.meta.url).href },
      { name: '设备设施', value: data.equipmentRecordCount || 0, unit: '台', color: '#7b88cc', icon: new URL('../../assets/images/equipment.svg', import.meta.url).href }
    ];

    // 3) 点位报警/视频报警与系统巡查
    realtimePatrol.value = {
      patrol: {
        total: data.pointAlarmCount || 0,
        alarming: data.pointAlarmingCount || 0,
        alarmEnd: data.pointAlarmEndCount || 0,
        untreated: data.pointAlarmUntreatedCount || 0,
        treated: data.pointAlarmTreatedCount || 0
      },
      video: {
        total: data.videoAlarmCount || 0,
        alarming: data.videoAlarmingCount || 0,
        alarmEnd: data.videoAlarmEndCount || 0,
        untreated: data.videoAlarmUntreatedCount || 0,
        treated: data.videoAlarmTreatedCount || 0
      }
    };

    // 4) 基础信息统计
    companyInfos.value = [
      { name: '重大危险源', value: data.dangerSourceCount || 0 },
      { name: '重点监管危险化工工艺', value: data.keyProcessCount || 0 },
      { name: '第三方单位', value: data.thirdUnitCount || 0 },
      { name: '从业人员', value: data.personCount || 0 },
      { name: '安全工程师', value: data.securityEngineerCount || 0 },
      { name: '重点监管危险化学品', value: data.keyChemicalCount || 0 }
    ];

    // 5) 应急资源统计
    emergencyStats.value = [
      { name: '应急专家', value: data.expertCount || 0 },
      { name: '救援队伍', value: data.rescueTeamCount || 0 },
      { name: '应急装备', value: data.emergencyEquipCount || 0 },
      { name: '应急预案', value: data.planCount || 0 },
      { name: '应急演练', value: data.drillCount || 0 },
      { name: '应急物资', value: data.materialCount || 0 }
    ];
  } catch (error) {
    console.error('加载大屏数据失败，启动兜底数据', error);
    riskData.value = defaultRiskData;
    equipmentStats.value = defaultEquipmentStats;
    realtimePatrol.value = defaultRealtimePatrol;
    companyInfos.value = defaultCompanyInfos;
    emergencyStats.value = defaultEmergencyStats;
  }

  await nextTick();
  // 初始化图表和地图
  initHiddenDangerChart();
  initSpecialJobChart();
  initPatrolCharts();
  loadAllCompany()

  window.addEventListener('resize', handleResize);
});

onUnmounted(() => {
  if (resizeTimer) {
    clearTimeout(resizeTimer);
  }
  hiddenDangerChart?.dispose();
  specialJobChart?.dispose();
  patrolChart?.dispose();
  videoChart?.dispose();
  window.removeEventListener('resize', handleResize);
});
</script>

<style lang="scss" scoped>
.full-height {
  height: 100%;
}

.side-col {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.center-col {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.panel-card {
  border: none;
  border-radius: 6px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  flex: 1;
  display: flex;
  flex-direction: column;
  
  :deep(.el-card__body) {
    padding: 15px;
    flex: 1;
    display: flex;
    flex-direction: column;
  }
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;

  .title-wrap {
    display: flex;
    align-items: center;
    .bar {
      display: inline-block;
      width: 4px;
      height: 16px;
      background-color: #409eff;
      margin-right: 8px;
      border-radius: 2px;
    }
    .title {
      font-weight: bold;
      color: #333;
      font-size: 15px;
    }
  }

  .more {
    font-size: 12px;
    color: #909399;
    cursor: pointer;
    &:hover { color: #409eff; }
  }
}

// 统一的蓝色装饰条标题
.panel-header-new {
  display: flex;
  align-items: center;
  margin-bottom: 14px;
  position: relative;

  .bar-blue {
    width: 4px;
    height: 15px;
    background: linear-gradient(180deg, #1890ff, #40a9ff);
    border-radius: 2px;
    margin-right: 8px;
  }

  .title {
    font-size: 15px;
    font-weight: 600;
    color: #262626;
  }

  .all-comp-tag {
    margin-left: auto;
    font-size: 11px;
    background: #e6f7ff;
    color: #1890ff;
    padding: 2px 8px;
    border-radius: 10px;
    font-weight: 500;
  }
}

.chart-container {
  width: 100%;
  min-height: 220px;
  flex: 1;
}

.company-info-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
  
  .company-item {
    background: #f0f7ff;
    padding: 10px 5px;
    border-radius: 6px;
    text-align: center;
    .comp-title { font-size: 12px; color: #666; margin-bottom: 5px; }
    .comp-val { font-size: 18px; font-weight: bold; color: #409eff; }
  }
}

.emergency-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
  
  .emergency-item {
    text-align: center;
    padding: 8px 0;
    .em-title { font-size: 12px; color: #666; margin-bottom: 5px; }
    .em-val { font-size: 18px; font-weight: bold; color: #67c23a; }
  }
}

.map-wrapper {
  position: relative;
  height: 520px;
  flex: none;
  padding: 0 !important;
  overflow: hidden;

  .cesium-container {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    overflow: hidden;
    
    :deep(canvas) {
      display: block;
      width: 100% !important;
      height: 100% !important;
    }

    :deep(.cesium-viewer-bottom) {
      display: none !important;
    }
  }

  .map-toolbar {
    position: absolute;
    bottom: 20px;
    left: 50%;
    transform: translateX(-50%);
    display: flex;
    align-items: center;
    gap: 10px;
    background: rgba(255,255,255,0.8);
    padding: 8px 15px;
    border-radius: 30px;
    box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  }
}

.bottom-cards {
  display: flex;
  flex: 1;

  .el-col {
    display: flex;
    flex-direction: column;
  }
}

/* 1. 设备设施统计 */
.eq-stat-card {
  .equipment-list {
    display: flex;
    flex-direction: column;
    gap: 12px;
    padding-top: 5px;
    justify-content: space-around;
    flex: 1;

    .eq-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      transition: all 0.3s ease;

      .eq-left {
        display: flex;
        align-items: center;
        gap: 12px;

        .eq-icon-circle {
          width: 32px;
          height: 32px;
          border-radius: 8px;
          background: rgba(24, 144, 255, 0.1);
          color: #1890ff;
          display: flex;
          align-items: center;
          justify-content: center;
          font-weight: bold;
        }

        .eq-name {
          font-size: 13px;
          color: #595959;
          font-weight: 500;
        }
      }

      .eq-right {
        display: flex;
        align-items: baseline;
        gap: 4px;

        .eq-num {
          font-size: 20px;
          font-weight: bold;
        }

        .eq-unit {
          font-size: 11px;
          color: #8c8c8c;
        }
      }
    }
  }
}

/* 2. 实时系统巡查 */
.patrol-card {
  .patrol-main-content {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 10px 0;
  }

  .all-comp-tag-new {
    margin-left: auto;
    font-size: 13px;
    color: #333333;
    font-weight: 500;
    
    .val {
      font-size: 16px;
      font-weight: bold;
      color: #1890ff;
    }
  }

  .patrol-charts-container-new {
    display: flex;
    justify-content: space-around;
    align-items: center;
    width: 100%;
    .patrol-center-divider-new {
      width: 1px;
      height: 140px;
      background: linear-gradient(to bottom, rgba(24, 144, 255, 0) 0%, rgba(24, 144, 255, 0.15) 30%, rgba(24, 144, 255, 0.15) 70%, rgba(24, 144, 255, 0) 100%);
      flex-shrink: 0;
    }

    .patrol-chart-item-new {
      display: flex;
      flex-direction: column;
      align-items: center;
      width: 48%;

      .patrol-chart-dom-new {
        width: 130px;
        height: 120px;
      }

      .patrol-chart-stats-new {
        display: grid;
        grid-template-columns: repeat(2, 1fr);
        gap: 8px 16px;
        margin-top: 8px;
        width: 100%;
        padding: 0 10px;

        .stat-p-new {
          font-size: 11px;
          color: #8c8c8c;
          line-height: 1.4;
          display: flex;
          align-items: center;
          justify-content: flex-start;
          gap: 5px;
          white-space: nowrap;

          .bullet {
            display: inline-block;
            width: 6px;
            height: 6px;
            border-radius: 50%;
            flex-shrink: 0;

            &.blue { background-color: #00d5ff; }
            &.green { background-color: #52c41a; }
            &.red { background-color: #1890ff; }
            &.gray { background-color: #bfbfbf; }
            &.orange { background-color: #a87afc; }
          }

          .stat-val-new {
            font-size: 13px;
            font-weight: 700;
            color: #262626;
            margin-left: auto;
          }
        }
      }
    }
  }

  .patrol-bottom-row-new {
    display: flex;
    justify-content: space-between;
    gap: 15px;
    margin-top: 15px;
    width: 100%;

    .patrol-bottom-box-new {
      flex: 1;
      display: flex;
      justify-content: space-around;
      align-items: center;
      background: #f4f7fc;
      border-radius: 8px;
      padding: 10px 5px;
      border: 1px dashed rgba(24, 144, 255, 0.15);

      .patrol-sub-item-new {
        display: flex;
        flex-direction: column;
        align-items: center;
        text-align: center;

        .label {
          font-size: 11px;
          color: #595959;
          margin-bottom: 4px;
        }

        .num {
          font-size: 18px;
          font-weight: bold;
          color: #096dd9;
        }
      }
    }
  }
}

/* 3. 风险分析单元样式 */
.risk-card {
  height: 320px !important;
  flex: none !important;
}

.risk-stats-container {
  display: flex;
  flex-direction: column;
  gap: 8px;
  flex: 1;
  justify-content: flex-start;
  padding: 2px 0;

  .risk-summary-row {
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
    gap: 8px;

    .risk-summary-box {
      flex: 1;
      min-width: calc(50% - 30px);
      background: #f5f7fa;
      border-radius: 6px;
      padding: 8px 10px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      border: 1px solid #e8e8e8;

      .label {
        font-size: 12px;
        color: #595959;
        font-weight: 500;
      }

      .val {
        font-size: 18px;
        font-weight: bold;
        
        &.val-green {
          color: #52c41a;
        }
        
        &.val-blue {
          color: #1890ff;
        }

        &.val-orange {
          color: #fa8c16;
        }

        &.val-purple {
          color: #722ed1;
        }

        &.val-cyan {
          color: #13c2c2;
        }
      }
    }
  }

  .risk-circle-row {
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 8px;
    margin-top: 5px;

    .risk-circle-item {
      flex: 1;
      display: flex;
      flex-direction: column;
      align-items: center;
      text-align: center;

      .risk-svg-wrapper {
        position: relative;
        width: 65px;
        height: 60px;
        display: flex;
        align-items: center;
        justify-content: center;

        .risk-svg {
          width: 100%;
          height: 100%;
        }

        .risk-val-num {
          position: absolute;
          font-size: 16px;
          font-weight: bold;
          color: #262626;
          top: 40%;
          transform: translateY(-40%);
        }
      }

      .risk-name-label {
        font-size: 11px;
        color: #8c8c8c;
        margin-top: 2px;
        white-space: nowrap;
      }
    }
  }
}
.eq-icon-mask {
  width: 16px;
  height: 16px;
  background-color: var(--eq-color);
  -webkit-mask-image: var(--eq-icon);
  mask-image: var(--eq-icon);
  -webkit-mask-repeat: no-repeat;
  mask-repeat: no-repeat;
  -webkit-mask-position: center;
  mask-position: center;
  -webkit-mask-size: contain;
  mask-size: contain;
}
</style>
