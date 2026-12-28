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
      <el-form ref="emeDrillProcessFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="记录编码" prop="recordCode">
              <el-input v-model="form.recordCode" :disabled="!isEdit" placeholder="请输入记录编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练计划" prop="drillId">
              <el-select v-model="form.drillId" :disabled="!isEdit" placeholder="请选择演练计划" class="w-full" clearable filterable>
                <el-option v-for="item in drillPlanOptions" :key="item.id" :label="item.drillName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练开始时间" prop="drillStart">
              <el-date-picker
                v-model="form.drillStart"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择演练开始时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练结束时间" prop="drillEnd">
              <el-date-picker
                v-model="form.drillEnd"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择演练结束时间"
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
          <el-col :span="24">
            <div class="form-section-title">实施评估</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="演练过程" prop="drillProcess">
              <el-input
                v-model="form.drillProcess"
                type="textarea"
                :rows="3"
                maxlength="1000"
                show-word-limit
                :disabled="!isEdit"
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="演练效果评估" prop="drillEstimate">
              <el-input
                v-model="form.drillEstimate"
                type="textarea"
                :rows="3"
                maxlength="500"
                show-word-limit
                :disabled="!isEdit"
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="存在问题" prop="problem">
              <el-input
                v-model="form.problem"
                type="textarea"
                :rows="3"
                maxlength="500"
                show-word-limit
                :disabled="!isEdit"
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="改进措施" prop="improveMeansure">
              <el-input
                v-model="form.improveMeansure"
                type="textarea"
                :rows="3"
                maxlength="500"
                show-word-limit
                :disabled="!isEdit"
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练方案附件" prop="drillPlan">
              <file-upload v-model="form.drillPlan" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练评估报告附件" prop="drillAssementReport">
              <file-upload v-model="form.drillAssementReport" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="演练脚本附件" prop="drillScript">
              <file-upload v-model="form.drillScript" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeDrillProcessDetail" lang="ts">
import { getEmeDrillProcess, addEmeDrillProcess, updateEmeDrillProcess } from '@/api/eme/emeDrillProcess';
import { EmeDrillProcessForm } from '@/api/eme/emeDrillProcess/types';
import { listAllEmeDrillPlan } from '@/api/eme/emeDrillPlan';
import { EmeDrillPlanVO } from '@/api/eme/emeDrillPlan/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('应急演练实施记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const emeDrillProcessFormRef = ref<ElFormInstance>();
const drillPlanOptions = ref<EmeDrillPlanVO[]>([]);
const initFormData: EmeDrillProcessForm = {
  id: undefined,
  recordCode: undefined,
  drillId: undefined,
  drillStart: undefined,
  drillEnd: undefined,
  particNum: undefined,
  drillProcess: undefined,
  drillEstimate: undefined,
  problem: undefined,
  improveMeansure: undefined,
  drillPlan: undefined,
  drillAssementReport: undefined,
  drillScript: undefined
};
const form = ref<EmeDrillProcessForm>({ ...initFormData });
const rules = reactive({
  recordCode: [{ required: true, message: '记录编码不能为空', trigger: 'blur' }],
  drillId: [{ required: true, message: '演练计划不能为空', trigger: 'change' }],
  drillStart: [{ required: true, message: '演练开始时间不能为空', trigger: 'blur' }],
  drillEnd: [{ required: true, message: '演练结束时间不能为空', trigger: 'blur' }],
  particNum: [{ required: true, message: '参与人数不能为空', trigger: 'blur' }],
  drillProcess: [{ required: true, message: '演练过程不能为空', trigger: 'blur' }],
  drillEstimate: [{ required: true, message: '演练效果评估不能为空', trigger: 'blur' }],
  problem: [{ required: true, message: '存在问题不能为空', trigger: 'blur' }],
  improveMeansure: [{ required: true, message: '改进措施不能为空', trigger: 'blur' }],
  drillScript: [{ required: true, message: '演练脚本附件不能为空', trigger: 'blur' }]
});
/** 查询演练计划列表（用于下拉选） */
const getDrillPlanList = async () => {
  const res = await listAllEmeDrillPlan();
  drillPlanOptions.value = res.data || [];
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeDrillProcess(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  emeDrillProcessFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeDrillProcess(form.value);
        } else {
          await addEmeDrillProcess(form.value);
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
  const obj = { path: '/eme/drill/emeDrillProcess' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getDrillPlanList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['eme:emeDrillProcess:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改应急演练实施记录' : '查看应急演练实施记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加应急演练实施记录';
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