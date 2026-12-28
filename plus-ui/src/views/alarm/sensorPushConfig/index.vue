<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span class="card-title">推送规则配置</span>
          <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['alarm:sensorPushConfig:add']">新增配置</el-button>
        </div>
      </template>
      <el-table v-loading="loading" border :data="configList">
        <el-table-column label="报警级别" align="center" min-width="160">
          <template #default="scope">
            <el-select v-model="scope.row.alarmLevel" placeholder="请选择" style="width: 140px" @change="(val: number) => handleRowChange(scope.row, 'alarmLevel', val)">
              <el-option v-for="item in alarmLevelOptions" :key="item.value" :label="item.label" :value="parseInt(item.value)" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="人员类型" align="center" min-width="220">
          <template #default="scope">
            <el-select v-model="scope.row.personnelType" placeholder="请选择" multiple collapse-tags collapse-tags-tooltip style="width: 180px" @change="(val: string[]) => handleRowChange(scope.row, 'personnelType', val)">
              <el-option v-for="item in personnelTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="站内消息" align="center" width="120">
          <template #default="scope">
            <el-switch
              v-model="scope.row.pushAppMsg"
              :active-value="1"
              :inactive-value="0"
              inline-prompt
              active-text="开"
              inactive-text="关"
              @change="(val: number) => handleRowChange(scope.row, 'pushAppMsg', val)"
            />
          </template>
        </el-table-column>
        <el-table-column label="短信" align="center" width="120">
          <template #default="scope">
            <el-switch
              v-model="scope.row.pushSms"
              :active-value="1"
              :inactive-value="0"
              inline-prompt
              active-text="开"
              inactive-text="关"
              @change="(val: number) => handleRowChange(scope.row, 'pushSms', val)"
            />
          </template>
        </el-table-column>
        <el-table-column label="重复提醒次数(0=不重复)" align="center" width="170">
          <template #default="scope">
            <el-input-number
              v-model="scope.row.retryTimes"
              :min="0"
              :controls="false"
              align="left"
              style="width: 80px"
              @change="(val: number) => handleRowChange(scope.row, 'retryTimes', val)"
            />
          </template>
        </el-table-column>
        <el-table-column label="重复提醒间隔(分钟)" align="center" width="160">
          <template #default="scope">
            <el-input-number
              v-model="scope.row.retryInterval"
              :min="1"
              :controls="false"
              align="left"
              style="width: 80px"
              @change="(val: number) => handleRowChange(scope.row, 'retryInterval', val)"
            />
          </template>
        </el-table-column>
        <el-table-column label="要求响应时间(分钟)" align="center" width="160">
          <template #default="scope">
            <el-input-number
              v-model="scope.row.responseTime"
              :min="1"
              :controls="false"
              align="left"
              style="width: 80px"
              @change="(val: number) => handleRowChange(scope.row, 'responseTime', val)"
            />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="100" fixed="right">
          <template #default="scope">
            <el-tooltip content="删除" placement="top">
              <el-button
                link
                type="primary"
                icon="Delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['alarm:sensorPushConfig:remove']"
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

    <!-- 新增配置对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="600px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="140px">
        <el-form-item label="报警级别" prop="alarmLevel">
          <el-select v-model="form.alarmLevel" placeholder="请选择报警级别" style="width: 100%">
            <el-option v-for="item in alarmLevelOptions" :key="item.value" :label="item.label" :value="parseInt(item.value)" />
          </el-select>
        </el-form-item>
        <el-form-item label="人员类型" prop="personnelType">
          <el-select v-model="form.personnelType" placeholder="请选择人员类型" multiple collapse-tags collapse-tags-tooltip style="width: 100%">
            <el-option v-for="item in personnelTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="推送方式">
          <el-checkbox v-model="form.pushAppMsg" :true-label="1" :false-label="0">站内消息</el-checkbox>
          <el-checkbox v-model="form.pushSms" :true-label="1" :false-label="0">短信</el-checkbox>
        </el-form-item>
        <el-form-item label="重复提醒次数" prop="retryTimes">
          <el-input-number v-model="form.retryTimes" :min="0" :controls="false" align="left" style="width: 100%" />
          <div class="input-hint">0=不重复，>0=重复推送次数</div>
        </el-form-item>
        <el-form-item label="重复提醒间隔(分钟)" prop="retryInterval">
          <el-input-number v-model="form.retryInterval" :min="1" :controls="false" align="left" style="width: 100%" />
          <div class="input-hint">每次间隔分钟数</div>
        </el-form-item>
        <el-form-item label="要求响应时间(分钟)" prop="responseTime">
          <el-input-number v-model="form.responseTime" :min="1" :controls="false" align="left" style="width: 100%" />
          <div class="input-hint">要求接收人在多少分钟内处理</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="SensorPushConfig" lang="ts">
