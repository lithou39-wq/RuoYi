<template>
  <div class="p-2">
    <el-row :gutter="20">
      <!-- 左侧企业树 (仅当开关开启且是超级租户 000000 时渲染) -->
      <el-col v-if="showCompanyTree && isSuperTenant" :lg="4" :xs="24" class="mb-[10px]">
        <CompanyTree @tenant-change="handleTenantChange" />
      </el-col>
      <!-- 右侧纵向上下结构 (上面搜索栏，下面列表) -->
      <el-col :lg="showCompanyTree && isSuperTenant ? 20 : 24" :xs="24">
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
          <div v-show="showSearch" class="mb-[10px]">
            <el-card shadow="hover">
              <el-form ref="queryFormRef" :model="queryParams" :inline="true">
                <el-form-item label="评级" prop="evaluateLevel">
                  <el-input v-model="queryParams.evaluateLevel" placeholder="请输入评级" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="统计时间" prop="statStartTime">
                  <el-date-picker clearable v-model="queryParams.statStartTime" type="date" value-format="YYYY-MM-DD" placeholder="请选择统计时间" />
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
                  <el-button icon="Refresh" @click="resetQuery">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </div>
        </transition>
        <el-card shadow="never">
          <el-row :gutter="10" class="mb8" v-if="isSuperTenant">
            <el-col :span="1.5">
              <el-button type="info" plain :icon="showCompanyTree ? Fold : Expand" @click="showCompanyTree = !showCompanyTree">
                {{ showCompanyTree ? '隐藏企业' : '企业树' }}
              </el-button>
            </el-col>
          </el-row>
          <el-table v-loading="loading" border :data="operationEffectList">
            <el-table-column label="企业名称" align="center" prop="companyName" />
            <el-table-column label="排查任务得分" align="center" prop="scoreA" />
            <el-table-column label="隐患治理得分" align="center" prop="scoreB" />
            <el-table-column label="否决因子" align="center" prop="alpha">
              <template #default="scope">
                <span>{{ scope.row.alpha == 1 ? '否' : '是' }}</span>
              </template>
            </el-table-column>
            <el-table-column label="总分" align="center" prop="scoreE" />
            <el-table-column label="评级" align="center" prop="evaluateLevel" />
            <el-table-column label="风险分析完结率" align="center" prop="riskAnalysisRate" />
            <el-table-column label="排查任务完成率" align="center" prop="taskCompletionRate" />
            <el-table-column label="隐患整改率" align="center" prop="dangerRectificationRate" />
            <el-table-column label="统计开始时间" align="center" prop="statStartTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.statStartTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="统计结束时间" align="center" prop="statEndTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.statEndTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row)" v-hasPermi="['prev:operationEffect:query']"></el-button>
                </el-tooltip>
              </template>
            </el-table-column>
          </el-table>
          <pagination
            v-show="total > 0"
            :total="total"
            v-model:page="queryParams.pageNum"
            v-model:limit="queryParams.pageSize"
            @pagination="getList"
          />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="OperationEffect" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listOperationEffect } from '@/api/prev/operationEffect';
import { OperationEffectVO, OperationEffectQuery, OperationEffectForm } from '@/api/prev/operationEffect/types';
import router from '@/router';
import { getTenantList } from '@/api/login';
import { TenantVO } from '@/api/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const userStore = useUserStore();
const operationEffectList = ref<OperationEffectVO[]>([]);
const tenantList = ref<TenantVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const total = ref(0);
const userId = ref(userStore.userId);
const queryFormRef = ref<ElFormInstance>();
// 租户开关
const tenantEnabled = ref(true);
const initFormData: OperationEffectForm = {};
const data = reactive<PageData<OperationEffectForm, OperationEffectQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    tenantId: undefined,
    evaluateLevel: undefined,
    statStartTime: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询双重预防机制运行效果得分列表 */
const getList = async () => {
  loading.value = true;
  const res = await listOperationEffect(queryParams.value);
  operationEffectList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (!showCompanyTree.value || !queryParamsObj?.value?.tenantId) {
    if (queryParamsObj && queryParamsObj.value) {
      queryParamsObj.value.tenantId = undefined;
    }
  }
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 租户列表 */
const initTenantList = async () => {
  const { data } = await getTenantList(true);
  tenantEnabled.value = data.tenantEnabled === undefined ? true : data.tenantEnabled;
  if (tenantEnabled.value) {
    tenantList.value = data.voList;
  }
};
/** 查看详情操作 */
const handleUpdate = (row: OperationEffectVO) => {
  const _id = row?.id;
  router.push({
    path: `/prev/operationEffect/${_id}`
  });
};
onMounted(() => {
  getList();
  initTenantList();
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const isSuperTenant = computed(() => userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj && queryParamsObj.value) {
    queryParamsObj.value.tenantId = tenantId;
  }
  if (typeof handleQuery === 'function') {
    handleQuery();
  } else if (typeof getList === 'function') {
    getList();
  }
};
</script>