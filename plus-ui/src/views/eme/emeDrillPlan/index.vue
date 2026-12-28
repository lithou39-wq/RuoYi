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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="100">
                <el-form-item label="演练计划名称" prop="drillName">
                  <el-input v-model="queryParams.drillName" placeholder="请输入演练计划名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="演练类型" prop="drillType">
                  <el-select v-model="queryParams.drillType" placeholder="请选择演练类型" clearable>
                    <el-option v-for="dict in eme_eme_drill_plan_drill_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="预案" prop="planId">
                  <el-select v-model="queryParams.planId" placeholder="请选择预案" clearable filterable>
                    <el-option v-for="item in planOptions" :key="item.id" :label="item.planName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="演练级别" prop="drillLevel">
                  <el-select v-model="queryParams.drillLevel" placeholder="请选择演练级别" clearable>
                    <el-option v-for="dict in eme_eme_drill_plan_drill_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="计划状态" prop="planState">
                  <el-select v-model="queryParams.planState" placeholder="请选择计划状态" clearable>
                    <el-option v-for="dict in eme_eme_drill_plan_plan_state" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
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
          <template #header>
            <el-row :gutter="10" class="mb8">
              <!-- 企业选择树开关按钮 (仅超级租户 000000 展示) -->
              <el-col :span="1.5" v-if="isSuperTenant">
                <el-button type="info" plain :icon="showCompanyTree ? Fold : Expand" @click="showCompanyTree = !showCompanyTree">
                  {{ showCompanyTree ? '隐藏企业' : '企业树' }}
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeDrillPlan:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['eme:emeDrillPlan:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="success"
                  plain
                  icon="Edit"
                  :disabled="single"
                  @click="handleUpdate(undefined, true)"
                  v-hasPermi="['eme:emeDrillPlan:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emeDrillPlan:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeDrillPlan:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeDrillPlanList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="演练计划编码" align="center" prop="drillCode" />
            <el-table-column label="演练计划名称" align="center" prop="drillName" />
            <el-table-column label="演练类型" align="center" prop="drillType">
              <template #default="scope">
                <dict-tag :options="eme_eme_drill_plan_drill_type" :value="scope.row.drillType" />
              </template>
            </el-table-column>
            <el-table-column label="预案" align="center" prop="planName" />
            <el-table-column label="演练级别" align="center" prop="drillLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_drill_plan_drill_level" :value="scope.row.drillLevel" />
              </template>
            </el-table-column>
            <el-table-column label="计划状态" align="center" prop="planState">
              <template #default="scope">
                <dict-tag :options="eme_eme_drill_plan_plan_state" :value="scope.row.planState" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['eme:emeDrillPlan:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['eme:emeDrillPlan:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emeDrillPlan:remove']"></el-button>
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
<script setup name="EmeDrillPlan" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmeDrillPlan, delEmeDrillPlan } from '@/api/eme/emeDrillPlan';
import { EmeDrillPlanVO, EmeDrillPlanQuery } from '@/api/eme/emeDrillPlan/types';
import { listAllEmePlanInfo } from '@/api/eme/emePlanInfo';
import { EmePlanInfoVO } from '@/api/eme/emePlanInfo/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { eme_eme_drill_plan_drill_level, eme_eme_drill_plan_drill_type, eme_eme_drill_plan_plan_state } = toRefs<any>(
  proxy?.useDict('eme_eme_drill_plan_drill_level', 'eme_eme_drill_plan_drill_type', 'eme_eme_drill_plan_plan_state')
);
const emeDrillPlanList = ref<EmeDrillPlanVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const planOptions = ref<EmePlanInfoVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, EmeDrillPlanQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    drillName: undefined,
    drillType: undefined,
    planId: undefined,
    drillLevel: undefined,
    planState: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询所有预案 */
const getPlanList = async () => {
  const res = await listAllEmePlanInfo();
  planOptions.value = res.data;
};
/** 查询应急演练计划信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeDrillPlan(queryParams.value);
  emeDrillPlanList.value = res.rows;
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
/** 多选框选中数据 */
const handleSelectionChange = (selection: EmeDrillPlanVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/eme/drill/emeDrillPlan/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: EmeDrillPlanVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/eme/drill/emeDrillPlan/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeDrillPlanVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除应急演练计划信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeDrillPlan(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeDrillPlan/export',
    {
      ...queryParams.value
    },
    `应急演练计划${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getPlanList();
  getList();
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const userStore = useUserStore();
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