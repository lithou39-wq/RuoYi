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
                <el-form-item label="生产装置名称" prop="productionFacilityName">
                  <el-input v-model="queryParams.productionFacilityName" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="涉及重大危险源" prop="dangerId">
                  <el-select v-model="queryParams.dangerId" placeholder="请选择" clearable filterable>
                    <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="涉及危化品" prop="sdsId">
                  <el-select v-model="queryParams.sdsId" placeholder="请选择" clearable filterable>
                    <el-option v-for="item in sdsOptions" :key="item.id" :label="item.sdsName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="涉及重点工艺" prop="processId">
                  <el-select v-model="queryParams.processId" placeholder="请选择" clearable filterable>
                    <el-option v-for="item in processOptions" :key="item.id" :label="item.processName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="运行状态" prop="runningStatus">
                  <el-select v-model="queryParams.runningStatus" placeholder="请选择" clearable>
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:productionFacility:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:productionFacility:query']"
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
                  v-hasPermi="['base:productionFacility:edit']"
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
                  v-hasPermi="['base:productionFacility:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:productionFacility:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="productionFacilityList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="生产装置名称" align="center" prop="productionFacilityName" />
            <el-table-column label="生产装置编码" align="center" prop="productionFacilityCode" />
            <el-table-column label="运行状态" align="center" prop="runningStatus">
              <template #default="scope">
                <dict-tag :options="base_tank_equip_status" :value="scope.row.runningStatus" />
              </template>
            </el-table-column>
            <el-table-column label="是否关键装置" align="center" prop="isKeyImport">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isKeyImport" />
              </template>
            </el-table-column>
            <el-table-column label="涉及重大危险源" align="center" prop="hazardName" show-overflow-tooltip />
            <el-table-column label="涉及危化品" align="center" prop="sdsName" show-overflow-tooltip />
            <el-table-column label="涉及重点工艺" align="center" prop="processName" show-overflow-tooltip />
            <el-table-column label="关联设备" align="center" prop="equipmentName" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:productionFacility:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:productionFacility:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:productionFacility:remove']"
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
<script setup name="ProductionFacility" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listProductionFacility, delProductionFacility } from '@/api/base/productionFacility';
import { ProductionFacilityVO } from '@/api/base/productionFacility/types';
import { listAllDanger } from '@/api/base/danger';
import { listAllSds } from '@/api/base/sds';
import { listAllProcess } from '@/api/base/process';
import { listAllEquipmentRecord } from '@/api/base/equipmentRecord';
import { DangerVO } from '@/api/base/danger/types';
import { SdsVO } from '@/api/base/sds/types';
import { ProcessVO } from '@/api/base/process/types';
import { EquipmentRecordVO } from '@/api/base/equipmentRecord/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_tank_equip_status, bus_yes_no } = toRefs<any>(proxy?.useDict('base_tank_equip_status', 'bus_yes_no'));
const productionFacilityList = ref<ProductionFacilityVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dangerOptions = ref<DangerVO[]>([]);
const sdsOptions = ref<SdsVO[]>([]);
const processOptions = ref<ProcessVO[]>([]);
const equipmentOptions = ref<EquipmentRecordVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, any>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    productionFacilityName: undefined,
    productionFacilityCode: undefined,
    dangerId: undefined,
    sdsId: undefined,
    processId: undefined,
    runningStatus: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询生产装置列表 */
const getList = async () => {
  loading.value = true;
  const res = await listProductionFacility(queryParams.value);
  productionFacilityList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 获取选项列表 */
const getOptions = async () => {
  const [dangerRes, sdsRes, processRes, equipmentRes] = await Promise.all([
    listAllDanger(),
    listAllSds(),
    listAllProcess(),
    listAllEquipmentRecord()
  ]);
  dangerOptions.value = dangerRes.data || [];
  sdsOptions.value = sdsRes.data || [];
  processOptions.value = processRes.data || [];
  equipmentOptions.value = equipmentRes.data || [];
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
const handleSelectionChange = (selection: ProductionFacilityVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/importDevice/productionFacility/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: ProductionFacilityVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/importDevice/productionFacility/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: ProductionFacilityVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除生产装置编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delProductionFacility(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/productionFacility/export',
    {
      ...queryParams.value
    },
    `生产装置信息${new Date().getTime()}.xlsx`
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