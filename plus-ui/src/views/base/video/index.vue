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
                <el-form-item label="摄像头名称" prop="videoName">
                  <el-input v-model="queryParams.videoName" placeholder="请输入摄像头名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="摄像头类型" prop="videoType">
                  <el-select v-model="queryParams.videoType" placeholder="请选择摄像头类型" clearable>
                    <el-option v-for="dict in base_video_video_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="是否在线" prop="onLine">
                  <el-select v-model="queryParams.onLine" placeholder="请选择是否在线" clearable>
                    <el-option v-for="dict in base_sensor_running_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="关联设备" prop="poiId">
                  <poi-select
                    v-model="queryParams.poiId"
                    v-model:poiName="queryParams.poiName"
                    v-model:poiType="queryParams.poiType"
                    placeholder="请选择关联设备"
                    clearable
                  />
                </el-form-item>
                <el-form-item label="所属部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="deptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择所属部门"
                    check-strictly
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:video:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="info" plain icon="View" :disabled="single" @click="handleUpdate(undefined, false)" v-hasPermi="['base:video:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate(undefined, true)" v-hasPermi="['base:video:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:video:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:video:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border stripe :data="videoList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="摄像头名称" align="center" prop="videoName" min-width="150" show-overflow-tooltip />
            <el-table-column label="摄像头编码" align="center" prop="videoCode" width="120" show-overflow-tooltip />
            <el-table-column label="摄像头类型" align="center" prop="videoType" width="120">
              <template #default="scope">
                <dict-tag :options="base_video_video_type" :value="scope.row.videoType" />
              </template>
            </el-table-column>
            <el-table-column label="所属部门" align="center" prop="deptName" width="120" show-overflow-tooltip />
            <el-table-column label="重大危险源" align="center" prop="hazardName" width="100" show-overflow-tooltip />
            <el-table-column label="设备ID" align="center" prop="poiId" width="100" show-overflow-tooltip />
            <el-table-column label="设备名称" align="center" prop="poiName" min-width="120" show-overflow-tooltip />
            <el-table-column label="设备类型" align="center" prop="poiType" width="100">
              <template #default="scope">
                <dict-tag :options="base_sensor_poi_type" :value="scope.row.poiType" />
              </template>
            </el-table-column>
            <el-table-column label="布控区域" align="center" prop="distributionControlArea" show-overflow-tooltip />
            <el-table-column label="信号类型" align="center" prop="signalTypes" width="100">
              <template #default="scope">
                <dict-tag :options="base_video_signal_types" :value="scope.row.signalTypes" />
              </template>
            </el-table-column>
            <el-table-column label="是否高清" align="center" prop="highDefinition" width="80">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.highDefinition" />
              </template>
            </el-table-column>
            <el-table-column label="是否在线" align="center" prop="onLine" width="80">
              <template #default="scope">
                <dict-tag :options="base_sensor_running_status" :value="scope.row.onLine" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['base:video:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:video:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:video:remove']"></el-button>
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
<script setup name="Video" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { useRouter } from 'vue-router';
import { listVideo, delVideo } from '@/api/base/video';
import { VideoVO } from '@/api/base/video/types';
import userApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import PoiSelect from '@/components/PoiSelect/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_video_signal_types, base_sensor_poi_type, base_video_video_type, base_sensor_running_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_video_signal_types', 'base_sensor_poi_type', 'base_video_video_type', 'base_sensor_running_status', 'bus_yes_no')
);
const videoList = ref<VideoVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptTreeVO[]>([]);
const router = useRouter();
const queryFormRef = ref<any>();
const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    videoName: undefined,
    videoType: undefined,
    onLine: undefined,
    poiId: undefined,
    poiName: undefined,
    poiType: undefined,
    deptId: undefined,
    params: {}
  } as any
});
const { queryParams } = toRefs(data);
/** 查询部门树 */
const getDeptTree = async () => {
  const res = await userApi.deptTreeSelect();
  deptOptions.value = res.data;
};
/** 查询视频监控列表 */
const getList = async () => {
  loading.value = true;
  try {
    const res = await listVideo(queryParams.value);
    videoList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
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
  queryParams.value.poiId = undefined;
  queryParams.value.poiName = undefined;
  queryParams.value.poiType = undefined;
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: VideoVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push({ path: '/danger/video/add' });
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: VideoVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push({ path: '/danger/video/' + _id, query: { edit: String(isEditMode) } });
};
/** 删除按钮操作 */
const handleDelete = async (row?: VideoVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除视频监控基础编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delVideo(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/video/export',
    {
      ...queryParams.value
    },
    `视频监控设备${new Date().getTime()}.xlsx`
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