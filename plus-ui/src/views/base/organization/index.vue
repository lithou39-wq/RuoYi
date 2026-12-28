<template>
  <div class="org-container p-4 overflow-hidden h-full flex flex-col bg-[#f0f2f5]">
    <div class="org-header mb-4 flex justify-between items-center bg-white p-4 rounded-xl shadow-sm border border-gray-100">
      <div class="flex items-center gap-3">
        <el-icon class="text-2xl text-primary"><OfficeBuilding /></el-icon>
        <h2 class="text-xl font-bold bg-gradient-to-r from-primary to-blue-600 bg-clip-text text-transparent">组织架构图</h2>
      </div>
      <div class="flex gap-2">
        <el-button type="primary" plain icon="Refresh" @click="getTreeData">刷新数据</el-button>
        <el-button-group>
          <el-button icon="Minus" @click="handleZoom(-0.1)" />
          <el-button icon="Plus" @click="handleZoom(0.1)" />
          <el-button icon="FullScreen" @click="resetView">原版大小</el-button>
        </el-button-group>
      </div>
    </div>
    <div
      class="org-chart-viewport flex-1 rounded-2xl bg-white shadow-inner relative overflow-hidden cursor-grab active:cursor-grabbing border border-gray-100"
      @mousedown="startDrag"
      @mousemove="onDrag"
      @mouseup="stopDrag"
      @mouseleave="stopDrag"
      @wheel.prevent="handleWheel"
    >
      <div
        class="org-chart-wrapper absolute p-20"
        ref="chartWrapper"
        :style="{ transform: `scale(${zoomLevel}) translate(${offset.x}px, ${offset.y}px)`, transformOrigin: '0 0' }"
      >
        <div class="org-tree-root">
          <OrgChartNode v-for="node in treeData" :key="node.id" :node="node" />
        </div>
      </div>
    </div>
  </div>
</template>
<script setup name="Organization" lang="ts">
import { deptTreeSelect } from '@/api/system/post/index';
import { DeptTreeVO } from '@/api/system/dept/types';
import OrgChartNode from './OrgChartNode.vue';
import { OfficeBuilding, Refresh, Plus, Minus, FullScreen } from '@element-plus/icons-vue';
const { proxy } = getCurrentInstance() as any;
const treeData = ref<DeptTreeVO[]>([]);
const zoomLevel = ref(1);
const offset = reactive({ x: 0, y: 0 });
const isDragging = ref(false);
const lastMousePos = reactive({ x: 0, y: 0 });
const chartWrapper = ref<HTMLElement | null>(null);
/** 获取组织架构数据 */
const getTreeData = async () => {
  const res = await deptTreeSelect();
  treeData.value = res.data;
  // 给一个初始位置
  nextTick(() => {
    centerChart();
  });
};
/** 缩放处理 */
const handleZoom = (delta: number) => {
  const newZoom = zoomLevel.value + delta;
  zoomLevel.value = Math.max(0.2, Math.min(2, newZoom));
};
/** 鼠标滚轮缩放 */
const handleWheel = (e: WheelEvent) => {
  const delta = e.deltaY > 0 ? -0.05 : 0.05;
  handleZoom(delta);
};
/** 拖拽处理 */
const startDrag = (e: MouseEvent) => {
  isDragging.value = true;
  lastMousePos.x = e.clientX;
  lastMousePos.y = e.clientY;
};
const onDrag = (e: MouseEvent) => {
  if (!isDragging.value) return;
  const dx = e.clientX - lastMousePos.x;
  const dy = e.clientY - lastMousePos.y;
  offset.x += dx / zoomLevel.value;
  offset.y += dy / zoomLevel.value;
  lastMousePos.x = e.clientX;
  lastMousePos.y = e.clientY;
};
const stopDrag = () => {
  isDragging.value = false;
};
/** 居中展示 */
const centerChart = () => {
  if (!chartWrapper.value) return;
  const viewport = chartWrapper.value.parentElement;
  if (!viewport) return;
  const vWidth = viewport.clientWidth;
  const vHeight = viewport.clientHeight;
  const cWidth = chartWrapper.value.scrollWidth;
  offset.x = (vWidth / 2 - cWidth / 2) / zoomLevel.value;
  offset.y = 50;
};
const resetView = () => {
  zoomLevel.value = 1;
  centerChart();
};
onMounted(() => {
  getTreeData();
});
</script>
<style scoped lang="scss">
.org-container {
  height: calc(100vh - 120px);
}
.org-chart-viewport {
}
.org-chart-wrapper {
  display: inline-block;
  min-width: 100%;
  transition: transform 0.05s linear;
  will-change: transform;
}
.org-tree-root {
  display: flex;
  justify-content: center;
}
// 按钮组美化
.el-button-group {
  .el-button {
    border-radius: 8px !important;
    margin: 0 2px;
  }
}
</style>