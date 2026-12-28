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
                <el-form-item label="设备名称" prop="name">
                  <el-input v-model="queryParams.name" placeholder="请输入设备名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="设备编码" prop="code">
                  <el-input v-model="queryParams.code" placeholder="请输入设备编码" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="在线状态" prop="onlineStatus">
                  <el-select v-model="queryParams.onlineStatus" placeholder="请选择在线状态" clearable>
                    <el-option v-for="dict in closed_equipment_online_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
                  </el-select>
                </el-form-item>
                <el-form-item label="设备类型" prop="type">
                  <el-select v-model="queryParams.type" placeholder="请选择设备类型" clearable>
                    <el-option v-for="dict in closed_equipment_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['closed:equipment:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="View" :disabled="single" @click="handleUpdate()" v-hasPermi="['closed:equipment:query']"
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
                  v-hasPermi="['closed:equipment:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['closed:equipment:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['closed:equipment:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>

          <el-table v-loading="loading" border :data="equipmentList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="设备名称" align="center" prop="name" />
            <el-table-column label="设备编码" align="center" prop="code" />
            <el-table-column label="在线状态" align="center" prop="onlineStatus">
              <template #default="scope">
                <dict-tag :options="closed_equipment_online_status" :value="scope.row.onlineStatus" />
              </template>
            </el-table-column>
            <el-table-column label="设备类型" align="center" prop="type">
              <template #default="scope">
                <dict-tag :options="closed_equipment_type" :value="scope.row.type" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['closed:equipment:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['closed:equipment:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['closed:equipment:remove']"></el-button>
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

<script setup name="Equipment" lang="ts">
import { ref, reactive, onMounted, getCurrentInstance, ComponentInternalInstance, toRefs, computed } from 'vue';
import type { ElFormInstance } from 'element-plus';
import { listEquipment, delEquipment } from '@/api/closed/equipment';
import { EquipmentVO, EquipmentQuery } from '@/api/closed/equipment/types';
import { useRoute } from 'vue-router';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';

const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { closed_equipment_online_status, closed_equipment_type } = toRefs<any>(
  proxy?.useDict('closed_equipment_online_status', 'closed_equipment_type')
);

const equipmentList = ref<EquipmentVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();

const queryParams = reactive<EquipmentQuery>({
  pageNum: 1,
  pageSize: 10,
  name: undefined,
  code: undefined,
  onlineStatus: undefined,
  checkpointId: undefined,
  type: undefined,
  createDept: undefined,
  createBy: undefined,
  tenantId: undefined,
  params: {}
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

/** 查询设备管理列表 */
const getList = async () => {
  loading.value = true;
  try {
    const res = await listEquipment(queryParams);
    equipmentList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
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
const handleSelectionChange = (selection: EquipmentVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  proxy?.$router.push('/close/cardOrAccess/closedEquipment/add');
};

/** 修改按钮操作 */
const handleUpdate = (row?: EquipmentVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  proxy?.$router.push(`/close/cardOrAccess/closedEquipment/${_id}?edit=${isEditMode}`);
};

/** 删除按钮操作 */
const handleDelete = async (row?: EquipmentVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除设备管理编号为"' + _ids + '"的数据项？');
  await delEquipment(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'closed/equipment/export',
    {
      ...queryParams
    },
    `设备管理${new Date().getTime()}.xlsx`
  );
};

onMounted(() => {
  getList();
});
</script>
