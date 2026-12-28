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
      <el-form ref="companyPromiseFormRef" :model="form" :rules="rules" label-width="170px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="生产装置套数" prop="unitsNum">
              <el-input-number
                v-model="form.unitsNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="运行装置套数" prop="runNum">
              <el-input-number
                v-model="form.runNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="停产装置套数" prop="parkNum">
              <el-input-number
                v-model="form.parkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="是否处于开停车状态" prop="openParking">
              <el-radio-group v-model="form.openParking" :disabled="!isEdit">
                <el-radio v-for="dict in base_device_start_stop_info_start_stop_type" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="正在开停车装置数" prop="openParkingNum">
              <el-input-number
                v-model="form.openParkingNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="开车装置数" prop="workNumber">
              <el-input-number
                v-model="form.workNumber"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="停车装置数" prop="notWorkNumber">
              <el-input-number
                v-model="form.notWorkNumber"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="检维修套数" prop="overhaulNumber">
              <el-input-number
                v-model="form.overhaulNumber"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="是否处于试生产期" prop="trialProduction">
              <el-radio-group v-model="form.trialProduction" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="试生产数量" prop="trialProductionNum">
              <el-input-number
                v-model="form.trialProductionNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="重点监管工艺种类" prop="processNum">
              <el-input-number
                v-model="form.processNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="重点监管危化品种类" prop="dangerNum">
              <el-input-number
                v-model="form.dangerNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="一级危险源数量" prop="hazardRank1">
              <el-input-number
                v-model="form.hazardRank1"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="二级危险源数量" prop="hazardRank2">
              <el-input-number
                v-model="form.hazardRank2"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="三级危险源数量" prop="hazardRank3">
              <el-input-number
                v-model="form.hazardRank3"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="四级危险源数量" prop="hazardRank4">
              <el-input-number
                v-model="form.hazardRank4"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="非重大危险源数量" prop="hazardRank5">
              <el-input-number
                v-model="form.hazardRank5"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="特级动火作业数量" prop="firesWorkNum">
              <el-input-number
                v-model="form.firesWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="一级动火作业数量" prop="fire1WorkNum">
              <el-input-number
                v-model="form.fire1WorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="二级动火作业数量" prop="fire2WorkNum">
              <el-input-number
                v-model="form.fire2WorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="受限空间作业数量" prop="spaceWorkNum">
              <el-input-number
                v-model="form.spaceWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="高处作业数量" prop="highWorkNum">
              <el-input-number
                v-model="form.highWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="吊装作业数量" prop="liftingWorkNum">
              <el-input-number
                v-model="form.liftingWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="临时用电作业数量" prop="electricityWorkNum">
              <el-input-number
                v-model="form.electricityWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="动土作业数量" prop="soilWorkNum">
              <el-input-number
                v-model="form.soilWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="断路用电数量" prop="roadWorkNum">
              <el-input-number
                v-model="form.roadWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="盲板作业数量" prop="blindplateWorkNum">
              <el-input-number
                v-model="form.blindplateWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="检维修作业数量" prop="inspectionWorkNum">
              <el-input-number
                v-model="form.inspectionWorkNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="变更作业数量" prop="changeNum">
              <el-input-number
                v-model="form.changeNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="倒灌作业数量" prop="backflowNum">
              <el-input-number
                v-model="form.backflowNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="清灌作业数量" prop="cleanupNum">
              <el-input-number
                v-model="form.cleanupNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="切水作业数量" prop="cutWaterNum">
              <el-input-number
                v-model="form.cutWaterNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="是否承包商作业" prop="contractor">
              <el-radio-group v-model="form.contractor" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="承包商作业数量" prop="contractorNum">
              <el-input-number
                v-model="form.contractorNum"
                :min="0"
                :precision="0"
                controls-position="right"
                :disabled="!isEdit"
                placeholder="请输入"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="承诺人" prop="commitment">
              <el-input v-model="form.commitment" :disabled="!isEdit" placeholder="请输入" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="值班领导" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="值班领导电话" prop="leaderPhone">
              <el-input v-model="form.leaderPhone" :disabled="!isEdit" placeholder="请输入" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="承诺日期" prop="createDate">
              <el-date-picker
                v-model="form.createDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="是否处于开展中" prop="isLaunch">
              <el-radio-group v-model="form.isLaunch" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="有无重大隐患" prop="hasHazards">
              <el-radio-group v-model="form.hasHazards" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="风险级别" prop="riskGrade">
              <el-select v-model="form.riskGrade" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_company_promise_risk_grade" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="承诺状态" prop="status">
              <el-select v-model="form.status" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_company_promise_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="承诺公告" prop="promiseNotice">
              <el-input v-model="form.promiseNotice" type="textarea" :rows="4" :disabled="!isEdit" placeholder="请输入公告详细内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="CompanyPromiseDetail" lang="ts">
