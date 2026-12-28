<template>
  <el-dialog
    v-model="visible"
    :title="`<< 重大危险源(${totalCount}) >>`"
    width="1200px"
    append-to-body
    class="bs-alarm-dialog"
    :before-close="handleClose"
  >
    <!-- 🔮 高科技前端检索栏 -->
    <div class="alarm-filter-bar flex items-center gap-4 mb-5">
      <div class="flex items-center gap-2">
        <span>企业名称:</span>
        <el-select
          v-model="filterCompanyName"
          placeholder="请选择企业名称"
          clearable
          filterable
          style="width: 280px"
        >
          <el-option
            v-for="name in companyNameOptions"
            :key="name"
            :label="name"
            :value="name"
          />
        </el-select>
      </div>
      <!-- 前端即时检索不需要多余请求，点击直接生效 -->
    </div>

    <!-- 🔮 暗色科幻表格 -->
    <el-table v-loading="loading" :data="filteredList" border cell-class-name="font-number">
      <el-table-column label="序号" align="center" width="70">
        <template #default="scope">
          <span class="font-number">{{ scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="企业名称" align="left" prop="companyName" min-width="200" show-overflow-tooltip />
      <el-table-column label="危险源总数" align="center" prop="hazardCount" width="120" />
      <el-table-column label="一级" align="center" width="100" prop="level1" />
      <el-table-column label="二级" align="center" width="100" prop="level2" />
      <el-table-column label="三级" align="center" width="100" prop="level3" />
      <el-table-column label="四级" align="center" width="100" prop="level4" />
      <el-table-column label="涉及报警" align="center" width="120">
        <template #default="scope">
          <span 
            v-if="hasAlarm(scope.row)" 
            class="deal-status-tag is-pending"
          >
            {{ getVal(scope.row, ['involvedAlarm']) }}次报警
          </span>
          <span v-else class="text-gray-500">-</span>
        </template>
      </el-table-column>
    </el-table>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue';
import { getMajorHazardDrillDown } from '@/api/bigscreen/index';

// 🔮 定义 v-model 可见性控制
const props = defineProps<{
  visible: boolean;
}>();

const emit = defineEmits<{
  (e: 'update:visible', val: boolean): void;
}>();

const visible = ref(props.visible);
const loading = ref(false);
const allData = ref<any[]>([]);
const filterCompanyName = ref('');

// 🔮 智能容错属性匹配
const getVal = (row: any, keys: string[]) => {
  for (const k of keys) {
    if (row[k] !== undefined && row[k] !== null) return row[k];
  }
  return 0;
};

// 🔮 判断是否涉及报警
const hasAlarm = (row: any) => {
  const val = getVal(row, ['involvedAlarm']);
  return Number(val) > 0;
};

// 🔮 从接口总数据中提取排重后的企业名称选项
const companyNameOptions = computed(() => {
  const names = allData.value.map(item => item.companyName).filter(Boolean);
  return Array.from(new Set(names));
});

// 🔮 计算总数 (所有企业的 allData 中所有数据选项 hazardCount 的和)
const totalCount = computed(() => {
  return allData.value.reduce((acc, cur) => acc + (Number(cur.hazardCount) || 0), 0);
});

// 🔮 前端高度自治的企业名称实时联动过滤
const filteredList = computed(() => {
  const list = allData.value || [];
  if (!filterCompanyName.value) return list;
  return list.filter(item => item.companyName === filterCompanyName.value);
});

// 🔮 接口统一拉取
const getList = async () => {
  loading.value = true;
  try {
    const res = await getMajorHazardDrillDown();
    allData.value = res?.data || [];
  } catch (e) {
    console.error('获取重大危险源下探数据失败：', e);
  } finally {
    loading.value = false;
  }
};

const handleClose = () => {
  emit('update:visible', false);
};

// 🔮 监听可见性同步
watch(
  () => props.visible,
  (newVal) => {
    visible.value = newVal;
    if (newVal) {
      filterCompanyName.value = '';
      getList();
    }
  }
);

watch(
  () => visible.value,
  (newVal) => {
    emit('update:visible', newVal);
  }
);
</script>
