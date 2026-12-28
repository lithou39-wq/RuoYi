<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="trainPlanFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训名称" prop="trainName">
              <el-input v-model="form.trainName" placeholder="请输入培训名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训类型" prop="trainType">
              <el-select v-model="form.trainType" placeholder="请选择培训类型" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in edu_train_plan_train_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训方式" prop="trainWay">
              <el-select v-model="form.trainWay" placeholder="请选择培训方式" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in edu_train_plan_train_way" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训途径" prop="trainApproach">
              <el-select v-model="form.trainApproach" placeholder="请选择培训途径" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in edu_train_plan_train_approach"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训级别" prop="trainLevel">
              <el-select v-model="form.trainLevel" placeholder="请选择培训级别" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in edu_train_plan_train_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训学时" prop="trainStudyHour">
              <el-input-number
                v-model="form.trainStudyHour"
                placeholder="请输入"
                :precision="0"
                align="left"
                :controls="false"
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">培训安排</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训开始日期" prop="trainDateStart">
              <el-date-picker
                clearable
                v-model="form.trainDateStart"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训结束日期" prop="trainDateEnd">
              <el-date-picker
                clearable
                v-model="form.trainDateEnd"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训组织单位" prop="trainOrgnizeDepart">
              <el-input v-model="form.trainOrgnizeDepart" placeholder="请输入培训组织单位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训地点" prop="trainLocate">
              <el-input v-model="form.trainLocate" placeholder="请输入培训地点" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">考核统计</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参加人数" prop="participantNum">
              <el-input-number v-model="form.participantNum" align="left" :precision="0" :controls="false" class="w-full" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训合格人数" prop="qualifyTrainNum">
              <el-input-number v-model="form.qualifyTrainNum" align="left" :precision="0" :controls="false" class="w-full" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="培训不合格人数" prop="unqualifyTrainNum">
              <el-input-number v-model="form.unqualifyTrainNum" align="left" :precision="0" :controls="false" class="w-full" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考核结果" prop="exameResult">
              <el-select v-model="form.exameResult" placeholder="请选择" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in edu_train_plan_exame_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考核人" prop="assessor">
              <el-input v-model="form.assessor" placeholder="请输入考核人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考核日期" prop="exameDate">
              <el-date-picker
                clearable
                v-model="form.exameDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">资料附件</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="培训资料附件" prop="trainMaterialDocument">
              <file-upload v-model="form.trainMaterialDocument" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="TrainPlanDetail" lang="ts">
import { getTrainPlan, addTrainPlan, updateTrainPlan } from '@/api/edu/trainPlan';
import { TrainPlanForm } from '@/api/edu/trainPlan/types';
import { useRoute } from 'vue-router';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  edu_train_plan_train_level,
  edu_train_plan_train_way,
  edu_train_plan_train_type,
  edu_train_plan_exame_result,
  edu_train_plan_train_approach
} = toRefs<any>(
  proxy?.useDict(
    'edu_train_plan_train_level',
    'edu_train_plan_train_way',
    'edu_train_plan_train_type',
    'edu_train_plan_exame_result',
    'edu_train_plan_train_approach'
  )
);
const title = ref('培训计划详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const trainPlanFormRef = ref<ElFormInstance>();
const initFormData: TrainPlanForm = {
  id: undefined,
  trainName: undefined,
  trainType: undefined,
  trainWay: undefined,
  trainApproach: undefined,
  trainStudyHour: undefined,
  trainDateStart: undefined,
  trainDateEnd: undefined,
  trainLevel: undefined,
  trainOrgnizeDepart: undefined,
  trainLocate: undefined,
  participantNum: undefined,
  qualifyTrainNum: undefined,
  unqualifyTrainNum: undefined,
  trainMaterialDocument: undefined,
  exameResult: undefined,
  assessor: undefined,
  exameDate: undefined
};
const form = ref<TrainPlanForm>({ ...initFormData });
const rules = reactive({
  trainName: [{ required: true, message: '培训名称不能为空', trigger: 'blur' }],
  trainType: [{ required: true, message: '培训类型不能为空', trigger: 'change' }],
  trainWay: [{ required: true, message: '培训方式不能为空', trigger: 'change' }],
  trainApproach: [{ required: true, message: '培训途径不能为空', trigger: 'change' }],
  trainStudyHour: [{ required: true, message: '培训学时不能为空', trigger: 'blur' }],
  trainDateStart: [{ required: true, message: '培训开始日期不能为空', trigger: 'blur' }],
  trainDateEnd: [{ required: true, message: '培训结束日期不能为空', trigger: 'blur' }],
  trainLevel: [{ required: true, message: '培训级别不能为空', trigger: 'change' }],
  trainOrgnizeDepart: [{ required: true, message: '培训组织单位不能为空', trigger: 'blur' }],
  trainLocate: [{ required: true, message: '培训地点不能为空', trigger: 'blur' }],
  participantNum: [{ required: true, message: '参加人数不能为空', trigger: 'blur' }],
  qualifyTrainNum: [{ required: true, message: '培训合格人数不能为空', trigger: 'blur' }],
  unqualifyTrainNum: [{ required: true, message: '培训不合格人数不能为空', trigger: 'blur' }],
  assessor: [{ required: true, message: '考核人不能为空', trigger: 'blur' }],
  exameDate: [{ required: true, message: '考核日期不能为空', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getTrainPlan(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  trainPlanFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateTrainPlan(form.value);
        } else {
          await addTrainPlan(form.value);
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
  const obj = { path: '/edu/trainPlan' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改安全教育培训' : '安全教育培训详情';
    isEdit.value = editParam;
    getDetail(routeId);
  } else {
    title.value = '添加安全教育培训';
    isEdit.value = true;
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