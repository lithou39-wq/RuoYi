<template>
  <div class="bs-card mt-2 compliance-commitment" v-tilt>
    <div class="bs-title flex justify-between items-center">
      <div class="bs-main-title">合规与承诺管理</div>
    </div>
    <div class="compliance-commitment-content flex">
      <!-- 左半部分：安全许可统计 -->
      <div class="compliance-left flex-1 flex flex-col justify-center border-r border-cyan-900/30 pr-2" style="cursor: pointer;" @click="emit('click-permit')">
        <div class="sub-title-bar">安全生产行政许可</div>
        <div class="flex items-center justify-evenly py-2">
          <div ref="safetyPermitChartRef" class="mini-chart-box"></div>
          <ul class="mini-legend-list flex-1">
            <li v-for="item in formattedSafetyPermit" :key="item.name" class="mini-legend-item flex items-center justify-between" :style="{ '--color': item.color }">
              <span class="dot-indicator" :style="{ background: item.color }"></span>
              <span class="legend-text ellipsis" :title="item.name">{{ item.name.replace('危险化学品安全', '').replace('危险化学品', '') }}</span>
              <span class="legend-val font-number" :style="{ color: item.color }">{{ item.value }}</span>
            </li>
          </ul>
        </div>
      </div>
      <!-- 右半部分：承诺公告 -->
      <div class="compliance-right flex-1 flex flex-col justify-center pl-4" style="cursor: pointer;" @click="emit('click-promise')">
        <div class="sub-title-bar">企业承诺公告</div>
        <div class="flex items-center justify-evenly py-2 pr-2">
          <div ref="promiseChartRef" class="mini-chart-box"></div>
          <div class="promise-mini-stat flex flex-col gap-2">
            <div class="stat-item flex items-center justify-between gap-3">
              <span class="dot promised-dot"></span>
              <span class="label">已承诺</span>
              <span class="value promised-val font-number">{{ promiseStat?.promisedCount ?? 0 }}</span>
            </div>
            <div class="stat-item flex items-center justify-between gap-3">
              <span class="dot unpromised-dot"></span>
              <span class="label">未承诺</span>
              <span class="value unpromised-val font-number">{{ promiseStat?.unpromisedCount ?? 0 }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, onUnmounted, shallowRef } from 'vue';
import * as echarts from 'echarts';

// 🔮 定义 Props 接收所需流动状态数据
const props = defineProps<{
  safetyPermit: any;
  promiseStat: any;
}>();

// 🔮 定义 Emits 派发事件向上级大屏汇报
const emit = defineEmits<{
  (e: 'click-permit'): void;
  (e: 'click-promise'): void;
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

// ---------------- 安全生产行政许可统计配置 ----------------
const PERMIT_TYPES = [
  { key: '生产', name: '危险化学品安全生产许可证', color: '#00e575', lightColor: 'rgba(0, 229, 117, 0.1)' },
  { key: '经营', name: '危险化学品安全经营许可证', color: '#00d5ff', lightColor: 'rgba(0, 213, 255, 0.1)' },
  { key: '使用', name: '危险化学品使用许可证', color: '#fa8c16', lightColor: 'rgba(250, 140, 22, 0.1)' }
];

const formattedSafetyPermit = computed(() => {
  const data = props.safetyPermit || [];
  return PERMIT_TYPES.map(type => {
    const matched = data?.items?.find((item: any) => 
      item.name?.includes(type.key) || 
      item.dictValue?.includes(type.key)
    );
    return {
      name: type.name,
      value: matched ? (Number(matched.value) || 0) : 0,
      color: type.color,
      lightColor: type.lightColor
    };
  });
});

const totalPermitCount = computed(() => {
  return props.safetyPermit?.total || 0;
});

const safetyPermitChartRef = ref<HTMLDivElement | null>(null);
const permitChart = shallowRef<echarts.ECharts | null>(null);

const initPermitChart = () => {
  if (!safetyPermitChartRef.value) return;
  if (permitChart.value) {
    permitChart.value.dispose();
  }
  permitChart.value = echarts.init(safetyPermitChartRef.value);
  
  const chartData = formattedSafetyPermit.value.map(item => ({
    name: item.name,
    value: item.value,
    itemStyle: { color: item.color }
  }));
  
  const total = totalPermitCount.value;

  const option = {
    title: {
      text: '{val|' + total + '}\n{label|总数}',
      x: 'center',
      y: 'center',
      textStyle: {
        rich: {
          val: {
            color: '#ffffff',
            fontSize: 16,
            fontWeight: 'bold',
            lineHeight: 20
          },
          label: {
            color: '#7eb8d4',
            fontSize: 10,
            lineHeight: 14
          }
        }
      }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c}个'
    },
    series: [
      {
        name: '行政许可',
        type: 'pie',
        radius: ['58%', '78%'],
        center: ['50%', '50%'],
        avoidLabelOverlap: false,
        label: { show: false },
        labelLine: { show: false },
        data: chartData
      }
    ]
  };

  permitChart.value.setOption(option);
};

// ---------------- 承诺公告统计配置 ----------------
const promiseChartRef = ref<HTMLDivElement | null>(null);
const promiseChart = shallowRef<echarts.ECharts | null>(null);

const initPromiseChart = () => {
  if (!promiseChartRef.value) return;
  if (promiseChart.value) {
    promiseChart.value.dispose();
  }
  promiseChart.value = echarts.init(promiseChartRef.value);

  const promised = props.promiseStat?.promisedCount ?? 0;
  const unpromised = props.promiseStat?.unpromisedCount ?? 0;
  const total = props.promiseStat?.totalCompany ?? (promised + unpromised);

  const chartData = [
    { name: '已承诺', value: promised, itemStyle: { color: '#0099ff' } },
    { name: '未承诺', value: unpromised, itemStyle: { color: '#ff6600' } }
  ];

  const option = {
    title: {
      text: '{val|' + total + '}\n{label|企业}',
      x: 'center',
      y: 'center',
      textStyle: {
        rich: {
          val: {
            color: '#ffffff',
            fontSize: 16,
            fontWeight: 'bold',
            lineHeight: 20
          },
          label: {
            color: '#7eb8d4',
            fontSize: 10,
            lineHeight: 14
          }
        }
      }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c}个'
    },
    series: [
      {
        name: '承诺公告',
        type: 'pie',
        radius: ['58%', '78%'],
        center: ['50%', '50%'],
        avoidLabelOverlap: false,
        label: { show: false },
        labelLine: { show: false },
        data: chartData
      }
    ]
  };

  promiseChart.value.setOption(option);
};

// ---------------- 视口自适应重绘 ----------------
const handleResize = () => {
  permitChart.value?.resize();
  promiseChart.value?.resize();
};

// ---------------- 侦听 Props 并重新初始化 ----------------
watch(
  () => formattedSafetyPermit.value,
  () => {
    initPermitChart();
  },
  { deep: true }
);

watch(
  () => props.promiseStat,
  () => {
    initPromiseChart();
  },
  { deep: true }
);

onMounted(() => {
  initPermitChart();
  initPromiseChart();
  window.addEventListener('resize', handleResize);
});

onUnmounted(() => {
  window.removeEventListener('resize', handleResize);
  if (permitChart.value) {
    permitChart.value.dispose();
    permitChart.value = null;
  }
  if (promiseChart.value) {
    promiseChart.value.dispose();
    promiseChart.value = null;
  }
});
</script>
