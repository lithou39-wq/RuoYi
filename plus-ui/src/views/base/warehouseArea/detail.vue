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
      <el-form ref="warehouseAreaFormRef" :model="form" :rules="rules" label-width="160px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库区名称" prop="warehouseAreaName">
              <el-input v-model="form.warehouseAreaName" :disabled="!isEdit" placeholder="请输入库区名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库区编码" prop="warehouseAreaCode">
              <el-input-number v-model="form.warehouseAreaCode" :disabled="!isEdit" placeholder="请输入库区编码" :controls="false" align="left" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择重大危险源" filterable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所处环境功能区" prop="warehouseAreaFunctional">
              <el-input v-model="form.warehouseAreaFunctional" :disabled="!isEdit" placeholder="请输入所处环境功能区" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">规模参数</div>
          </el-col>
          <el-col :span="8">
            <el-form-item label="库区面积(m²)" prop="warehouseAreaSize">
              <el-input-number
                v-model="form.warehouseAreaSize"
                :disabled="!isEdit"
                :precision="3"
                :controls="false"
                placeholder="请输入库区面积(m²)"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="库房个数" prop="warehouseHouseCount">
              <el-input-number
                v-model="form.warehouseHouseCount"
                :disabled="!isEdit"
                :precision="0"
                :controls="false"
                placeholder="请输入库房个数"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="相邻库房最小间距(m)" prop="minDistance">
              <el-input-number
                v-model="form.minDistance"
                :disabled="!isEdit"
                :precision="3"
                :controls="false"
                placeholder="请输入相邻库房最小间距(m)"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">危险性与备注</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="火灾危险性" prop="fireRisk">
              <el-select v-model="form.fireRisk" :disabled="!isEdit" placeholder="请选择火灾危险性" class="w-full">
                <el-option v-for="dict in base_tank_area_fire_risk" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险等级" prop="riskLevel">
              <el-select v-model="form.riskLevel" :disabled="!isEdit" placeholder="请选择风险等级" class="w-full">
                <el-option v-for="dict in base_tank_area_risk_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">位置信息</div>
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
<script setup name="WarehouseAreaDetail" lang="ts">
import { getWarehouseArea, addWarehouseArea, updateWarehouseArea } from '@/api/base/warehouseArea';
import { WarehouseAreaForm } from '@/api/base/warehouseArea/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_tank_area_risk_level, base_tank_area_fire_risk } = toRefs<any>(proxy?.useDict('base_tank_area_risk_level', 'base_tank_area_fire_risk'));
const title = ref('库区详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const warehouseAreaFormRef = ref<ElFormInstance>();
const dangerOptions = ref<DangerVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: WarehouseAreaForm = {
  id: undefined,
  dangerId: undefined,
  minDistance: undefined,
  warehouseHouseCount: undefined,
  remark: undefined,
  geo: undefined,
  warehouseAreaSize: undefined,
  warehouseAreaName: undefined,
  warehouseAreaFunctional: undefined,
  warehouseAreaCode: undefined,
  fireRisk: undefined,
  riskLevel: undefined,
  deptId: undefined
};
const form = ref<WarehouseAreaForm>({ ...initFormData });
const rules = reactive({
  warehouseAreaName: [{ required: true, message: '库区名称不能为空', trigger: 'blur' }],
  warehouseAreaCode: [{ required: true, message: '库区编码不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  warehouseHouseCount: [{ required: true, message: '库房个数不能为空', trigger: 'blur' }],
  minDistance: [{ required: true, message: '相邻库房最小间距不能为空', trigger: 'blur' }],
  fireRisk: [{ required: true, message: '火灾危险性不能为空', trigger: 'change' }],
  riskLevel: [{ required: true, message: '风险等级不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标面不能为空', trigger: 'blur' }]
});
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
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
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  warehouseAreaFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateWarehouseArea(form.value);
        } else {
          await addWarehouseArea(form.value);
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
  const obj = { path: '/base/importDevice/warehouseArea' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getWarehouseArea(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:warehouseArea:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改库区信息' : '查看库区详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增库区';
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
.h-\[600px\] {
  height: 600px;
}
</style>