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
                <el-form-item label="点位名称" prop="name">
                  <el-input v-model="queryParams.name" placeholder="请输入点位名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="工艺位号" prop="num">
                  <el-input v-model="queryParams.num" placeholder="请输入工艺位号" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="系统位号" prop="sysNum">
                  <el-input v-model="queryParams.sysNum" placeholder="请输入系统位号" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="运行状态" prop="runningStatus">
                  <el-select v-model="queryParams.runningStatus" placeholder="请选择运行状态" clearable>
                    <el-option v-for="dict in base_sensor_running_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="信号类型" prop="signalType">
                  <el-select v-model="queryParams.signalType" placeholder="请选择信号类型" clearable>
                    <el-option v-for="dict in base_sensor_signal_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="关联设备" prop="poiId">
                  <poi-select
                    v-model="queryParams.poiId"
                    v-model:poiName="queryParams.poiName"
                    v-model:poiType="queryParams.poiType"
                    placeholder="请选择关联设备"
                    clearable
                  />
                </el-form-item>
                <el-form-item label="所属部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="enabledDeptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择所属部门"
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:sensor:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['base:sensor:query']"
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
                  v-hasPermi="['base:sensor:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:sensor:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:sensor:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border stripe :data="sensorList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="点位名称" align="center" prop="name" min-width="150" show-overflow-tooltip />
            <el-table-column label="工艺位号" align="center" prop="num" width="120" show-overflow-tooltip />
            <el-table-column label="系统位号" align="center" prop="sysNum" width="120" show-overflow-tooltip />
            <el-table-column label="所属部门" align="center" prop="deptName" width="100" show-overflow-tooltip />
            <el-table-column label="设备ID" align="center" prop="poiId" width="100" show-overflow-tooltip />
            <el-table-column label="设备类型" align="center" prop="poiType" width="100">
              <template #default="scope">
                <dict-tag :options="base_sensor_poi_type" :value="scope.row.poiType" />
              </template>
            </el-table-column>
            <el-table-column label="设备名称" align="center" prop="poiName" show-overflow-tooltip />
            <el-table-column label="传感器类别" align="center" prop="sensorType" width="120">
              <template #default="scope">
                <dict-tag :options="base_sensor_sensor_type" :value="scope.row.sensorType" />
              </template>
            </el-table-column>
            <el-table-column label="监测项" align="center" prop="indicatorType" width="120" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="base_sensor_indicator_type" :value="scope.row.indicatorType" />
              </template>
            </el-table-column>
            <el-table-column label="参数单位" align="center" prop="indicatorUnit" width="80">
              <template #default="scope">
                <dict-tag :options="base_sensor_indicator_unit" :value="scope.row.indicatorUnit" />
              </template>
            </el-table-column>
            <el-table-column label="运行状态" align="center" prop="runningStatus" width="100">
              <template #default="scope">
                <dict-tag :options="base_sensor_running_status" :value="scope.row.runningStatus" />
              </template>
            </el-table-column>
            <el-table-column label="量程上限" align="center" prop="rangeTop" width="100" />
            <el-table-column label="量程下限" align="center" prop="rangeBottom" width="100" />
            <el-table-column label="信号类型" align="center" prop="signalType" width="100">
              <template #default="scope">
                <dict-tag :options="base_sensor_signal_type" :value="scope.row.signalType" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['base:sensor:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:sensor:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:sensor:remove']"></el-button>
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
<script setup name="Sensor" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { useRouter } from 'vue-router';
import { ComponentInternalInstance } from 'vue';
import { listSensor, delSensor } from '@/api/base/sensor';
import { SensorVO, SensorQuery } from '@/api/base/sensor/types';
import userApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import PoiSelect from '@/components/PoiSelect/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_sensor_signal_type,
  base_sensor_poi_type,
  base_sensor_sensor_type,
  base_sensor_indicator_type,
  base_sensor_indicator_unit,
  base_sensor_running_status
} = toRefs<any>(
  proxy?.useDict(
    'base_sensor_signal_type',
    'base_sensor_poi_type',
    'base_sensor_sensor_type',
    'base_sensor_indicator_type',
    'base_sensor_indicator_unit',
    'base_sensor_running_status'
  )
);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const sensorList = ref<SensorVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const router = useRouter();
const queryFormRef = ref<any>(null);
const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    num: undefined,
    sysNum: undefined,
    runningStatus: undefined,
    signalType: undefined,
    poiId: undefined,
    poiName: undefined,
    poiType: undefined,
    deptId: undefined,
    params: {}
  } as any // 此处使用 any 避开严格类型检查，确保搜索参数灵活性
});
const { queryParams } = toRefs(data);
/** 获取部门树 */
const getDeptTree = async () => {
  const res = await userApi.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept: any) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 查询传感器基础列表 */
const getList = async () => {
  loading.value = true;
  try {
    const res = await listSensor(queryParams.value);
    sensorList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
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
  // 手动重置业务选择器相关参数
  queryParams.value.poiId = undefined;
  queryParams.value.poiName = undefined;
  queryParams.value.poiType = undefined;
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: SensorVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push({ path: '/danger/sensor/add' });
};
/** 修改按钮操作 */
const handleUpdate = (row?: SensorVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push({ path: '/danger/sensor/' + _id, query: { edit: String(isEditMode) } });
};
/** 删除按钮操作 */
const handleDelete = async (row?: SensorVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除传感器基础编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delSensor(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/sensor/export',
    {
      ...queryParams.value
    },
    `传感器${new Date().getTime()}.xlsx`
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
<style scoped>
.w-full {
  width: 100%;
}
</style>