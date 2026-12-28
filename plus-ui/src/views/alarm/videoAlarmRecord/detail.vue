<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="videoAlarmRecordFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">报警基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="摄像头" prop="videoId">
              <el-select v-model="form.videoId" :disabled="!isEdit" placeholder="请选择摄像头" class="w-full" filterable @change="handleVideoChange">
                <el-option v-for="item in videoOptions" :key="item.id" :label="`${item.videoName}`" :value="item.id.toString()" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="摄像头编码" prop="videoCode">
              <el-input v-model="form.videoCode" :disabled="!isEdit" placeholder="请输入摄像头编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警类型" prop="alarmType">
              <el-select v-model="form.alarmType" :disabled="!isEdit" placeholder="请选择报警类型" class="w-full">
                <el-option
                  v-for="dict in alarm_video_alarm_record_alarm_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警状态" prop="alarmStatus">
              <el-select v-model="form.alarmStatus" :disabled="!isEdit" placeholder="请选择报警状态" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_alarm_state"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="处置状态" prop="dealStatus">
              <el-select v-model="form.dealStatus" :disabled="true" placeholder="请选择处置状态" class="w-full">
                <el-option
                  v-for="dict in alarm_sensor_alarm_record_deal_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title mt-[10px]">时间信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警开始时间" prop="alarmStartTime">
              <el-date-picker
                clearable
                v-model="form.alarmStartTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择报警开始时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警结束时间" prop="alarmEndTime">
              <el-date-picker
                clearable
                v-model="form.alarmEndTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择报警结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title mt-[10px]">报警图片</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原始报警图片" prop="alarmImg">
              <image-upload v-model="form.alarmImg" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标记报警图片" prop="signImg">
              <image-upload v-model="form.signImg" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="VideoAlarmRecordDetail" lang="ts">
import { getVideoAlarmRecord, addVideoAlarmRecord, updateVideoAlarmRecord } from '@/api/alarm/videoAlarmRecord';
import { VideoAlarmRecordForm } from '@/api/alarm/videoAlarmRecord/types';
import { listAllVideo } from '@/api/base/video';
import { VideoVO } from '@/api/base/video/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const videoOptions = ref<VideoVO[]>([]);
const { alarm_sensor_alarm_record_alarm_state, alarm_video_alarm_record_alarm_type, alarm_sensor_alarm_record_deal_status } = toRefs<any>(
  proxy?.useDict('alarm_sensor_alarm_record_alarm_state', 'alarm_video_alarm_record_alarm_type', 'alarm_sensor_alarm_record_deal_status')
);
const title = ref('视频报警记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const videoAlarmRecordFormRef = ref<ElFormInstance>();
const initFormData: VideoAlarmRecordForm = {
  id: undefined,
  videoId: undefined,
  videoCode: undefined,
  alarmType: undefined,
  alarmStatus: undefined,
  dealStatus: 0,
  alarmStartTime: undefined,
  alarmEndTime: undefined,
  alarmImg: undefined,
  signImg: undefined
};
const form = ref<VideoAlarmRecordForm>({ ...initFormData });
/** 查询摄像头列表 */
const getVideoOptions = async () => {
  const res = await listAllVideo();
  videoOptions.value = res.data || [];
};
/** 摄像头选中值改变 */
const handleVideoChange = (val: string | number) => {
  const video = videoOptions.value.find((v) => v.id.toString() === val.toString());
  form.value.videoCode = video?.videoCode || undefined;
};
const rules = reactive({
  videoId: [{ required: true, message: '摄像头不能为空', trigger: 'change' }],
  videoCode: [{ required: true, message: '摄像头编码不能为空', trigger: 'blur' }],
  alarmType: [{ required: true, message: '报警类型不能为空', trigger: 'change' }],
  alarmStatus: [{ required: true, message: '报警状态不能为空', trigger: 'change' }],
  alarmStartTime: [{ required: true, message: '报警开始时间不能为空', trigger: 'blur' }],
  dealStatus: [{ required: true, message: '处置状态不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  videoAlarmRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateVideoAlarmRecord(form.value);
        } else {
          await addVideoAlarmRecord(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/alarm/videoAlarmRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getVideoAlarmRecord(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  await getVideoOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['alarm:videoAlarmRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改视频报警记录' : '查看视频报警记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加视频报警记录';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped>
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.flex {
  display: flex;
}
.w-full {
  width: 100%;
}
.form-section-title {
  font-size: 14px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 15px;
  border-left: 4px solid #409eff;
  padding-left: 8px;
}
</style>