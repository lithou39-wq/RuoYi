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
      <el-form ref="personLocationFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础定位信息</div>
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
            <el-form-item label="人员ID" prop="personId">
              <el-input v-model="form.personId" placeholder="请输入人员ID" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采集时间" prop="time">
              <el-date-picker
                clearable
                v-model="form.time"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择采集时间"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="楼层" prop="floorNo">
              <el-input v-model="form.floorNo" placeholder="请输入楼层" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="海拔(米)" prop="altitude">
              <el-input v-model="form.altitude" placeholder="请输入海拔" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="速度(m/s)" prop="speed">
              <el-input v-model="form.speed" placeholder="请输入速度" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="方向" prop="direction">
              <el-input v-model="form.direction" placeholder="请输入方向角度" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">实时地理位置</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="w-full h-[500px] relative border border-gray-200 rounded overflow-hidden">
                <CesiumMap v-model:geo="form.geo" :isEdit="isEdit" :drawMode="isEdit ? 'draw' : 'view'" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PersonLocationDetail" lang="ts">
import { getPersonLocation, addPersonLocation, updatePersonLocation } from '@/api/pls/personLocation';
import { PersonLocationForm } from '@/api/pls/personLocation/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_gather_alarm_person_person_type } = toRefs<any>(proxy?.useDict('pls_gather_alarm_person_person_type'));
const title = ref('人员实时定位详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const personLocationFormRef = ref<ElFormInstance>();
const initFormData: PersonLocationForm = {
  id: undefined,
  personId: undefined,
  personName: undefined,
  personType: undefined,
  time: undefined,
  floorNo: undefined,
  geo: undefined,
  altitude: undefined,
  speed: undefined,
  direction: undefined
};
const form = ref<PersonLocationForm>({ ...initFormData });
const rules = reactive({
  personName: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
  personType: [{ required: true, message: '人员类型不能为空', trigger: 'change' }],
  time: [{ required: true, message: '采集时间不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (targetId: string | number) => {
  loading.value = true;
  try {
    const res = await getPersonLocation(targetId);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  personLocationFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePersonLocation(form.value);
        } else {
          await addPersonLocation(form.value);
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
  const obj = { path: '/pls/personLocation' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '人员实时定位详情';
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