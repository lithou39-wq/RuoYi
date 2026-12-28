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
                <el-form-item label="第三方单位" prop="thirdUnitsId">
                  <el-select v-model="queryParams.thirdUnitsId" placeholder="请选择单位" clearable filterable>
                    <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="姓名" prop="personName">
                  <el-input v-model="queryParams.personName" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="性别" prop="gender">
                  <el-select v-model="queryParams.gender" placeholder="请选择" clearable>
                    <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="学历" prop="education">
                  <el-select v-model="queryParams.education" placeholder="请选择" clearable>
                    <el-option v-for="dict in base_person_record_education" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['third:unitsPerson:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['third:unitsPerson:query']"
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
                  v-hasPermi="['third:unitsPerson:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['third:unitsPerson:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['third:unitsPerson:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="unitsPersonList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="姓名" align="center" prop="personName" />
            <el-table-column label="第三方单位" align="center" prop="thirdUnitsName" show-overflow-tooltip />
            <el-table-column label="性别" align="center" prop="gender">
              <template #default="scope">
                <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
              </template>
            </el-table-column>
            <el-table-column label="状态" align="center" prop="status">
              <template #default="scope">
                <dict-tag :options="third_units_unit_status" :value="scope.row.status" />
              </template>
            </el-table-column>
            <el-table-column label="学历" align="center" prop="education">
              <template #default="scope">
                <dict-tag :options="base_person_record_education" :value="scope.row.education" />
              </template>
            </el-table-column>
            <el-table-column label="联系电话" align="center" prop="mobilePhone" />
            <el-table-column label="是否高风险岗位" align="center" prop="whetherRisk">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.whetherRisk" />
              </template>
            </el-table-column>
            <el-table-column label="是否特种作业人员" align="center" prop="isSecurityBuilderPeople" min-width="150" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSecurityBuilderPeople" />
              </template>
            </el-table-column>
            <el-table-column label="是否注册安全工程师" align="center" prop="isRegisterSecurityPeople" min-width="160" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isRegisterSecurityPeople" />
              </template>
            </el-table-column>
            <el-table-column label="是否专职安全人员" align="center" prop="isSafetyProduceManagePeople" min-width="150" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSafetyProduceManagePeople" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['third:unitsPerson:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['third:unitsPerson:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['third:unitsPerson:remove']"></el-button>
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
<script setup name="UnitsPerson" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listUnitsPerson, delUnitsPerson } from '@/api/third/unitsPerson';
import { UnitsPersonVO, UnitsPersonQuery } from '@/api/third/unitsPerson/types';
import { listAllUnits } from '@/api/third/units';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_unit_status, sys_user_sex, base_person_record_education, bus_yes_no } = toRefs<any>(
  proxy?.useDict('third_units_unit_status', 'sys_user_sex', 'base_person_record_education', 'bus_yes_no')
);
const unitsPersonList = ref<UnitsPersonVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const unitOptions = ref<any[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, UnitsPersonQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    thirdUnitsId: undefined,
    personName: undefined,
    gender: undefined,
    education: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询第三方单位人员列表 */
const getList = async () => {
  loading.value = true;
  const res = await listUnitsPerson(queryParams.value);
  unitsPersonList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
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
const handleSelectionChange = (selection: UnitsPersonVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/third/unitsPerson/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: UnitsPersonVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/third/unitsPerson/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: UnitsPersonVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除第三方单位人员编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delUnitsPerson(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'third/unitsPerson/export',
    {
      ...queryParams.value
    },
    `第三方单位人员信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getUnitsList();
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