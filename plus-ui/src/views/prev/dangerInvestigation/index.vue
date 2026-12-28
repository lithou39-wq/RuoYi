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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="100px">
                <el-form-item label="隐患名称" prop="dangerName">
                  <el-input v-model="queryParams.dangerName" placeholder="请输入隐患名称" @keyup.enter="handleQuery" clearable />
                </el-form-item>
                <el-form-item label="隐患等级" prop="dangerLevel">
                  <el-select v-model="queryParams.dangerLevel" placeholder="请选择" clearable>
                    <el-option v-for="dict in prev_danger_investigation_danger_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="隐患来源" prop="dangerSrc">
                  <el-select v-model="queryParams.dangerSrc" placeholder="请选择" clearable>
                    <el-option v-for="dict in prev_danger_investigation_danger_src" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="隐患状态" prop="dangerState">
                  <el-select v-model="queryParams.dangerState" placeholder="请选择" clearable>
                    <el-option v-for="dict in prev_danger_investigation_danger_state" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="治理类型" prop="dangerManageType">
                  <el-select v-model="queryParams.dangerManageType" placeholder="请选择" clearable>
                    <el-option
                      v-for="dict in prev_danger_investigation_danger_manage_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>
                <el-form-item label="隐患类别" prop="hazardCategory">
                  <el-select v-model="queryParams.hazardCategory" placeholder="请选择" clearable>
                    <el-option v-for="dict in prev_danger_investigation_hazard_category" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:dangerInvestigation:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['prev:dangerInvestigation:query']"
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
                  v-hasPermi="['prev:dangerInvestigation:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="danger"
                  plain
                  icon="Delete"
                  :disabled="multiple"
                  @click="handleDelete()"
                  v-hasPermi="['prev:dangerInvestigation:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:dangerInvestigation:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dangerInvestigationList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="部门" align="center" prop="deptName" width="100" />
            <el-table-column label="隐患名称" align="center" prop="dangerName" show-overflow-tooltip min-width="150" />
            <el-table-column label="隐患等级" align="center" prop="dangerLevel" width="100">
              <template #default="scope">
                <dict-tag :options="prev_danger_investigation_danger_level" :value="scope.row.dangerLevel" />
              </template>
            </el-table-column>
            <el-table-column label="隐患状态" align="center" prop="dangerState" width="100">
              <template #default="scope">
                <dict-tag :options="prev_danger_investigation_danger_state" :value="scope.row.dangerState" />
              </template>
            </el-table-column>
            <el-table-column label="登记时间" align="center" prop="registTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.registTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="隐患治理期限" align="center" prop="dangerManageDeadline" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.dangerManageDeadline, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="整改责任人" align="center" prop="liablePerson" width="120" />
            <el-table-column label="验收人" align="center" prop="checkAcceptPerson" width="120" />
            <el-table-column label="验收时间" align="center" prop="checkAcceptTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.checkAcceptTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="登记人" align="center" prop="registrant" width="120" />
            <el-table-column label="隐患来源" align="center" prop="dangerSrc" width="120">
              <template #default="scope">
                <dict-tag :options="prev_danger_investigation_danger_src" :value="scope.row.dangerSrc" />
              </template>
            </el-table-column>
            <el-table-column label="隐患产生原因" align="center" prop="dangerReason" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="180" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['prev:dangerInvestigation:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['prev:dangerInvestigation:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['prev:dangerInvestigation:remove']"
                  ></el-button>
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
<script setup name="DangerInvestigation" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDangerInvestigation, delDangerInvestigation } from '@/api/prev/dangerInvestigation';
import { DangerInvestigationVO, DangerInvestigationQuery } from '@/api/prev/dangerInvestigation/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_danger_investigation_hazard_category,
  prev_danger_investigation_danger_level,
  prev_danger_investigation_danger_state,
  prev_danger_investigation_danger_manage_type,
  prev_danger_investigation_danger_src
} = toRefs<any>(
  proxy?.useDict(
    'prev_danger_investigation_hazard_category',
    'prev_danger_investigation_danger_level',
    'prev_danger_investigation_danger_state',
    'prev_danger_investigation_hazard_danger_type',
    'prev_danger_investigation_danger_manage_type',
    'prev_danger_investigation_danger_src'
  )
);
const dangerInvestigationList = ref<DangerInvestigationVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, DangerInvestigationQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    dangerName: undefined,
    dangerLevel: undefined,
    dangerSrc: undefined,
    dangerState: undefined,
    dangerManageType: undefined,
    hazardCategory: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询隐患信息数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDangerInvestigation(queryParams.value);
  dangerInvestigationList.value = res.rows;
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
const handleSelectionChange = (selection: DangerInvestigationVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/prev/dangerInvestigation/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: DangerInvestigationVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push({
    path: `/prev/dangerInvestigation/${_id}`,
    query: { edit: isEditMode.toString() }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: DangerInvestigationVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除隐患信息数据编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDangerInvestigation(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/dangerInvestigation/export',
    {
      ...queryParams.value
    },
    `隐患信息${new Date().getTime()}.xlsx`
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