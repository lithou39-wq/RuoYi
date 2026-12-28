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
                <el-form-item label="企业名称" prop="enterpriseName">
                  <el-input v-model="queryParams.enterpriseName" placeholder="请输入企业名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="检查人" prop="inspector">
                  <el-input v-model="queryParams.inspector" placeholder="请输入检查人" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="是否发现隐患" prop="hasHazards">
                  <el-select v-model="queryParams.hasHazards" placeholder="请选择是否发现隐患" clearable>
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:dangerCheckRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleView()" v-hasPermi="['base:dangerCheckRecord:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['base:dangerCheckRecord:edit']"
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
                  v-hasPermi="['base:dangerCheckRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:dangerCheckRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dangerCheckRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="企业名称" align="center" prop="enterpriseName" />
            <el-table-column label="抽查日期" align="center" prop="spotCheckDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.spotCheckDate) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="检查人" align="center" prop="inspector" />
            <el-table-column label="是否发现隐患" align="center" prop="hasHazards">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.hasHazards" />
              </template>
            </el-table-column>
            <el-table-column label="监测指标是否全部在线" align="center" prop="metricsOnline">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.metricsOnline" />
              </template>
            </el-table-column>
            <el-table-column label="视频监控是否全部在线" align="center" prop="videoOnline">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.videoOnline" />
              </template>
            </el-table-column>
            <el-table-column label="值班值守人员是否在岗" align="center" prop="dutyPersonnel">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.dutyPersonnel" />
              </template>
            </el-table-column>
            <el-table-column label="安全承诺是否按时提交" align="center" prop="safetyCommitment">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.safetyCommitment" />
              </template>
            </el-table-column>
            <el-table-column label="包保责任是否全部落实" align="center" prop="contractedResponsibility">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.contractedResponsibility" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleView(scope.row)" v-hasPermi="['base:dangerCheckRecord:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['base:dangerCheckRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:dangerCheckRecord:remove']"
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
<script setup name="DangerCheckRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDangerCheckRecord, delDangerCheckRecord } from '@/api/base/dangerCheckRecord';
import { DangerCheckRecordVO, DangerCheckRecordQuery } from '@/api/base/dangerCheckRecord/types';
import { useRouter } from 'vue-router';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const router = useRouter();
const dangerCheckRecordList = ref<DangerCheckRecordVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<DangerCheckRecordQuery>({
  pageNum: 1,
  pageSize: 10,
  enterpriseName: undefined,
  inspector: undefined,
  hasHazards: undefined,
  params: {}
});
/** 查询重大危险源抽查记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDangerCheckRecord(queryParams);
  dangerCheckRecordList.value = res.rows;
  total.value = res.total;
  loading.value = false;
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
const handleSelectionChange = (selection: DangerCheckRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/danger/dangerCheckRecord/add');
};
/** 查看按钮操作 */
const handleView = (row?: DangerCheckRecordVO) => {
  const _id = row?.id || ids.value[0];
  if (_id) {
    router.push(`/danger/dangerCheckRecord/${_id}`);
  }
};
/** 修改按钮操作 */
const handleUpdate = (row?: DangerCheckRecordVO) => {
  const _id = row?.id || ids.value[0];
  if (_id) {
    router.push(`/danger/dangerCheckRecord/${_id}?edit=true`);
  }
};
/** 删除按钮操作 */
const handleDelete = async (row?: DangerCheckRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除重大危险源抽查记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDangerCheckRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/dangerCheckRecord/export',
    {
      ...queryParams
    },
    `重大危险源抽查记录${new Date().getTime()}.xlsx`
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
</script>