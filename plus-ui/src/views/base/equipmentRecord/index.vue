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
                <el-form-item label="设备名称" prop="name">
                  <el-input v-model="queryParams.name" placeholder="请输入设备名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="责任人" prop="dutyPerson">
                  <el-input v-model="queryParams.dutyPerson" placeholder="请输入责任人" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="设备类型" prop="type">
                  <el-select v-model="queryParams.type" placeholder="请选择设备类型" clearable>
                    <el-option v-for="dict in base_equipment_record_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="设备主次" prop="relation">
                  <el-select v-model="queryParams.relation" placeholder="请选择设备主次" clearable>
                    <el-option v-for="dict in base_equipment_record_relation" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="是否特种设备" prop="isSpecialEquipment">
                  <el-select v-model="queryParams.isSpecialEquipment" placeholder="请选择" clearable>
                    <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="是否报废" prop="scrap">
                  <el-select v-model="queryParams.scrap" placeholder="请选择" clearable>
                    <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:equipmentRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:equipmentRecord:query']"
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
                  v-hasPermi="['base:equipmentRecord:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:equipmentRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:equipmentRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="equipmentRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="设备名称" align="center" prop="name" />
            <el-table-column label="所属部门" align="center" prop="deptName" />
            <el-table-column label="设备位号" align="center" prop="machineNo" />
            <el-table-column label="设备类型" align="center" prop="type">
              <template #default="scope">
                <dict-tag :options="base_equipment_record_type" :value="scope.row.type" />
              </template>
            </el-table-column>
            <el-table-column label="设备主次" align="center" prop="relation">
              <template #default="scope">
                <dict-tag :options="base_equipment_record_relation" :value="scope.row.relation" />
              </template>
            </el-table-column>
            <el-table-column label="是否特种设备" align="center" prop="isSpecialEquipment">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSpecialEquipment" />
              </template>
            </el-table-column>
            <el-table-column label="设备状态" align="center" prop="equipmentStatus">
              <template #default="scope">
                <dict-tag :options="base_equipment_record_equipment_status" :value="scope.row.equipmentStatus" />
              </template>
            </el-table-column>
            <el-table-column label="是否报废" align="center" prop="scrap">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.scrap" />
              </template>
            </el-table-column>
            <el-table-column label="责任人" align="center" prop="dutyPerson" />
            <el-table-column label="联系方式" align="center" prop="dutyPersonTel" />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:equipmentRecord:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:equipmentRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:equipmentRecord:remove']"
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
<script setup name="EquipmentRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEquipmentRecord, delEquipmentRecord } from '@/api/base/equipmentRecord';
import { EquipmentRecordVO, EquipmentRecordQuery } from '@/api/base/equipmentRecord/types';
import { useRouter } from 'vue-router';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_equipment_record_type, base_equipment_record_relation, base_equipment_record_equipment_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_equipment_record_type', 'base_equipment_record_relation', 'base_equipment_record_equipment_status', 'bus_yes_no')
);
const equipmentRecordList = ref<EquipmentRecordVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, EquipmentRecordQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    machineNo: undefined,
    type: undefined,
    relation: undefined,
    isSpecialEquipment: undefined,
    scrap: undefined,
    dutyPerson: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询设备台账管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEquipmentRecord(queryParams.value);
  equipmentRecordList.value = res.rows;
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
const handleSelectionChange = (selection: EquipmentRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/importDevice/equipmentRecord/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: EquipmentRecordVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/importDevice/equipmentRecord/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: EquipmentRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除设备台账管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEquipmentRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/equipmentRecord/export',
    {
      ...queryParams.value
    },
    `设备台账信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getDeptTree();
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