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
                <el-form-item label="队伍名称" prop="unitName">
                  <el-input v-model="queryParams.unitName" placeholder="请输入队伍名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="队伍分类" prop="unitType">
                  <el-select v-model="queryParams.unitType" placeholder="请选择队伍分类" clearable>
                    <el-option v-for="dict in eme_eme_team_unit_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="队伍建制" prop="unitSize">
                  <el-select v-model="queryParams.unitSize" placeholder="请选择队伍建制" clearable>
                    <el-option v-for="dict in eme_eme_team_unit_size" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="擅长事故" prop="goodAccidentType">
                  <el-select v-model="queryParams.goodAccidentType" placeholder="请选择擅长事故" clearable>
                    <el-option v-for="dict in eme_eme_team_good_accident_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="标准化等级" prop="standardLevel">
                  <el-select v-model="queryParams.standardLevel" placeholder="请选择标准化等级" clearable>
                    <el-option v-for="dict in eme_eme_team_standard_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="负责人" prop="leader">
                  <el-input v-model="queryParams.leader" placeholder="请输入负责人" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeTeam:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['eme:emeTeam:query']"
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
                  v-hasPermi="['eme:emeTeam:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emeTeam:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeTeam:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeTeamList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="队伍编码" align="center" prop="unitCode" />
            <el-table-column label="队伍名称" align="center" prop="unitName" />
            <el-table-column label="建立日期" align="center" prop="establishDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.establishDate) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="队伍分类" align="center" prop="unitType">
              <template #default="scope">
                <dict-tag :options="eme_eme_team_unit_type" :value="scope.row.unitType" />
              </template>
            </el-table-column>
            <el-table-column label="队伍建制" align="center" prop="unitSize">
              <template #default="scope">
                <dict-tag :options="eme_eme_team_unit_size" :value="scope.row.unitSize" />
              </template>
            </el-table-column>
            <el-table-column label="擅长事故" align="center" prop="goodAccidentType">
              <template #default="scope">
                <dict-tag :options="eme_eme_team_good_accident_type" :value="scope.row.goodAccidentType" />
              </template>
            </el-table-column>
            <el-table-column label="标准化等级" align="center" prop="standardLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_team_standard_level" :value="scope.row.standardLevel" />
              </template>
            </el-table-column>
            <el-table-column label="值班室电话" align="center" prop="dutyTel" />
            <el-table-column label="总人数" align="center" prop="total" />
            <el-table-column label="负责人" align="center" prop="leader" />
            <el-table-column label="负责人手机号" align="center" prop="leaderTel" />
            <el-table-column label="操作" align="center" fixed="right" width="180">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['eme:emeTeam:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['eme:emeTeam:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emeTeam:remove']"></el-button>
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
<script setup name="EmeTeam" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmeTeam, delEmeTeam } from '@/api/eme/emeTeam';
import { EmeTeamVO, EmeTeamQuery } from '@/api/eme/emeTeam/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const { eme_eme_team_good_accident_type, eme_eme_team_unit_size, eme_eme_team_unit_type, eme_eme_team_standard_level } = toRefs<any>(
  proxy?.useDict('eme_eme_team_good_accident_type', 'eme_eme_team_unit_size', 'eme_eme_team_unit_type', 'eme_eme_team_standard_level')
);
const emeTeamList = ref<EmeTeamVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, EmeTeamQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    unitName: undefined,
    unitType: undefined,
    unitSize: undefined,
    goodAccidentType: undefined,
    standardLevel: undefined,
    leader: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询应急救援队伍列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeTeam(queryParams.value);
  emeTeamList.value = res.rows;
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
const handleSelectionChange = (selection: EmeTeamVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/eme/resource/emeTeam/add');
};
/** 修改按钮操作 */
const handleUpdate = (row?: EmeTeamVO, isEditMode: boolean = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/eme/resource/emeTeam/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeTeamVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除应急救援队伍编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeTeam(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeTeam/export',
    {
      ...queryParams.value
    },
    `应急救援队伍${new Date().getTime()}.xlsx`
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