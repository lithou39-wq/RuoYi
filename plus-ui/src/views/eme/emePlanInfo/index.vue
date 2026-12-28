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
                <el-form-item label="部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="deptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择部门"
                    check-strictly
                    clearable
                  />
                </el-form-item>
                <el-form-item label="预案名称" prop="planName">
                  <el-input v-model="queryParams.planName" placeholder="请输入预案名称" clearable />
                </el-form-item>
                <el-form-item label="预案类别" prop="planType">
                  <el-select v-model="queryParams.planType" placeholder="请选择预案类别" clearable>
                    <el-option v-for="dict in eme_eme_plan_info_plan_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="预案等级" prop="planLevel">
                  <el-select v-model="queryParams.planLevel" placeholder="请选择预案等级" clearable>
                    <el-option v-for="dict in eme_eme_plan_info_plan_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="响应等级" prop="responseLevel">
                  <el-select v-model="queryParams.responseLevel" placeholder="请选择响应等级" clearable>
                    <el-option v-for="dict in eme_eme_plan_info_response_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="事故类型" prop="accidentType">
                  <el-select v-model="queryParams.accidentType" placeholder="请选择事故类型" clearable>
                    <el-option v-for="dict in eme_eme_plan_info_accident_type" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emePlanInfo:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['eme:emePlanInfo:query']"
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
                  v-hasPermi="['eme:emePlanInfo:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emePlanInfo:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emePlanInfo:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emePlanInfoList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="部门" align="center" prop="deptName" />
            <el-table-column label="预案名称" align="center" prop="planName" show-overflow-tooltip />
            <el-table-column label="预案类别" align="center" prop="planType">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_info_plan_type" :value="scope.row.planType" />
              </template>
            </el-table-column>
            <el-table-column label="预案等级" align="center" prop="planLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_info_plan_level" :value="scope.row.planLevel" />
              </template>
            </el-table-column>
            <el-table-column label="响应等级" align="center" prop="responseLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_info_response_level" :value="scope.row.responseLevel" />
              </template>
            </el-table-column>
            <el-table-column label="事故类型" align="center" prop="accidentType" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_info_accident_type" :value="scope.row.accidentType" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="200" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['eme:emePlanInfo:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emePlanInfo:remove']"></el-button>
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
<script setup name="EmePlanInfo" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmePlanInfo, delEmePlanInfo } from '@/api/eme/emePlanInfo';
import api from '@/api/system/user';
import { EmePlanInfoVO, EmePlanInfoQuery } from '@/api/eme/emePlanInfo/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  eme_eme_plan_info_record_depart_nature,
  eme_eme_plan_info_plan_reviewed_state,
  eme_eme_plan_info_accident_type,
  eme_eme_plan_info_plan_type,
  eme_eme_plan_info_plan_level,
  eme_eme_plan_info_plan_reviewed_comments,
  eme_eme_plan_info_response_level,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'eme_eme_plan_info_record_depart_nature',
    'eme_eme_plan_info_plan_reviewed_state',
    'eme_eme_plan_info_accident_type',
    'eme_eme_plan_info_plan_type',
    'eme_eme_plan_info_plan_level',
    'eme_eme_plan_info_plan_reviewed_comments',
    'eme_eme_plan_info_response_level',
    'bus_yes_no'
  )
);
const emePlanInfoList = ref<EmePlanInfoVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<any[]>([]);
const queryFormRef = ref<ElFormInstance>();
const queryParams = ref<EmePlanInfoQuery>({
  pageNum: 1,
  pageSize: 10,
  planName: undefined,
  planType: undefined,
  planLevel: undefined,
  responseLevel: undefined,
  accidentType: undefined,
  deptId: undefined,
  params: {}
});
/** 查询部门树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: any[]) => {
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
/** 查询应急预案管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmePlanInfo(queryParams.value);
  emePlanInfoList.value = res.rows;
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
const handleSelectionChange = (selection: EmePlanInfoVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/eme/emePlan/emePlanInfo/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: EmePlanInfoVO, isEdit: boolean = true) => {
  const _id = row?.id || ids.value[0];
  router.push({
    path: '/eme/emePlan/emePlanInfo/' + _id,
    query: { edit: isEdit ? 'true' : undefined }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmePlanInfoVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除应急预案管理编号为"' + _ids + '"的数据项？');
  loading.value = true;
  await delEmePlanInfo(_ids).finally(() => (loading.value = false));
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emePlanInfo/export',
    {
      ...queryParams.value
    },
    `应急预案${new Date().getTime()}.xlsx`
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