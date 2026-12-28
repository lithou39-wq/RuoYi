<template>
  <el-dialog
    v-model="visible"
    title="<< 企业统计 >>"
    width="1200px"
    append-to-body
    class="bs-alarm-dialog"
    :before-close="handleClose"
  >
    <!-- 🔮 科幻大屏检索条 -->
    <div class="alarm-filter-bar flex items-center gap-4 mb-5">
      <div class="flex items-center gap-2">
        <span>企业名称:</span>
        <el-input
          v-model="queryParams.companyName"
          placeholder="请输入企业名称"
          clearable
          style="width: 200px"
          @keyup.enter="handleQuery"
        />
      </div>
      <div class="flex items-center gap-2">
        <span>企业类型:</span>
        <el-select
          v-model="queryParams.companyType"
          placeholder="请选择企业类型"
          clearable
          style="width: 180px"
          @change="handleQuery"
        >
          <el-option
            v-for="dict in base_company_record_company_type_dic"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </div>
      <el-button class="btn-query" type="primary" @click="handleQuery">查询</el-button>
      <el-button class="btn-reset" @click="resetQuery">重置</el-button>
    </div>

    <!-- 🔮 科幻表格渲染 -->
    <el-table v-loading="loading" :data="companyList" border>
      <el-table-column label="序号" align="center" width="70">
        <template #default="scope">
          <span class="font-number">{{ (queryParams.pageNum - 1) * queryParams.pageSize + scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="企业名称" align="left" prop="companyName" min-width="180" show-overflow-tooltip>
        <template #default="scope">
          <span 
            class="text-cyan font-bold ellipsis" 
            style="cursor: pointer; text-decoration: underline;"
            @click="emit('click-company', scope.row)"
          >
            {{ scope.row.companyName || scope.row.tenantId || '--' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="企业编码" align="center" prop="companyCode" width="150" />
      <el-table-column label="企业大类" align="center" prop="companyType" width="130">
        <template #default="scope">
          <dict-tag :options="base_company_record_company_type_dic" :value="scope.row.companyType" />
        </template>
      </el-table-column>
      <el-table-column label="企业风险等级" align="center" prop="riskLevel">
        <template #default="scope">
          <dict-tag :options="base_company_record_risk_level_dic" :value="scope.row.riskLevel" />
        </template>
      </el-table-column>
      <el-table-column label="联系人" align="center" prop="leaderPersonName" width="120" />
      <el-table-column label="联系电话" align="center" prop="leaderPersonTel" width="150" />
    </el-table>

    <!-- 🔮 高科技暗蓝色分页器 -->
    <div class="pagination-container flex justify-end">
      <el-pagination
        v-show="total > 0"
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :page-sizes="[10, 20, 30, 50]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="getList"
        @current-change="getList"
      />
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch, getCurrentInstance, toRefs } from 'vue';
import { listCompany } from '@/api/base/company/index';

// 🔮 定义 v-model 通信控制可见性
const props = defineProps<{
  visible: boolean;
}>();

const emit = defineEmits<{
  (e: 'update:visible', val: boolean): void;
  (e: 'click-company', row: any): void;
}>();

// 🔮 获取全局字典代理，高内聚自主控制
const { proxy } = getCurrentInstance() as any;
const { 
  base_company_record_company_type_dic,
  base_company_record_risk_level_dic
} = toRefs(proxy.useDict(
  'base_company_record_company_type_dic',
  'base_company_record_risk_level_dic'
));

// 🔮 响应式状态定义
const visible = ref(props.visible);
const loading = ref(false);
const companyList = ref<any[]>([]);
const total = ref(0);

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  companyName: undefined,
  companyType: undefined
});

// 🔮 映射风险分类样式类
const getRiskClass = (level: string | number) => {
  const lv = String(level);
  if (lv === '1') return 'is-pending';  // 红（借用处理中报警的红色标签）
  if (lv === '2') return 'is-orange';   // 橙
  if (lv === '3') return 'is-yellow';   // 黄
  return 'is-handled';                  // 蓝/正常（借用已处理标签）
};

// 🔮 映射风险文本
const getRiskText = (level: string | number) => {
  const lv = String(level);
  if (lv === '1') return '红色风险';
  if (lv === '2') return '橙色风险';
  if (lv === '3') return '黄色风险';
  if (lv === '4') return '蓝色风险';
  return '未评定';
};

// 🔮 获取列表数据
const getList = async () => {
  loading.value = true;
  try {
    const res = await listCompany(queryParams);
    companyList.value = res?.rows || [];
    total.value = res?.total || 0;
  } catch (e) {
    console.error('加载企业统计列表失败：', e);
  } finally {
    loading.value = false;
  }
};

// 🔮 条件搜索与重置
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryParams.companyName = undefined;
  queryParams.companyType = undefined;
  handleQuery();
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

<style lang="scss">
/* 针对风险等级的橙色和黄色标签进行补充装饰，完美适配宝蓝拟态高科技大屏 */
.bs-alarm-dialog {
  .deal-status-tag {
    &.is-orange {
      background-color: #fa8c16 !important; // 亮橙色
      color: #ffffff !important;
      box-shadow: 0 0 6px rgba(250, 140, 22, 0.3) !important;
    }
    &.is-yellow {
      background-color: #fadb14 !important; // 亮黄色
      color: #000000 !important;
      box-shadow: 0 0 6px rgba(250, 219, 20, 0.3) !important;
    }
  }
}
</style>
