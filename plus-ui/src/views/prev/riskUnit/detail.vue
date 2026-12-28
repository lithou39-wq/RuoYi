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
      <el-form ref="riskUnitFormRef" :model="form" :rules="rules" label-width="140px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="风险分析对象" prop="riskObjectId">
              <el-select v-model="form.riskObjectId" :disabled="!isEdit" placeholder="请选择风险分析对象" class="w-full" filterable>
                <el-option v-for="item in riskObjectOptions" :key="item.id" :label="item.riskObjectName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险分析单元名称" prop="riskUnitName">
              <el-input v-model="form.riskUnitName" :disabled="!isEdit" placeholder="请输入风险分析单元名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险点类型" prop="pointType">
              <el-select v-model="form.pointType" :disabled="!isEdit" placeholder="请选择风险点类型" class="w-full">
                <el-option v-for="dict in prev_risk_unit_point_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="判定方式" prop="judgmentMethod">
              <el-select v-model="form.judgmentMethod" :disabled="!isEdit" placeholder="请选择判定方式" class="w-full">
                <el-option
                  v-for="dict in prev_risk_unit_judgment_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="deviceName">
              <el-input v-model="form.deviceName" :disabled="!isEdit" placeholder="请输入设备名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备编码" prop="deviceCode">
              <el-input v-model="form.deviceCode" :disabled="!isEdit" placeholder="请输入设备编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业类型" prop="specialWorkType">
              <el-select
                v-model="form.specialWorkType"
                multiple
                collapse-tags-indicator
                :disabled="!isEdit"
                placeholder="请选择作业类型"
                class="w-full"
              >
                <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计划复评时间" prop="reviewDate">
              <el-date-picker
                v-model="form.reviewDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择计划复评时间"
                class="w-full"
              />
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
            <el-form-item label="作业内容" prop="specialWorkContent">
              <el-input v-model="form.specialWorkContent" :disabled="!isEdit" type="textarea" :rows="3" placeholder="请输入页面内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskUnitDetail" lang="ts">
import { getRiskUnit, addRiskUnit, updateRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitForm } from '@/api/prev/riskUnit/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import { deptTreeSelect } from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_unit_point_type, prev_risk_unit_judgment_method, prev_risk_unit_special_work_type } = toRefs<any>(
  proxy?.useDict('prev_risk_unit_point_type', 'prev_risk_unit_judgment_method', 'prev_risk_unit_special_work_type')
);
const title = ref('风险分析单元详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const loading = ref(false);
const buttonLoading = ref(false);
const riskUnitFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const riskObjectOptions = ref<RiskObjectVO[]>([]);
const initFormData: RiskUnitForm = {
  id: undefined,
  riskObjectId: undefined,
  riskUnitName: undefined,
  pointType: undefined,
  judgmentMethod: undefined,
  deviceName: undefined,
  deviceCode: undefined,
  specialWorkType: undefined,
  specialWorkContent: undefined,
  reviewDate: undefined,
  deptId: undefined
};
const form = ref<RiskUnitForm>({ ...initFormData });
const rules = reactive({
  riskObjectId: [{ required: true, message: '风险分析对象不能为空', trigger: 'change' }],
  riskUnitName: [{ required: true, message: '风险分析单元名称不能为空', trigger: 'blur' }],
  pointType: [{ required: true, message: '风险点类型不能为空', trigger: 'change' }],
  judgmentMethod: [{ required: true, message: '判定方式不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 获取风险分析对象列表 */
const getRiskObjectOptions = async () => {
  const res = await listAllRiskObject();
  riskObjectOptions.value = res.data || [];
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await deptTreeSelect();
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
  riskUnitFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const data = {
          ...form.value,
          specialWorkType: Array.isArray(form.value.specialWorkType) ? form.value.specialWorkType.join(',') : form.value.specialWorkType
        };
        if (form.value.id) {
          await updateRiskUnit(data);
        } else {
          await addRiskUnit(data);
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
  const obj = { path: '/prev/riskUnit' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskUnit(idValue);
    Object.assign(form.value, res.data);
    if (form.value.specialWorkType) {
      form.value.specialWorkType = (form.value.specialWorkType as any).split(',');
    } else {
      form.value.specialWorkType = [] as any;
    }
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  loading.value = true;
  await Promise.all([getDeptTree(), getRiskObjectOptions()]);
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskUnit:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改风险分析单元' : '查看风险分析单元详情';
    isEdit.value = isEditMode;
    await getDetail(routeId);
  } else {
    title.value = '新增风险分析单元';
    isEdit.value = true;
    form.value = { ...initFormData, specialWorkType: [] as any };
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