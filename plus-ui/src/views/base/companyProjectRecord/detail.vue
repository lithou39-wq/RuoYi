<template>
  <div class="p-2">
    <el-card>
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="projectFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" :disabled="!isEdit" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目类型" prop="projectType">
              <el-select v-model="form.projectType" :disabled="!isEdit" placeholder="请选择项目类型" class="w-full">
                <el-option
                  v-for="dict in base_company_project_record_project_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置编码" prop="deviceCode">
              <el-input v-model="form.deviceCode" :disabled="!isEdit" placeholder="请输入装置编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置名称" prop="deviceName">
              <el-input v-model="form.deviceName" :disabled="!isEdit" placeholder="请输入装置名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目总投资(万元)" prop="projectTotalInvestment">
              <el-input-number
                v-model="form.projectTotalInvestment"
                :disabled="!isEdit"
                placeholder="请输入项目总投资(万元)"
                :precision="2"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目建设地点" prop="projectBuildAddress">
              <el-input v-model="form.projectBuildAddress" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目施工单位" prop="projectBuildUnit">
              <el-input v-model="form.projectBuildUnit" :disabled="!isEdit" placeholder="请输入项目施工单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目状态" prop="projectStatus">
              <el-select v-model="form.projectStatus" :disabled="!isEdit" placeholder="请选择项目状态" class="w-full">
                <el-option
                  v-for="dict in base_company_project_record_project_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目开始日期" prop="projectBeginDate">
              <el-date-picker
                clearable
                v-model="form.projectBeginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择项目开始日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目结束日期" prop="projectEndDate">
              <el-date-picker
                clearable
                v-model="form.projectEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择项目结束日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="项目描述" prop="projectDesc">
              <el-input v-model="form.projectDesc" :disabled="!isEdit" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">立项阶段</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="立项申请日期" prop="approvalApplyDate">
              <el-date-picker
                clearable
                v-model="form.approvalApplyDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择立项申请日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="立项通过日期" prop="approvalPassDate">
              <el-date-picker
                clearable
                v-model="form.approvalPassDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择立项通过日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="立项审批状态" prop="approvalStatus">
              <el-radio-group v-model="form.approvalStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_company_project_record_approval_status" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="立项批复附件" prop="approvlFile">
              <file-upload v-model="form.approvlFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">设计阶段</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计开始日期" prop="designBeginDate">
              <el-date-picker
                clearable
                v-model="form.designBeginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择设计开始日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计结束日期" prop="designEndDate">
              <el-date-picker
                clearable
                v-model="form.designEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择设计结束日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计审批状态" prop="designStatus">
              <el-radio-group v-model="form.designStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_company_project_record_design_status" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计方案附件" prop="designFile">
              <file-upload v-model="form.designFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">施工阶段</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设施工开始日期" prop="buildBeginDate">
              <el-date-picker
                clearable
                v-model="form.buildBeginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择建设施工开始日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设施工结束日期" prop="buildEndDate">
              <el-date-picker
                clearable
                v-model="form.buildEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择建设施工结束日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设施工审批状态" prop="buildStatus">
              <el-radio-group v-model="form.buildStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_company_project_record_build_status" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设施工过程报告附件" prop="buildFile">
              <file-upload v-model="form.buildFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">试生产阶段</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="试生产开始日期" prop="testProductionBeginDate">
              <el-date-picker
                clearable
                v-model="form.testProductionBeginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择试生产开始日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="试生产结束日期" prop="testProductionEndDate">
              <el-date-picker
                clearable
                v-model="form.testProductionEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择试生产结束日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="试生产审核状态" prop="testProductionStatus">
              <el-radio-group v-model="form.testProductionStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_company_project_record_test_production_status" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="试生产阶段报告" prop="testProductionFile">
              <file-upload v-model="form.testProductionFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">验收阶段</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收开始日期" prop="acceptanceBeginDate">
              <el-date-picker
                clearable
                v-model="form.acceptanceBeginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择验收开始日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收结束日期" prop="acceptanceEndDate">
              <el-date-picker
                clearable
                v-model="form.acceptanceEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择验收结束日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收审核状态" prop="acceptanceStatus">
              <el-radio-group v-model="form.acceptanceStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_company_project_record_acceptance_status" :key="dict.value" :label="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="验收评价报告附件" prop="acceptanceFile">
              <file-upload v-model="form.acceptanceFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="CompanyProjectRecordDetail" lang="ts">
import { getCompanyProjectRecord, addCompanyProjectRecord, updateCompanyProjectRecord } from '@/api/base/companyProjectRecord';
import { CompanyProjectRecordForm } from '@/api/base/companyProjectRecord/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_company_project_record_build_status,
  base_company_project_record_project_type,
  base_company_project_record_project_status,
  base_company_project_record_acceptance_status,
  base_company_project_record_approval_status,
  base_company_project_record_test_production_status,
  base_company_project_record_design_status
} = toRefs<any>(
  proxy?.useDict(
    'base_company_project_record_build_status',
    'base_company_project_record_project_type',
    'base_company_project_record_project_status',
    'base_company_project_record_acceptance_status',
    'base_company_project_record_approval_status',
    'base_company_project_record_test_production_status',
    'base_company_project_record_design_status'
  )
);
const title = ref('三同时详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const projectFormRef = ref<ElFormInstance>();
const initFormData: CompanyProjectRecordForm = {
  id: undefined,
  projectName: undefined,
  projectType: undefined,
  deviceCode: undefined,
  deviceName: undefined,
  projectTotalInvestment: undefined,
  projectBuildAddress: undefined,
  projectBuildUnit: undefined,
  projectBeginDate: undefined,
  projectEndDate: undefined,
  projectDesc: undefined,
  projectStatus: undefined,
  approvalApplyDate: undefined,
  approvalPassDate: undefined,
  approvlFile: undefined,
  designBeginDate: undefined,
  designEndDate: undefined,
  designFile: undefined,
  buildBeginDate: undefined,
  buildEndDate: undefined,
  buildFile: undefined,
  testProductionBeginDate: undefined,
  testProductionEndDate: undefined,
  testProductionFile: undefined,
  acceptanceBeginDate: undefined,
  acceptanceEndDate: undefined,
  acceptanceFile: undefined,
  approvalStatus: undefined,
  designStatus: undefined,
  buildStatus: undefined,
  testProductionStatus: undefined,
  acceptanceStatus: undefined
};
const form = ref<CompanyProjectRecordForm>({ ...initFormData });
const rules = reactive({
  projectName: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }],
  projectType: [{ required: true, message: '项目类型不能为空', trigger: 'change' }],
  projectTotalInvestment: [{ required: true, message: '项目总投资(万元)不能为空', trigger: 'blur' }],
  projectBuildAddress: [{ required: true, message: '项目建设地点不能为空', trigger: 'blur' }],
  projectBuildUnit: [{ required: true, message: '项目施工单位不能为空', trigger: 'blur' }],
  projectBeginDate: [{ required: true, message: '项目开始日期不能为空', trigger: 'blur' }],
  projectEndDate: [{ required: true, message: '项目结束日期不能为空', trigger: 'blur' }],
  projectDesc: [{ required: true, message: '项目描述不能为空', trigger: 'blur' }],
  projectStatus: [{ required: true, message: '项目状态不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  projectFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateCompanyProjectRecord(form.value);
        } else {
          await addCompanyProjectRecord(form.value);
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
  const obj = { path: '/base/companyProjectRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getCompanyProjectRecord(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:companyProjectRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改三同时记录信息' : '查看三同时记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加三同时';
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