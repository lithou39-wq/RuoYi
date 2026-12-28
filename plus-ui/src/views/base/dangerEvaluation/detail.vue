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
      <el-form ref="evaluationFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">报告基本信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="报告名称" prop="reportName">
              <el-input v-model="form.reportName" :disabled="!isEdit" placeholder="请输入报告名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择重大危险源" clearable filterable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书分类" prop="certificateType">
              <el-select v-model="form.certificateType" :disabled="!isEdit" placeholder="请选择证书分类" class="w-full">
                <el-option
                  v-for="dict in base_danger_evaluation_certificate_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报告生效日期" prop="regtime">
              <el-date-picker
                clearable
                v-model="form.regtime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效截止日期" prop="endtime">
              <el-date-picker
                clearable
                v-model="form.endtime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">评价机构与人员</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="机构名称" prop="organizationName">
              <el-input v-model="form.organizationName" :disabled="!isEdit" placeholder="请输入评估机构名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="经办人" prop="agentName">
              <el-input v-model="form.agentName" :disabled="!isEdit" placeholder="请输入经办人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="contactPhone">
              <el-input v-model="form.contactPhone" :disabled="!isEdit" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件资料</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="报告附件" prop="attachment">
              <file-upload v-model="form.attachment" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DangerEvaluationDetail" lang="ts">
import { getDangerEvaluation, addDangerEvaluation, updateDangerEvaluation } from '@/api/base/dangerEvaluation';
import { listAllDanger } from '@/api/base/danger';
import { DangerEvaluationForm } from '@/api/base/dangerEvaluation/types';
import { DangerVO } from '@/api/base/danger/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_danger_evaluation_certificate_type } = toRefs<any>(proxy?.useDict('base_danger_evaluation_certificate_type'));
const title = ref('评价报告详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const evaluationFormRef = ref<ElFormInstance>();
const dangerOptions = ref<DangerVO[]>([]);
const initFormData: DangerEvaluationForm = {
  id: undefined,
  reportName: undefined,
  dangerId: undefined,
  certificateType: undefined,
  regtime: undefined,
  endtime: undefined,
  organizationName: undefined,
  agentName: undefined,
  contactPhone: undefined,
  attachment: undefined
};
const form = ref<DangerEvaluationForm>({ ...initFormData });
const rules = reactive({
  reportName: [{ required: true, message: '报告名称不能为空', trigger: 'blur' }],
  dangerId: [{ required: true, message: '重大危险源不能为空', trigger: 'change' }],
  certificateType: [{ required: true, message: '证书分类不能为空', trigger: 'change' }],
  regtime: [{ required: true, message: '报告生效日期不能为空', trigger: 'blur' }],
  endtime: [{ required: true, message: '有效时间不能为空', trigger: 'blur' }],
  organizationName: [{ required: true, message: '机构名称不能为空', trigger: 'blur' }],
  agentName: [{ required: true, message: '经办人不能为空', trigger: 'blur' }],
  contactPhone: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  attachment: [{ required: true, message: '报告附件不能为空', trigger: 'blur' }]
});
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  evaluationFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateDangerEvaluation(form.value);
        } else {
          await addDangerEvaluation(form.value);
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
  const obj = { path: '/danger/dangerEvaluation' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getDangerEvaluation(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:dangerEvaluation:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改评价报告信息' : '查看评价报告详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加评价报告';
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