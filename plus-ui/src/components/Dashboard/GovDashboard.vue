<template>
  <div class="new-dashboard-content">
    <!-- 第一行：企业概览 -->
    <div class="new-overview-section">
      <div class="sec-title-wrap">
        <span class="pulse-dot"></span>
        <span class="sec-title">企业概览</span>
      </div>
      <div class="overview-grid-container">
        <!-- 左侧指标 -->
        <div class="overview-left-stats">
          <div class="stat-num-box comp-total">
            <span class="stat-num">{{ overviewData.totalCompanies }}</span>
            <span class="stat-label">企业总数</span>
          </div>
          <div class="stat-num-box chem-total">
            <span class="stat-num">{{ overviewData.hazardousChemicals }}</span>
            <span class="stat-label">危险化学品</span>
          </div>
          
          <!-- 企业类型统计 -->
          <div class="type-stats-wrapper">
            <div class="type-sub-stats">
              <div class="type-stat-bubble" v-for="t in overviewData.types" :key="t.name">
                <svg v-if="t.name === '化工型'" viewBox="0 0 1024 1024" width="15" height="15" fill="#1890ff" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path d="M836.8 812.8L614.4 368V160h48c17.7 0 32-14.3 32-32s-14.3-32-32-32H361.6c-17.7 0-32 14.3-32 32s14.3 32 32 32h48v208L187.2 812.8C152 883.2 203.2 960 281.6 960h460.8c78.4 0 129.6-76.8 94.4-147.2zM473.6 224h76.8v144h-76.8V224zM302.4 832l144-288h155.2l144 288H302.4z"/>
                </svg>
                <svg v-else-if="t.name === '医药型'" viewBox="0 0 1024 1024" width="15" height="15" fill="#13c2c2" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path d="M512 64C335.3 64 192 207.3 192 384v256c0 176.7 143.3 320 320 320s320-143.3 320-320V384C832 207.3 688.7 64 512 64zm256 576c0 141.4-114.6 256-256 256s-256-114.6-256-256V512h512v128zm0-192H256V384c0-141.4 114.6-256 256-256s256 114.6 256 256v64z"/>
                </svg>
                <svg v-else-if="t.name === '生产型'" viewBox="0 0 1024 1024" width="15" height="15" fill="#fa8c16" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path d="M600 512c0-48.6-39.4-88-88-88s-88 39.4-88 88 39.4 88 88 88 88-39.4 88-88z m356.2-97.6l-82.6-27.4c-9-19-20.2-37-33.4-53.6l42.4-76.4c7.4-13.4 3.8-30.6-8.4-39.6L775 221c-11-8.2-26.6-6.6-35.6 3.6l-57 66.8c-20.2-9-41.6-15.6-63.8-19.4L609.6 190c-2-15-14.8-26-29.8-26H444.2c-15 0-27.8 11-29.8 26l-9 82c-22.2 3.8-43.6 10.4-63.8 19.4l-57-66.8c-9-10.2-24.6-11.8-35.6-3.6L152 217.4c-12.2 9-15.8 26.2-8.4 39.6l42.4 76.4c-13.2 16.6-24.4 34.6-33.4 53.6l-82.6 27.4c-14.6 4.8-24 18.6-24 33.8v97.6c0 15.2 9.4 29 24 33.8l82.6 27.4c9 19 20.2 37 33.4 53.6l-42.4 76.4c-7.4 13.4-3.8 30.6 8.4 39.6l99.2 73.8c11 8.2 26.6 6.6 35.6-3.6l57-66.8c20.2 9 41.6 15.6 63.8 19.4l9 82c2 15 14.8 26 29.8 26h135.8c15 0 27.8-11 29.8-26l9-82c22.2-3.8 43.6-10.4 63.8-19.4l57 66.8c9 10.2 24.6 11.8 35.6 3.6l99.2-73.8c12.2-9 15.8-26.2 8.4-39.6l-42.4-76.4c13.2-16.6 24.4-34.6 33.4-53.6l82.6-27.4c14.6-4.8 24-18.6 24-33.8V448.2c0-15.2-9.4-29-24-33.8zM512 664c-83.8 0-152-68.2-152-152s68.2-152 152-152 152 68.2 152 152-68.2 152-152 152z"/>
                </svg>
                <svg v-else-if="t.name === '经营型'" viewBox="0 0 1024 1024" width="15" height="15" fill="#52c41a" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path m="M924.8 385.6l-78.4-156.8C838.4 212.8 820.8 201.6 800 201.6H224c-20.8 0-38.4 11.2-46.4 27.2L99.2 385.6c-4.8 9.6-7.2 20.8-7.2 32 0 44 36 80 80 80s80-36 80-80V329.6h512v88c0 44 36 80 80 80s80-36 80-80c0-11.2-2.4-22.4-7.2-32zM144 577.6h736c26.4 0 48 21.6 48 48v224c0 26.4-21.6 48-48 48H144c-26.4 0-48-21.6-48-48v-224c0-26.4 21.6-48 48-48z m96 224h128V673.6H240v128z m416 0h128V673.6H656v128z"/>
                </svg>
                <svg v-else-if="t.name === '使用型'" viewBox="0 0 1024 1024" width="15" height="15" fill="#2f54eb" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path d="M896 128H128c-35.3 0-64 28.7-64 64v640c0 35.3 28.7 64 64 64h768c35.3 0 64-28.7 64-64V192c0-35.3-28.7-64-64-64zM320 768H192V640h128v128zm0-192H192V448h128v128zm0-192H192V256h128v128zm512 384H384V640h448v128zm0-192H384V448h448v128zm0-192H384V256h448v128z"/>
                </svg>
                <svg v-else viewBox="0 0 1024 1024" width="15" height="15" fill="#722ed1" style="flex-shrink: 0; transform: translateY(0.5px);">
                  <path d="M243.2 512c0 53.6-43.2 96-96 96s-96-43.2-96-96 43.2-96 96-96 96 43.2 96 96z m364.8 0c0 53.6-43.2 96-96 96s-96-43.2-96-96 43.2-96 96-96 96 43.2 96 96z m364.8 0c0 53.6-43.2 96-96 96s-96-43.2-96-96 43.2-96 96-96 96 43.2 96 96z" />
                </svg>
                <span class="t-name">{{ t.name }}</span>
                <span class="t-val">{{ t.value }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 第二行：当日作业统计 (span=8) + 设备设施统计 (span=8) + 实时系统巡查 (span=8) -->
    <el-row :gutter="10" class="new-dashboard-row row-second">
      <!-- 当日作业统计 -->
      <el-col :span="8">
        <el-card class="new-panel-card">
          <div class="panel-header-new">
            <span class="bar-blue"></span>
            <span class="title">当日作业统计</span>
          </div>
          <div class="daily-jobs-grid">
            <div 
              class="job-item" 
              v-for="job in dailyJobStats" 
              :key="job.name"
               :style="{ background: job.bgColor }"
            >
              <div class="job-icon-wrap">
                <svg-icon :icon-class="job.icon" className="type-icon" />
              </div>
              <div class="job-info">
                <span class="name">{{ job.name }}</span>
                <span class="val">{{ job.value }}</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 设备设施统计 -->
      <el-col :span="8">
        <el-card class="new-panel-card">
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
      <el-col :span="8">
        <el-card class="new-panel-card">
          <div class="panel-header-new">
            <span class="bar-blue"></span>
            <span class="title">实时系统巡查</span>
          </div>
          
          <div class="patrol-charts-container">
            <!-- 巡查仪表盘 -->
            <div class="patrol-chart-item">
              <div class="patrol-chart-dom" ref="patrolChartRef"></div>
              <div class="patrol-chart-stats">
                <div class="stat-p">
                  <span class="bullet red"></span>进行中
                  <span class="stat-val">{{ realtimePatrol.patrol.alarming }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet blue"></span>已结束
                  <span class="stat-val">{{ realtimePatrol.patrol.alarmEnd }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet orange"></span>未处理
                  <span class="stat-val">{{ realtimePatrol.patrol.untreated }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet green"></span>已处理
                  <span class="stat-val">{{ realtimePatrol.patrol.treated }}</span>
                </div>
              </div>
            </div>
            <!-- 中间立体分割线 -->
            <div class="patrol-center-divider"></div>
            <!-- 视频状态环 -->
            <div class="patrol-chart-item">
              <div class="patrol-chart-dom" ref="videoChartRef"></div>
              <div class="patrol-chart-stats">
                <div class="stat-p">
                  <span class="bullet red"></span>进行中
                  <span class="stat-val">{{ realtimePatrol.video.alarming }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet blue"></span>已结束
                  <span class="stat-val">{{ realtimePatrol.video.alarmEnd }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet orange"></span>未处理
                  <span class="stat-val">{{ realtimePatrol.video.untreated }}</span>
                </div>
                <div class="stat-p">
                  <span class="bullet green"></span>已处理
                  <span class="stat-val">{{ realtimePatrol.video.treated }}</span>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 第三行：两重点一重大统计 (span=10) + 企业涉及危化品统计排名滚动 (span=14) -->
    <el-row :gutter="10" class="new-dashboard-row row-third">
      <!-- 两重点一重大 -->
      <el-col :span="10">
        <el-card class="new-panel-card">
          <div class="panel-header-new">
            <span class="bar-blue"></span>
            <span class="title">两重点一重大统计</span>
          </div>
          <div class="major-hazard-container">
            <div class="major-chart-box" ref="majorHazardChartRef"></div>
            <div class="major-legends-wrapper">
              <div class="major-legend-item" v-for="item in majorHazardData" :key="item.name">
                <div class="leg-info-left">
                  <span class="leg-color-indicator" :style="{ backgroundColor: item.color }"></span>
                  <span class="leg-text">{{ item.name }}</span>
                </div>
                <div class="leg-info-right">
                  <span class="leg-number">{{ item.value }}</span>
                  <span class="leg-arrow-btn">&gt;</span>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 企业涉及危化品统计 排名滚动 -->
      <el-col :span="14">
        <el-card class="new-panel-card">
          <div class="panel-header-new">
            <span class="bar-blue"></span>
            <span class="title">企业涉及危化品统计</span>
          </div>
          <div class="chemical-scroll-container">
            <!-- 头部 -->
            <div class="scroll-header">
              <div class="hdr-col col-rank">排名</div>
              <div class="hdr-col col-comp">企业名称</div>
              <div class="hdr-col col-progress">数量分布比例</div>
              <div class="hdr-col col-count">危化品数</div>
            </div>
            <!-- 滚动视口 -->
            <div class="scroll-viewport-box">
              <div 
                :class="{ 'scroll-list-anim': chemicalRanking.length > 5 }" 
                :style="chemicalRanking.length > 5 ? { animationDuration: chemicalRanking.length * 2.5 + 's' } : {}"
              >
                <!-- 仅当条数大于5时循环渲染两次实现无缝衔接，少于5时静态展示单次 -->
                <div 
                  class="scroll-row-item" 
                  v-for="(item, idx) in (chemicalRanking.length > 5 ? [...chemicalRanking, ...chemicalRanking] : chemicalRanking)" 
                  :key="idx"
                >
                  <div class="body-col col-rank">
                    <span class="rank-circle" :class="'rank-' + ((idx % chemicalRanking.length) + 1)">
                      {{ (idx % chemicalRanking.length) + 1 }}
                    </span>
                  </div>
                  <div class="body-col col-comp">{{ item.compName }}</div>
                  <div class="body-col col-progress">
                    <div class="progress-bar-bg">
                      <div 
                        class="progress-bar-fill" 
                        :style="{ 
                          width: (item.count / (maxChemicalCount || 5)) * 100 + '%',
                          background: getProgressColor((idx % chemicalRanking.length) + 1)
                        }"
                      ></div>
                    </div>
                  </div>
                  <div class="body-col col-count">
                    <span class="val-txt" :style="{ color: getProgressColor((idx % chemicalRanking.length) + 1) }">
                      {{ item.count }}
                    </span>
                    <span class="unit-txt">个</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 第四行：园区企业重点监管工艺统计 -->
    <div class="process-section">
      <el-card class="new-panel-card">
        <div class="panel-header-new">
          <span class="bar-blue"></span>
          <span class="title">园区企业重点监管工艺统计</span>
        </div>
        <div class="process-matrix-grid">
          <div 
            class="process-grid-card"
            v-for="p in processStats"
            :key="p.name"
          >
            <div class="process-card-name">{{ p.name }}</div>
            <div class="process-card-val">{{ p.value }}</div>
          </div>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup name="NewDashboard" lang="ts">
import { ref, onMounted, onUnmounted, nextTick } from 'vue';
import * as echarts from 'echarts';
import { getHomeStatisticsGov } from '@/api/dashboard';

// ======================= 大屏静态默认兜底值 =======================
const defaultOverviewData = {
  totalCompanies: 0,
  hazardousChemicals: 0,
  types: [
    { name: '化工型', value: 0 },
    { name: '医药型', value: 0 },
    { name: '生产型', value: 0 },
    { name: '经营型', value: 0 },
    { name: '使用型', value: 0 },
    { name: '其他', value: 0 }
  ],
  operations: [
    { name: '生产', value: 0, icon: 'produce' },
    { name: '使用', value: 0, icon: 'use' },
    { name: '经营', value: 0, icon: 'store' }
  ]
};

const defaultDailyJobStats = [
  { name: '动火作业', value: 0, icon: 'fire' },
  { name: '受限空间作业', value: 0, icon: 'space' },
  { name: '盲板抽堵作业', value: 0, icon: 'blind' },
  { name: '高处作业', value: 0, icon: 'height' },
  { name: '吊装作业', value: 0, icon: 'hoist' },
  { name: '临时用电作业', value: 0, icon: 'electricity' },
  { name: '动土作业', value: 0, icon: 'earth' },
  { name: '断路作业', value: 0, icon: 'road' }
];

const defaultEquipmentStats = [
  { name: '储罐', value: 0, unit: '个', color: '#1890ff', icon: 'chuguan' },
  { name: '仓库', value: 0, unit: '个', color: '#2f54eb', icon: 'cangku' },
  { name: '罐区', value: 0, unit: '个', color: '#722ed1', icon: 'guanqu' },
  { name: '库区', value: 0, unit: '个', color: '#13c2c2', icon: 'kuqu' },
  { name: '生产装置', value: 0, unit: '套', color: '#52c41a', icon: 'zhuangzhi' }
];

const defaultRealtimePatrol = {
  totalCompanies: 0,
  patrol: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  video: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  duty: [
    { name: '应到岗企业', value: 0 },
    { name: '点到岗企业', value: 0 },
    { name: '应视频企业', value: 0 },
    { name: '视频岗企业', value: 0 }
  ]
};

const defaultMajorHazardData = [
  { name: '一级重大危险源', value: 0, color: '#ff4d4f' },
  { name: '二级重大危险源', value: 0, color: '#fa8c16' },
  { name: '三级重大危险源', value: 0, color: '#fadb14' },
  { name: '四级重大危险源', value: 0, color: '#1890ff' },
  { name: '一般危险源', value: 0, color: '#a0b1c5' }
];

const defaultChemicalRanking = [
  { compName: '产品类危险化学品', count: 0 },
  { compName: '原料类危险化学品', count: 0 },
  { compName: '中间产品类危险化学品', count: 0 },
  { compName: '进口危险化学品', count: 0 }
];

const defaultProcessStats = [
  { name: '光气及光气化工艺', value: 0 },
  { name: '电解工艺(氯碱)', value: 0 },
  { name: '氯化工艺', value: 0 },
  { name: '硝化工艺', value: 0 },
  { name: '合成氨工艺', value: 0 },
  { name: '裂化工艺', value: 0 },
  { name: '氟化工艺', value: 0 },
  { name: '加氢工艺', value: 0 },
  { name: '重氮化工艺', value: 0 },
  { name: '氧化工艺', value: 0 },
  { name: '过氧化工艺', value: 0 },
  { name: '胺基化工艺', value: 0 },
  { name: '磺化工艺', value: 0 },
  { name: '聚合工艺', value: 0 },
  { name: '烷基化工艺', value: 0 },
  { name: '新型煤化工工艺', value: 0 },
  { name: '电石生产工艺', value: 0 },
  { name: '偶氮化工艺', value: 0 }
];

// ======================= 3. 响应式数据 =======================
const overviewData = ref<any>({
  totalCompanies: 0,
  hazardousChemicals: 0,
  types: [],
  operations: []
});
const dailyJobStats = ref<any[]>([]);
const equipmentStats = ref<any[]>([]);
const realtimePatrol = ref<any>({
  totalCompanies: 0,
  patrol: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  video: { total: 0, alarming: 0, alarmEnd: 0, untreated: 0, treated: 0 },
  duty: []
});
const majorHazardData = ref<any[]>([]);
const chemicalRanking = ref<any[]>([]);
const maxChemicalCount = ref(5);
const processStats = ref<any[]>([]);

// ECharts Refs (新版)
const patrolChartRef = ref<HTMLElement | null>(null);
const videoChartRef = ref<HTMLElement | null>(null);
const majorHazardChartRef = ref<HTMLElement | null>(null);

// ECharts 实例
let patrolChart: echarts.ECharts | null = null;
let videoChart: echarts.ECharts | null = null;
let majorHazardChart: echarts.ECharts | null = null;

// ======================= 4. 辅助渲染函数 =======================
const getProgressColor = (rank: number) => {
  if (rank === 1) return 'linear-gradient(90deg, #FFE066, #FF9F1C)'; // TOP1 渐变黄橙
  if (rank === 2) return 'linear-gradient(90deg, #D8D8D8, #A9B8C9)'; // TOP2 渐变银灰
  if (rank === 3) return 'linear-gradient(90deg, #E6B585, #B57543)'; // TOP3 渐变古铜/棕
  // 4名起蓝系渐变循环
  const colors = [
    'linear-gradient(90deg, #369DFF, #72BDFF)',
    'linear-gradient(90deg, #72BDFF, #94D0FF)',
    'linear-gradient(90deg, #94D0FF, #B4E0FF)',
    'linear-gradient(90deg, #B4E0FF, #369DFF)'
  ];
  return colors[(rank - 4) % colors.length];
};

// ======================= 5. 图表初始化 =======================
const initNewDashboardCharts = () => {
  // 1. 巡查进度环形图
  if (patrolChartRef.value) {
    if (patrolChart) {
      patrolChart.dispose();
    }
    patrolChart = echarts.init(patrolChartRef.value);
    
    const alarming = realtimePatrol.value.patrol.alarming || 0;
    const alarmEnd = realtimePatrol.value.patrol.alarmEnd || 0;
    const untreated = realtimePatrol.value.patrol.untreated || 0;
    const treated = realtimePatrol.value.patrol.treated || 0;
    const total = realtimePatrol.value.patrol.total || 0;

    // 四态的真实数据总和，用于计算缺口占位
    const sumVal = (alarming + alarmEnd + untreated + treated) || 1;
    // 缺口占据 110 度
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
        // 1) 最外圈：密集的精密深蓝色科技刻度环（完全对应参考图细节）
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

  // 2. 视频状态环形图
  if (videoChartRef.value) {
    if (videoChart) {
      videoChart.dispose();
    }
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

  // 3. 两重点一重大环形图
  if (majorHazardChartRef.value) {
    if (majorHazardChart) {
      majorHazardChart.dispose();
    }
    majorHazardChart = echarts.init(majorHazardChartRef.value);
    majorHazardChart.setOption({
      title: {
        text: '{val|重大危险源}',
        left: 'center',
        top: 'center',
        textStyle: {
          rich: {
            val: { fontSize: 12, fontWeight: 'bold', color: '#595959' }
          }
        }
      },
      tooltip: {
        trigger: 'item',
        formatter: '{b}: {c}个'
      },
      series: [
        {
          type: 'pie',
          radius: ['45%', '70%'],
          center: ['50%', '50%'],
          roseType: 'radius',
          label: { show: false },
          data: majorHazardData.value.map(item => ({
            value: item.value,
            name: item.name,
            itemStyle: { color: item.color }
          }))
        }
      ]
    });
  }
};

const handleResize = () => {
  patrolChart?.resize();
  videoChart?.resize();
  majorHazardChart?.resize();
};

const loadNewDashboardData = async () => {
  try {
    const res = await getHomeStatisticsGov();
    const data = res.data || {};
    
    // 1) 企业概览
    const totalCompanies = (data.companyTypeProduce || 0) + (data.companyTypeBusiness || 0) + (data.companyTypeUse || 0) + (data.companyTypeChemical || 0) + (data.companyTypeMedicine || 0) + (data.companyTypeOther || 0);
    const hazardousChemicals = (data.companyTypeChemical || 0) + (data.companyTypeMedicine || 0);
    overviewData.value = {
      totalCompanies,
      hazardousChemicals,
      types: [
        { name: '化工型', value: data.companyTypeChemical || 0 },
        { name: '医药型', value: data.companyTypeMedicine || 0 },
        { name: '生产型', value: data.companyTypeProduce || 0 },
        { name: '经营型', value: data.companyTypeBusiness || 0 },
        { name: '使用型', value: data.companyTypeUse || 0 },
        { name: '其他', value: data.companyTypeOther || 0 }
      ],
      // operations: [
      //   { name: '生产', value: data.companyTypeProduce || 0, icon: 'produce' },
      //   { name: '使用', value: data.companyTypeUse || 0, icon: 'use' },
      //   { name: '经营', value: data.companyTypeBusiness || 0, icon: 'store' }
      // ]
    };

    // 2) 设备统计
    equipmentStats.value = [
      { name: '储罐', value: data.tankCount || 0, unit: '个', color: '#1890ff', icon: new URL('../../assets/images/tank.svg', import.meta.url).href },
      { name: '仓库', value: data.warehouseCount || 0, unit: '个', color: '#2f54eb', icon: new URL('../../assets/images/warehouse.svg', import.meta.url).href },
      { name: '罐区', value: data.tankAreaCount || 0, unit: '个', color: '#722ed1', icon: new URL('../../assets/images/tankArea.svg', import.meta.url).href },
      { name: '库区', value: data.warehouseAreaCount || 0, unit: '个', color: '#13c2c2', icon: new URL('../../assets/images/warehouseArea.svg', import.meta.url).href },
      { name: '生产装置', value: data.productionFacilityCount || 0, unit: '套', color: '#52c41a', icon: new URL('../../assets/images/productionFacility.svg', import.meta.url).href },
      { name: '设备设施', value: data.equipmentRecordCount || 0, unit: '台', color: '#7b88cc', icon: new URL('../../assets/images/equipment.svg', import.meta.url).href }
    ];

    // 3) 重大危险源统计
    majorHazardData.value = [
      { name: '一级重大危险源', value: data.dangerLevel1 || 0, color: '#ff4d4f' },
      { name: '二级重大危险源', value: data.dangerLevel2 || 0, color: '#fa8c16' },
      { name: '三级重大危险源', value: data.dangerLevel3 || 0, color: '#fadb14' },
      { name: '四级重大危险源', value: data.dangerLevel4 || 0, color: '#1890ff' },
      { name: '一般危险源', value: data.dangerLevel9 || 0, color: '#a0b1c5' }
    ];

    // 4) 当日作业票统计
    dailyJobStats.value = [
      { name: '动火作业', value: data.fireTicketToday || 0, icon: 'fireIcon', bgColor: '#4a90ff' },
      { name: '受限空间作业', value: data.spaceTicketToday || 0, icon: 'spaceIcon', bgColor: '#a87afc' },
      { name: '盲板抽堵作业', value: data.blindTicketToday || 0, icon: 'blindIcon', bgColor: '#4ecdc4' },
      { name: '高处作业', value: data.highTicketToday || 0, icon: 'heightIcon', bgColor: '#1abc9c' },
      { name: '吊装作业', value: data.liftTicketToday || 0, icon: 'liftIcon', bgColor: '#9b59b6' },
      { name: '临时用电作业', value: data.electricTicketToday || 0, icon: 'electricIcon', bgColor: '#f5a623' },
      { name: '动土作业', value: data.groundTicketToday || 0, icon: 'digIcon', bgColor: '#7b88cc' },
      { name: '断路作业', value: data.breakerTicketToday || 0, icon: 'roadIcon', bgColor: '#e07a5f' }
    ];

    // 5) 企业涉及危化品统计 (基于后端 tenantChemicalStats 真实数据源渲染)
    const rawStats = data.tenantChemicalStats || [];
    chemicalRanking.value = rawStats.map((item: any) => ({
      compName: item.companyName || '',
      count: item.count || 0
    }));
    const counts = chemicalRanking.value.map(x => x.count);
    maxChemicalCount.value = counts.length > 0 ? Math.max(...counts, 5) : 5;

    // 6) 危险工艺统计
    processStats.value = [
      { name: '光气及光气化工艺', value: data.processType1 || 0 },
      { name: '电解工艺(氯碱)', value: data.processType2 || 0 },
      { name: '氯化工艺', value: data.processType3 || 0 },
      { name: '硝化工艺', value: data.processType4 || 0 },
      { name: '合成氨工艺', value: data.processType5 || 0 },
      { name: '裂化工艺', value: data.processType6 || 0 },
      { name: '氟化工艺', value: data.processType7 || 0 },
      { name: '加氢工艺', value: data.processType8 || 0 },
      { name: '重氮化工艺', value: data.processType9 || 0 },
      { name: '氧化工艺', value: data.processType10 || 0 },
      { name: '过氧化工艺', value: data.processType11 || 0 },
      { name: '胺基化工艺', value: data.processType12 || 0 },
      { name: '磺化工艺', value: data.processType13 || 0 },
      { name: '聚合工艺', value: data.processType14 || 0 },
      { name: '烷基化工艺', value: data.processType15 || 0 },
      { name: '新型煤化工工艺', value: data.processType16 || 0 },
      { name: '电石生产工艺', value: data.processType17 || 0 },
      { name: '偶氮化工艺', value: data.processType18 || 0 }
    ];

    // 7) 报警与视频监控
    const defaultPatrol = JSON.parse(JSON.stringify(defaultRealtimePatrol));
    defaultPatrol.patrol = {
      total: data.pointAlarmCount || 0,
      alarming: data.pointAlarmingCount || 0,
      alarmEnd: data.pointAlarmEndCount || 0,
      untreated: data.pointAlarmUntreatedCount || 0,
      treated: data.pointAlarmTreatedCount || 0
    };
    defaultPatrol.video = {
      total: data.videoAlarmCount || 0,
      alarming: data.videoAlarmingCount || 0,
      alarmEnd: data.videoAlarmEndCount || 0,
      untreated: data.videoAlarmUntreatedCount || 0,
      treated: data.videoAlarmTreatedCount || 0
    };
    realtimePatrol.value = defaultPatrol;

  } catch (error) {
    console.error('获取政府端（园区）大屏数据失败，启动兜底数据', error);
    overviewData.value = defaultOverviewData;
    dailyJobStats.value = defaultDailyJobStats;
    equipmentStats.value = defaultEquipmentStats;
    realtimePatrol.value = defaultRealtimePatrol;
    majorHazardData.value = defaultMajorHazardData;
    chemicalRanking.value = defaultChemicalRanking;
    maxChemicalCount.value = 5;
    processStats.value = defaultProcessStats;
  }
};

// ======================= 6. 生命周期 =======================
onMounted(async () => {
  // 加载新大屏数据
  await loadNewDashboardData();

  await nextTick();
  initNewDashboardCharts();

  window.addEventListener('resize', handleResize);
});

onUnmounted(() => {
  patrolChart?.dispose();
  videoChart?.dispose();
  majorHazardChart?.dispose();
  window.removeEventListener('resize', handleResize);
});
</script>

<style lang="scss" scoped>
/* 新大屏主容器样式 */
.new-dashboard-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
  width: 100%;

  /* 统一的新版卡片样式 */
  .new-panel-card {
    border: 1px solid rgba(24, 144, 255, 0.08);
    border-radius: 12px;
    background: #ffffff;
    box-shadow: 0 6px 18px -4px rgba(24, 144, 255, 0.04);
    transition: transform 0.3s ease, box-shadow 0.3s ease;
    display: flex;
    flex-direction: column;
    height: 100%;

    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 10px 25px -5px rgba(24, 144, 255, 0.08);
    }

    :deep(.el-card__body) {
      padding: 16px;
      flex: 1;
      display: flex;
      flex-direction: column;
    }
  }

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

  /* 1. 企业概览部分 */
  .new-overview-section {
    background: #ffffff;
    border: 1px solid rgba(24, 144, 255, 0.08);
    border-radius: 12px;
    padding: 16px;
    box-shadow: 0 6px 18px -4px rgba(24, 144, 255, 0.04);

    .sec-title-wrap {
      display: flex;
      align-items: center;
      gap: 8px;
      margin-bottom: 15px;

      .pulse-dot {
        width: 8px;
        height: 8px;
        background-color: #1890ff;
        border-radius: 50%;
        position: relative;

        &::after {
          content: '';
          position: absolute;
          width: 100%;
          height: 100%;
          border-radius: 50%;
          background-color: #1890ff;
          animation: pulse-ring 1.5s cubic-bezier(0.215, 0.61, 0.355, 1) infinite;
        }
      }

      .sec-title {
        font-size: 16px;
        font-weight: 600;
        color: #262626;
      }
    }

    .overview-grid-container {
      display: grid;
      // grid-template-columns: 1.5fr 1fr;
      gap: 15px;
      align-items: center;
    }

    .overview-left-stats {
      display: flex;
      align-items: center;
      gap: 20px;
      background: linear-gradient(90deg, #fafafa, #f0f5ff);
      padding: 12px 20px;
      border-radius: 10px;
      border: 1px dashed rgba(24, 144, 255, 0.15);

      .stat-num-box {
        display: flex;
        flex-direction: column;
        align-items: center;
        min-width: 80px;

        .stat-num {
          font-size: 32px;
          font-weight: 800;
          line-height: 1.1;
        }

        .stat-label {
          font-size: 12px;
          color: #8c8c8c;
          margin-top: 4px;
        }

        &.comp-total .stat-num {
          color: #1890ff;
        }

        &.chem-total .stat-num {
          color: #fa8c16;
        }
      }

      /* 企业类型统计大红字部分 */
      .type-stats-wrapper {
        display: flex;
        align-items: center;
        gap: 20px;
        flex: 1;
        border-left: 1px solid rgba(0, 0, 0, 0.06);
        padding-left: 20px;

        .type-main-title {
          font-size: 24px;
          font-weight: 800;
          background: linear-gradient(135deg, #ff4d4f, #ff7875);
          -webkit-background-clip: text;
          -webkit-text-fill-color: transparent;
          letter-spacing: 1px;
          white-space: nowrap;
        }

        .type-sub-stats {
          display: flex;
          align-items: center;
          justify-content: space-between;
          flex: 1;
          gap: 15px;

          .type-stat-bubble {
            background: #ffffff;
            border: 1px solid rgba(0, 0, 0, 0.05);
            padding: 7px 18px;
            border-radius: 20px;
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            flex: 1;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.03);
            transition: all 0.3s cubic-bezier(0.25, 0.8, 0.25, 1);
            cursor: pointer;

            &:hover {
              transform: translateY(-2px);
              box-shadow: 0 6px 16px rgba(24, 144, 255, 0.08);
              border-color: rgba(24, 144, 255, 0.2);
            }

            .t-name {
              font-size: 13px;
              color: #595959;
              font-weight: 500;
            }

            .t-val {
              font-size: 15px;
              font-weight: 800;
              color: #ff4d4f;
            }
          }
        }
      }
    }

    .overview-right-ops {
      display: grid;
      grid-template-columns: repeat(4, 1fr);
      gap: 10px;

      .op-capsule {
        background: linear-gradient(135deg, #f0f5ff, #e6f7ff);
        border: 1px solid rgba(24, 144, 255, 0.1);
        border-radius: 10px;
        padding: 10px;
        display: flex;
        align-items: center;
        gap: 10px;
        transition: all 0.3s ease;

        &:hover {
          background: linear-gradient(135deg, #e6f7ff, #bae7ff);
          transform: scale(1.02);
        }

        .op-icon-container {
          width: 36px;
          height: 36px;
          border-radius: 8px;
          background: #ffffff;
          display: flex;
          align-items: center;
          justify-content: center;
          color: #1890ff;
          box-shadow: 0 4px 8px rgba(24, 144, 255, 0.1);
        }

        .op-details {
          display: flex;
          flex-direction: column;

          .op-name {
            font-size: 12px;
            color: #595959;
            white-space: nowrap;
          }

          .op-val {
            font-size: 16px;
            font-weight: 700;
            color: #096dd9;
          }
        }
      }
    }
  }

  /* 行通用高度限制，防止无限拉伸 */
  .new-dashboard-row {
    margin-bottom: 0px;
    
    .el-col {
      display: flex;
      flex-direction: column;
    }

    &.row-second {
      .new-panel-card {
        height: 310px;
      }
    }

    &.row-third {
      .new-panel-card {
        height: 280px;
      }

      .scroll-viewport-box {
        max-height: 165px;
      }
    }
  }

  /* 2. 当日作业统计 */
  .daily-jobs-grid {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 8px;
    flex: 1;

    .job-item {
      background: #fafafa;
      border: 1px solid #f0f0f0;
      border-radius: 8px;
      padding: 8px;
      display: flex;
      align-items: center;
      gap: 8px;
      transition: all 0.3s ease;

      .job-icon-wrap {
        width: 28px;
        height: 28px;
        display: flex;
        font-size: 24px;
        align-items: center;
        justify-content: center;
        transition: all 0.3s ease;
      }

      .job-info {
        display: flex;
        flex-direction: column;

        .name {
          font-size: 11px;
          color: #ffffff;
          line-height: 1.2;
        }

        .val {
          font-size: 14px;
          font-weight: 700;
          color: #ffffff;
        }
      }

      /* 活跃作业高亮，科技炫酷 */
      &.active {
        background: #fff1f0;
        border-color: #ffccc7;

        .job-icon-wrap {
          background: #ff4d4f;
          color: #ffffff;
          box-shadow: 0 2px 6px rgba(255, 77, 79, 0.3);
        }

        .job-info {
          .name {
            color: #ff4d4f;
            font-weight: 500;
          }
          .val {
            color: #cf1322;
            font-size: 16px;
          }
        }
      }
    }
  }

  /* 3. 设备设施统计 */
  .equipment-list {
    display: flex;
    flex-direction: column;
    gap: 8px;
    justify-content: space-between;
    flex: 1;

    .eq-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      background: #fafafa;
      border-radius: 8px;
      padding: 8px 12px;
      border: 1px solid #f0f0f0;
      transition: all 0.3s ease;

      &:hover {
        background: #f0f5ff;
        border-color: #d6e4ff;
        transform: translateX(3px);
      }

      .eq-left {
        display: flex;
        align-items: center;
        gap: 12px;

        .eq-icon-circle {
          width: 32px;
          height: 32px;
          border-radius: 50%;
          display: flex;
          align-items: center;
          justify-content: center;
          font-weight: bold;
        }

        .eq-name {
          font-size: 13px;
          color: #262626;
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

  /* 4. 实时系统巡查 */
  .patrol-charts-container {
    display: flex;
    justify-content: space-around;
    align-items: center;
    margin-bottom: 12px;
    .patrol-center-divider {
      width: 1px;
      height: 180px;
      background: linear-gradient(to bottom, rgba(24, 144, 255, 0) 0%, rgba(24, 144, 255, 0.15) 30%, rgba(24, 144, 255, 0.15) 70%, rgba(24, 144, 255, 0) 100%);
      flex-shrink: 0;
    }

    .patrol-chart-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      width: 48%;

      .patrol-chart-dom {
        width: 100%;
        height: 130px;
      }

      .patrol-chart-stats {
        display: grid;
        grid-template-columns: repeat(2, 1fr);
        gap: 8px 16px;
        margin-top: 8px;
        width: 100%;
        padding: 0 16px;

        .stat-p {
          font-size: 11px;
          color: #8c8c8c;
          line-height: 1.4;
          display: flex;
          align-items: center;
          justify-content: flex-start;
          gap: 5px;
          white-space: nowrap;

          .bullet {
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

          .stat-val {
            font-size: 13px;
            font-weight: 700;
            color: #262626;
            margin-left: auto;
          }
        }
      }
    }
  }

  .patrol-bottom-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 6px;
    background: #fafafa;
    padding: 8px;
    border-radius: 8px;
    border: 1px solid #f0f0f0;

    .patrol-grid-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      text-align: center;
      border-right: 1px solid #f0f0f0;

      &:last-child {
        border-right: none;
      }

      .num {
        font-size: 16px;
        font-weight: 700;
        color: #1890ff;
      }

      .label {
        font-size: 10px;
        color: #8c8c8c;
        margin-top: 2px;
        transform: scale(0.9);
      }
    }
  }

  /* 5. 两重点一重大 */
  .major-hazard-container {
    display: flex;
    align-items: center;
    justify-content: space-between;
    flex: 1;

    .major-chart-box {
      width: 50%;
      height: 190px;
    }

    .major-legends-wrapper {
      width: 48%;
      display: flex;
      flex-direction: column;
      gap: 6px;

      .major-legend-item {
        display: flex;
        align-items: center;
        justify-content: space-between;
        background: #fafafa;
        border: 1px solid #f0f0f0;
        border-radius: 6px;
        padding: 6px 10px;
        transition: all 0.3s ease;
        cursor: pointer;

        &:hover {
          background: #e6f7ff;
          border-color: #bae7ff;
          transform: translateX(4px);

          .leg-arrow-btn {
            color: #1890ff;
            transform: translateX(2px);
          }
        }

        .leg-info-left {
          display: flex;
          align-items: center;
          gap: 8px;

          .leg-color-indicator {
            width: 8px;
            height: 8px;
            border-radius: 50%;
          }

          .leg-text {
            font-size: 12px;
            color: #595959;
            font-weight: 500;
          }
        }

        .leg-info-right {
          display: flex;
          align-items: center;
          gap: 10px;

          .leg-number {
            font-size: 13px;
            font-weight: bold;
            color: #262626;
          }

          .leg-arrow-btn {
            font-size: 11px;
            color: #bfbfbf;
            transition: all 0.3s ease;
          }
        }
      }
    }
  }

  /* 6. 企业涉及危化品统计 排名滚动 */
  .chemical-scroll-container {
    display: flex;
    flex-direction: column;
    height: 190px;
    flex: 1;

    .scroll-header {
      display: flex;
      align-items: center;
      background: #f0f5ff;
      border-radius: 6px;
      padding: 8px;
      margin-bottom: 6px;
      border: 1px solid rgba(24, 144, 255, 0.1);

      .hdr-col {
        font-size: 12px;
        font-weight: 600;
        color: #1f375c;
      }
    }

    .scroll-viewport-box {
      flex: 1;
      overflow: hidden;
      position: relative;
    }

    .scroll-list-anim {
      display: flex;
      flex-direction: column;
      animation: smooth-scroll linear infinite;

      &:hover {
        animation-play-state: paused;
      }
    }

    .scroll-row-item {
      display: flex;
      align-items: center;
      padding: 7px 8px;
      border-bottom: 1px solid #f5f5f5;
      transition: background 0.3s ease;

      &:hover {
        background: #fafafa;
      }

      .body-col {
        display: flex;
        align-items: center;
      }
    }

    /* 统一的列宽占比 */
    .col-rank {
      width: 12%;
      justify-content: center;
    }

    .col-comp {
      width: 30%;
      font-weight: 500;
      color: #262626;
      font-size: 12.5px;
    }

    .col-progress {
      width: 40%;
      padding: 0 10px;

      .progress-bar-bg {
        width: 100%;
        height: 6px;
        background: #f0f0f0;
        border-radius: 3px;
        overflow: hidden;

        .progress-bar-fill {
          height: 100%;
          border-radius: 3px;
          transition: width 0.6s ease;
        }
      }
    }

    .col-count {
      width: 18%;
      justify-content: flex-end;
      gap: 2px;

      .val-txt {
        font-size: 14px;
        font-weight: bold;
      }

      .unit-txt {
        font-size: 10px;
        color: #8c8c8c;
      }
    }

    .rank-circle {
      width: 20px;
      height: 20px;
      border-radius: 50%;
      background: #a0b1c5;
      color: #ffffff;
      font-size: 11px;
      font-weight: bold;
      display: flex;
      align-items: center;
      justify-content: center;
      box-shadow: 0 2px 6px rgba(160, 177, 197, 0.25);

      &.rank-1 {
        background: linear-gradient(135deg, #FFE066, #FF9F1C);
        color: #ffffff;
        box-shadow: 0 2px 6px rgba(255, 159, 28, 0.35);
      }

      &.rank-2 {
        background: linear-gradient(135deg, #D8D8D8, #A9B8C9);
        color: #ffffff;
        box-shadow: 0 2px 6px rgba(169, 184, 201, 0.35);
      }

      &.rank-3 {
        background: linear-gradient(135deg, #E6B585, #B57543);
        color: #ffffff;
        box-shadow: 0 2px 6px rgba(181, 117, 67, 0.35);
      }

      &.rank-4 {
        background: linear-gradient(135deg, #369DFF, #72BDFF);
        color: #ffffff;
        box-shadow: 0 2px 6px rgba(54, 157, 255, 0.35);
      }
    }
  }

  /* 7. 园区企业重点监管工艺统计 */
  .process-section {
    width: 100%;
  }

  .process-matrix-grid {
    display: grid;
    grid-template-columns: repeat(8, 1fr);
    gap: 8px;
    width: 100%;

    .process-grid-card {
      background: #fafafa;
      border: 1px solid #f0f0f0;
      border-radius: 8px;
      padding: 10px 6px;
      text-align: center;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      gap: 4px;
      transition: all 0.3s ease;

      .process-card-name {
        font-size: 11px;
        color: #8c8c8c;
        line-height: 1.25;
        height: 28px;
        display: flex;
        align-items: center;
        justify-content: center;
      }

      .process-card-val {
        font-size: 16px;
        font-weight: bold;
        color: #595959;
      }

      /* 大于0时的呼吸灯高亮效果 */
      &.active {
        background: linear-gradient(135deg, #fff2e8, #ffe7ba);
        border-color: #ffd591;
        box-shadow: 0 4px 10px rgba(250, 140, 22, 0.1);

        .process-card-name {
          color: #d46b08;
          font-weight: 500;
        }

        .process-card-val {
          color: #fa8c16;
          font-size: 18px;
          animation: text-pulse 2s infinite;
        }
      }
    }
  }
}

/* 关键帧动画定义 */
@keyframes smooth-scroll {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
}

@keyframes pulse-ring {
  0% {
    transform: scale(0.33);
    opacity: 1;
  }
  80%, 100% {
    opacity: 0;
    transform: scale(2.5);
  }
}

@keyframes text-pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.08);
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