import { ref, reactive, onMounted, toRefs } from 'vue';
import {
  listSensorPushConfig,
  addSensorPushConfig,
  updateSensorPushConfig,
  delSensorPushConfig
} from '@/api/alarm/sensorPushConfig';
import { SensorPushConfigVO, SensorPushConfigForm, SensorPushConfigQuery } from '@/api/alarm/sensorPushConfig/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const configList = ref<SensorPushConfigVO[]>([]);
const loading = ref(true);
const buttonLoading = ref(false);
const total = ref(0);

const queryParams = reactive<SensorPushConfigQuery>({
  pageNum: 1,
  pageSize: 10
});

// 报警级别选项 + 人员类型选项（从字典获取）
const {
  alarm_sensor_push_config_alarm_level: alarmLevelOptions,
  base_person_record_person_type: personnelTypeOptions
} = toRefs<any>(proxy?.useDict('alarm_sensor_push_config_alarm_level', 'base_person_record_person_type'));

// 弹窗
const dialog = reactive<DialogOption>({
  visible: false,
  title: '新增配置'
});

const formRef = ref<ElFormInstance>();
const initFormData: SensorPushConfigForm = {
  id: undefined,
  alarmLevel: undefined,
  personnelType: [],
  pushAppMsg: 1,
  pushSms: 1,
  retryTimes: 0,
  retryInterval: 5,
  responseTime: 30
};

const form = reactive<SensorPushConfigForm>({ ...initFormData });

const rules = reactive<ElFormRules>({
  alarmLevel: [{ required: true, message: '请选择报警级别', trigger: 'change' }],
  personnelType: [{ required: true, message: '请选择人员类型', trigger: 'change' }]
});

/** 查询列表 */
const getList = async () => {
  loading.value = true;
  try {
    const res = await listSensorPushConfig(queryParams);
    configList.value = (res.rows || []).map((item: SensorPushConfigVO) => {
      // 后端传回逗号分隔字符串，前端转为数组供多选使用
      const personnelTypeArr: string[] = item.personnelType
        ? String(item.personnelType).split(',').filter(Boolean)
        : [];
      return {
        ...item,
        personnelType: personnelTypeArr
      };
    }) as any;
    total.value = res.total || 0;
  } finally {
    loading.value = false;
  }
};

/** 行内修改 */
const handleRowChange = async (row: any, field: string, val: any) => {
  const updateData: SensorPushConfigForm = {
    id: row.id,
    alarmLevel: row.alarmLevel,
    personnelType: row.personnelType,
    pushAppMsg: row.pushAppMsg,
    pushSms: row.pushSms,
    retryTimes: row.retryTimes,
    retryInterval: row.retryInterval,
    responseTime: row.responseTime
  };
  (updateData as any)[field] = val;

  try {
    // 人员类型为数组，提交时转为逗号分隔字符串
    const submitPayload = { ...updateData };
    if (Array.isArray(submitPayload.personnelType)) {
      (submitPayload as any).personnelType = submitPayload.personnelType!.join(',');
    }
    await updateSensorPushConfig(submitPayload);
    proxy?.$modal.msgSuccess('修改成功');
  } catch (err) {
    // 失败时刷新列表恢复状态
    getList();
  }
};

/** 新增按钮 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '新增配置';
};

/** 删除按钮 */
const handleDelete = async (row: SensorPushConfigVO) => {
  await proxy?.$modal.confirm('是否确认删除该推送配置？');
  await delSensorPushConfig(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  Object.assign(form, initFormData);
  formRef.value?.resetFields();
};

/** 提交按钮 */
const submitForm = () => {
  formRef.value?.validate(async (valid: boolean) => {
    if (!valid) return;
    buttonLoading.value = true;
    try {
      const submitData: SensorPushConfigForm = { ...form };
      // 人员类型数组转为逗号分隔字符串
      if (Array.isArray(submitData.personnelType)) {
        (submitData as any).personnelType = submitData.personnelType.join(',');
      }
      await addSensorPushConfig(submitData);
      proxy?.$modal.msgSuccess('新增成功');
      dialog.visible = false;
      await getList();
    } finally {
      buttonLoading.value = false;
    }
  });
};

onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.card-title {
  font-size: 15px;
  font-weight: 600;
  color: #303133;
}

.input-hint {
  font-size: 11px;
  color: #909399;
  line-height: 1.2;
  margin-top: 2px;
  text-align: center;
}
</style>