import { getCompanyPromise, addCompanyPromise, updateCompanyPromise } from '@/api/base/companyPromise';
import { CompanyPromiseForm } from '@/api/base/companyPromise/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_company_promise_status, base_device_start_stop_info_start_stop_type, base_company_promise_risk_grade, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_company_promise_status', 'base_device_start_stop_info_start_stop_type', 'base_company_promise_risk_grade', 'bus_yes_no')
);
const title = ref('企业承诺详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const companyPromiseFormRef = ref<ElFormInstance>();
const initFormData: CompanyPromiseForm = {
  id: undefined,
  unitsNum: undefined,
  runNum: undefined,
  parkNum: undefined,
  processNum: undefined,
  dangerNum: undefined,
  roadWorkNum: undefined,
  soilWorkNum: undefined,
  highWorkNum: undefined,
  electricityWorkNum: undefined,
  liftingWorkNum: undefined,
  blindplateWorkNum: undefined,
  firesWorkNum: undefined,
  fire2WorkNum: undefined,
  fire1WorkNum: undefined,
  spaceWorkNum: undefined,
  inspectionWorkNum: undefined,
  contractor: undefined,
  openParking: undefined,
  openParkingNum: undefined,
  trialProduction: undefined,
  hasHazards: undefined,
  hazardRank1: undefined,
  hazardRank2: undefined,
  hazardRank3: undefined,
  hazardRank4: undefined,
  hazardRank5: undefined,
  isLaunch: undefined,
  riskGrade: undefined,
  createDate: undefined,
  commitment: undefined,
  promiseNotice: undefined,
  status: undefined,
  backflowNum: undefined,
  cleanupNum: undefined,
  cutWaterNum: undefined,
  changeNum: undefined,
  trialProductionNum: undefined,
  contractorNum: undefined,
  leader: undefined,
  leaderPhone: undefined,
  workNumber: undefined,
  notWorkNumber: undefined,
  overhaulNumber: undefined
};
const form = ref<CompanyPromiseForm>({ ...initFormData });
const rules = reactive({
  unitsNum: [{ required: true, message: '生产装置套数不能为空', trigger: 'blur' }],
  runNum: [{ required: true, message: '运行装置套数不能为空', trigger: 'blur' }],
  parkNum: [{ required: true, message: '停产装置套数不能为空', trigger: 'blur' }],
  processNum: [{ required: true, message: '重点监管工艺种类不能为空', trigger: 'blur' }],
  dangerNum: [{ required: true, message: '重点监管危化品种类不能为空', trigger: 'blur' }],
  roadWorkNum: [{ required: true, message: '断路用电数量不能为空', trigger: 'blur' }],
  soilWorkNum: [{ required: true, message: '动土作业数量不能为空', trigger: 'blur' }],
  highWorkNum: [{ required: true, message: '高处作业数量不能为空', trigger: 'blur' }],
  electricityWorkNum: [{ required: true, message: '临时用电作业数量不能为空', trigger: 'blur' }],
  liftingWorkNum: [{ required: true, message: '吊装作业数量不能为空', trigger: 'blur' }],
  blindplateWorkNum: [{ required: true, message: '盲板作业数量不能为空', trigger: 'blur' }],
  firesWorkNum: [{ required: true, message: '特级动火作业数量不能为空', trigger: 'blur' }],
  fire2WorkNum: [{ required: true, message: '二级动火作业数量不能为空', trigger: 'blur' }],
  fire1WorkNum: [{ required: true, message: '一级动火作业数量不能为空', trigger: 'blur' }],
  spaceWorkNum: [{ required: true, message: '受限空间作业数量不能为空', trigger: 'blur' }],
  inspectionWorkNum: [{ required: true, message: '检维修作业数量不能为空', trigger: 'blur' }],
  contractor: [{ required: true, message: '是否承包商作业不能为空', trigger: 'change' }],
  openParking: [{ required: true, message: '是否处于开停车状态不能为空', trigger: 'change' }],
  trialProduction: [{ required: true, message: '是否处于试生产期不能为空', trigger: 'change' }],
  hasHazards: [{ required: true, message: '有无重大隐患不能为空', trigger: 'change' }],
  isLaunch: [{ required: true, message: '是否处于开展中不能为空', trigger: 'change' }],
  riskGrade: [{ required: true, message: '风险级别不能为空', trigger: 'change' }],
  commitment: [{ required: true, message: '承诺人不能为空', trigger: 'blur' }],
  promiseNotice: [{ required: true, message: '承诺公告不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '承诺状态不能为空', trigger: 'change' }],
  backflowNum: [{ required: true, message: '倒灌作业数量不能为空', trigger: 'blur' }],
  cleanupNum: [{ required: true, message: '清灌作业数量不能为空', trigger: 'blur' }],
  cutWaterNum: [{ required: true, message: '切水作业数量不能为空', trigger: 'blur' }],
  trialProductionNum: [{ required: true, message: '试生产数量不能为空', trigger: 'blur' }],
  workNumber: [{ required: true, message: '开车装置数不能为空', trigger: 'blur' }],
  notWorkNumber: [{ required: true, message: '停车装置数不能为空', trigger: 'blur' }],
  overhaulNumber: [{ required: true, message: '检维修套数不能为空', trigger: 'blur' }],
  leaderPhone: [{ pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }]
});
/** 提交按钮 */
const submitForm = () => {
  companyPromiseFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateCompanyPromise(form.value);
        } else {
          await addCompanyPromise(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/danger/companyPromise' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getCompanyPromise(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:companyPromise:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改企业承诺信息' : '查看企业承诺详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加企业承诺信息';
    isEdit.value = true;
    const today = new Date();
    const todayStr = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, '0')}-${String(today.getDate()).padStart(2, '0')}`;
    form.value = {
      ...initFormData,
      createDate: todayStr
    };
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
.w-full :deep(.el-input__inner) {
  text-align: left;
}
.text-lg {
  font-size: 1.125rem;
}
.font-bold {
  font-weight: 700;
}
.mt-6 {
  margin-top: 1.5rem;
}
:deep(.el-divider__text.is-left) {
  font-weight: bold;
  font-size: 15px;
  color: #409eff;
  background-color: #f5f7fa;
  padding: 5px 15px;
  border-radius: 4px;
}
</style>