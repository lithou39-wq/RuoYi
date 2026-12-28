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
      <el-form ref="emeDrillPlanFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练计划编码" prop="drillCode">
              <el-input v-model="form.drillCode" :disabled="!isEdit" placeholder="请输入演练计划编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练计划名称" prop="drillName">
              <el-input v-model="form.drillName" :disabled="!isEdit" placeholder="请输入演练计划名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练类型" prop="drillType">
              <el-select v-model="form.drillType" :disabled="!isEdit" placeholder="请选择演练类型" class="w-full" clearable>
                <el-option v-for="dict in eme_eme_drill_plan_drill_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案" prop="planId">
              <el-select v-model="form.planId" :disabled="!isEdit" placeholder="请选择预案" class="w-full" clearable filterable>
                <el-option v-for="item in planOptions" :key="item.id" :label="item.planName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练级别" prop="drillLevel">
              <el-select v-model="form.drillLevel" :disabled="!isEdit" placeholder="请选择演练级别" class="w-full" clearable>
                <el-option v-for="dict in eme_eme_drill_plan_drill_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练地点" prop="drillPlace">
              <el-input v-model="form.drillPlace" :disabled="!isEdit" placeholder="请输入演练地点" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">计划详情</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预计完成日期" prop="finishDate">
              <el-date-picker
                v-model="form.finishDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择预计完成日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参与人数" prop="particNum">
              <el-input-number
                v-model="form.particNum"
                :disabled="!isEdit"
                placeholder="请输入参与人数"
                class="w-full"
                :controls="false"
                :precision="0"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计划状态" prop="planState">
              <el-select v-model="form.planState" :disabled="!isEdit" placeholder="请选择计划状态" class="w-full" clearable>
                <el-option v-for="dict in eme_eme_drill_plan_plan_state" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="编制人" prop="writerByName">
              <el-input v-model="form.writerByName" :disabled="!isEdit" placeholder="请输入编制人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="审核人" prop="checkByName">
              <el-input v-model="form.checkByName" :disabled="!isEdit" placeholder="请输入审核人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准时间" prop="authorizeTime">
              <el-date-picker
                v-model="form.authorizeTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择批准时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="演练场景" prop="drillScene">
              <el-input
                v-model="form.drillScene"
                type="textarea"
                :rows="3"
                :disabled="!isEdit"
                placeholder="请输入内容"
                maxlength="1000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附件" prop="attach">
              <file-upload v-model="form.attach" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeDrillPlanDetail" lang="ts">
import { getEmeDrillPlan, addEmeDrillPlan, updateEmeDrillPlan } from '@/api/eme/emeDrillPlan';
import { EmeDrillPlanForm } from '@/api/eme/emeDrillPlan/types';
import { listAllEmePlanInfo } from '@/api/eme/emePlanInfo';
import { EmePlanInfoVO } from '@/api/eme/emePlanInfo/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { eme_eme_drill_plan_drill_level, eme_eme_drill_plan_drill_type, eme_eme_drill_plan_plan_state } = toRefs<any>(
  proxy?.useDict('eme_eme_drill_plan_drill_level', 'eme_eme_drill_plan_drill_type', 'eme_eme_drill_plan_plan_state')
);
const title = ref('应急演练计划详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const emeDrillPlanFormRef = ref<ElFormInstance>();
const planOptions = ref<EmePlanInfoVO[]>([]);
const initFormData: EmeDrillPlanForm = {
  id: undefined,
  drillCode: undefined,
  drillName: undefined,
  drillType: undefined,
  planId: undefined,
  drillLevel: undefined,
  drillScene: undefined,
  drillPlace: undefined,
  finishDate: undefined,
  particNum: undefined,
  attach: undefined,
  planState: undefined,
  writerByName: undefined,
  checkByName: undefined,
  authorizeTime: undefined
};
const form = ref<EmeDrillPlanForm>({ ...initFormData });
const rules = reactive({
  drillCode: [{ required: true, message: '演练计划编码不能为空', trigger: 'blur' }],
  drillName: [{ required: true, message: '演练计划名称不能为空', trigger: 'blur' }],
  drillType: [{ required: true, message: '演练类型不能为空', trigger: 'change' }],
  planId: [{ required: true, message: '预案不能为空', trigger: 'change' }],
  drillLevel: [{ required: true, message: '演练级别不能为空', trigger: 'change' }],
  drillScene: [{ required: true, message: '演练场景不能为空', trigger: 'blur' }],
  finishDate: [{ required: true, message: '预计完成日期不能为空', trigger: 'blur' }],
  planState: [{ required: true, message: '计划状态不能为空', trigger: 'change' }],
  writerByName: [{ required: true, message: '编制人不能为空', trigger: 'blur' }],
  checkByName: [{ required: true, message: '审核人不能为空', trigger: 'blur' }],
  authorizeTime: [{ required: true, message: '批准时间不能为空', trigger: 'blur' }]
});
/** 查询所有预案 */
const getPlanList = async () => {
  const res = await listAllEmePlanInfo();
  planOptions.value = res.data || [];
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeDrillPlan(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  emeDrillPlanFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeDrillPlan(form.value);
        } else {
          await addEmeDrillPlan(form.value);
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
  const obj = { path: '/eme/drill/emeDrillPlan' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getPlanList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['eme:emeDrillPlan:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改应急演练计划' : '查看应急演练计划详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加应急演练计划';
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
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
</style>