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
      <el-form ref="equipmentFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入设备名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备位号" prop="machineNo">
              <el-input v-model="form.machineNo" :disabled="!isEdit" placeholder="请输入设备位号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备类型" prop="type">
              <el-select v-model="form.type" :disabled="!isEdit" placeholder="请选择设备类型" class="w-full">
                <el-option v-for="dict in base_equipment_record_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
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
            <el-form-item label="设备主次" prop="relation">
              <el-select v-model="form.relation" :disabled="!isEdit" placeholder="请选择设备主次" class="w-full">
                <el-option v-for="dict in base_equipment_record_relation" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备状态" prop="equipmentStatus">
              <el-select v-model="form.equipmentStatus" :disabled="!isEdit" placeholder="请选择设备状态" class="w-full">
                <el-option
                  v-for="dict in base_equipment_record_equipment_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备等级" prop="level">
              <el-select v-model="form.level" :disabled="!isEdit" placeholder="请选择设备等级" class="w-full">
                <el-option v-for="dict in base_equipment_record_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">特殊信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否特种设备" prop="isSpecialEquipment">
              <el-radio-group v-model="form.isSpecialEquipment" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="form.isSpecialEquipment === 1">
            <el-form-item label="特种设备类型" prop="specialCategory">
              <el-select v-model="form.specialCategory" :disabled="!isEdit" placeholder="请选择特种设备类型" class="w-full">
                <el-option
                  v-for="dict in base_equipment_record_special_category"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否安全附件" prop="isSafetyAccessory">
              <el-radio-group v-model="form.isSafetyAccessory" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-if="form.isSafetyAccessory === 1">
            <el-form-item label="安全附件类型" prop="safetyCategory">
              <el-select v-model="form.safetyCategory" :disabled="!isEdit" placeholder="请选择安全附件类型" class="w-full">
                <el-option
                  v-for="dict in base_equipment_record_safety_category"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">详细规格</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产厂家" prop="produceManufacturers">
              <el-input v-model="form.produceManufacturers" :disabled="!isEdit" placeholder="请输入生产厂家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产日期" prop="produceDate">
              <el-date-picker
                clearable
                v-model="form.produceDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择生产日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出厂编号" prop="manufacturesNum">
              <el-input v-model="form.manufacturesNum" :disabled="!isEdit" placeholder="请输入出厂编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备重量(吨)" prop="weight">
              <el-input v-model="form.weight" :disabled="!isEdit" placeholder="请输入设备重量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="使用年限(年)" prop="useYear">
              <el-input v-model="form.useYear" :disabled="!isEdit" placeholder="请输入使用年限" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="启用日期" prop="useDate">
              <el-date-picker
                clearable
                v-model="form.useDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择启用日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="材质" prop="texture">
              <el-input v-model="form.texture" :disabled="!isEdit" placeholder="请输入材质" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否报废" prop="scrap">
              <el-radio-group v-model="form.scrap" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="规格型号" prop="model">
              <el-input v-model="form.model" :disabled="!isEdit" type="textarea" placeholder="请输入规格型号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">安装信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安装单位" prop="installManufactures">
              <el-input v-model="form.installManufactures" :disabled="!isEdit" placeholder="请输入安装单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安装日期" prop="installDate">
              <el-date-picker
                clearable
                v-model="form.installDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择安装日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="安装位置" prop="location">
              <el-input v-model="form.location" :disabled="!isEdit" placeholder="请输入安装位置" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">管理信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="固定资产编号" prop="fixedAssetsNum">
              <el-input v-model="form.fixedAssetsNum" :disabled="!isEdit" placeholder="请输入固定资产编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人" prop="dutyPerson">
              <el-input v-model="form.dutyPerson" :disabled="!isEdit" placeholder="请输入责任人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人联系方式" prop="dutyPersonTel">
              <el-input v-model="form.dutyPersonTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">地理信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="地理位置" prop="geo">
              <div class="h-[500px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EquipmentRecordDetail" lang="ts">
import { getEquipmentRecord, addEquipmentRecord, updateEquipmentRecord } from '@/api/base/equipmentRecord';
import { EquipmentRecordForm } from '@/api/base/equipmentRecord/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  base_equipment_record_level,
  base_equipment_record_safety_category,
  base_equipment_record_type,
  base_equipment_record_relation,
  base_equipment_record_special_category,
  base_equipment_record_equipment_status,
  bus_yes_no
} = toRefs<any>(
  proxy?.useDict(
    'base_equipment_record_level',
    'base_equipment_record_safety_category',
    'base_equipment_record_type',
    'base_equipment_record_relation',
    'base_equipment_record_special_category',
    'base_equipment_record_equipment_status',
    'bus_yes_no'
  )
);
const title = ref('设备台账详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const equipmentFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: EquipmentRecordForm = {
  id: undefined,
  name: undefined,
  machineNo: undefined,
  type: undefined,
  relation: undefined,
  isSpecialEquipment: undefined,
  specialCategory: undefined,
  isSafetyAccessory: undefined,
  safetyCategory: undefined,
  level: undefined,
  equipmentStatus: undefined,
  model: undefined,
  produceDate: undefined,
  produceManufacturers: undefined,
  manufacturesNum: undefined,
  weight: undefined,
  useYear: undefined,
  fixedAssetsNum: undefined,
  installDate: undefined,
  installManufactures: undefined,
  location: undefined,
  useDate: undefined,
  scrap: undefined,
  texture: undefined,
  dutyPerson: undefined,
  dutyPersonTel: undefined,
  geo: undefined,
  deptId: undefined
};
const form = ref<EquipmentRecordForm>({ ...initFormData });
const rules = reactive({
  name: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }],
  machineNo: [{ required: true, message: '设备位号不能为空', trigger: 'blur' }],
  type: [{ required: true, message: '设备类型不能为空', trigger: 'change' }],
  relation: [{ required: true, message: '设备主次不能为空', trigger: 'change' }],
  isSpecialEquipment: [{ required: true, message: '请选择是否特种设备', trigger: 'change' }],
  isSafetyAccessory: [{ required: true, message: '请选择是否安全附件', trigger: 'change' }],
  level: [{ required: true, message: '设备等级不能为空', trigger: 'change' }],
  equipmentStatus: [{ required: true, message: '设备状态不能为空', trigger: 'change' }],
  useYear: [{ required: true, message: '使用年限不能为空', trigger: 'blur' }],
  useDate: [{ required: true, message: '启用日期不能为空', trigger: 'blur' }],
  dutyPerson: [{ required: true, message: '责任人不能为空', trigger: 'blur' }],
  dutyPersonTel: [
    { required: true, message: '责任人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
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
/** 提交按钮 */
const submitForm = () => {
  equipmentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEquipmentRecord(form.value);
        } else {
          await addEquipmentRecord(form.value);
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
  const obj = { path: '/base/importDevice/equipmentRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getEquipmentRecord(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:equipmentRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改设备台账' : '查看设备台账详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加设备台账';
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