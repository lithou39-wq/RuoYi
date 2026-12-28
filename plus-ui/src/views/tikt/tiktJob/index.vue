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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="120px">
                <el-form-item label="所属部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="enabledDeptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择所属部门"
                    check-strictly
                    clearable
                  />
                </el-form-item>
                <el-form-item label="申请人" prop="applicantId">
                  <el-select v-model="queryParams.applicantId" placeholder="请选择申请人" clearable filterable>
                    <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="作业类型" prop="ticketType">
                  <el-select v-model="queryParams.ticketType" placeholder="请选择作业类型" clearable>
                    <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:tiktJob:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['tikt:tiktJob:query']"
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
                  v-hasPermi="['tikt:tiktJob:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tikt:tiktJob:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:tiktJob:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tiktJobList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="作业内容" align="center" prop="ticketContent" show-overflow-tooltip />
            <el-table-column label="所属部门" align="center" prop="deptName" />
            <el-table-column label="申请人" align="center" prop="applicantName" />
            <el-table-column label="作业类型" align="center" prop="ticketType" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="prev_risk_unit_special_work_type" :value="scope.row.ticketType" />
              </template>
            </el-table-column>
            <el-table-column label="作业实际开始" align="center" prop="startTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="作业结束时间" align="center" prop="endTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="风险辨识结果" align="center" prop="riskResult" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="tikt_tike_job_risk_result" :value="scope.row.riskResult" />
              </template>
            </el-table-column>
            <el-table-column label="防护用品" align="center" prop="fhyp" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="tikt_tike_job_fhyp" :value="scope.row.fhyp" />
              </template>
            </el-table-column>
            <el-table-column label="监护人员" align="center" prop="supervisorName" />
            <el-table-column label="作业负责人" align="center" prop="workCharge" />
            <el-table-column label="是否承包商作业" align="center" prop="isContractorWork">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isContractorWork" />
              </template>
            </el-table-column>
            <el-table-column label="施工单位" align="center" prop="workDepartmentName" />
            <el-table-column label="施工人员" align="center" prop="workerName" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['tikt:tiktJob:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['tikt:tiktJob:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tikt:tiktJob:remove']"></el-button>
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
<script setup name="TiktJob" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTiktJob, delTiktJob } from '@/api/tikt/tiktJob';
import { TiktJobVO, TiktJobQuery } from '@/api/tikt/tiktJob/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import { useRouter } from 'vue-router';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_unit_special_work_type, tikt_tike_job_fhyp, tikt_tike_job_risk_result, bus_yes_no } = toRefs<any>(
  proxy?.useDict('prev_risk_unit_special_work_type', 'tikt_tike_job_fhyp', 'tikt_tike_job_risk_result', 'bus_yes_no')
);
const tiktJobList = ref<TiktJobVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const personOptions = ref<PersonVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<TiktJobQuery>({
  pageNum: 1,
  pageSize: 10,
  applicantId: undefined,
  ticketType: undefined,
  deptId: undefined
});
/** 查询特殊作业活动信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTiktJob(queryParams);
  tiktJobList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 查询人员选项列表 */
const getPersonOptions = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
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
const handleSelectionChange = (selection: TiktJobVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/tikt/tiktJob/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: TiktJobVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/tikt/tiktJob/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: TiktJobVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除特殊作业活动信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTiktJob(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'tikt/tiktJob/export',
    {
      ...queryParams
    },
    `特殊作业活动信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getDeptTree();
  getPersonOptions();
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