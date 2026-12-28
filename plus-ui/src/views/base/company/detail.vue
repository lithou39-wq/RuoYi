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
      <el-form ref="companyFormRef" :model="form" :rules="rules" label-width="180px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="企业名称" prop="companyName">
              <el-input v-model="form.companyName" :disabled="!isEdit" placeholder="请输入企业名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业简称" prop="companyShortName">
              <el-input v-model="form.companyShortName" :disabled="!isEdit" placeholder="请输入企业简称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="companyCode">
              <template #label>
                <span>
                  企业编码
                  <el-tooltip content="企业在《危险化学品登记综合服务系统》中登记的编码，共9位" placement="top">
                    <el-icon class="ml-1" style="vertical-align: middle;"><QuestionFilled /></el-icon>
                  </el-tooltip>
                </span>
              </template>
              <el-input v-model="form.companyCode" :disabled="!isEdit" placeholder="请输入企业编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否在化工园区" prop="isInpark">
              <el-select v-model="form.isInpark" :disabled="!isEdit" placeholder="请选择是否在化工园区" class="w-full" @change="handleIsInparkChange">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item
              label="所属化工园区名称"
              prop="parkAme"
              :rules="form.isInpark === 1 ? [{ required: true, message: '所属化工园区名称不能为空', trigger: 'blur' }] : []"
            >
              <el-input v-model="form.parkAme" :disabled="!isEdit" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区域编码" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入行政区域编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产地址" prop="produceAddress">
              <el-input v-model="form.produceAddress" :disabled="!isEdit" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工商注册地址" prop="registeredAddress">
              <el-input v-model="form.registeredAddress" :disabled="!isEdit" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册时间" prop="registerTime">
              <el-date-picker
                clearable
                v-model="form.registerTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择注册时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册资本（万元）" prop="registerCapital">
              <el-input-number
                v-model="form.registerCapital"
                :disabled="!isEdit"
                placeholder="请输入注册资本"
                :precision="2"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业法人" prop="legalPersonName">
              <el-input v-model="form.legalPersonName" :disabled="!isEdit" placeholder="请输入企业法人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业法人电话" prop="legalPersonTel">
              <el-input v-model="form.legalPersonTel" :disabled="!isEdit" placeholder="请输入企业法人电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业负责人" prop="leaderPersonName">
              <el-input v-model="form.leaderPersonName" :disabled="!isEdit" placeholder="请输入企业负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业负责人电话" prop="leaderPersonTel">
              <el-input v-model="form.leaderPersonTel" :disabled="!isEdit" placeholder="请输入企业负责人电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全生产负责人" prop="safetyResponsiblePersonName">
              <el-input v-model="form.safetyResponsiblePersonName" :disabled="!isEdit" placeholder="请输入安全生产负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全生产负责人电话" prop="safetyResponsiblePersonTel">
              <el-input v-model="form.safetyResponsiblePersonTel" :disabled="!isEdit" placeholder="请输入安全生产负责人电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全生产值班电话" prop="safeDutyPhone">
              <el-input v-model="form.safeDutyPhone" :disabled="!isEdit" placeholder="请输入安全生产值班电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮政编码" prop="postalCode">
              <el-input v-model="form.postalCode" :disabled="!isEdit" placeholder="请输入邮政编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业网址" prop="webSite">
              <el-input v-model="form.webSite" :disabled="!isEdit" placeholder="请输入企业网址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业规模" prop="companyScale">
              <el-select v-model="form.companyScale" :disabled="!isEdit" placeholder="请选择企业规模" class="w-full">
                <el-option
                  v-for="dict in base_company_record_company_scale_dic"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业类型" prop="companyType">
              <el-select v-model="form.companyType" :disabled="!isEdit" placeholder="请选择企业类型" class="w-full">
                <el-option v-for="dict in base_company_record_company_type_dic" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="经营二级分类" prop="businessTwoType">
              <el-select v-model="form.businessTwoType" :disabled="!isEdit" placeholder="请选择经营二级分类" class="w-full">
                <el-option
                  v-for="dict in base_company_record_business_two_type_dic"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="涉及进口" prop="isImport">
              <el-select v-model="form.isImport" :disabled="!isEdit" placeholder="请选择涉及进口" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="进口二级分类" prop="importType">
              <el-select v-model="form.importType" :disabled="!isEdit" placeholder="请选择进口二级分类" class="w-full">
                <el-option v-for="dict in base_company_record_import_type_dic" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="统一社会信用代码" prop="creditCode">
              <el-input v-model="form.creditCode" :disabled="!isEdit" placeholder="请输入统一社会信用代码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="营业执照经营范围" prop="businessScope">
              <el-input v-model="form.businessScope" :disabled="!isEdit" type="textarea" placeholder="请输入营业执照经营范围" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="经济类型" prop="economicType">
              <el-select v-model="form.economicType" :disabled="!isEdit" placeholder="请选择经济类型" class="w-full">
                <el-option v-for="dict in base_company_record_economic_type_dic" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行业门类" prop="industryCaegory">
              <el-select
                v-model="form.industryCaegory"
                :disabled="!isEdit"
                placeholder="请选择所属行业门类"
                class="w-full"
                @change="handleIndustryCaegoryChange"
              >
                <el-option v-for="dict in base_company_record_industry_caegory" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行业大类" prop="industryClass">
              <el-select v-model="form.industryClass" :disabled="!isEdit" placeholder="请选择所属行业大类" class="w-full">
                <el-option v-for="dict in industryClassOptions" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职工人数" prop="employeeNum">
              <el-input-number
                v-model="form.employeeNum"
                :disabled="!isEdit"
                placeholder="请输入职工人数"
                :precision="0"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="从业人员人数" prop="practitionerNum">
              <el-input-number
                v-model="form.practitionerNum"
                :disabled="!isEdit"
                placeholder="请输入从业人员人数"
                :precision="0"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="剧毒化学品作业人员人数" prop="highToxicOperatornNum">
              <el-input-number
                v-model="form.highToxicOperatornNum"
                :disabled="!isEdit"
                placeholder="请输入剧毒化学品作业人员人数"
                :precision="0"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="危险化学品作业人员人数" prop="hazardousOperatorNum">
              <el-input-number
                v-model="form.hazardousOperatorNum"
                :disabled="!isEdit"
                placeholder="请输入危险化学品作业人员人数"
                :precision="0"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="特种作业人员人数" prop="specialOperaterNum">
              <el-input-number
                v-model="form.specialOperaterNum"
                :disabled="!isEdit"
                placeholder="请输入特种作业人员人数"
                :precision="0"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业状态" prop="enterpriseStatus">
              <el-select v-model="form.enterpriseStatus" :disabled="!isEdit" placeholder="请选择企业状态" class="w-full">
                <el-option
                  v-for="dict in base_company_record_enterprise_status_dic"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="厂区面积（㎡）" prop="factoryArea">
              <el-input-number
                v-model="form.factoryArea"
                :disabled="!isEdit"
                placeholder="请输入厂区面积"
                :precision="2"
                :min="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="企业风险等级" prop="riskLevel">
              <el-select v-model="form.riskLevel" :disabled="!isEdit" placeholder="请选择企业风险等级" class="w-full">
                <el-option v-for="dict in base_company_record_risk_level_dic" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="企业坐标" prop="geo">
              <div style="width: 100%; height: 600px">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" :load-boundary="false" limitType="polygon" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="CompanyDetail" lang="ts">
