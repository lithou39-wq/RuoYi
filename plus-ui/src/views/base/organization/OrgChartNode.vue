<template>
  <div class="org-node flex flex-col items-center relative">
    <!-- 当前节点 -->
    <div class="node-box p-3 rounded-md bg-white shadow-sm relative z-20 transition-colors">
      <div class="flex flex-col items-center justify-center min-w-[120px]">
        <span class="text-sm font-medium text-slate-700">{{ node.label }}</span>
      </div>
    </div>
    <!-- 子节点容器 -->
    <div v-if="node.children && node.children.length > 0" class="children-container flex pt-12 relative">
      <!-- 父节点下出的垂线 -->
      <div class="absolute top-0 left-1/2 -translate-x-1/2 w-0.5 h-12 bg-slate-300"></div>
      <div v-for="(child, index) in node.children" :key="child.id" class="child-wrapper relative px-6">
        <!-- 横线连接逻辑 -->
        <div
          v-if="node.children.length > 1"
          class="absolute top-0 h-0.5 bg-slate-300"
          :class="[
            index === 0 ? 'left-1/2 right-0' : '',
            index === node.children.length - 1 ? 'left-0 right-1/2' : '',
            index > 0 && index < node.children.length - 1 ? 'left-0 right-0' : ''
          ]"
        ></div>
        <!-- 子节点顶上的垂线 -->
        <div class="absolute top-0 left-1/2 -translate-x-1/2 w-0.5 h-6 bg-slate-300"></div>
        <OrgChartNode :node="child" class="pt-6" />
      </div>
    </div>
  </div>
</template>
<script setup name="OrgChartNode" lang="ts">
import { DeptTreeVO } from '@/api/system/dept/types';
defineProps<{
  node: DeptTreeVO;
}>();
</script>
<style scoped lang="scss">
.node-box {
  cursor: pointer;
  min-width: 150px;
  border: 1px solid #94a3b8; // slate-400
  background-color: #eef2f9;
}
.children-container {
  display: flex;
  justify-content: center;
}
.child-wrapper {
  display: flex;
  flex-direction: column;
  align-items: center;
}
// 增加层次感
.org-node {
  &:not(:last-child) {
    margin-right: 20px;
  }
}
</style>