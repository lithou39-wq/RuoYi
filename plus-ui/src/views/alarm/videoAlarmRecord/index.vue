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
                <el-form-item label="摄像头" prop="videoId">
                  <el-select v-model="queryParams.videoId" placeholder="请选择摄像头" clearable filterable style="width: 240px">
                    <el-option v-for="item in videoOptions" :key="item.id" :label="`${item.videoName}`" :value="item.id.toString()" />
                  </el-select>
                </el-form-item>
                <el-form-item label="报警类型" prop="alarmType">
                  <el-select v-model="queryParams.alarmType" placeholder="请选择报警类型" clearable>
                    <el-option v-for="dict in alarm_video_alarm_record_alarm_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="报警状态" prop="alarmStatus">
                  <el-select v-model="queryParams.alarmStatus" placeholder="请选择报警状态" clearable>
                    <el-option v-for="dict in alarm_sensor_alarm_record_alarm_state" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['alarm:videoAlarmRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['alarm:videoAlarmRecord:query']"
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
                  v-hasPermi="['alarm:videoAlarmRecord:edit']"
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
                  v-hasPermi="['alarm:videoAlarmRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['alarm:videoAlarmRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="videoAlarmRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="摄像头" align="center" prop="videoName" />
            <el-table-column label="报警类型" align="center" prop="alarmType">
              <template #default="scope">
                <dict-tag :options="alarm_video_alarm_record_alarm_type" :value="scope.row.alarmType" />
              </template>
            </el-table-column>
            <el-table-column label="报警状态" align="center" prop="alarmStatus">
              <template #default="scope">
                <dict-tag :options="alarm_sensor_alarm_record_alarm_state" :value="scope.row.alarmStatus" />
              </template>
            </el-table-column>
            <el-table-column label="处置状态" align="center" prop="dealStatus">
              <template #default="scope">
                <dict-tag :options="alarm_sensor_alarm_record_deal_status" :value="scope.row.dealStatus" />
              </template>
            </el-table-column>
            <el-table-column label="报警开始时间" align="center" prop="alarmStartTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.alarmStartTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="报警结束时间" align="center" prop="alarmEndTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.alarmEndTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="180" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['alarm:videoAlarmRecord:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="处置" placement="top">
                  <el-button link type="primary" icon="SetUp" @click="handleSetUp(scope.row)" v-hasPermi="['alarm:dealAlarmRecord:add']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['alarm:videoAlarmRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['alarm:videoAlarmRecord:remove']"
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
        <!-- 报警处置对话框 -->
        <el-dialog :title="dealDialog.title" v-model="dealDialog.visible" width="600px" append-to-body>
          <el-form ref="dealFormRef" :model="dealForm" :rules="dealRules" label-width="100px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="处理类型" prop="alarmType">
                  <el-select v-model="dealForm.alarmType" disabled placeholder="处理类型" class="w-full">
                    <el-option
                      v-for="dict in alarm_deal_alarm_record_alarm_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报警ID" prop="alarmId">
                  <el-input v-model="dealForm.alarmId" disabled placeholder="报警ID" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="处理人" prop="dealPerson">
                  <el-input v-model="dealForm.dealPerson" :disabled="isDealDetailReadOnly" placeholder="请输入处理人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="处理人电话" prop="dealTel">
                  <el-input v-model="dealForm.dealTel" :disabled="isDealDetailReadOnly" placeholder="请输入处理人电话" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="处理时间" prop="dealTime">
                  <el-date-picker
                    clearable
                    v-model="dealForm.dealTime"
                    type="datetime"
                    :disabled="isDealDetailReadOnly"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择处理时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="处理意见" prop="dealOption">
                  <el-input
                    v-model="dealForm.dealOption"
                    type="textarea"
                    :disabled="isDealDetailReadOnly"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入处理意见"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="现场图片" prop="dealSituation">
                  <image-upload v-model="dealForm.dealSituation" :disabled="isDealDetailReadOnly" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="处理结果" prop="dealResult">
                  <el-select v-model="dealForm.dealResult" :disabled="isDealDetailReadOnly" placeholder="请选择处理结果" class="w-full">
                    <el-option
                      v-for="dict in alarm_deal_alarm_record_deal_result"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button v-if="!isDealDetailReadOnly" :loading="dealButtonLoading" type="primary" @click="submitDealForm">确 定</el-button>
              <el-button @click="dealDialog.visible = false">取 消</el-button>
            </div>
          </template>
        </el-dialog>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="VideoAlarmRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listVideoAlarmRecord, delVideoAlarmRecord } from '@/api/alarm/videoAlarmRecord';
import { VideoAlarmRecordVO, VideoAlarmRecordQuery } from '@/api/alarm/videoAlarmRecord/types';
import { listAllVideo } from '@/api/base/video';
import { VideoVO } from '@/api/base/video/types';
import { addDealAlarmRecord, getDealAlarmRecordByAlarm } from '@/api/alarm/dealAlarmRecord';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  alarm_sensor_alarm_record_alarm_state,
  alarm_video_alarm_record_alarm_type,
  alarm_sensor_alarm_record_deal_status,
  alarm_deal_alarm_record_deal_result,
  alarm_deal_alarm_record_alarm_type
} = toRefs<any>(
  proxy?.useDict(
    'alarm_sensor_alarm_record_alarm_state',
    'alarm_video_alarm_record_alarm_type',
    'alarm_sensor_alarm_record_deal_status',
    'alarm_deal_alarm_record_deal_result',
    'alarm_deal_alarm_record_alarm_type'
  )
);
const videoAlarmRecordList = ref<VideoAlarmRecordVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const videoOptions = ref<VideoVO[]>([]);
// 报警处置相关
const isDealDetailReadOnly = ref(false);
const dealDialog = reactive<DialogOption>({
  visible: false,
  title: '视频报警处置'
});
const dealButtonLoading = ref(false);
const dealFormRef = ref<ElFormInstance>();
const dealForm = ref<any>({
  id: undefined,
  alarmType: 2, // 视频报警
  alarmId: undefined,
  dealPerson: undefined,
  dealTel: undefined,
  dealOption: undefined,
  dealTime: undefined,
  dealSituation: undefined,
  dealResult: undefined
});
const dealRules = reactive({
  alarmType: [{ required: true, message: '处理类型不能为空', trigger: 'change' }],
  alarmId: [{ required: true, message: '报警ID不能为空', trigger: 'blur' }],
  dealPerson: [{ required: true, message: '处理人不能为空', trigger: 'blur' }],
  dealTel: [
    { required: true, message: '处理人电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  dealOption: [{ required: true, message: '处理意见不能为空', trigger: 'blur' }],
  dealTime: [{ required: true, message: '处理时间不能为空', trigger: 'blur' }],
  dealResult: [{ required: true, message: '处理结果不能为空', trigger: 'change' }]
});
/** 查询摄像头设备列表 */
const getVideoOptions = async () => {
  const res = await listAllVideo();
  videoOptions.value = res.data || [];
};
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, VideoAlarmRecordQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    videoId: undefined,
    videoCode: undefined,
    alarmType: undefined,
    alarmStatus: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询视频报警记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listVideoAlarmRecord(queryParams.value);
  videoAlarmRecordList.value = res.rows;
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
const handleSelectionChange = (selection: VideoAlarmRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/alarm/videoAlarmRecord/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: VideoAlarmRecordVO, isEdit = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/alarm/videoAlarmRecord/${_id}?edit=${isEdit}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: VideoAlarmRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除视频报警记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delVideoAlarmRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'alarm/videoAlarmRecord/export',
    {
      ...queryParams.value
    },
    `视频报警记录${new Date().getTime()}.xlsx`
  );
};
/** 报警处置操作 */
const handleSetUp = async (row: VideoAlarmRecordVO) => {
  if (row.dealStatus == 1) {
    isDealDetailReadOnly.value = true;
    try {
      const res = await getDealAlarmRecordByAlarm({ alarmId: row.id, alarmType: 2 });
      if (res.data) {
        const detail = res.data;
        dealForm.value = {
          id: detail.id,
          alarmType: detail.alarmType,
          alarmId: detail.alarmId,
          dealPerson: detail.dealPerson,
          dealTel: detail.dealTel,
          dealOption: detail.dealOption,
          dealTime: detail.dealTime,
          dealSituation: detail.dealSituation,
          dealResult: detail.dealResult
        };
      } else {
        dealForm.value = {
          id: undefined,
          alarmType: 2,
          alarmId: row.id,
          dealPerson: undefined,
          dealTel: undefined,
          dealOption: undefined,
          dealTime: undefined,
          dealSituation: undefined,
          dealResult: undefined
        };
      }
    } catch (err) {
      console.error(err);
    }
  } else {
    isDealDetailReadOnly.value = false;
    dealForm.value = {
      id: undefined,
      alarmType: 2, // 视频报警
      alarmId: row.id,
      dealPerson: undefined,
      dealTel: undefined,
      dealOption: undefined,
      dealTime: undefined,
      dealSituation: undefined,
      dealResult: undefined
    };
  }
  dealDialog.visible = true;
  nextTick(() => {
    dealFormRef.value?.resetFields();
  });
};
/** 提交处置表单 */
const submitDealForm = () => {
  dealFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      dealButtonLoading.value = true;
      try {
        await addDealAlarmRecord(dealForm.value);
        proxy?.$modal.msgSuccess('处置成功');
        dealDialog.visible = false;
        await getList();
      } finally {
        dealButtonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  await getVideoOptions();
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