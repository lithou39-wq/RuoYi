<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="personAlarmFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">报警基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员名称" prop="personName">
              <el-input v-model="form.personName" placeholder="请输入人员名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人员类型" prop="personType">
              <el-select v-model="form.personType" placeholder="请选择人员类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in pls_gather_alarm_person_person_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警类型" prop="alarmType">
              <el-select v-model="form.alarmType" placeholder="请选择报警类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in pls_person_alarm_alarm_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域ID" prop="zoneId">
              <el-input v-model="form.zoneId" placeholder="请输入区域ID" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报警时间" prop="alarmTime">
              <el-date-picker
                clearable
                v-model="form.alarmTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择报警时间"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销警时间" prop="dispelTime">
              <el-date-picker
                clearable
                v-model="form.dispelTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择销警时间"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="报警描述" prop="describe">
              <el-input v-model="form.describe" type="textarea" placeholder="请输入内容" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">地理位置信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标位置" prop="geo">
              <div class="w-full h-[500px] relative border border-gray-200 rounded overflow-hidden">
                <CesiumMap v-model:geo="form.geo" :isEdit="isEdit" :drawMode="isEdit ? 'draw' : 'view'" limitType="polygon" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PersonAlarmDetail" lang="ts">
import { getPersonAlarm, addPersonAlarm, updatePersonAlarm } from '@/api/pls/personAlarm';
import { PersonAlarmForm } from '@/api/pls/personAlarm/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_person_alarm_alarm_type, pls_gather_alarm_person_person_type } = toRefs<any>(
  proxy?.useDict('pls_person_alarm_alarm_type', 'pls_gather_alarm_person_person_type')
);
const title = ref('人员报警详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const personAlarmFormRef = ref<ElFormInstance>();
const initFormData: PersonAlarmForm = {
  id: undefined,
  zoneId: undefined,
  alarmType: undefined,
  personType: undefined,
  personId: undefined,
  personName: undefined,
  alarmTime: undefined,
  dispelTime: undefined,
  describe: undefined,
  geo: undefined
};
const form = ref<PersonAlarmForm>({ ...initFormData });
const rules = reactive({
  personName: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
  personType: [{ required: true, message: '人员类型不能为空', trigger: 'change' }],
  alarmType: [{ required: true, message: '报警类型不能为空', trigger: 'change' }],
  alarmTime: [{ required: true, message: '报警时间不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标位置不能为空', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (targetId: string | number) => {
  loading.value = true;
  try {
    const res = await getPersonAlarm(targetId);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  personAlarmFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePersonAlarm(form.value);
        } else {
          await addPersonAlarm(form.value);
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
  const obj = { path: '/pls/personAlarm' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '人员报警详情';
    isEdit.value = false;
    getDetail(routeId);
  } else {
    handleCancel();
  }
});
</script>
<style scoped>
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
</style>