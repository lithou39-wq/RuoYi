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
                <el-form-item label="风险分析单元" prop="riskUnitId">
                  <el-select v-model="queryParams.riskUnitId" placeholder="请选择单元" clearable filterable>
                    <el-option v-for="item in riskUnitOptions" :key="item.id" :label="item.riskUnitName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="风险事件名称" prop="riskEventName">
                  <el-input v-model="queryParams.riskEventName" placeholder="请输入风险事件名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="所属部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="enabledDeptOptions"
                    placeholder="请选择部门"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    clearable
                    filterable
                    check-strictly
                  />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:riskEvent:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['prev:riskEvent:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['prev:riskEvent:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:riskEvent:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="riskEventList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="风险分析单元" align="center" prop="riskUnitName" />
            <el-table-column label="风险事件名称" align="center" prop="riskEventName" />
            <el-table-column label="所属部门" align="center" prop="deptName" />
            <!-- <el-table-column label="事件类型" align="center" prop="eventType">
          <template #default="scope">
            <dict-tag :options="prev_risk_event_event_type" :value="scope.row.eventType"/>
          </template>
        </el-table-column>
        <el-table-column label="事故后果" align="center" prop="accidentConsequence">
          <template #default="scope">
            <dict-tag :options="prev_risk_event_accident_consequence" :value="scope.row.accidentConsequence"/>
          </template>
        </el-table-column> -->
            <el-table-column label="风险级别" align="center" prop="level">
              <template #default="scope">
                <dict-tag :options="base_tank_area_risk_level" :value="scope.row.level" />
              </template>
            </el-table-column>
            <el-table-column label="管控层级" align="center" prop="controlLevel">
              <template #default="scope">
                <dict-tag :options="prev_risk_event_control_level" :value="scope.row.controlLevel" />
              </template>
            </el-table-column>
            <el-table-column label="管控负责人" align="center" prop="controlPerson" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['prev:riskEvent:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['prev:riskEvent:remove']"></el-button>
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
<script setup name="RiskEvent" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listRiskEvent, delRiskEvent } from '@/api/prev/riskEvent';
import { RiskEventVO, RiskEventQuery } from '@/api/prev/riskEvent/types';
import { listAllRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitVO } from '@/api/prev/riskUnit/types';
import { deptTreeSelect } from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_risk_event_control_level,
  prev_risk_event_accident_consequence,
  prev_risk_event_ls_s,
  prev_risk_event_lec_l,
  prev_risk_event_lec_e,
  base_tank_area_risk_level,
  prev_risk_event_lec_c,
  prev_risk_event_event_type,
  prev_risk_event_ls_l
} = toRefs<any>(
  proxy?.useDict(
    'prev_risk_event_control_level',
    'prev_risk_event_accident_consequence',
    'prev_risk_event_ls_s',
    'prev_risk_event_lec_l',
    'prev_risk_event_lec_e',
    'base_tank_area_risk_level',
    'prev_risk_event_lec_c',
    'prev_risk_event_event_type',
    'prev_risk_event_ls_l'
  )
);
const riskEventList = ref<RiskEventVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const riskUnitOptions = ref<RiskUnitVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const queryParams = ref<RiskEventQuery>({
  pageNum: 1,
  pageSize: 10,
  riskUnitId: undefined,
  riskEventName: undefined,
  deptId: undefined
});
/** 查询风险事件信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRiskEvent(queryParams.value);
  riskEventList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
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
/** 查询风险单元选项 */
const getRiskUnitOptions = async () => {
  const res = await listAllRiskUnit();
  riskUnitOptions.value = res.data || [];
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
const handleSelectionChange = (selection: RiskEventVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/prev/riskEvent/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: RiskEventVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push({
    path: `/prev/riskEvent/${_id}`,
    query: { edit: isEditMode.toString() }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: RiskEventVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除风险事件信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delRiskEvent(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/riskEvent/export',
    {
      ...queryParams.value
    },
    `风险事件信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getDeptTree();
  getRiskUnitOptions();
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