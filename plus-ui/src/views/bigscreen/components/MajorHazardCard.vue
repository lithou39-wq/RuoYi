<template>
  <div class="bs-card major-hazard" v-tilt>
    <div class="bs-title flex justify-between items-center">
      <div class="bs-main-title">两重点一重大</div>
    </div>
    <div class="major-hazard-content" style="cursor: pointer;" @click="majorHazardDialogVisible = true">
      <div class="chart-box flex justify-between items-center">
        <div ref="majorHazardChartRef" class="hazard-chart-box"></div>
        <ul class="hazard-legend-list">
          <li v-for="item in formattedMajorHazard" :key="item.name" class="legend-item" :style="{ '--color': item.color }">
            <span class="legend-name">{{ item.name }}</span>
            <span class="legend-value" :style="{ color: item.color }">{{ item.value }}</span>
          </li>
        </ul>
      </div>
    </div>
    <!-- Tab 导航 -->
    <div class="tab-nav-wrapper">
      <div 
        v-for="tab in tabList" 
        :key="tab.key"
        class="tab-nav-item"
        :class="{ active: activeTab === tab.key }"
        @click="switchTab(tab.key)"
      >
        {{ tab.name }}
      </div>
    </div>

    <!-- Tab 内容 -->
    <div class="tab-content-wrapper">
      <!-- 危险化学品 -->
      <div v-show="activeTab === 'chemical'" class="tab-content">
        <div class="sds-box">
          <div v-for="item in chemicalStatsList" :key="item.name" class="sds-item" :style="{ '--color': item.color }">
            <span class="sds-name">{{ item.name }}</span>
            <span class="sds-value" :style="{ color: item.color }">{{ item.value || 0 }}</span>
          </div>
        </div>
      </div>
      <!-- 监管工艺 -->
      <div v-show="activeTab === 'process'" class="tab-content">
        <div class="key-process-content">
          <div class="responsible-title-bar">
            <span class="title-icon"></span>
            <span class="title-text">涉及工艺</span>
          </div>
          <!-- 科技感表格 -->
          <div class="process-table">
            <div class="process-thead flex">
              <div class="col-seq">序号</div>
              <div class="col-name flex-1">工艺名称</div>
              <div class="col-company">涉及企业</div>
              <div class="col-device">涉及装置</div>
            </div>
            <div ref="scrollContainerRef" class="process-tbody scroll-container" @mouseenter="stopAutoScroll" @mouseleave="startAutoScroll">
              <div v-if="keyProcess && keyProcess.length > 0" class="process-list">
                <div v-for="(item, idx) in keyProcess" :key="idx" class="process-row flex">
                  <div class="col-seq font-number">{{ +idx + 1 }}</div>
                  <div class="col-name flex-1 ellipsis" :title="item.name || ''">
                    {{ item.name || '' }}
                  </div>
                  <div class="col-company font-number text-cyan">
                    {{ item.enterpriseCount || 0 }}
                  </div>
                  <div class="col-device font-number text-cyan">
                    {{ item.equipmentCount || 0 }}
                  </div>
                </div>
              </div>
              <div v-else class="empty-tip">暂无工艺数据</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 包保责任人 -->
      <div v-show="activeTab === 'responsible'" class="tab-content">
        <div class="responsible-person-content">
          <div class="responsible-title-bar">
            <span class="title-icon"></span>
            <span class="title-text">安全包保责任人履职完成率</span>
          </div>
          <div class="responsible-list">
            <div v-for="item in responsiblePersonList" :key="item.key" class="responsible-item">
              <div class="responsible-name">{{ item.name }}</div>
              <div class="responsible-progress-wrapper">
                <el-progress 
                  type="dashboard" 
                  :percentage="item.percentage" 
                  :stroke-width="10"
                  :color="item.color"
                  :width="120"
                >
                  <template #default="{ percentage }">
                    <span class="progress-text">{{ percentage }}%</span>
                  </template>
                </el-progress>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- 🔮 重大危险源前端排重下探列表弹窗 (微服务子闭环) -->
    <MajorHazardListDialog v-model:visible="majorHazardDialogVisible" />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, onUnmounted, shallowRef, nextTick } from 'vue';
import * as echarts from 'echarts';
import { getMajorHazardThreePersonTask } from '@/api/bigscreen/index';
import MajorHazardListDialog from './MajorHazardListDialog.vue';

