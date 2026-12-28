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
      <el-form ref="processFormRef" :model="form" :rules="rules" label-width="180px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本工艺属性</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺名称" prop="processName">
              <el-input v-model="form.processName" :disabled="!isEdit" placeholder="请输入工艺名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺编码" prop="processCode">
              <el-input v-model="form.processCode" :disabled="!isEdit" placeholder="请输入工艺编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺类型" prop="processType">
              <el-select v-model="form.processType" :disabled="!isEdit" placeholder="请选择工艺类型" class="w-full">
                <el-option v-for="dict in base_process_process_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投用时间" prop="useDate">
              <el-date-picker v-model="form.useDate" :disabled="!isEdit" type="date" value-format="YYYY-MM-DD" placeholder="请选择" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否重点监管化工工艺" prop="isKeyCrafts">
              <el-radio-group v-model="form.isKeyCrafts" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否满足国家要求" prop="isKeyCountryNeed">
              <el-radio-group v-model="form.isKeyCountryNeed" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">产品与单位</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最终产品" prop="finalProduct">
              <el-input v-model="form.finalProduct" :disabled="!isEdit" placeholder="请输入最终产品" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最终产品物质形态" prop="finalMaterialForm">
              <el-select v-model="form.finalMaterialForm" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_process_final_material_form" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="中间产品" prop="intermediateProduct">
              <el-input v-model="form.intermediateProduct" :disabled="!isEdit" placeholder="请输入中间产品" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="中间产品物质形态" prop="intermediateMaterialForm">
              <el-select v-model="form.intermediateMaterialForm" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in base_process_intermediate_material_form"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计单位" prop="designUnits">
              <el-input v-model="form.designUnits" :disabled="!isEdit" placeholder="请输入设计单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计单位资质等级" prop="qualificationLevel">
              <el-input v-model="form.qualificationLevel" :disabled="!isEdit" placeholder="请输入设计单位资质等级" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">反应与控制</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="反应连续性" prop="continuity">
              <el-select v-model="form.continuity" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_process_continuity" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="控制方式" prop="controlMode">
              <el-select v-model="form.controlMode" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_process_control_mode" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="反应类型" prop="reactionType">
              <el-select v-model="form.reactionType" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_process_reaction_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重点监控单元" prop="monitoringUnit">
              <el-input v-model="form.monitoringUnit" :disabled="!isEdit" placeholder="请输入重点监控单元" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="持证人数" prop="holderNumber">
              <el-input-number
                v-model="form.holderNumber"
                :disabled="!isEdit"
                placeholder="请输入持证人数"
                :min="0"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="岗位操作人数" prop="operatorsNumber">
              <el-input-number
                v-model="form.operatorsNumber"
                :disabled="!isEdit"
                placeholder="请输入岗位操作人数"
                :min="0"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">工艺参数</div>
          </el-col>
          <el-col :span="8">
            <el-form-item label="工艺温度(℃)" prop="temperature">
              <el-input-number
                v-model="form.temperature"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="工艺压力(Mpa)" prop="pressure">
              <el-input-number
                v-model="form.pressure"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="物料最大存储量(吨/方)" prop="maxStorageCapacity">
              <el-input-number
                v-model="form.maxStorageCapacity"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">简况与评估</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重点监控工艺参数" prop="processParameters">
              <el-input v-model="form.processParameters" :disabled="!isEdit" type="textarea" placeholder="请输入重点监控工艺参数" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺危险特点" prop="processHazardPoint">
              <el-input v-model="form.processHazardPoint" :disabled="!isEdit" type="textarea" placeholder="请输入工艺危险特点" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="自动控制措施" prop="controlMeasure">
              <el-input v-model="form.controlMeasure" :disabled="!isEdit" type="textarea" placeholder="请输入自动控制措施" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="偏离正常评估" prop="assessment">
              <el-input v-model="form.assessment" :disabled="!isEdit" type="textarea" placeholder="请输入偏离正常工况后果的评估" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺化学原理资料" prop="chemistryInfo">
              <el-input v-model="form.chemistryInfo" :disabled="!isEdit" type="textarea" placeholder="请输入工艺化学原理资料" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工艺系统简况" prop="systemOverview">
              <el-input v-model="form.systemOverview" :disabled="!isEdit" type="textarea" placeholder="请输入工艺系统简况" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="ProcessDetail" lang="ts">
import { getProcess, addProcess, updateProcess } from '@/api/base/process';
import { ProcessForm } from '@/api/base/process/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_process_control_mode,
  base_process_continuity,
  base_process_reaction_type,
  base_process_final_material_form,
  base_process_process_type,
  bus_yes_no,
  base_process_intermediate_material_form
} = toRefs<any>(
  proxy?.useDict(
    'base_process_control_mode',
    'base_process_continuity',
    'base_process_reaction_type',
    'base_process_final_material_form',
    'base_process_process_type',
    'bus_yes_no',
    'base_process_intermediate_material_form'
  )
);
const title = ref('工艺信息详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const processFormRef = ref<ElFormInstance>();
const initFormData: ProcessForm = {
  id: undefined,
  processName: undefined,
  processCode: undefined,
  isKeyCrafts: undefined,
  isKeyCountryNeed: undefined,
  processType: undefined,
  useDate: undefined,
  processParameters: undefined,
  processHazardPoint: undefined,
  controlMeasure: undefined,
  finalProduct: undefined,
  finalMaterialForm: undefined,
  intermediateProduct: undefined,
  intermediateMaterialForm: undefined,
  designUnits: undefined,
  continuity: undefined,
  controlMode: undefined,
  assessment: undefined,
  chemistryInfo: undefined,
  systemOverview: undefined,
  holderNumber: undefined,
  reactionType: undefined,
  qualificationLevel: undefined,
  monitoringUnit: undefined,
  operatorsNumber: undefined,
  temperature: undefined,
  pressure: undefined,
  maxStorageCapacity: undefined
};
const form = ref<ProcessForm>({ ...initFormData });
const rules = reactive({
  processName: [{ required: true, message: '工艺名称不能为空', trigger: 'blur' }],
  processCode: [{ required: true, message: '工艺编码不能为空', trigger: 'blur' }],
  isKeyCrafts: [{ required: true, message: '是否重点监管化工工艺不能为空', trigger: 'change' }],
  isKeyCountryNeed: [{ required: true, message: '是否满足国家规定的要求不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  processFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateProcess(form.value);
        } else {
          await addProcess(form.value);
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
  const obj = { path: '/danger/process' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getProcess(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:process:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改重点监管工艺信息' : '查看重点监管工艺详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加重点监管工艺信息';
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