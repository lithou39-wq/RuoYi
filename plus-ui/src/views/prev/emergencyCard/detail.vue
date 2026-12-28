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
      <el-form ref="emergencyCardFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应急卡名称" prop="emergencyName">
              <el-input v-model="form.emergencyName" :disabled="!isEdit" placeholder="请输入应急卡名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应急卡编号" prop="emergencyCode">
              <el-input v-model="form.emergencyCode" :disabled="!isEdit" placeholder="请输入应急卡编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险分析对象" prop="riskObjectId">
              <el-select v-model="form.riskObjectId" :disabled="!isEdit" placeholder="请选择风险分析对象" class="w-full" clearable filterable>
                <el-option v-for="item in riskObjectOptions" :key="item.id" :label="item.riskObjectName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="制卡人" prop="emergencyer">
              <el-input v-model="form.emergencyer" :disabled="!isEdit" placeholder="请输入制卡人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主要责任人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入主要责任人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属岗位" prop="position">
              <el-input v-model="form.position" :disabled="!isEdit" placeholder="请输入所属岗位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="制卡时间" prop="emergencyDate">
              <el-date-picker
                v-model="form.emergencyDate"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择制卡时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                clearable
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">事故与场所</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="事故风险" prop="accidentRisk">
              <el-input
                v-model="form.accidentRisk"
                type="textarea"
                :rows="2"
                :disabled="!isEdit"
                placeholder="请输入事故风险"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="发生场所" prop="place">
              <el-input
                v-model="form.place"
                type="textarea"
                :rows="2"
                :disabled="!isEdit"
                placeholder="请输入发生场所"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="事故特征" prop="accidentFeature">
              <el-input
                v-model="form.accidentFeature"
                type="textarea"
                :rows="2"
                :disabled="!isEdit"
                placeholder="请输入事故特征"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="危害描述" prop="hazardDesc">
              <el-input
                v-model="form.hazardDesc"
                type="textarea"
                :rows="2"
                :disabled="!isEdit"
                placeholder="请输入危害描述"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">处置详情</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="工艺说明" prop="processDesc">
              <el-input
                v-model="form.processDesc"
                type="textarea"
                :rows="3"
                :disabled="!isEdit"
                placeholder="请输入内容"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="步骤说明" prop="stepInstructions">
              <el-input
                v-model="form.stepInstructions"
                type="textarea"
                :rows="3"
                :disabled="!isEdit"
                placeholder="请输入内容"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="处置措施" prop="disposalMeasures">
              <el-input
                v-model="form.disposalMeasures"
                type="textarea"
                :rows="3"
                :disabled="!isEdit"
                placeholder="请输入内容"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="注意事项" prop="precautions">
              <el-input
                v-model="form.precautions"
                type="textarea"
                :rows="3"
                :disabled="!isEdit"
                placeholder="请输入内容"
                maxlength="500"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">联系与附件</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="内部应急电话" prop="inEmergencyPhone">
              <el-input v-model="form.inEmergencyPhone" :disabled="!isEdit" placeholder="请输入内部应急电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="外部应急电话" prop="outEmergencyPhone">
              <el-input v-model="form.outEmergencyPhone" :disabled="!isEdit" placeholder="请输入外部应急电话" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="应急卡附件" prop="file">
              <file-upload v-model="form.file" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmergencyCardDetail" lang="ts">
import { getEmergencyCard, addEmergencyCard, updateEmergencyCard } from '@/api/prev/emergencyCard';
import { EmergencyCardForm } from '@/api/prev/emergencyCard/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import systemApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('应急卡详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const emergencyCardFormRef = ref<ElFormInstance>();
const riskObjectOptions = ref<RiskObjectVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const initFormData: EmergencyCardForm = {
  id: undefined,
  riskObjectId: undefined,
  emergencyName: undefined,
  emergencyCode: undefined,
  emergencyer: undefined,
  leader: undefined,
  position: undefined,
  emergencyDate: undefined,
  accidentRisk: undefined,
  place: undefined,
  file: undefined,
  processDesc: undefined,
  accidentFeature: undefined,
  hazardDesc: undefined,
  stepInstructions: undefined,
  disposalMeasures: undefined,
  precautions: undefined,
  inEmergencyPhone: undefined,
  outEmergencyPhone: undefined,
  deptId: undefined
};
const form = ref<EmergencyCardForm>({ ...initFormData });
const rules = reactive({
  riskObjectId: [{ required: true, message: '风险分析对象不能为空', trigger: 'change' }],
  emergencyName: [{ required: true, message: '应急卡名称不能为空', trigger: 'blur' }],
  emergencyCode: [{ required: true, message: '应急卡编号不能为空', trigger: 'blur' }],
  emergencyer: [{ required: true, message: '制卡人不能为空', trigger: 'blur' }],
  leader: [{ required: true, message: '主要责任人不能为空', trigger: 'blur' }],
  position: [{ required: true, message: '所属岗位不能为空', trigger: 'blur' }],
  emergencyDate: [{ required: true, message: '制卡时间不能为空', trigger: 'blur' }],
  accidentRisk: [{ required: true, message: '事故风险不能为空', trigger: 'blur' }],
  place: [{ required: true, message: '发生场所不能为空', trigger: 'blur' }],
  file: [{ required: true, message: '应急卡附件不能为空', trigger: 'blur' }],
  hazardDesc: [{ required: true, message: '危害描述不能为空', trigger: 'blur' }],
  disposalMeasures: [{ required: true, message: '处置措施不能为空', trigger: 'blur' }],
  inEmergencyPhone: [
    { required: true, message: '内部应急电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  outEmergencyPhone: [
    { required: true, message: '外部应急电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 查询风险分析对象 */
const getRiskObjectList = async () => {
  const res = await listAllRiskObject();
  riskObjectOptions.value = res.data || [];
};
/** 查询部门下拉树结构并过滤禁用部门 */
const getDeptTree = async () => {
  const res = await systemApi.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 递归过滤禁用的部门 */
const filterDisabledDept = (nodes: DeptTreeVO[]): DeptTreeVO[] => {
  if (!nodes) return [];
  return nodes
    .filter((node) => !node.disabled)
    .map((node) => ({
      ...node,
      children: node.children ? filterDisabledDept(node.children) : []
    }));
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getEmergencyCard(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  emergencyCardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmergencyCard(form.value);
        } else {
          await addEmergencyCard(form.value);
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
  const obj = { path: '/prev/card/emergencyCard' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getRiskObjectList();
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:emergencyCard:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改应急卡信息' : '查看应急卡详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加应急卡';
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