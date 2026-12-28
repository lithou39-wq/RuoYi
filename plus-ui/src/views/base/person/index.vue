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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="180px">
                <el-form-item label="人员名称" prop="name">
                  <el-input v-model="queryParams.name" placeholder="请输入人员名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="人员类型" prop="personType">
                  <el-select v-model="queryParams.personType" placeholder="请选择人员类型" clearable>
                    <el-option v-for="dict in base_person_record_person_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="手机号码" prop="mobile">
                  <el-input v-model="queryParams.mobile" placeholder="请输入手机号码" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="是否特种作业人员" prop="isSecurityBuilderPeople">
                  <el-select v-model="queryParams.isSecurityBuilderPeople" placeholder="请选择是否特种作业人员" clearable>
                    <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="人员状态" prop="status">
                  <el-select v-model="queryParams.status" placeholder="请选择人员状态" clearable>
                    <el-option v-for="dict in base_person_record_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:person:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['base:person:query']"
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
                  v-hasPermi="['base:person:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:person:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:person:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="personList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="" align="center" prop="id" v-if="false" />
            <el-table-column label="人员名称" align="center" prop="name" />
            <el-table-column label="工号" align="center" prop="jobCode" />
            <el-table-column label="人员类型" align="center" prop="personType">
              <template #default="scope">
                <dict-tag :options="base_person_record_person_type" :value="scope.row.personType" />
              </template>
            </el-table-column>
            <el-table-column label="手机号码" align="center" prop="mobile" />
            <el-table-column label="性别" align="center" prop="gender">
              <template #default="scope">
                <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
              </template>
            </el-table-column>
            <el-table-column label="所学专业" align="center" prop="majorType">
              <template #default="scope">
                <dict-tag :options="base_person_record_major_type" :value="scope.row.majorType" />
              </template>
            </el-table-column>
            <el-table-column label="职务" align="center" prop="duties" />
            <el-table-column label="入职时间" align="center" prop="entryDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.entryDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="是否具备化工学历背景" align="center" prop="chemicalDiploma">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.chemicalDiploma" />
              </template>
            </el-table-column>
            <el-table-column label="是否专职安全人员" align="center" prop="isSafetyProduceManagePeople">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSafetyProduceManagePeople" />
              </template>
            </el-table-column>
            <el-table-column label="是否特种作业人员" align="center" prop="isSecurityBuilderPeople">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSecurityBuilderPeople" />
              </template>
            </el-table-column>
            <el-table-column label="是否注册安全工程师" align="center" prop="isRegisterSecurityPeople">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isRegisterSecurityPeople" />
              </template>
            </el-table-column>
            <el-table-column label="人员状态" align="center" prop="status">
              <template #default="scope">
                <dict-tag :options="base_person_record_status" :value="scope.row.status" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['base:person:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:person:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:person:remove']"></el-button>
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
<script setup name="Person" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPerson, delPerson } from '@/api/base/person';
import { PersonVO, PersonQuery } from '@/api/base/person/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_person_record_major_type,
  base_person_record_status,
  base_person_record_security_qualication_type,
  base_company_certificate_cert_type,
  base_person_record_person_type,
  sys_user_sex,
  base_person_record_education,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'base_person_record_major_type',
    'base_person_record_status',
    'base_person_record_security_qualication_type',
    'base_company_certificate_cert_type',
    'base_person_record_person_type',
    'sys_user_sex',
    'base_person_record_education',
    'bus_yes_no'
  )
);
const personList = ref<PersonVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, PersonQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    personType: undefined,
    mobile: undefined,
    isSecurityBuilderPeople: undefined,
    status: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询人员基础信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPerson(queryParams.value);
  personList.value = res.rows;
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
const handleSelectionChange = (selection: PersonVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/person/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: PersonVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/person/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: PersonVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除人员基础信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPerson(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/person/export',
    {
      ...queryParams.value
    },
    `人员基础信息${new Date().getTime()}.xlsx`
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