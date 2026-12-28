<template>
  <div class="bs-card mt-2 online-monitor" v-tilt>
    <div class="bs-title flex justify-between items-center">
      <div class="bs-main-title">在线监控统计</div>
    </div>
    <div class="online-monitor-content">
      <!-- 视频监控统计 -->
      <div class="monitor-section flex items-center justify-between">
        <div class="monitor-gauge-container" style="cursor: pointer;" @click="emit('click-video-list')">
          <div ref="videoGaugeRef" class="gauge-chart"></div>
          <div class="gauge-label">视频在线率</div>
        </div>
        <div class="monitor-stats-container flex-1">
          <!-- 视频总数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-video-list')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">视频总数</span>
              <span class="stat-value font-number">{{ onlineMonitor?.totalVideo || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar">
              <div class="progress-fill" style="width: 100%"></div>
              <div class="progress-glow" style="left: 100%"></div>
            </div>
          </div>
          <!-- 在线数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-video-list')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">在线数</span>
              <span class="stat-value font-number">{{ onlineMonitor?.onlineVideo || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar">
              <div class="progress-fill" :style="{ width: videoPercent + '%' }"></div>
              <div class="progress-glow" :style="{ left: videoPercent + '%' }"></div>
            </div>
          </div>
          <!-- 视频报警数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-video-alarm')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">视频报警数</span>
              <span class="stat-value font-number text-red-glow">{{ onlineMonitor?.videoAlarm || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar alarm-bar">
              <div class="progress-fill alarm-fill" :style="{ width: videoAlarmPercent + '%' }"></div>
              <div class="progress-glow alarm-glow" :style="{ left: videoAlarmPercent + '%' }"></div>
            </div>
          </div>
        </div>
      </div>

      <!-- 传感器监控统计 -->
      <div class="monitor-section flex items-center justify-between mt-4">
        <div class="monitor-gauge-container" style="cursor: pointer;" @click="emit('click-sensor-list')">
          <div ref="sensorGaugeRef" class="gauge-chart"></div>
          <div class="gauge-label">传感器在线率</div>
        </div>
        <div class="monitor-stats-container flex-1">
          <!-- 传感器总数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-sensor-list')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">传感器总数</span>
              <span class="stat-value font-number">{{ onlineMonitor?.totalSensor || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar">
              <div class="progress-fill" style="width: 100%"></div>
              <div class="progress-glow" style="left: 100%"></div>
            </div>
          </div>
          <!-- 在线数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-sensor-list')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">在线数</span>
              <span class="stat-value font-number">{{ onlineMonitor?.onlineSensor || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar">
              <div class="progress-fill" :style="{ width: sensorPercent + '%' }"></div>
              <div class="progress-glow" :style="{ left: sensorPercent + '%' }"></div>
            </div>
          </div>
          <!-- 传感器报警数 -->
          <div class="stat-row" style="cursor: pointer;" @click="emit('click-sensor-alarm')">
            <div class="stat-header flex justify-between">
              <span class="stat-name">传感器报警数</span>
              <span class="stat-value font-number text-red-glow">{{ onlineMonitor?.sensorAlarm || 0 }} <span class="arrow-up">个</span></span>
            </div>
            <div class="stat-progress-bar alarm-bar">
              <div class="progress-fill alarm-fill" :style="{ width: sensorAlarmPercent + '%' }"></div>
              <div class="progress-glow alarm-glow" :style="{ left: sensorAlarmPercent + '%' }"></div>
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

// 🔮 定义 Props 接收在线监控状态数据
const props = defineProps<{
  onlineMonitor: any;
}>();

// 🔮 定义 Emits
const emit = defineEmits<{
  (e: 'click-video-list'): void;
  (e: 'click-video-alarm'): void;
  (e: 'click-sensor-list'): void;
  (e: 'click-sensor-alarm'): void;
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

// ---------------- 在线监控统计计算 ----------------
const videoPercent = computed(() => {
  const data = props.onlineMonitor || {};
  const rate = data.videoOnlineRate;
  if (rate === undefined || rate === null) return 0;
  if (rate > 1) return Number(rate) > 100 ? 100 : Number(rate);
  return Number((rate * 100).toFixed(2));
});

const sensorPercent = computed(() => {
  const data = props.onlineMonitor || {};
  const rate = data.sensorOnlineRate;
  if (rate === undefined || rate === null) return 0;
  if (rate > 1) return Number(rate) > 100 ? 100 : Number(rate);
  return Number((rate * 100).toFixed(2));
});

const videoAlarmPercent = computed(() => {
  const data = props.onlineMonitor || {};
  const total = Number(data.totalVideo) || 0;
  if (!total) return 0;
  const val = Number(data.videoAlarm) || 0;
  return Math.min(100, Math.round((val / total) * 100));
});

const sensorAlarmPercent = computed(() => {
  const data = props.onlineMonitor || {};
  const total = Number(data.totalSensor) || 0;
  if (!total) return 0;
  const val = Number(data.sensorAlarm) || 0;
  return Math.min(100, Math.round((val / total) * 100));
});

const videoGaugeRef = ref<HTMLDivElement | null>(null);
const sensorGaugeRef = ref<HTMLDivElement | null>(null);
const videoGauge = shallowRef<echarts.ECharts | null>(null);
const sensorGauge = shallowRef<echarts.ECharts | null>(null);

const createGaugeOption = (value: number, title: string) => {
  return {
    title: {
      text: '{val|' + value.toFixed(2) + '%}\n{label|' + title + '}',
      x: 'center',
      y: 'center',
      textStyle: {
        rich: {
          val: {
            color: '#00ffff',
            fontSize: 16,
            fontWeight: 'bold',
            lineHeight: 20,
            textShadowColor: 'rgba(0, 255, 255, 0.5)',
            textShadowBlur: 6
          },
          label: {
            color: '#7eb8d4',
            fontSize: 11,
            lineHeight: 16
          }
        }
      }
    },
    series: [
      {
        name: title,
        type: 'pie',
        radius: ['68%', '82%'],
        center: ['50%', '50%'],
        avoidLabelOverlap: false,
        label: { show: false },
        labelLine: { show: false },
        data: [
          {
            value: value,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
                { offset: 0, color: '#096dd9' },
                { offset: 1, color: '#00ffff' }
              ])
            }
          },
          {
            value: 100 - value,
            itemStyle: {
              color: 'rgba(13, 42, 74, 0.4)'
            }
          }
        ]
      }
    ]
  };
};

const initOnlineCharts = () => {
  if (videoGaugeRef.value) {
    if (videoGauge.value) videoGauge.value.dispose();
    videoGauge.value = echarts.init(videoGaugeRef.value);
    videoGauge.value.setOption(createGaugeOption(videoPercent.value, ''));
  }
  if (sensorGaugeRef.value) {
    if (sensorGauge.value) sensorGauge.value.dispose();
    sensorGauge.value = echarts.init(sensorGaugeRef.value);
    sensorGauge.value.setOption(createGaugeOption(sensorPercent.value, ''));
  }
};

// ---------------- 视口缩放自适应重绘 ----------------
const handleResize = () => {
  videoGauge.value?.resize();
  sensorGauge.value?.resize();
};

// ---------------- 侦听 Props 并重新初始化 ----------------
watch(
  () => props.onlineMonitor,
  () => {
    initOnlineCharts();
  },
  { deep: true }
);

onMounted(() => {
  initOnlineCharts();
  window.addEventListener('resize', handleResize);
});

onUnmounted(() => {
  window.removeEventListener('resize', handleResize);
  if (videoGauge.value) {
    videoGauge.value.dispose();
    videoGauge.value = null;
  }
  if (sensorGauge.value) {
    sensorGauge.value.dispose();
    sensorGauge.value = null;
  }
});
</script>
