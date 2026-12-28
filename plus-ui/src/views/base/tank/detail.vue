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
      <el-form ref="tankFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本属性</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐名称" prop="tankName">
              <el-input v-model="form.tankName" :disabled="!isEdit" placeholder="请输入储罐名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐编码" prop="tankCode">
              <el-input v-model="form.tankCode" :disabled="!isEdit" placeholder="请输入储罐编码" />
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
            <el-form-item label="所属罐区" prop="tankAreaId">
              <el-select v-model="form.tankAreaId" :disabled="!isEdit" placeholder="请选择所属罐区" class="w-full" filterable>
                <el-option v-for="item in tankAreaOptions" :key="item.id" :label="item.tankAreaName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐类型" prop="tankType">
              <el-select v-model="form.tankType" :disabled="!isEdit" placeholder="请选择储罐类型" class="w-full">
                <el-option v-for="dict in base_tank_tank_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐位置分类" prop="tankLocationCategory">
              <el-select v-model="form.tankLocationCategory" :disabled="!isEdit" placeholder="请选择储罐位置分类" class="w-full">
                <el-option v-for="dict in base_tank_tank_location_category" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">关联与归属</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择所属重大危险源" filterable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运行状态" prop="equipStatus">
              <el-select v-model="form.equipStatus" :disabled="!isEdit" placeholder="请选择运行状态" class="w-full">
                <el-option v-for="dict in base_tank_equip_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工作温度区间" prop="workingTemperatureRange">
              <el-input v-model="form.workingTemperatureRange" :disabled="!isEdit" placeholder="请输入工作温度区间" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="进出料方式" prop="loadingUnloadingMethod">
              <el-input v-model="form.loadingUnloadingMethod" :disabled="!isEdit" placeholder="请输入进出料方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">介质与结构</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物质类别" prop="materialCategory">
              <el-select v-model="form.materialCategory" :disabled="!isEdit" placeholder="请选择物质类别" class="w-full">
                <el-option v-for="dict in base_tank_material_category" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="介质形态" prop="mediumStatus">
              <el-select v-model="form.mediumStatus" :disabled="!isEdit" placeholder="请选择介质形态" class="w-full">
                <el-option v-for="dict in base_tank_medium_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="储罐形式" prop="tankForm">
              <el-select v-model="form.tankForm" :disabled="!isEdit" placeholder="请选择储罐形式" class="w-full">
                <el-option v-for="dict in base_tank_tank_form" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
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
          <el-col :span="24">
            <div class="form-section-title">日期管理</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建造日期" prop="buildDate">
              <el-date-picker
                v-model="form.buildDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择建造日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投用日期" prop="useDate">
              <el-date-picker
                v-model="form.useDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投用日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最近检维修日期" prop="maintenanceDate">
              <el-date-picker
                v-model="form.maintenanceDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">参数信息</div>
          </el-col>
          <el-col :span="8">
            <el-form-item label="储罐容积(m³)" prop="tankCapacity">
              <el-input-number
                v-model="form.tankCapacity"
                :disabled="!isEdit"
                placeholder="请输入储罐容积"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="设计储量(t/m³)" prop="reserves">
              <el-input-number
                v-model="form.reserves"
                :disabled="!isEdit"
                placeholder="请输入设计储量"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="当前储量(t/m³)" prop="reservesNow">
              <el-input-number
                v-model="form.reservesNow"
                :disabled="!isEdit"
                placeholder="请输入当前储量"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="温度类型" prop="temperatureType">
              <el-select v-model="form.temperatureType" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_tank_temperature_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="设计温度高限(℃)" prop="designTemperatureMandatory">
              <el-input-number
                v-model="form.designTemperatureMandatory"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="设计温度低限(℃)" prop="temperatureMin">
              <el-input-number
                v-model="form.temperatureMin"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="操作温度上限(℃)" prop="temperatureMax">
              <el-input-number
                v-model="form.temperatureMax"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="实际操作温度(℃)" prop="actualOperatingTemperature">
              <el-input-number
                v-model="form.actualOperatingTemperature"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8"></el-col>
          <el-col :span="8">
            <el-form-item label="压力类型" prop="pressureType">
              <el-select v-model="form.pressureType" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_tank_pressure_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="设计压力(kPa)" prop="pressureDesign">
              <el-input-number
                v-model="form.pressureDesign"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="最高工作压力(kPa)" prop="pressureDesignMax">
              <el-input-number
                v-model="form.pressureDesignMax"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="操作压力上限(kPa)" prop="pressureMax">
              <el-input-number
                v-model="form.pressureMax"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="实际操作压力(kPa)" prop="actualOperatingPressure">
              <el-input-number
                v-model="form.actualOperatingPressure"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8"></el-col>
          <el-col :span="8">
            <el-form-item label="设计液位高度(m)" prop="liquidLevel">
              <el-input-number
                v-model="form.liquidLevel"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="液位最高值(m)" prop="liquidMaxLevel">
              <el-input-number
                v-model="form.liquidMaxLevel"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="围堰所围面积(m²)" prop="containmentWallArea">
              <el-input-number
                v-model="form.containmentWallArea"
                :disabled="!isEdit"
                placeholder="请输入"
                :precision="3"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">位置信息</div>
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
<script setup name="TankDetail" lang="ts">
import api from '@/api/system/user';
import { getTank, addTank, updateTank } from '@/api/base/tank';
import { TankForm } from '@/api/base/tank/types';
import { listAllTankArea } from '@/api/base/tankArea';
import { TankAreaVO } from '@/api/base/tankArea/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_tank_pressure_type,
  base_tank_material_category,
  base_tank_medium_status,
  base_tank_tank_form,
  base_tank_temperature_type,
  base_tank_equip_status,
  base_tank_tank_location_category,
  base_tank_tank_type,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'base_tank_pressure_type',
    'base_tank_material_category',
    'base_tank_medium_status',
    'base_tank_tank_form',
    'base_tank_temperature_type',
    'base_tank_equip_status',
    'base_tank_tank_location_category',
    'base_tank_tank_type',
    'bus_yes_no'
  )
);
const title = ref('储罐信息详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const tankFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const tankAreaOptions = ref<TankAreaVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const initFormData: TankForm = {
  id: undefined,
  tankName: undefined,
  tankCode: undefined,
  tankAreaId: undefined,
  tankType: undefined,
  tankLocationCategory: undefined,
  workingTemperatureRange: undefined,
  dangerId: undefined,
  loadingUnloadingMethod: undefined,
  containmentWallPresent: undefined,
  materialCategory: undefined,
  mediumStatus: undefined,
  tankForm: undefined,
  tankCapacity: undefined,
  reserves: undefined,
  temperatureMax: undefined,
  pressureMax: undefined,
  pressureDesign: undefined,
  liquidLevel: undefined,
  liquidMaxLevel: undefined,
  reservesNow: undefined,
  pressureDesignMax: undefined,
  designTemperatureMandatory: undefined,
  temperatureMin: undefined,
  containmentWallArea: undefined,
  actualOperatingTemperature: undefined,
  actualOperatingPressure: undefined,
  buildDate: undefined,
  useDate: undefined,
  maintenanceDate: undefined,
  temperatureType: undefined,
  pressureType: undefined,
  geo: undefined,
  equipStatus: undefined,
  deptId: undefined
};
const form = ref<TankForm>({ ...initFormData });
const rules = reactive({
  tankName: [{ required: true, message: '储罐名称不能为空', trigger: 'blur' }],
  tankCode: [{ required: true, message: '储罐编码不能为空', trigger: 'blur' }],
  tankAreaId: [{ required: true, message: '所属罐区不能为空', trigger: 'change' }],
  tankType: [{ required: true, message: '储罐类型不能为空', trigger: 'change' }],
  tankLocationCategory: [{ required: true, message: '储罐位置分类不能为空', trigger: 'change' }],
  workingTemperatureRange: [{ required: true, message: '工作温度区间不能为空', trigger: 'blur' }],
  loadingUnloadingMethod: [{ required: true, message: '进出料方式不能为空', trigger: 'blur' }],
  containmentWallPresent: [{ required: true, message: '有无围堰不能为空', trigger: 'change' }],
  mediumStatus: [{ required: true, message: '介质形态不能为空', trigger: 'change' }],
  tankForm: [{ required: true, message: '储罐形式不能为空', trigger: 'change' }],
  tankCapacity: [{ required: true, message: '储罐容积(m³)不能为空', trigger: 'blur' }],
  buildDate: [{ required: true, message: '建造日期不能为空', trigger: 'blur' }],
  useDate: [{ required: true, message: '投用日期不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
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
/** 查询所有罐区 */
const getTankAreaList = async () => {
  const res = await listAllTankArea();
  tankAreaOptions.value = res.data || [];
};
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  tankFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateTank(form.value);
        } else {
          await addTank(form.value);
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
  const obj = { path: '/base/importDevice/tank' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getTank(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  getTankAreaList();
  getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:tank:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改储罐信息' : '查看储罐详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加储罐信息';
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