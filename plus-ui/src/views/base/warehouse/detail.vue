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
      <el-form ref="warehouseFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库名称" prop="warehouseName">
              <el-input v-model="form.warehouseName" :disabled="!isEdit" placeholder="请输入仓库名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库编号" prop="warehouseNo">
              <el-input v-model="form.warehouseNo" :disabled="!isEdit" placeholder="请输入仓库编号" />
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
            <el-form-item label="所属库区" prop="warehouseAreaId">
              <el-select v-model="form.warehouseAreaId" :disabled="!isEdit" placeholder="请选择所属库区" filterable class="w-full">
                <el-option v-for="item in warehouseAreaOptions" :key="item.id" :label="item.warehouseAreaName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">日期与建设</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设日期" prop="buildDate">
              <el-date-picker
                v-model="form.buildDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投产日期" prop="startDate">
              <el-date-picker
                v-model="form.startDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库形式" prop="warehouseForm">
              <el-select v-model="form.warehouseForm" :disabled="!isEdit" placeholder="请选择仓库形式" class="w-full">
                <el-option v-for="dict in base_warehouse_warehouse_form" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库结构" prop="warehouseStructure">
              <el-select v-model="form.warehouseStructure" :disabled="!isEdit" placeholder="请选择仓库结构" class="w-full">
                <el-option v-for="dict in base_warehouse_warehouse_structure" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">储量与状态</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设计储量(m³)" prop="designCapacity">
              <el-input-number
                v-model="form.designCapacity"
                :disabled="!isEdit"
                :precision="3"
                :controls="false"
                placeholder="请输入"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="占地面积(㎡)" prop="storageArea">
              <el-input-number
                v-model="form.storageArea"
                :disabled="!isEdit"
                :precision="2"
                :controls="false"
                placeholder="请输入"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="层数" prop="floorNum">
              <el-input-number
                v-model="form.floorNum"
                :disabled="!isEdit"
                placeholder="请输入层数"
                :precision="0"
                :controls="false"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运行状态" prop="runningStatus">
              <el-select v-model="form.runningStatus" :disabled="!isEdit" placeholder="请选择运行状态" class="w-full">
                <el-option v-for="dict in base_tank_equip_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有无防火墙" prop="firewallStatus">
              <el-select v-model="form.firewallStatus" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_warehouse_firewall_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="火灾危险性" prop="fireRisk">
              <el-select v-model="form.fireRisk" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_warehouse_fire_risk" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">管理与用途</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库管理员" prop="manager">
              <el-input v-model="form.manager" :disabled="!isEdit" placeholder="请输入仓库管理员" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="contact">
              <el-input v-model="form.contact" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="仓库用途" prop="useType">
              <el-input v-model="form.useType" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入仓库用途" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="所在位置" prop="location">
              <el-input v-model="form.location" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入所在位置" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">坐标信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="WarehouseDetail" lang="ts">
import { getWarehouse, addWarehouse, updateWarehouse } from '@/api/base/warehouse';
import { WarehouseForm } from '@/api/base/warehouse/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { listAllWarehouseArea } from '@/api/base/warehouseArea';
import { WarehouseAreaVO } from '@/api/base/warehouseArea/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_warehouse_warehouse_structure,
  base_warehouse_warehouse_form,
  base_warehouse_firewall_status,
  base_tank_equip_status,
  base_warehouse_fire_risk
} = toRefs<any>(
  proxy?.useDict(
    'base_warehouse_warehouse_structure',
    'base_warehouse_warehouse_form',
    'base_warehouse_firewall_status',
    'base_tank_equip_status',
    'base_warehouse_fire_risk'
  )
);
const title = ref('仓库详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const warehouseFormRef = ref<ElFormInstance>();
const dangerOptions = ref<DangerVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const warehouseAreaOptions = ref<WarehouseAreaVO[]>([]);
const initFormData: WarehouseForm = {
  id: undefined,
  warehouseName: undefined,
  warehouseNo: undefined,
  warehouseAreaId: undefined,
  dangerId: undefined,
  buildDate: undefined,
  startDate: undefined,
  designCapacity: undefined,
  storageArea: undefined,
  runningStatus: undefined,
  firewallStatus: undefined,
  fireRisk: undefined,
  floorNum: undefined,
  warehouseForm: undefined,
  warehouseStructure: undefined,
  useType: undefined,
  manager: undefined,
  contact: undefined,
  geo: undefined,
  location: undefined,
  deptId: undefined
};
const form = ref<WarehouseForm>({ ...initFormData });
const rules = reactive({
  warehouseName: [{ required: true, message: '仓库名称不能为空', trigger: 'blur' }],
  warehouseNo: [{ required: true, message: '仓库编号不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  warehouseAreaId: [{ required: true, message: '所属库区不能为空', trigger: 'change' }],
  buildDate: [{ required: true, message: '建设日期不能为空', trigger: 'blur' }],
  runningStatus: [{ required: true, message: '运行状态不能为空', trigger: 'change' }],
  firewallStatus: [{ required: true, message: '有无防火墙不能为空', trigger: 'change' }],
  fireRisk: [{ required: true, message: '火灾危险性不能为空', trigger: 'change' }],
  warehouseForm: [{ required: true, message: '仓库形式不能为空', trigger: 'change' }],
  warehouseStructure: [{ required: true, message: '仓库结构不能为空', trigger: 'change' }],
  manager: [{ required: true, message: '仓库管理员不能为空', trigger: 'blur' }],
  contact: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  geo: [{ required: true, message: '坐标不能为空', trigger: 'blur' }]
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
/** 查询库区列表 */
const getWarehouseAreaList = async () => {
  const res = await listAllWarehouseArea();
  warehouseAreaOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  warehouseFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateWarehouse(form.value);
        } else {
          await addWarehouse(form.value);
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
  const obj = { path: '/base/importDevice/warehouse' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getWarehouse(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  getDangerList();
  getWarehouseAreaList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:warehouse:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改仓库信息' : '查看仓库信息';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增仓库信息';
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