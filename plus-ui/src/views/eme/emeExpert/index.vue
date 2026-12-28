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
                <el-form-item label="专家姓名" prop="expertName">
                  <el-input v-model="queryParams.expertName" placeholder="请输入专家姓名" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="性别" prop="gender">
                  <el-select v-model="queryParams.gender" placeholder="请选择性别" clearable>
                    <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="学历" prop="degree">
                  <el-select v-model="queryParams.degree" placeholder="请选择学历" clearable>
                    <el-option v-for="dict in eme_eme_expert_degree" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="专家类型" prop="expertType">
                  <el-select v-model="queryParams.expertType" placeholder="请选择专家类型" clearable>
                    <el-option v-for="dict in eme_eme_expert_expert_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="专家级别" prop="exportLevel">
                  <el-select v-model="queryParams.exportLevel" placeholder="请选择专家级别" clearable>
                    <el-option v-for="dict in eme_eme_expert_export_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="擅长事故类型" prop="goodAccidentType">
                  <el-select v-model="queryParams.goodAccidentType" placeholder="请选择擅长事故类型" clearable>
                    <el-option v-for="dict in eme_eme_expert_good_accident_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="擅长工作类型" prop="goodWorkType">
                  <el-select v-model="queryParams.goodWorkType" placeholder="请选择擅长工作类型" clearable>
                    <el-option v-for="dict in eme_eme_expert_good_work_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="职称" prop="title">
                  <el-select v-model="queryParams.title" placeholder="请选择职称" clearable>
                    <el-option v-for="dict in eme_eme_expert_title" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeExpert:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['eme:emeExpert:query']"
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
                  v-hasPermi="['eme:emeExpert:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emeExpert:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeExpert:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeExpertList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="专家编码" align="center" prop="expertCode" />
            <el-table-column label="专家姓名" align="center" prop="expertName" />
            <el-table-column label="专家所在行政区域" align="center" prop="areaCode" />
            <el-table-column label="性别" align="center" prop="gender">
              <template #default="scope">
                <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
              </template>
            </el-table-column>
            <el-table-column label="学历" align="center" prop="degree">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_degree" :value="scope.row.degree" />
              </template>
            </el-table-column>
            <el-table-column label="专家类型" align="center" prop="expertType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_expert_type" :value="scope.row.expertType" />
              </template>
            </el-table-column>
            <el-table-column label="专家级别" align="center" prop="exportLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_export_level" :value="scope.row.exportLevel" />
              </template>
            </el-table-column>
            <el-table-column label="擅长事故类型" align="center" prop="goodAccidentType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_good_accident_type" :value="scope.row.goodAccidentType" />
              </template>
            </el-table-column>
            <el-table-column label="擅长工作类型" align="center" prop="goodWorkType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_good_work_type" :value="scope.row.goodWorkType" />
              </template>
            </el-table-column>
            <el-table-column label="专业" align="center" prop="major" />
            <el-table-column label="职称" align="center" prop="title">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_title" :value="scope.row.title" />
              </template>
            </el-table-column>
            <el-table-column label="联系方式" align="center" prop="phone" />
            <el-table-column label="电子邮箱" align="center" prop="email" />
            <el-table-column label="操作" align="center" fixed="right" width="180">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['eme:emeExpert:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['eme:emeExpert:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emeExpert:remove']"></el-button>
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
<script setup name="EmeExpert" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmeExpert, delEmeExpert } from '@/api/eme/emeExpert';
import { EmeExpertVO, EmeExpertQuery } from '@/api/eme/emeExpert/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const {
  eme_eme_expert_expert_type,
  eme_eme_expert_good_work_type,
  eme_eme_expert_title,
  eme_eme_expert_export_level,
  sys_user_sex,
  eme_eme_expert_good_accident_type,
  eme_eme_expert_degree
} = toRefs<any>(
  proxy?.useDict(
    'eme_eme_expert_expert_type',
    'eme_eme_expert_good_work_type',
    'eme_eme_expert_title',
    'eme_eme_expert_export_level',
    'sys_user_sex',
    'eme_eme_expert_good_accident_type',
    'eme_eme_expert_degree'
  )
);
const emeExpertList = ref<EmeExpertVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, EmeExpertQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    expertName: undefined,
    gender: undefined,
    degree: undefined,
    expertType: undefined,
    exportLevel: undefined,
    goodAccidentType: undefined,
    goodWorkType: undefined,
    title: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询应急专家列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeExpert(queryParams.value);
  emeExpertList.value = res.rows;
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
const handleSelectionChange = (selection: EmeExpertVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/eme/resource/emeExpert/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: EmeExpertVO, isEditMode: boolean = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/eme/resource/emeExpert/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeExpertVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除应急专家编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeExpert(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeExpert/export',
    {
      ...queryParams.value
    },
    `应急专家${new Date().getTime()}.xlsx`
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