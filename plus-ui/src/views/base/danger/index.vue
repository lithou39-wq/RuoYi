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
                <el-form-item label="重大危险源名称" prop="hazardName">
                  <el-input v-model="queryParams.hazardName" placeholder="请输入重大危险源名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="级别编码" prop="levelCode">
                  <el-select v-model="queryParams.levelCode" placeholder="请选择级别编码" clearable>
                    <el-option v-for="dict in base_danger_level_code" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="重大危险源分类" prop="hazardFacility">
                  <el-select v-model="queryParams.hazardFacility" placeholder="请选择重大危险源分类" clearable>
                    <el-option v-for="dict in base_danger_hazard_facility" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:danger:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['base:danger:query']"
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
                  v-hasPermi="['base:danger:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:danger:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:danger:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dangerList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="false" />
            <el-table-column label="重大危险源名称" align="center" prop="hazardName" />
            <el-table-column label="重大危险源简称" align="center" prop="hazardShortName" />
            <el-table-column label="重大危险源编码" align="center" prop="hazardCode" />
            <el-table-column label="级别编码" align="center" prop="levelCode">
              <template #default="scope">
                <dict-tag :options="base_danger_level_code" :value="scope.row.levelCode" />
              </template>
            </el-table-column>
            <el-table-column label="重大危险源分类" align="center" prop="hazardFacility">
              <template #default="scope">
                <dict-tag :options="base_danger_hazard_facility" :value="scope.row.hazardFacility" />
              </template>
            </el-table-column>
            <el-table-column label="所在位置" align="center" prop="location" />
            <el-table-column label="投产日期" align="center" prop="productionDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.productionDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="运行状态" align="center" prop="runningStatus">
              <template #default="scope">
                <dict-tag :options="base_tank_equip_status" :value="scope.row.runningStatus" />
              </template>
            </el-table-column>
            <el-table-column label="主要负责人" align="center" prop="responsible" />
            <el-table-column label="技术负责人" align="center" prop="technical" />
            <el-table-column label="操作负责人" align="center" prop="operation" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['base:danger:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:danger:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:danger:remove']"></el-button>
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
<script setup name="Danger" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDanger, delDanger } from '@/api/base/danger';
import { DangerVO, DangerQuery } from '@/api/base/danger/types';
import { getTenantList } from '@/api/login';
import { TenantVO } from '@/api/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_danger_level_code, base_danger_hazard_facility, base_tank_equip_status } = toRefs<any>(
  proxy?.useDict('base_danger_level_code', 'base_danger_hazard_facility', 'base_tank_equip_status')
);
const dangerList = ref<DangerVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, DangerQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    hazardName: undefined,
    levelCode: undefined,
    hazardFacility: undefined,
    tenantId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询重大危险源信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDanger(queryParams.value);
  dangerList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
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
const handleSelectionChange = (selection: DangerVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/danger/danger/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: DangerVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/danger/danger/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: DangerVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除重大危险源信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDanger(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/danger/export',
    {
      ...queryParams.value
    },
    `重大危险源信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getDeptTree();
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