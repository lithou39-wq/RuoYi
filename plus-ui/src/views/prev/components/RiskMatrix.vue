<template>
  <el-popover placement="top" :width="750" trigger="hover" popper-class="risk-matrix-popover">
    <template #reference>
      <el-icon class="ml-2 cursor-pointer text-blue-500"><QuestionFilled /></el-icon>
    </template>
    <div class="risk-matrix-container">
      <!-- LS 矩阵 -->
      <template v-if="method === 1">
        <div class="matrix-header">安全风险等级（R）判定</div>
        <table class="matrix-table">
          <thead>
            <tr>
              <th class="diagonal-box" width="100">
                <div class="diagonal-line"></div>
                <span class="left-bottom">L \ S</span>
                <span class="right-top">分值</span>
              </th>
              <th v-for="s in [1, 2, 3, 4, 5]" :key="s">{{ s }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="l in [5, 4, 3, 2, 1]" :key="l">
              <td class="row-header">{{ l }}</td>
              <td v-for="s in [1, 2, 3, 4, 5]" :key="s" :class="[getLSLevelClass(l, s), { 'is-active': activeL === l && activeS === s }]">
                {{ getLSLevelName(l, s) }}
              </td>
            </tr>
          </tbody>
        </table>
      </template>
      <!-- LEC 矩阵 -->
      <template v-else-if="method === 2">
        <div class="matrix-header">安全风险等级判定准则（D）及控制措施</div>
        <table class="matrix-table lec-table">
          <thead>
            <tr>
              <th rowspan="2" width="100">L x E x C</th>
              <th colspan="2">安全风险等级</th>
              <th rowspan="2">对应本标准中风险级别</th>
              <th rowspan="2">应采取的管控级别</th>
              <th rowspan="2">实施管控措施</th>
            </tr>
            <tr>
              <th width="70">等级</th>
              <th width="80">安全风险</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in lecRules" :key="item.level" :class="{ 'is-active-row': currentLECLevel === item.level }">
              <td class="text-center">{{ item.range }}</td>
              <td class="text-center">{{ item.levelText }}</td>
              <td class="text-center" :class="item.class">{{ item.riskName }}</td>
              <td class="text-center">{{ item.standard }}</td>
              <td>{{ item.control }}</td>
              <td>{{ item.measure }}</td>
            </tr>
          </tbody>
        </table>
      </template>
    </div>
  </el-popover>
</template>
<script setup lang="ts">
import { computed } from 'vue';
interface Props {
  method: number; // 1: LS, 2: LEC
  activeL?: number;
  activeS?: number;
  activeE?: number;
  activeC?: number;
}
const props = withDefaults(defineProps<Props>(), {
  method: 1
});
// LEC 规则配置
const lecRules = [
  {
    level: 1,
    range: '>320',
    levelText: 'A/1级',
    riskName: '极其危险',
    standard: '重大风险',
    control: '公司（厂）级、车间(部室)级、班组、岗位管控',
    measure: '立即补充管控措施，以期降低风险级别，定期检查、测量及评估',
    class: 'level-extreme'
  },
  {
    level: 2,
    range: '160～319',
    levelText: 'B/2级',
    riskName: '高度危险',
    standard: '较大风险',
    control: '公司（厂）级、车间(部室)级、班组、岗位管控',
    measure: '立即或近期补充管控措施，定期检查、测量及评估',
    class: 'level-high'
  },
  {
    level: 3,
    range: '70～159',
    levelText: 'C/3级',
    riskName: '显著危险',
    standard: '一般风险',
    control: '车间(部室)级、班组、岗位管控',
    measure: '建立目标、建立操作规程，加强培训及沟通',
    class: 'level-significant'
  },
  {
    level: 4,
    range: '<70',
    levelText: 'D/4级',
    riskName: '轻度危险',
    standard: '低风险',
    control: '班组、岗位管控',
    measure: '有条件、有经费时完善管控措施',
    class: 'level-minor'
  }
];
// 计算当前的 LEC 级别
const currentLECLevel = computed(() => {
  if (props.method !== 2 || !props.activeL || !props.activeE || !props.activeC) return null;
  const d = props.activeL * props.activeE * props.activeC;
  if (d > 320) return 1;
  if (d >= 160) return 2;
  if (d >= 70) return 3;
  return 4;
});
/**获取 LS 风险级别名称 (统一 4-重大风险, 1-低风险) */
const getLSLevelName = (l: number, s: number) => {
  if (l === 5) {
    if (s === 1) return '低风险';
    if (s === 2) return '一般风险';
    if (s === 3) return '较大风险';
    return '重大风险';
  }
  if (l === 4) {
    if (s === 1 || s === 2) return '低风险';
    if (s === 3) return '一般风险';
    if (s === 4) return '较大风险';
    return '重大风险';
  }
  if (l === 3) {
    if (s === 1 || s === 2) return '低风险';
    if (s === 3 || s === 4) return '一般风险';
    return '较大风险';
  }
  if (l === 2) {
    if (s === 5) return '一般风险';
    return '低风险';
  }
  return '低风险';
};
const getLSLevelClass = (l: number, s: number) => {
  const name = getLSLevelName(l, s);
  switch (name) {
    case '重大风险':
      return 'level-extreme';
    case '较大风险':
      return 'level-high';
    case '一般风险':
      return 'level-significant';
    case '低风险':
      return 'level-minor';
    default:
      return '';
  }
};
</script>
<style scoped lang="scss">
.risk-matrix-container {
  padding: 12px;
  background-color: #fff;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  .matrix-header {
    font-size: 15px;
    font-weight: 600;
    color: #1d2129;
    margin-bottom: 16px;
    position: relative;
    padding-left: 12px;
    &::before {
      content: '';
      position: absolute;
      left: 0;
      top: 50%;
      transform: translateY(-50%);
      width: 4px;
      height: 14px;
      background: #409eff;
      border-radius: 2px;
    }
  }
}
.matrix-table {
  width: 100%;
  border-collapse: separate;
  border-spacing: 0;
  font-size: 13px;
  table-layout: fixed;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  overflow: hidden;
  th,
  td {
    border-right: 1px solid #ebeef5;
    border-bottom: 1px solid #ebeef5;
    min-height: 36px;
    padding: 6px 8px;
    position: relative;
    line-height: 1.4;
    transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
    &:last-child {
      border-right: none;
    }
  }
  tr:last-child td {
    border-bottom: none;
  }
  thead th {
    background-color: #f8fafc;
    color: #4e5969;
    font-weight: 500;
    text-align: center;
  }
  .text-center {
    text-align: center;
  }
  .text-left {
    text-align: left;
  }
  // 状态颜色优化
  .level-extreme {
    color: #f53f3f;
    font-weight: 600;
  }
  .level-high {
    color: #f77234;
    font-weight: 600;
  }
  .level-significant {
    color: #ff7d00;
    font-weight: 600;
  }
  .level-minor {
    color: #165dff;
    font-weight: 600;
  }
  // LS 激活单元格
  .is-active {
    background-color: #ecf5ff !important;
    color: #409eff !important;
    box-shadow: inset 0 0 0 2px #409eff;
    font-weight: 600;
    z-index: 2;
  }
  // LEC 高亮行
  .is-active-row {
    background-color: #f0f7ff !important;
    td {
      color: #165dff;
      border-top: 1px solid #165dff;
      border-bottom: 1px solid #165dff;
      &:first-child {
        border-left: 2px solid #165dff;
      }
      &.level-extreme,
      &.level-high,
      &.level-significant,
      &.level-minor {
        color: inherit;
      }
    }
  }
  .row-header {
    background-color: #f8fafc;
    font-weight: 600;
    color: #1d2129;
    width: 60px;
  }
  .diagonal-box {
    position: relative;
    overflow: hidden;
    height: 44px;
    background-color: #f8fafc !important;
    .diagonal-line {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background: linear-gradient(to top right, transparent calc(50% - 0.5px), #e5e6eb 50%, transparent calc(50% + 0.5px));
    }
    .left-bottom {
      position: absolute;
      left: 6px;
      bottom: 4px;
      color: #86909c;
      font-size: 11px;
    }
    .right-top {
      position: absolute;
      right: 6px;
      top: 4px;
      color: #86909c;
      font-size: 11px;
    }
  }
}
.lec-table {
  table-layout: auto;
  font-size: 12px;
  th {
    padding: 8px 6px;
  }
  td {
    padding: 8px 6px;
  }
}
.ml-2 {
  margin-left: 8px;
}
.cursor-pointer {
  cursor: pointer;
}
.text-blue-500 {
  color: #409eff;
}
// 移除默认阴影效果，让容器更紧凑
:deep(.risk-matrix-popover) {
  padding: 0 !important;
  border: none !important;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08) !important;
}
</style>