import { getCompany, addCompany, updateCompany } from '@/api/base/company';
import { CompanyForm } from '@/api/base/company/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_company_record_business_two_type_dic,
  base_company_record_company_type_dic,
  base_company_record_economic_type_dic,
  base_company_record_enterprise_status_dic,
  base_company_record_import_type_dic,
  base_company_record_industry_class,
  base_company_record_industry_caegory,
  base_company_record_company_scale_dic,
  bus_yes_no,
  base_company_record_risk_level_dic
} = toRefs<any>(
  proxy?.useDict(
    'base_company_record_business_two_type_dic',
    'base_company_record_company_type_dic',
    'base_company_record_economic_type_dic',
    'base_company_record_enterprise_status_dic',
    'base_company_record_import_type_dic',
    'base_company_record_industry_class',
    'base_company_record_industry_caegory',
    'base_company_record_company_scale_dic',
    'bus_yes_no',
    'base_company_record_risk_level_dic'
  )
);
const title = ref('企业基础信息');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const companyFormRef = ref<ElFormInstance>();
const initFormData: CompanyForm = {
  id: undefined,
  companyName: undefined,
  companyShortName: undefined,
  companyCode: undefined,
  isInpark: undefined,
  parkAme: undefined,
  areaCode: undefined,
  produceAddress: undefined,
  registeredAddress: undefined,
  registerTime: undefined,
  registerCapital: undefined,
  legalPersonName: undefined,
  legalPersonTel: undefined,
  leaderPersonName: undefined,
  leaderPersonTel: undefined,
  safetyResponsiblePersonName: undefined,
  safetyResponsiblePersonTel: undefined,
  safeDutyPhone: undefined,
  postalCode: undefined,
  webSite: undefined,
  companyScale: undefined,
  companyType: undefined,
  businessTwoType: undefined,
  isImport: undefined,
  importType: undefined,
  creditCode: undefined,
  businessScope: undefined,
  economicType: undefined,
  industryCaegory: undefined,
  industryClass: undefined,
  employeeNum: undefined,
  practitionerNum: undefined,
  highToxicOperatornNum: undefined,
  hazardousOperatorNum: undefined,
  specialOperaterNum: undefined,
  enterpriseStatus: undefined,
  factoryArea: undefined,
  riskLevel: undefined,
  geo: undefined
};
const form = ref<CompanyForm>({ ...initFormData });
const rules = reactive({
  companyName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
  companyShortName: [{ required: true, message: '企业简称不能为空', trigger: 'blur' }],
  companyCode: [{ required: true, message: '企业编码不能为空', trigger: 'blur' }],
  isInpark: [{ required: true, message: '是否在化工园区不能为空', trigger: 'change' }],
  areaCode: [{ required: true, message: '行政区域编码不能为空', trigger: 'blur' }],
  produceAddress: [{ required: true, message: '生产地址不能为空', trigger: 'blur' }],
  registeredAddress: [{ required: true, message: '工商注册地址不能为空', trigger: 'blur' }],
  registerTime: [{ required: true, message: '注册时间不能为空', trigger: 'blur' }],
  registerCapital: [{ required: true, message: '注册资本不能为空', trigger: 'blur' }],
  legalPersonName: [{ required: true, message: '企业法人不能为空', trigger: 'blur' }],
  legalPersonTel: [
    { required: true, message: '企业法人电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  leaderPersonName: [{ required: true, message: '企业负责人不能为空', trigger: 'blur' }],
  leaderPersonTel: [
    { required: true, message: '企业负责人电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  safetyResponsiblePersonName: [{ required: true, message: '安全生产负责人不能为空', trigger: 'blur' }],
  safetyResponsiblePersonTel: [
    { required: true, message: '安全生产负责人电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  safeDutyPhone: [
    { required: true, message: '安全生产值班电话不能为空', trigger: 'blur' },
    { pattern: /^((1[3-9]\d{9})|((0\d{2,3}-?)?\d{7,8}))$/, message: '请输入正确的联系电话（手机或座机号码）', trigger: 'blur' }
  ],
  companyScale: [{ required: true, message: '企业规模不能为空', trigger: 'change' }],
  companyType: [{ required: true, message: '企业类型不能为空', trigger: 'change' }],
  isImport: [{ required: true, message: '涉及进口不能为空', trigger: 'change' }],
  creditCode: [{ required: true, message: '统一社会信用代码不能为空', trigger: 'blur' }],
  economicType: [{ required: true, message: '经济类型不能为空', trigger: 'change' }],
  industryCaegory: [{ required: true, message: '所属行业门类不能为空', trigger: 'change' }],
  industryClass: [{ required: true, message: '所属行业大类不能为空', trigger: 'change' }],
  employeeNum: [{ required: true, message: '职工人数不能为空', trigger: 'blur' }],
  practitionerNum: [{ required: true, message: '从业人员人数不能为空', trigger: 'blur' }],
  highToxicOperatornNum: [{ required: true, message: '剧毒化学品作业人员人数不能为空', trigger: 'blur' }],
  hazardousOperatorNum: [{ required: true, message: '危险化学品作业人员人数不能为空', trigger: 'blur' }],
  specialOperaterNum: [{ required: true, message: '特种作业人员人数不能为空', trigger: 'blur' }],
  enterpriseStatus: [{ required: true, message: '企业状态不能为空', trigger: 'change' }],
  factoryArea: [{ required: true, message: '厂区面积不能为空', trigger: 'blur' }],
  riskLevel: [{ required: true, message: '企业风险等级不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '企业坐标不能为空', trigger: 'blur' }]
});
/** 行业中类可选项计算 */
const industryClassOptions = computed(() => {
  const list = base_company_record_industry_class?.value || [];
  if (!form.value.industryCaegory) {
    return list;
  }
  // 联动逻辑：过滤值以门类编码开头的项
  return list.filter((item: any) => {
    const oneType = item.value?.split('-')[0];
    return oneType == form.value.industryCaegory;
  });
});
/** 行业门类切换处理 */
const handleIndustryCaegoryChange = () => {
  form.value.industryClass = undefined;
};
/** 是否在化工园区切换处理 */
const handleIsInparkChange = (val: any) => {
  if (val !== 1) {
    form.value.parkAme = undefined;
    companyFormRef.value?.clearValidate('parkAme');
  }
};
/** 提交按钮 */
const submitForm = () => {
  companyFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateCompany(form.value);
        } else {
          await addCompany(form.value);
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
  const obj = { path: '/base/company' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getCompany(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:company:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改企业信息' : '查看企业详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加企业基础信息';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style lang="scss" scoped>
.w-full {
  width: 100%;
}
</style>