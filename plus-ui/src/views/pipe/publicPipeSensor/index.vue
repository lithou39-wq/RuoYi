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
                <el-form-item label="指标名称" prop="indicatorName">
                  <el-input v-model="queryParams.indicatorName" placeholder="请输入指标名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="关联设备类别" prop="relatedDeviceCategory">
                  <el-select v-model="queryParams.relatedDeviceCategory" placeholder="请选择关联设备类别" clearable>
                    <el-option
                      v-for="dict in base_public_pipe_sensor_related_device_category"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>
                <el-form-item label="所属管廊" prop="pipeId">
                  <el-select v-model="queryParams.pipeId" placeholder="请选择所属管廊" clearable filterable>
                    <el-option v-for="item in pipeList" :key="item.id" :label="item.pipeName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="所属管线" prop="pipelineId">
                  <el-select v-model="queryParams.pipelineId" placeholder="请选择所属管线" clearable filterable>
                    <el-option v-for="item in pipelineList" :key="item.id" :label="item.pipelineName" :value="item.id" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:publicPipeSensor:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:publicPipeSensor:query']"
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
                  v-hasPermi="['base:publicPipeSensor:edit']"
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
                  v-hasPermi="['base:publicPipeSensor:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:publicPipeSensor:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="publicPipeSensorList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="指标编码" align="center" prop="indicatorCode" show-overflow-tooltip />
            <el-table-column label="指标名称" align="center" prop="indicatorName" show-overflow-tooltip />
            <el-table-column label="关联设备类别" align="center" prop="relatedDeviceCategory">
              <template #default="scope">
                <dict-tag :options="base_public_pipe_sensor_related_device_category" :value="scope.row.relatedDeviceCategory" />
              </template>
            </el-table-column>
            <el-table-column label="所属管廊" align="center" prop="pipeName" />
            <el-table-column label="所属管线" align="center" prop="pipelineName" />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:publicPipeSensor:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['base:publicPipeSensor:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['base:publicPipeSensor:remove']"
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
<script setup name="PublicPipeSensor" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPublicPipeSensor, delPublicPipeSensor } from '@/api/pipe/publicPipeSensor';
import { PublicPipeSensorVO, PublicPipeSensorQuery } from '@/api/pipe/publicPipeSensor/types';
import { listAllPublicPipe } from '@/api/pipe/publicPipe';
import { listAllPublicPipeline } from '@/api/pipe/publicPipeline';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const { base_public_pipe_sensor_related_device_category } = toRefs<any>(proxy?.useDict('base_public_pipe_sensor_related_device_category'));
const publicPipeSensorList = ref<PublicPipeSensorVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<PublicPipeSensorQuery>({
  pageNum: 1,
  pageSize: 10,
  indicatorName: undefined,
  relatedDeviceCategory: undefined,
  pipeId: undefined,
  pipelineId: undefined
});
/** 查询公共管廊检测指标列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPublicPipeSensor(queryParams);
  publicPipeSensorList.value = res.rows;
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
const handleSelectionChange = (selection: PublicPipeSensorVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/pipe/publicPipeSensor/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: PublicPipeSensorVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/pipe/publicPipeSensor/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: PublicPipeSensorVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除公共管廊监测指标编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPublicPipeSensor(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/publicPipeSensor/export',
    {
      ...queryParams
    },
    `公共管廊监测指标${new Date().getTime()}.xlsx`
  );
};
const pipeList = ref<any[]>([]);
const pipelineList = ref<any[]>([]);
const getAllData = async () => {
  const [pipeRes, pipelineRes] = await Promise.all([listAllPublicPipe(), listAllPublicPipeline()]);
  pipeList.value = pipeRes.data || [];
  pipelineList.value = pipelineRes.data || [];
};
onMounted(() => {
  getAllData();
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