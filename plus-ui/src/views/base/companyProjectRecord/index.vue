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
                <el-form-item label="项目名称" prop="projectName">
                  <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="项目类型" prop="projectType">
                  <el-select v-model="queryParams.projectType" placeholder="请选择项目类型" clearable>
                    <el-option v-for="dict in base_company_project_record_project_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="项目状态" prop="projectStatus">
                  <el-select v-model="queryParams.projectStatus" placeholder="请选择项目状态" clearable>
                    <el-option v-for="dict in base_company_project_record_project_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:companyProjectRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:companyProjectRecord:query']"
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
                  v-hasPermi="['base:companyProjectRecord:edit']"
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
                  v-hasPermi="['base:companyProjectRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:companyProjectRecord:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="companyProjectRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="" align="center" prop="id" v-if="false" />
            <el-table-column label="项目名称" align="center" prop="projectName" show-overflow-tooltip />
            <el-table-column label="项目类型" align="center" prop="projectType">
              <template #default="scope">
                <dict-tag :options="base_company_project_record_project_type" :value="scope.row.projectType" />
              </template>
            </el-table-column>
            <el-table-column label="装置编码" align="center" prop="deviceCode" show-overflow-tooltip />
            <el-table-column label="装置名称" align="center" prop="deviceName" show-overflow-tooltip />
            <el-table-column label="项目开始日期" align="center" prop="projectBeginDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.projectBeginDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="项目结束日期" align="center" prop="projectEndDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.projectEndDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="项目状态" align="center" prop="projectStatus">
              <template #default="scope">
                <dict-tag :options="base_company_project_record_project_status" :value="scope.row.projectStatus" />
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
                    v-hasPermi="['base:companyProjectRecord:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:companyProjectRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:companyProjectRecord:remove']"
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
<script setup name="CompanyProjectRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listCompanyProjectRecord, delCompanyProjectRecord } from '@/api/base/companyProjectRecord';
import { CompanyProjectRecordVO, CompanyProjectRecordQuery } from '@/api/base/companyProjectRecord/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_company_project_record_project_type, base_company_project_record_project_status } = toRefs<any>(
  proxy?.useDict('base_company_project_record_project_type', 'base_company_project_record_project_status')
);
const companyProjectRecordList = ref<CompanyProjectRecordVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, CompanyProjectRecordQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    projectName: undefined,
    projectType: undefined,
    projectStatus: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询三同时列表 */
const getList = async () => {
  loading.value = true;
  const res = await listCompanyProjectRecord(queryParams.value);
  companyProjectRecordList.value = res.rows;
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
const handleSelectionChange = (selection: CompanyProjectRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/companyProjectRecord/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: CompanyProjectRecordVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/companyProjectRecord/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: CompanyProjectRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除三同时编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delCompanyProjectRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/companyProjectRecord/export',
    {
      ...queryParams.value
    },
    `三同时信息${new Date().getTime()}.xlsx`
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