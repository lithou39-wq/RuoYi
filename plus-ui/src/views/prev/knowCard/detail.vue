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
      <el-form ref="knowCardFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应知卡名称" prop="knowName">
              <el-input v-model="form.knowName" :disabled="!isEdit" placeholder="请输入应知卡名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险等级" prop="riskLevel">
              <el-select v-model="form.riskLevel" :disabled="!isEdit" placeholder="请选择风险等级" class="w-full" clearable>
                <el-option v-for="dict in prev_know_card_risk_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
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
            <el-form-item label="承诺人" prop="knower">
              <el-input v-model="form.knower" :disabled="!isEdit" placeholder="请输入承诺人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属岗位" prop="position">
              <el-input v-model="form.position" :disabled="!isEdit" placeholder="请输入所属岗位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="制卡时间" prop="knowDate">
              <el-date-picker
                v-model="form.knowDate"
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
            <div class="form-section-title">内容详情</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="主要危险有害因素" prop="hazardous">
              <el-input
                v-model="form.hazardous"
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
            <el-form-item label="易导致事故风险" prop="accidentRisk">
              <el-input
                v-model="form.accidentRisk"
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
            <el-form-item label="风险管控措施" prop="riskMeasure">
              <el-input
                v-model="form.riskMeasure"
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
            <el-form-item label="应急处置对策" prop="emergencyMeasures">
              <el-input
                v-model="form.emergencyMeasures"
                type="textarea"
                :rows="3"
                maxlength="500"
                show-word-limit
                :disabled="!isEdit"
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全警示标示" prop="safetyWarningSign">
              <el-select v-model="form.safetyWarningSign" :disabled="!isEdit" placeholder="请选择安全警示标示" class="w-full" clearable>
                <el-option v-for="dict in prev_know_card_safety_warning_sign" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="应知卡附件" prop="file">
              <file-upload v-model="form.file" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="KnowCardDetail" lang="ts">
import { getKnowCard, addKnowCard, updateKnowCard } from '@/api/prev/knowCard';
import { KnowCardForm } from '@/api/prev/knowCard/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import systemApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_know_card_safety_warning_sign, prev_know_card_risk_level } = toRefs<any>(
  proxy?.useDict('prev_know_card_safety_warning_sign', 'prev_know_card_risk_level')
);
const title = ref('应知卡详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const knowCardFormRef = ref<ElFormInstance>();
const riskObjectOptions = ref<RiskObjectVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const initFormData: KnowCardForm = {
  id: undefined,
  riskObjectId: undefined,
  knowName: undefined,
  knower: undefined,
  position: undefined,
  knowDate: undefined,
  hazardous: undefined,
  accidentRisk: undefined,
  file: undefined,
  riskLevel: undefined,
  riskMeasure: undefined,
  emergencyMeasures: undefined,
  safetyWarningSign: undefined,
  deptId: undefined
};
const form = ref<KnowCardForm>({ ...initFormData });
const rules = reactive({
  riskObjectId: [{ required: true, message: '风险分析对象不能为空', trigger: 'change' }],
  knowName: [{ required: true, message: '应知卡名称不能为空', trigger: 'blur' }],
  knower: [{ required: true, message: '承诺人不能为空', trigger: 'blur' }],
  position: [{ required: true, message: '所属岗位不能为空', trigger: 'blur' }],
  knowDate: [{ required: true, message: '制卡时间不能为空', trigger: 'blur' }],
  hazardous: [{ required: true, message: '主要危险有害因素不能为空', trigger: 'blur' }],
  accidentRisk: [{ required: true, message: '易导致事故风险不能为空', trigger: 'blur' }],
  file: [{ required: true, message: '应知卡附件不能为空', trigger: 'blur' }],
  riskLevel: [{ required: true, message: '风险等级不能为空', trigger: 'change' }],
  riskMeasure: [{ required: true, message: '风险管控措施不能为空', trigger: 'blur' }],
  emergencyMeasures: [{ required: true, message: '应急处置对策不能为空', trigger: 'blur' }],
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
    const res = await getKnowCard(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  knowCardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateKnowCard(form.value);
        } else {
          await addKnowCard(form.value);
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
  const obj = { path: '/prev/card/knowCard' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getRiskObjectList();
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:knowCard:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改应知卡信息' : '查看应知卡详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加应知卡';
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