// 🔮 控制重大危险源下探明细弹窗可见性
const majorHazardDialogVisible = ref(false);

// 🔮 定义 Props 接收外部流动数据
const props = defineProps<{
  majorHazard: any[];
  keyChemicals: any;
  keyProcess: any[];
  riskLevelDict: any[];
}>();

// 🔮 UI-UX-Pro-Max: 至尊级 3D 多轴悬浮倾斜指令 (物理学阻尼回弹，自闭环封装)
const vTilt = {
  mounted(el: HTMLElement) {
    el.style.transformStyle = 'preserve-3d';
    el.style.willChange = 'transform';
    el.style.transition = 'transform 0.5s cubic-bezier(0.075, 0.82, 0.165, 1), box-shadow 0.3s ease';
    
    const handleMove = (e: MouseEvent) => {
      const rect = el.getBoundingClientRect();
      const x = e.clientX - rect.left - rect.width / 2;
      const y = e.clientY - rect.top - rect.height / 2;
      // 限制偏转角度，防过度翻转
      const rx = -(y / rect.height) * 8; 
      const ry = (x / rect.width) * 8;
      el.style.transform = `perspective(1000px) rotateX(${rx}deg) rotateY(${ry}deg) translateY(-5px) scale(1.005)`;
    };
    
    const handleLeave = () => {
      el.style.transform = 'perspective(1000px) rotateX(0deg) rotateY(0deg) translateY(0deg) scale(1)';
    };
    
    el.addEventListener('mousemove', handleMove);
    el.addEventListener('mouseleave', handleLeave);
    
    (el as any)._tiltMove = handleMove;
    (el as any)._tiltLeave = handleLeave;
  },
  unmounted(el: HTMLElement) {
    if ((el as any)._tiltMove) el.removeEventListener('mousemove', (el as any)._tiltMove);
    if ((el as any)._tiltLeave) el.removeEventListener('mouseleave', (el as any)._tiltLeave);
  }
};

// ---------------- Tab 配置与切换 ----------------
const tabList = [
  { key: 'chemical', name: '危险化学品' },
  { key: 'process', name: '监管工艺' },
  { key: 'responsible', name: '包保责任人' }
];
const activeTab = ref('chemical');

const switchTab = (key: string) => {
  activeTab.value = key;
  if (key === 'process') {
    nextTick(() => {
      startAutoScroll();
    });
  } else {
    stopAutoScroll();
  }
};

// ---------------- 重大危险源 ECharts 配置 ----------------
const HAZARD_LEVEL_COLORS: Record<string, string> = {
  '1': '#ff4d4f', // 一级
  '2': '#fa8c16', // 二级
  '3': '#fadb14', // 三级
  '4': '#1890ff', // 四级
};

const getHazardColor = (value: string) => {
  return HAZARD_LEVEL_COLORS[String(value)] || '#00ffff';
};

const formattedMajorHazard = computed(() => {
  const data = props.majorHazard || [];
  const dic = props.riskLevelDict || [];
  
  const sortedDic = [...dic].sort((a: any, b: any) => Number(a.value || 0) - Number(b.value || 0));
  
  return sortedDic.map((type: any) => {
    const matched = data?.find((item: any) => 
      String(item.dictValue) === String(type.value) || 
      item.name?.includes(type.label) || 
      type.label.includes(item.name)
    );
    return {
      name: type.label,
      value: matched ? (Number(matched.value) || 0) : 0,
      color: getHazardColor(type.value)
    };
  });
});

const totalHazardCount = computed(() => {
  return formattedMajorHazard.value.reduce((acc, cur) => acc + cur.value, 0);
});

const majorHazardChartRef = ref<HTMLDivElement | null>(null);
const myChart = shallowRef<echarts.ECharts | null>(null);

const initChart = () => {
  if (!majorHazardChartRef.value) return;
  if (myChart.value) {
    myChart.value.dispose();
  }
  myChart.value = echarts.init(majorHazardChartRef.value);
  
  const chartData = formattedMajorHazard.value.map(item => ({
    name: item.name,
    value: item.value,
    itemStyle: { color: item.color }
  }));
  
  const total = totalHazardCount.value;

  const option = {
    title: {
      text: '{val|' + total + '}\n{label|重大危险源}',
      x: 'center',
      y: 'center',
      textStyle: {
        rich: {
          val: {
            color: '#ffffff',
            fontSize: 24,
            fontWeight: 'bold',
            lineHeight: 30
          },
          label: {
            color: '#7eb8d4',
            fontSize: 11,
            lineHeight: 16
          }
        }
      }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c} ({d}%)'
    },
    series: [
      {
        name: '重大危险源',
        type: 'pie',
        radius: ['60%', '76%'],
        center: ['50%', '50%'],
        avoidLabelOverlap: false,
        label: {
          show: false
        },
        labelLine: {
          show: false
        },
        data: chartData
      }
    ]
  };

  myChart.value.setOption(option);
};

