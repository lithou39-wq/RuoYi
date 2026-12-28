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
                <el-form-item label="培训名称" prop="trainName">
                  <el-input v-model="queryParams.trainName" placeholder="请输入培训名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="培训类型" prop="trainType">
                  <el-select v-model="queryParams.trainType" placeholder="请选择培训类型" clearable>
                    <el-option v-for="dict in edu_train_plan_train_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="培训方式" prop="trainWay">
                  <el-select v-model="queryParams.trainWay" placeholder="请选择培训方式" clearable>
                    <el-option v-for="dict in edu_train_plan_train_way" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="培训途径" prop="trainApproach">
                  <el-select v-model="queryParams.trainApproach" placeholder="请选择培训途径" clearable>
                    <el-option v-for="dict in edu_train_plan_train_approach" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['edu:trainPlan:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['edu:trainPlan:query']"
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
                  v-hasPermi="['edu:trainPlan:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['edu:trainPlan:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['edu:trainPlan:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="trainPlanList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="ID" align="center" prop="id" v-if="false" />
            <el-table-column label="培训名称" align="center" prop="trainName" show-overflow-tooltip />
            <el-table-column label="培训类型" align="center" prop="trainType">
              <template #default="scope">
                <dict-tag :options="edu_train_plan_train_type" :value="scope.row.trainType" />
              </template>
            </el-table-column>
            <el-table-column label="培训方式" align="center" prop="trainWay">
              <template #default="scope">
                <dict-tag :options="edu_train_plan_train_way" :value="scope.row.trainWay" />
              </template>
            </el-table-column>
            <el-table-column label="培训途径" align="center" prop="trainApproach">
              <template #default="scope">
                <dict-tag :options="edu_train_plan_train_approach" :value="scope.row.trainApproach" />
              </template>
            </el-table-column>
            <el-table-column label="培训级别" align="center" prop="trainLevel">
              <template #default="scope">
                <dict-tag :options="edu_train_plan_train_level" :value="scope.row.trainLevel" />
              </template>
            </el-table-column>
            <el-table-column label="参加人数" align="center" prop="participantNum" width="100" />
            <el-table-column label="合格人数" align="center" prop="qualifyTrainNum" width="100" />
            <el-table-column label="不合格人数" align="center" prop="unqualifyTrainNum" width="100" />
            <el-table-column label="考核人" align="center" prop="assessor" />
            <el-table-column label="考核日期" align="center" prop="exameDate" width="120">
              <template #default="scope">
                <span>{{ parseTime(scope.row.exameDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['edu:trainPlan:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['edu:trainPlan:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['edu:trainPlan:remove']"></el-button>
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
<script setup name="TrainPlan" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTrainPlan, delTrainPlan } from '@/api/edu/trainPlan';
import { TrainPlanVO, TrainPlanQuery } from '@/api/edu/trainPlan/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { edu_train_plan_train_level, edu_train_plan_train_way, edu_train_plan_train_type, edu_train_plan_train_approach } = toRefs<any>(
  proxy?.useDict('edu_train_plan_train_level', 'edu_train_plan_train_way', 'edu_train_plan_train_type', 'edu_train_plan_train_approach')
);
const trainPlanList = ref<TrainPlanVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<TrainPlanQuery>({
  pageNum: 1,
  pageSize: 10,
  trainName: undefined,
  trainType: undefined,
  trainWay: undefined,
  trainApproach: undefined
});
/** 查询安全教育培训列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTrainPlan(queryParams);
  trainPlanList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj) {
    const hasValue = 'value' in queryParamsObj;
    const currentTenantId = hasValue ? queryParamsObj.value.tenantId : queryParamsObj.tenantId;
    if (!showCompanyTree.value || !currentTenantId) {
      if (hasValue) {
        queryParamsObj.value.tenantId = undefined;
      } else {
        queryParamsObj.tenantId = undefined;
      }
    }
  }
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: TrainPlanVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/edu/trainPlan/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: TrainPlanVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/edu/trainPlan/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: TrainPlanVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除安全教育培训编号为"' + _ids + '"的数据项？');
  loading.value = true;
  await delTrainPlan(_ids).finally(() => (loading.value = false));
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'edu/trainPlan/export',
    {
      ...queryParams
    },
    `安全教育培训${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const userStore = useUserStore();
const isSuperTenant = computed(() => userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj) {
    if ('value' in queryParamsObj) {
      queryParamsObj.value.tenantId = tenantId;
    } else {
      queryParamsObj.tenantId = tenantId;
    }
  }
  if (typeof handleQuery === 'function') {
    handleQuery();
  } else if (typeof getList === 'function') {
    getList();
  }
};
</script>