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
                <el-form-item label="人员" prop="personId">
                  <el-select v-model="queryParams.personId" placeholder="请选择人员" clearable filterable>
                    <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                  </el-select>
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
                <el-form-item label="证书名称" prop="certificateName">
                  <el-input v-model="queryParams.certificateName" placeholder="请输入证书名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="证书类型" prop="certificateType">
                  <el-select v-model="queryParams.certificateType" placeholder="请选择证书类型" clearable>
                    <el-option v-for="dict in base_person_certificate_certificate_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="资质过期" prop="expireStatus">
                  <el-select v-model="queryParams.expireStatus" placeholder="请选择资质过期" clearable>
                    <el-option label="有效期已过" :value="1" />
                    <el-option label="复审期已过" :value="2" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:personCertificate:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:personCertificate:query']"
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
                  v-hasPermi="['base:personCertificate:edit']"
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
                  v-hasPermi="['base:personCertificate:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:personCertificate:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table
            v-loading="loading"
            border
            :data="personCertificateList"
            @selection-change="handleSelectionChange"
            class="person-certificate-table"
          >
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="人员" align="center" prop="personName" />
            <el-table-column label="所属部门" align="center" prop="deptName" />
            <el-table-column label="证书类型" align="center" prop="certificateType">
              <template #default="scope">
                <dict-tag :options="base_person_certificate_certificate_type" :value="scope.row.certificateType" />
              </template>
            </el-table-column>
            <el-table-column label="证书名称" align="center" prop="certificateName" />
            <el-table-column label="证书编号" align="center" prop="certificateCode" />
            <el-table-column label="发证机构" align="center" prop="issuingAuthority" />
            <el-table-column label="有效时间" align="center" prop="effectiveStartDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.effectiveStartDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="过期时间" align="center" prop="effectiveEndDate" width="200">
              <template #default="scope">
                <span :style="{ color: getExpiredDays(scope.row.effectiveEndDate) ? '#f56c6c' : '' }">
                  {{ parseTime(scope.row.effectiveEndDate, '{y}-{m}-{d}') }}
                  <span v-if="getExpiredDays(scope.row.effectiveEndDate)" style="font-size: 12px; margin-left: 4px; font-weight: bold">
                    (已过期 {{ getExpiredDays(scope.row.effectiveEndDate) }} 天)
                  </span>
                </span>
              </template>
            </el-table-column>
            <el-table-column label="复审日期" align="center" prop="reviewExpirationDate" width="200">
              <template #default="scope">
                <span :style="{ color: getExpiredDays(scope.row.reviewExpirationDate) ? '#f56c6c' : '' }">
                  {{ parseTime(scope.row.reviewExpirationDate, '{y}-{m}-{d}') }}
                  <span v-if="getExpiredDays(scope.row.reviewExpirationDate)" style="font-size: 12px; margin-left: 4px; font-weight: bold">
                    (已过期 {{ getExpiredDays(scope.row.reviewExpirationDate) }} 天)
                  </span>
                </span>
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
                    v-hasPermi="['base:personCertificate:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:personCertificate:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:personCertificate:remove']"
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
<script setup name="PersonCertificate" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPersonCertificate, delPersonCertificate } from '@/api/base/personCertificate';
import { PersonCertificateVO, PersonCertificateQuery } from '@/api/base/personCertificate/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_person_certificate_certificate_type } = toRefs<any>(proxy?.useDict('base_person_certificate_certificate_type'));
const personCertificateList = ref<PersonCertificateVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const personOptions = ref<PersonVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, PersonCertificateQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    personId: undefined,
    certificateName: undefined,
    certificateType: undefined,
    deptId: undefined,
    expireStatus: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询人员资质信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPersonCertificate(queryParams.value);
  personCertificateList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询人员列表 */
const getPersonList = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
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
const handleSelectionChange = (selection: PersonCertificateVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/personCertificate/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: PersonCertificateVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/personCertificate/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: PersonCertificateVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除人员资质信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPersonCertificate(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/personCertificate/export',
    {
      ...queryParams.value
    },
    `人员资质信息${new Date().getTime()}.xlsx`
  );
};
/** 计算已过期天数 */
const getExpiredDays = (dateStr: string | Date | undefined | null) => {
  if (!dateStr) return null;
  const today = new Date();
  const targetDate = new Date(dateStr);
  if (isNaN(targetDate.getTime())) return null;
  // 标准化今天和目标日期为 0 点以精确计算天数
  const todayZero = new Date(today.getFullYear(), today.getMonth(), today.getDate());
  const targetZero = new Date(targetDate.getFullYear(), targetDate.getMonth(), targetDate.getDate());
  // 计算时间差并换算为天数
  const diffTime = todayZero.getTime() - targetZero.getTime();
  const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
  return diffDays > 0 ? diffDays : null;
};
onMounted(() => {
  getPersonList();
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
:deep(.person-certificate-table .upload-file-list .el-upload-list__item) {
  border: none;
}
</style>