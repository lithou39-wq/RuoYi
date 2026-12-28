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
                <el-form-item label="储罐名称" prop="tankName">
                  <el-input v-model="queryParams.tankName" placeholder="请输入储罐名称" clearable @keyup.enter="handleQuery" />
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
                <el-form-item label="所属罐区" prop="tankAreaId">
                  <el-select v-model="queryParams.tankAreaId" placeholder="请选择所属罐区" clearable filterable>
                    <el-option v-for="item in tankAreaOptions" :key="item.id" :label="item.tankAreaName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="储罐类型" prop="tankType">
                  <el-select v-model="queryParams.tankType" placeholder="请选择储罐类型" clearable>
                    <el-option v-for="dict in base_tank_tank_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="运行状态" prop="equipStatus">
                  <el-select v-model="queryParams.equipStatus" placeholder="请选择运行状态" clearable>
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:tank:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['base:tank:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate(undefined, true)" v-hasPermi="['base:tank:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:tank:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:tank:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tankList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="储罐名称" align="center" prop="tankName" show-overflow-tooltip />
            <el-table-column label="储罐编码" align="center" prop="tankCode" show-overflow-tooltip />
            <el-table-column label="所属部门" align="center" prop="deptName" show-overflow-tooltip />
            <el-table-column label="所属重大危险源" align="center" prop="hazardName" show-overflow-tooltip />
            <el-table-column label="所属罐区" align="center" prop="tankAreaName" show-overflow-tooltip />
            <el-table-column label="物质类别" align="center" prop="materialCategory">
              <template #default="scope">
                <dict-tag :options="base_tank_material_category" :value="scope.row.materialCategory" />
              </template>
            </el-table-column>
            <el-table-column label="介质形态" align="center" prop="mediumStatus">
              <template #default="scope">
                <dict-tag :options="base_tank_medium_status" :value="scope.row.mediumStatus" />
              </template>
            </el-table-column>
            <el-table-column label="储罐形式" align="center" prop="tankForm">
              <template #default="scope">
                <dict-tag :options="base_tank_tank_form" :value="scope.row.tankForm" />
              </template>
            </el-table-column>
            <el-table-column label="储罐容积(m³)" align="center" prop="tankCapacity" />
            <el-table-column label="投用日期" align="center" prop="useDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.useDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="运行状态" align="center" prop="equipStatus">
              <template #default="scope">
                <dict-tag :options="base_tank_equip_status" :value="scope.row.equipStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['base:tank:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:tank:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:tank:remove']"></el-button>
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
<script setup name="Tank" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTank, delTank } from '@/api/base/tank';
import { TankVO, TankQuery } from '@/api/base/tank/types';
import { listAllTankArea } from '@/api/base/tankArea';
import { TankAreaVO } from '@/api/base/tankArea/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_tank_pressure_type,
  base_tank_material_category,
  base_tank_medium_status,
  base_tank_tank_form,
  base_tank_temperature_type,
  base_tank_equip_status,
  base_tank_tank_location_category,
  base_tank_tank_type,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'base_tank_pressure_type',
    'base_tank_material_category',
    'base_tank_medium_status',
    'base_tank_tank_form',
    'base_tank_temperature_type',
    'base_tank_equip_status',
    'base_tank_tank_location_category',
    'base_tank_tank_type',
    'bus_yes_no'
  )
);
const tankList = ref<TankVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const tankAreaOptions = ref<TankAreaVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, TankQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    tankName: undefined,
    tankCode: undefined,
    tankAreaId: undefined,
    tankType: undefined,
    dangerId: undefined,
    equipStatus: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询储罐列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTank(queryParams.value);
  tankList.value = res.rows;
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
const handleSelectionChange = (selection: TankVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/importDevice/tank/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: TankVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/importDevice/tank/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: TankVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除储罐编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTank(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/tank/export',
    {
      ...queryParams.value
    },
    `储罐信息${new Date().getTime()}.xlsx`
  );
};
/** 查询罐区列表 */
const getTankAreaList = async () => {
  const res = await listAllTankArea();
  tankAreaOptions.value = res.data || [];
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
onMounted(() => {
  getTankAreaList();
  getDeptTree();
  getDangerList();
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