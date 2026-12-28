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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="110px">
                <el-form-item label="仓库名称" prop="warehouseName">
                  <el-input v-model="queryParams.warehouseName" placeholder="请输入仓库名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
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
                <el-form-item label="所属重大危险源" prop="dangerId">
                  <el-select v-model="queryParams.dangerId" placeholder="请选择所属重大危险源" clearable filterable>
                    <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="所属库区" prop="warehouseAreaId">
                  <el-select v-model="queryParams.warehouseAreaId" placeholder="请选择所属库区" clearable filterable>
                    <el-option v-for="item in warehouseAreaOptions" :key="item.id" :label="item.warehouseAreaName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="运行状态" prop="runningStatus">
                  <el-select v-model="queryParams.runningStatus" placeholder="请选择运行状态" clearable>
                    <el-option v-for="dict in base_tank_equip_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:warehouse:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:warehouse:query']"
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
                  v-hasPermi="['base:warehouse:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:warehouse:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:warehouse:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="warehouseList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="false" />
            <el-table-column label="仓库名称" align="center" prop="warehouseName" show-overflow-tooltip />
            <el-table-column label="仓库编号" align="center" prop="warehouseNo" show-overflow-tooltip />
            <el-table-column label="所属部门" align="center" prop="deptName" show-overflow-tooltip />
            <el-table-column label="所属重大危险源" align="center" prop="hazardName" show-overflow-tooltip />
            <el-table-column label="所属库区" align="center" prop="warehouseAreaName" show-overflow-tooltip />
            <el-table-column label="投产日期" align="center" prop="startDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="运行状态" align="center" prop="runningStatus">
              <template #default="scope">
                <dict-tag :options="base_tank_equip_status" :value="scope.row.runningStatus" />
              </template>
            </el-table-column>
            <el-table-column label="有无防火墙" align="center" prop="firewallStatus">
              <template #default="scope">
                <dict-tag :options="base_warehouse_firewall_status" :value="scope.row.firewallStatus" />
              </template>
            </el-table-column>
            <el-table-column label="仓库管理员" align="center" prop="manager" />
            <el-table-column label="联系方式" align="center" prop="contact" />
            <el-table-column label="操作" align="center" fixed="right" width="120px" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:warehouse:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:warehouse:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:warehouse:remove']"></el-button>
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
<script setup name="Warehouse" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listWarehouse, delWarehouse } from '@/api/base/warehouse';
import { WarehouseVO, WarehouseQuery } from '@/api/base/warehouse/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { listAllWarehouseArea } from '@/api/base/warehouseArea';
import { WarehouseAreaVO } from '@/api/base/warehouseArea/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_warehouse_warehouse_structure, base_warehouse_warehouse_form, base_warehouse_firewall_status, base_tank_equip_status } = toRefs<any>(
  proxy?.useDict('base_warehouse_warehouse_structure', 'base_warehouse_warehouse_form', 'base_warehouse_firewall_status', 'base_tank_equip_status')
);
const warehouseList = ref<WarehouseVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dangerOptions = ref<DangerVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const warehouseAreaOptions = ref<WarehouseAreaVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, WarehouseQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    warehouseName: undefined,
    warehouseAreaId: undefined,
    dangerId: undefined,
    runningStatus: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询仓库列表 */
const getList = async () => {
  loading.value = true;
  const res = await listWarehouse(queryParams.value);
  warehouseList.value = res.rows;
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
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 查询库区列表 */
const getWarehouseAreaList = async () => {
  const res = await listAllWarehouseArea();
  warehouseAreaOptions.value = res.data || [];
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
const handleSelectionChange = (selection: WarehouseVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/importDevice/warehouse/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: WarehouseVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/importDevice/warehouse/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: WarehouseVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除仓库编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delWarehouse(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/warehouse/export',
    {
      ...queryParams.value
    },
    `仓库信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getDeptTree();
  getDangerList();
  getWarehouseAreaList();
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