// ---------------- 危险化学品智能匹配 ----------------
const getChemicalValue = (keys: string[]) => {
  const data = props.keyChemicals || {};
  for (const k of keys) {
    if (data[k] !== undefined && data[k] !== null) {
      return data[k];
    }
  }
  const dataKeys = Object.keys(data);
  for (const k of keys) {
    const foundKey = dataKeys.find(dk => dk.toLowerCase() === k.toLowerCase() || dk.toLowerCase().includes(k.toLowerCase()));
    if (foundKey) {
      return data[foundKey];
    }
  }
  return 0;
};

const chemicalStatsList = computed(() => {
  return [
    { name: '危险化学品', keys: ['totalHazardous'], color: '#ff4d4f' },
    { name: '重点监管危化品', keys: ['keyRegulated'], color: '#fa8c16' },
    { name: '涉及企业', keys: ['involvedEnterprises'], color: '#1890ff' },
    { name: '剧毒化学品', keys: ['highlyToxic'], color: '#fadb14' },
    { name: '易制毒化学品', keys: ['precursor'], color: '#13c2c2' },
    { name: '易爆炸化学品', keys: ['explosive'], color: '#722ed1' }
  ].map(item => ({
    name: item.name,
    value: getChemicalValue(item.keys),
    color: item.color
  }));
});

// ---------------- 涉及工艺自动滚动列表 ----------------
const scrollContainerRef = ref<HTMLDivElement | null>(null);
let scrollTimer: any = null;

const startAutoScroll = () => {
  if (scrollTimer) clearInterval(scrollTimer);
  const container = scrollContainerRef.value;
  if (!container) return;
  
  scrollTimer = setInterval(() => {
    if (container.scrollHeight <= container.clientHeight) return;
    
    container.scrollTop += 1;
    if (container.scrollTop >= container.scrollHeight - container.clientHeight - 1) {
      container.scrollTop = 0;
    }
  }, 40);
};

const stopAutoScroll = () => {
  if (scrollTimer) {
    clearInterval(scrollTimer);
    scrollTimer = null;
  }
};

// ---------------- 包保责任人数据 ----------------
const responsiblePersonList = ref([
  { key: 'main', name: '主要负责人', percentage: 0, color: '#00ffff' },
  { key: 'tech', name: '技术负责人', percentage: 0, color: '#1890ff' },
  { key: 'operate', name: '操作负责人', percentage: 0, color: '#ffd700' }
]);

const fetchResponsiblePerson = async () => {
  try {
    const res = await getMajorHazardThreePersonTask();
    const data = res?.data || {};
    responsiblePersonList.value = [
      { key: 'main', name: '主要负责人', percentage: Math.round(Number(data.mainPersonRate ?? 0) * 100), color: '#00ffff' },
      { key: 'tech', name: '技术负责人', percentage: Math.round(Number(data.techPersonRate ?? 0) * 100), color: '#1890ff' },
      { key: 'operate', name: '操作负责人', percentage: Math.round(Number(data.opPersonRate ?? 0) * 100), color: '#ffd700' }
    ];
  } catch (e) {
    console.error('获取包保责任人数据失败：', e);
  }
};

// ---------------- 视口缩放与监听 ----------------
const handleResize = () => {
  myChart.value?.resize();
};

// ---------------- 侦听 Props 并重新初始化 ----------------
watch(
  () => formattedMajorHazard.value,
  () => {
    initChart();
  },
  { deep: true }
);

onMounted(() => {
  initChart();
  fetchResponsiblePerson();
  window.addEventListener('resize', handleResize);
  if (activeTab.value === 'process') {
    nextTick(() => {
      startAutoScroll();
    });
  }
});

onUnmounted(() => {
  stopAutoScroll();
  window.removeEventListener('resize', handleResize);
  if (myChart.value) {
    myChart.value.dispose();
    myChart.value = null;
  }
});
</script>
