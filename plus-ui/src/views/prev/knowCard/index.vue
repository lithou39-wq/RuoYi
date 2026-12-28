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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="100">
                <el-form-item label="风险分析对象" prop="riskObjectId">
                  <el-select v-model="queryParams.riskObjectId" placeholder="请选择风险分析对象" clearable filterable>
                    <el-option v-for="item in riskObjectOptions" :key="item.id" :label="item.riskObjectName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="应知卡名称" prop="knowName">
                  <el-input v-model="queryParams.knowName" placeholder="请输入应知卡名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="风险等级" prop="riskLevel">
                  <el-select v-model="queryParams.riskLevel" placeholder="请选择风险等级" clearable>
                    <el-option v-for="dict in prev_know_card_risk_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="deptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择部门"
                    check-strictly
                    clearable
                    filterable
                  />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:knowCard:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['prev:knowCard:query']"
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
                  v-hasPermi="['prev:knowCard:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['prev:knowCard:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:knowCard:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="knowCardList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="风险分析对象" align="center" prop="riskObjectName" />
            <el-table-column label="应知卡名称" align="center" prop="knowName" />
            <el-table-column label="承诺人" align="center" prop="knower" />
            <el-table-column label="所属岗位" align="center" prop="position" />
            <el-table-column label="风险等级" align="center" prop="riskLevel">
              <template #default="scope">
                <dict-tag :options="prev_know_card_risk_level" :value="scope.row.riskLevel" />
              </template>
            </el-table-column>
            <el-table-column label="所属部门" align="center" prop="deptName" />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['prev:knowCard:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['prev:knowCard:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['prev:knowCard:remove']"></el-button>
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
<script setup name="KnowCard" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listKnowCard, delKnowCard } from '@/api/prev/knowCard';
import { KnowCardVO, KnowCardQuery } from '@/api/prev/knowCard/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import systemApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_know_card_risk_level } = toRefs<any>(proxy?.useDict('prev_know_card_risk_level'));
const knowCardList = ref<KnowCardVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const riskObjectOptions = ref<RiskObjectVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, KnowCardQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    riskObjectId: undefined,
    knowName: undefined,
    riskLevel: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询风险分析对象 */
const getRiskObjectList = async () => {
  const res = await listAllRiskObject();
  riskObjectOptions.value = res.data || [];
};
/** 查询部门下拉树结构并过滤禁用部门 */
const getDeptTree = async () => {
  const res = await systemApi.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 递归过滤禁用的部门 */
const filterDisabledDept = (nodes: DeptTreeVO[]): DeptTreeVO[] => {
  if (!nodes) return [];
  return nodes
    .filter((node) => !node.disabled)
    .map((node) => ({
      ...node,
      children: node.children ? filterDisabledDept(node.children) : []
    }));
};
/** 查询三卡信息-应知卡列表 */
const getList = async () => {
  loading.value = true;
  const res = await listKnowCard(queryParams.value);
  knowCardList.value = res.rows;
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
const handleSelectionChange = (selection: KnowCardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/prev/card/knowCard/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: KnowCardVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/prev/card/knowCard/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: KnowCardVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除三卡信息-应知卡编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delKnowCard(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/knowCard/export',
    {
      ...queryParams.value
    },
    `应知卡${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getRiskObjectList();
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