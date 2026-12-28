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
      <el-form ref="tankAreaFormRef" :model="form" :rules="rules" label-width="160px" v-loading="loading">
        <el-row :gutter="20">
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
            <el-form-item label="所属危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择所属危险源" filterable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐区名称" prop="tankAreaName">
              <el-input v-model="form.tankAreaName" :disabled="!isEdit" placeholder="请输入储罐区名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐区编码" prop="tankAreaCode">
              <el-input v-model="form.tankAreaCode" :disabled="!isEdit" placeholder="请输入储罐区编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所处环境功能区" prop="environmentFunctionZone">
              <el-input v-model="form.environmentFunctionZone" :disabled="!isEdit" placeholder="请输入所处环境功能区" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装卸方式" prop="loadingUnloadingMethod">
              <el-select v-model="form.loadingUnloadingMethod" :disabled="!isEdit" placeholder="请选择装卸方式" class="w-full">
                <el-option
                  v-for="dict in base_tank_area_loading_unloading_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有无消防通道" prop="fireAccessPathPresent">
              <el-select v-model="form.fireAccessPathPresent" :disabled="!isEdit" placeholder="请选择有无消防通道" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有无围堰" prop="containmentWallPresent">
              <el-select v-model="form.containmentWallPresent" :disabled="!isEdit" placeholder="请选择有无围堰" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐个数" prop="storageAreaNum">
              <el-input-number
                v-model="form.storageAreaNum"
                :disabled="!isEdit"
                placeholder="请输入储罐个数"
                :min="0"
                :controls="false"
                :precision="0"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐区总容积(m³)" prop="totalTankCapacity">
              <el-input-number
                v-model="form.totalTankCapacity"
                :disabled="!isEdit"
                placeholder="请输入储罐区总容积(m³)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐区面积(m²)" prop="storageAreaSize">
              <el-input-number
                v-model="form.storageAreaSize"
                :disabled="!isEdit"
                placeholder="请输入储罐区面积(m²)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="常规储存量(t)" prop="regularStorageAmount">
              <el-input-number
                v-model="form.regularStorageAmount"
                :disabled="!isEdit"
                placeholder="请输入常规储存量(t)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="两罐间最小间距(m)" prop="minimumTankSpacing">
              <el-input-number
                v-model="form.minimumTankSpacing"
                :disabled="!isEdit"
                placeholder="请输入两罐间最小间距(m)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="围堰所围面积(m²)" prop="containmentWallArea">
              <el-input-number
                v-model="form.containmentWallArea"
                :disabled="!isEdit"
                placeholder="请输入围堰所围面积(m²)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="围堰长度(m)" prop="containmentWallLength">
              <el-input-number
                v-model="form.containmentWallLength"
                :disabled="!isEdit"
                placeholder="请输入围堰长度(m)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="围堰高度(m)" prop="containmentWallHeight">
              <el-input-number
                v-model="form.containmentWallHeight"
                :disabled="!isEdit"
                placeholder="请输入围堰高度(m)"
                :min="0"
                :controls="false"
                :precision="3"
                class="w-full"
                align="left"
              />
            </el-form-item>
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
            <el-form-item label="坐标" prop="geo">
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
<script setup name="TankAreaDetail" lang="ts">
import api from '@/api/system/user';
import { getTankArea, addTankArea, updateTankArea } from '@/api/base/tankArea';
import { TankAreaForm } from '@/api/base/tankArea/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_tank_area_loading_unloading_method, base_tank_area_risk_level, base_tank_area_fire_risk, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_tank_area_loading_unloading_method', 'base_tank_area_risk_level', 'base_tank_area_fire_risk', 'bus_yes_no')
);
const title = ref('罐区信息详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const tankAreaFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const initFormData: TankAreaForm = {
  id: undefined,
  dangerId: undefined,
  deptId: undefined,
  tankAreaCode: undefined,
  tankAreaName: undefined,
  geo: undefined,
  environmentFunctionZone: undefined,
  loadingUnloadingMethod: undefined,
  fireAccessPathPresent: undefined,
  containmentWallPresent: undefined,
  storageAreaNum: undefined,
  totalTankCapacity: undefined,
  storageAreaSize: undefined,
  regularStorageAmount: undefined,
  minimumTankSpacing: undefined,
  containmentWallArea: undefined,
  containmentWallLength: undefined,
  containmentWallHeight: undefined,
  fireRisk: undefined,
  riskLevel: undefined
};
const form = ref<TankAreaForm>({ ...initFormData });
const rules = reactive({
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  tankAreaCode: [{ required: true, message: '储罐区编码不能为空', trigger: 'blur' }],
  tankAreaName: [{ required: true, message: '储罐区名称不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标不能为空', trigger: 'change' }],
  loadingUnloadingMethod: [{ required: true, message: '装卸方式不能为空', trigger: 'change' }],
  fireAccessPathPresent: [{ required: true, message: '有无消防通道不能为空', trigger: 'change' }],
  containmentWallPresent: [{ required: true, message: '有无围堰不能为空', trigger: 'change' }],
  storageAreaNum: [{ required: true, message: '储罐个数不能为空', trigger: 'blur' }],
  totalTankCapacity: [{ required: true, message: '储罐区总容积不能为空', trigger: 'blur' }],
  storageAreaSize: [{ required: true, message: '储罐区面积不能为空', trigger: 'blur' }],
  minimumTankSpacing: [{ required: true, message: '两罐间最小间距不能为空', trigger: 'blur' }],
  fireRisk: [{ required: true, message: '火灾危险性不能为空', trigger: 'change' }],
  riskLevel: [{ required: true, message: '风险等级不能为空', trigger: 'change' }]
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
  tankAreaFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateTankArea(form.value);
        } else {
          await addTankArea(form.value);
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
  const obj = { path: '/base/importDevice/tankArea' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getTankArea(idValue);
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
  const hasEditPermi = checkPermi(['base:tankArea:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改罐区信息' : '查看罐区详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加罐区信息';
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