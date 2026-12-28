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
                <el-form-item label="作业类型" prop="ticketType">
                  <el-select v-model="queryParams.ticketType" placeholder="请选择作业类型" clearable>
                    <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="检查结果" prop="tiktResult">
                  <el-select v-model="queryParams.tiktResult" placeholder="请选择特殊作业结果" clearable>
                    <el-option v-for="dict in tikt_tikt_gas_analysis_analytic_result" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="有无违章" prop="isViolation">
                  <el-select v-model="queryParams.isViolation" placeholder="请选择有无违章" clearable>
                    <el-option v-for="dict in base_warehouse_firewall_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="有无隐患" prop="isDanger">
                  <el-select v-model="queryParams.isDanger" placeholder="请选择有无隐患" clearable>
                    <el-option v-for="dict in base_warehouse_firewall_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:tiktCheckRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleView()" v-hasPermi="['tikt:tiktCheckRecord:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tikt:tiktCheckRecord:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tikt:tiktCheckRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:tiktCheckRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tiktCheckRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="false" />
            <el-table-column label="作业类型" align="center" prop="ticketType" width="120">
              <template #default="scope">
                <dict-tag :options="prev_risk_unit_special_work_type" :value="scope.row.ticketType" />
              </template>
            </el-table-column>
            <el-table-column label="关联票据ID" align="center" prop="ticketId" width="100" show-overflow-tooltip />
            <el-table-column label="抽查人员" align="center" prop="checker" width="100" show-overflow-tooltip />
            <el-table-column label="检查位置" align="center" prop="checkPosition" min-width="150" show-overflow-tooltip />
            <el-table-column label="是否现场监督" align="center" prop="xcjd" width="110">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.xcjd" />
              </template>
            </el-table-column>
            <el-table-column label="风险辨识准确度" align="center" prop="riskResult" width="140">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_check_record_risk_result" :value="scope.row.riskResult" />
              </template>
            </el-table-column>
            <el-table-column label="安全措施落实" align="center" prop="measureResult" width="130">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_check_record_measure_result" :value="scope.row.measureResult" />
              </template>
            </el-table-column>
            <el-table-column label="检查结果" align="center" prop="tiktResult" width="90">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_gas_analysis_analytic_result" :value="scope.row.tiktResult" />
              </template>
            </el-table-column>
            <el-table-column label="有无违章" align="center" prop="isViolation" width="90">
              <template #default="scope">
                <dict-tag :options="base_warehouse_firewall_status" :value="scope.row.isViolation" />
              </template>
            </el-table-column>
            <el-table-column label="违章人员" align="center" prop="violationPerson" width="100" show-overflow-tooltip />
            <el-table-column label="违章类型" align="center" prop="violationType" width="120" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="tikt_tikt_check_record_violation_type" :value="scope.row.violationType" />
              </template>
            </el-table-column>
            <el-table-column label="有无隐患" align="center" prop="isDanger" width="90">
              <template #default="scope">
                <dict-tag :options="base_warehouse_firewall_status" :value="scope.row.isDanger" />
              </template>
            </el-table-column>
            <el-table-column label="隐患名称" align="center" prop="dangerName" min-width="120" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="160" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-button link type="primary" icon="View" @click="handleView(scope.row)" v-hasPermi="['tikt:tiktCheckRecord:query']"></el-button>
                <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tikt:tiktCheckRecord:edit']"></el-button>
                <el-button
                  link
                  type="primary"
                  icon="Delete"
                  @click="handleDelete(scope.row)"
                  v-hasPermi="['tikt:tiktCheckRecord:remove']"
                ></el-button>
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
<script setup name="TiktCheckRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTiktCheckRecord, delTiktCheckRecord } from '@/api/tikt/tiktCheckRecord';
import { TiktCheckRecordVO, TiktCheckRecordQuery } from '@/api/tikt/tiktCheckRecord/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_risk_unit_special_work_type,
  base_warehouse_firewall_status,
  tikt_tikt_check_record_violation_type,
  tikt_tikt_check_record_risk_result,
  tikt_tikt_gas_analysis_analytic_result,
  tikt_tikt_check_record_measure_result,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'prev_risk_unit_special_work_type',
    'base_warehouse_firewall_status',
    'tikt_tikt_check_record_violation_type',
    'tikt_tikt_check_record_risk_result',
    'tikt_tikt_gas_analysis_analytic_result',
    'tikt_tikt_check_record_measure_result',
    'bus_yes_no'
  )
);
/** 列表数据 */
const tiktCheckRecordList = ref<TiktCheckRecordVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
/** 查询参数 */
const queryParams = reactive<TiktCheckRecordQuery>({
  pageNum: 1,
  pageSize: 10,
  ticketType: undefined,
  tiktResult: undefined,
  isViolation: undefined,
  isDanger: undefined
});
/** 查询列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTiktCheckRecord(queryParams);
  tiktCheckRecordList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 搜索 */
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};
/** 重置 */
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
/** 多选 */
const handleSelectionChange = (selection: TiktCheckRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length !== 1;
  multiple.value = !selection.length;
};
/** 新增 */
const handleAdd = () => {
  router.push('/tikt/tiktCheckRecord/add');
};
/** 查看 */
const handleView = (row?: TiktCheckRecordVO) => {
  const _id = row?.id || ids.value[0];
  router.push(`/tikt/tiktCheckRecord/${_id}`);
};
/** 修改 */
const handleUpdate = (row?: TiktCheckRecordVO) => {
  const _id = row?.id || ids.value[0];
  router.push(`/tikt/tiktCheckRecord/${_id}?edit=true`);
};
/** 删除 */
const handleDelete = async (row?: TiktCheckRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除作业票抽查记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTiktCheckRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出 */
const handleExport = () => {
  proxy?.download('tikt/tiktCheckRecord/export', { ...queryParams }, `作业票抽查记录_${new Date().getTime()}.xlsx`);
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