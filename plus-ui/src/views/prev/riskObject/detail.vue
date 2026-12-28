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
      <el-form ref="riskObjectFormRef" :model="form" :rules="rules" label-width="130px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="分析对象名称" prop="riskObjectName">
              <el-input v-model="form.riskObjectName" :disabled="!isEdit" placeholder="请输入风险分析对象名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否重大危险源" prop="isDanger">
              <el-radio-group v-model="form.isDanger" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源" prop="dangerId">
              <el-select
                v-model="form.dangerId"
                :disabled="!isEdit"
                placeholder="请选择重大危险源"
                @change="handleDangerChange"
                clearable
                class="w-full"
                filterable
              >
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="危险源编码" prop="hazardCode">
              <el-input v-model="form.hazardCode" placeholder="自动带出" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人" prop="hazardLiablePerson">
              <el-select v-model="form.hazardLiablePerson" :disabled="!isEdit" placeholder="请选择责任人" class="w-full" filterable>
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="危险源责任部门" prop="hazardDept">
              <el-tree-select
                v-model="form.hazardDept"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                placeholder="请选择责任部门"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                class="w-full"
                filterable
                check-strictly
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险等级" prop="riskLevel">
              <el-select v-model="form.riskLevel" :disabled="!isEdit" placeholder="请选择风险等级" class="w-full">
                <el-option v-for="dict in base_tank_area_risk_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                placeholder="请选择部门"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                class="w-full"
                filterable
                check-strictly
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标面" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="polygon" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskObjectDetail" lang="ts">
import { getRiskObject, addRiskObject, updateRiskObject } from '@/api/prev/riskObject';
import { RiskObjectForm } from '@/api/prev/riskObject/types';
import userApi from '@/api/system/user';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_tank_area_risk_level, bus_yes_no } = toRefs<any>(proxy?.useDict('base_tank_area_risk_level', 'bus_yes_no'));
const title = ref('风险分析对象详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const loading = ref(false);
const buttonLoading = ref(false);
const riskObjectFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const personOptions = ref<PersonVO[]>([]);
const initFormData: RiskObjectForm = {
  id: undefined,
  riskObjectName: undefined,
  isDanger: undefined,
  dangerId: undefined,
  hazardCode: undefined,
  hazardLiablePerson: undefined,
  hazardDept: undefined,
  riskLevel: undefined,
  geo: undefined,
  deptId: undefined
};
const form = ref<RiskObjectForm>({ ...initFormData });
const rules = reactive({
  riskObjectName: [{ required: true, message: '风险分析对象名称不能为空', trigger: 'blur' }],
  isDanger: [{ required: true, message: '是否重大危险源不能为空', trigger: 'change' }],
  hazardLiablePerson: [{ required: true, message: '责任人不能为空', trigger: 'change' }],
  hazardDept: [{ required: true, message: '危险源责任部门不能为空', trigger: 'change' }],
  riskLevel: [{ required: true, message: '风险等级不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标面不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 获取所有基础数据 */
const getAllOptions = async () => {
  const [dangerRes, personRes] = await Promise.all([listAllDanger(), listAllPerson()]);
  dangerOptions.value = dangerRes.data || [];
  personOptions.value = personRes.data || [];
};
/** 危险源切换联动 */
const handleDangerChange = (val: string | number) => {
  const danger = dangerOptions.value.find((item) => item.id === val);
  if (danger) {
    form.value.hazardCode = danger.hazardCode;
  } else {
    form.value.hazardCode = '';
  }
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await userApi.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 提交按钮 */
const submitForm = () => {
  riskObjectFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRiskObject(form.value);
        } else {
          await addRiskObject(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/prev/riskObject' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskObject(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  loading.value = true;
  await Promise.all([getDeptTree(), getAllOptions()]);
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskObject:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改风险分析对象' : '查看风险分析对象详情';
    isEdit.value = isEditMode;
    await getDetail(routeId);
  } else {
    title.value = '新增风险分析对象';
    isEdit.value = true;
    form.value = { ...initFormData };
    loading.value = false;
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
.font-bold {
  font-weight: bold;
}
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 24px;
}
</style>