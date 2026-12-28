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
                <el-form-item label="申请部门" prop="applicantDeptId">
                  <el-tree-select
                    v-model="queryParams.applicantDeptId"
                    :data="enabledDeptOptions"
                    value-key="id"
                    placeholder="请选择申请部门"
                    clearable
                    filterable
                    check-strictly
                    class="w-[200px]"
                  />
                </el-form-item>
                <el-form-item label="申请人" prop="applicantPersonId">
                  <el-select v-model="queryParams.applicantPersonId" placeholder="请选择申请人" clearable filterable>
                    <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="是否承包商作业" prop="isContractorWork">
                  <el-select v-model="queryParams.isContractorWork" placeholder="请选择是否承包商作业" clearable>
                    <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="施工单位" prop="workDepartmentId">
                  <DeptOrUnitSelect v-model="queryParams.workDepartmentId" placeholder="请选择施工单位" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:titkGround:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleView()" v-hasPermi="['tikt:titkGround:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tikt:titkGround:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:titkGround:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="titkGroundList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="作业内容" align="center" prop="workContent" show-overflow-tooltip />
            <el-table-column label="关联特殊作业" align="center" prop="jobName" show-overflow-tooltip />
            <el-table-column label="作业票编号" align="center" prop="ticketNo" />
            <el-table-column label="申请部门" align="center" prop="applicantDeptName" />
            <el-table-column label="申请人" align="center" prop="applicantPersonName" />
            <el-table-column label="申请日期" align="center" prop="applicantDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.applicantDate) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="签发时间" align="center" prop="issueTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.issueTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="作业开始时间" align="center" prop="startTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.startTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="作业结束时间" align="center" prop="endTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.endTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="是否承包商作业" align="center" prop="isContractorWork">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isContractorWork" />
              </template>
            </el-table-column>
            <el-table-column label="施工单位" align="center" prop="workDepartment" />
            <el-table-column label="作业状态" align="center" prop="ticketStatus">
              <template #default="scope">
                <dict-tag :options="tikt_titk_fire_ticket_status" :value="scope.row.ticketStatus" />
              </template>
            </el-table-column>
            <el-table-column label="是否变更过" align="center" prop="isChanged">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isChanged" />
              </template>
            </el-table-column>
            <el-table-column label="是否取消" align="center" prop="isCancelled">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isCancelled" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="120px" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleView(scope.row)" v-hasPermi="['tikt:titkGround:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="导出详情" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Download"
                    @click="handleExportDetail(scope.row)"
                    v-hasPermi="['tikt:titkGround:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tikt:titkGround:remove']"></el-button>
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
<script setup name="TitkGround" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTitkGround, delTitkGround } from '@/api/tikt/titkGround';
import { TitkGroundVO, TitkGroundQuery } from '@/api/tikt/titkGround/types';
import { useRouter } from 'vue-router';
import DeptOrUnitSelect from '@/components/DeptOrUnitSelect/index.vue';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { listAllPerson } from '@/api/base/person';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { bus_yes_no, tikt_titk_fire_ticket_status } = toRefs<any>(proxy?.useDict('bus_yes_no', 'tikt_titk_fire_ticket_status'));
const titkGroundList = ref<TitkGroundVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const deptTreeData = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const personOptions = ref<any[]>([]);
/** 加载部门树 */
const loadDeptTree = async () => {
  try {
    const res = await api.deptTreeSelect();
    deptTreeData.value = res.data || [];
    enabledDeptOptions.value = filterDisabledDept(res.data);
  } catch (e) {
    console.error('[titkGround] 加载部门树失败:', e);
    deptTreeData.value = [];
  }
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
/** 加载人员列表 */
const loadPersonList = async () => {
  try {
    const res = await listAllPerson();
    personOptions.value = res.data || [];
  } catch (e) {
    console.error('[titkGround] 加载人员列表失败:', e);
    personOptions.value = [];
  }
};
const queryParams = reactive<TitkGroundQuery>({
  pageNum: 1,
  pageSize: 10,
  applicantDeptId: undefined,
  applicantPersonId: undefined,
  applicantDate: undefined,
  isContractorWork: undefined,
  workDepartmentId: undefined,
  receivePerson: undefined,
  params: {}
});
/** 查询动土安全作业票列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTitkGround(queryParams);
  titkGroundList.value = res.rows;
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
const handleSelectionChange = (selection: TitkGroundVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 - 跳转到新增详情页 */
const handleAdd = () => {
  router.push('/tikt/titkGround/add');
};
/** 查看按钮操作 */
const handleView = (row?: TitkGroundVO) => {
  const _id = row?.id || ids.value[0];
  router.push(`/tikt/titkGround/${_id}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: TitkGroundVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除动土安全作业票编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTitkGround(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'tikt/titkGround/export',
    {
      ...queryParams
    },
    `动土安全作业票${new Date().getTime()}.xlsx`
  );
};
/** 导出详情按钮操作 */
const handleExportDetail = async (row?: TitkGroundVO) => {
  const _id = row?.id || ids.value[0];
  proxy?.download(`tikt/titkGround/exportWord/${_id}`, {}, `动土安全作业票${_id}详情${new Date().getTime()}.docx`);
};
onMounted(() => {
  getList();
  loadDeptTree();
  loadPersonList();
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