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
                <el-form-item label="装置" prop="productionFacilityId">
                  <el-select v-model="queryParams.productionFacilityId" placeholder="请选择装置" clearable filterable style="width: 240px">
                    <el-option v-for="item in facilityOptions" :key="item.id" :label="item.productionFacilityName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="开停车类型" prop="startStopType">
                  <el-select v-model="queryParams.startStopType" placeholder="请选择类型" clearable style="width: 200px">
                    <el-option
                      v-for="dict in base_device_start_stop_info_start_stop_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>
                <el-form-item label="当前状态" prop="operationStatus">
                  <el-select v-model="queryParams.operationStatus" placeholder="请选择状态" clearable style="width: 200px">
                    <el-option
                      v-for="dict in base_device_maintenance_info_operation_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:deviceStartStopInfo:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:deviceStartStopInfo:query']"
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
                  v-hasPermi="['base:deviceStartStopInfo:edit']"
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
                  v-hasPermi="['base:deviceStartStopInfo:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:deviceStartStopInfo:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="deviceStartStopInfoList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="装置名称" align="center" prop="productionFacilityName" show-overflow-tooltip />
            <el-table-column label="装置编号" align="center" prop="productionFacilityCode" />
            <el-table-column label="重大危险源编码" align="center" prop="hazardCode" />
            <el-table-column label="开停车类型" align="center" prop="startStopType">
              <template #default="scope">
                <dict-tag :options="base_device_start_stop_info_start_stop_type" :value="scope.row.startStopType" />
              </template>
            </el-table-column>
            <el-table-column label="当前状态" align="center" prop="operationStatus">
              <template #default="scope">
                <dict-tag :options="base_device_maintenance_info_operation_status" :value="scope.row.operationStatus" />
              </template>
            </el-table-column>
            <el-table-column label="是否摘除联锁" align="center" prop="whetherRemove">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.whetherRemove" />
              </template>
            </el-table-column>
            <el-table-column label="责任人" align="center" prop="responsiblePerson" />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:deviceStartStopInfo:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:deviceStartStopInfo:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:deviceStartStopInfo:remove']"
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
<script setup name="DeviceStartStopInfo" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDeviceStartStopInfo, delDeviceStartStopInfo } from '@/api/base/deviceStartStopInfo';
import { DeviceStartStopInfoVO, DeviceStartStopInfoQuery, DeviceStartStopInfoForm } from '@/api/base/deviceStartStopInfo/types';
import { listAllProductionFacility } from '@/api/base/productionFacility';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_device_maintenance_info_operation_status, base_device_start_stop_info_start_stop_type, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_device_maintenance_info_operation_status', 'base_device_start_stop_info_start_stop_type', 'bus_yes_no')
);
const deviceStartStopInfoList = ref<DeviceStartStopInfoVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const facilityOptions = ref<any[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<DeviceStartStopInfoForm, DeviceStartStopInfoQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    productionFacilityId: undefined,
    startStopType: undefined,
    operationStatus: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询装置开停车管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDeviceStartStopInfo(queryParams.value);
  deviceStartStopInfoList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询基础选项 */
const getOptions = async () => {
  const res = await listAllProductionFacility();
  facilityOptions.value = res.data || [];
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
const handleSelectionChange = (selection: DeviceStartStopInfoVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/overhaulParking/deviceStartStopInfo/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: DeviceStartStopInfoVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/overhaulParking/deviceStartStopInfo/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: DeviceStartStopInfoVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除装置开停车管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDeviceStartStopInfo(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/deviceStartStopInfo/export',
    {
      ...queryParams.value
    },
    `装置开停车备案信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getOptions();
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