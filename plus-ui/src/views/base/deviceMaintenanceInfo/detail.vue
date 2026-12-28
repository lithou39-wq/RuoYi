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
      <el-form ref="deviceMaintenanceInfoFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置" prop="productionFacilityId">
              <el-select
                v-model="form.productionFacilityId"
                :disabled="!isEdit"
                placeholder="请选择装置"
                class="w-full"
                filterable
                @change="handleFacilityChange"
              >
                <el-option v-for="item in facilityOptions" :key="item.id" :label="item.productionFacilityName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置编号" prop="productionFacilityCode">
              <el-input v-model="form.productionFacilityCode" :disabled="!isEdit" placeholder="选择装置后自动带入" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置名称" prop="productionFacilityName">
              <el-input v-model="form.productionFacilityName" :disabled="!isEdit" placeholder="选择装置后自动带入" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源编码" prop="hazardCode">
              <el-input v-model="form.hazardCode" :disabled="!isEdit" placeholder="选择装置后自动带入" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置责任人" prop="deviceOwner">
              <el-input v-model="form.deviceOwner" :disabled="!isEdit" placeholder="请输入装置责任人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="deviceOwnerTelephone">
              <el-input v-model="form.deviceOwnerTelephone" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">检修信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检修名称" prop="maintenanceName">
              <el-input v-model="form.maintenanceName" :disabled="!isEdit" placeholder="请输入检修名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大检修责任人" prop="maintenanceResponsiblePerson">
              <el-input v-model="form.maintenanceResponsiblePerson" :disabled="!isEdit" placeholder="请输入大检修责任人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人联系方式" prop="contactInformation">
              <el-input v-model="form.contactInformation" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大检修开始时间" prop="maintenanceStartTime">
              <el-date-picker
                clearable
                v-model="form.maintenanceStartTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择大检修开始时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大检修计划结束时间" prop="maintenanceExpireTime">
              <el-date-picker
                clearable
                v-model="form.maintenanceExpireTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择大检修计划结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大检修实际结束时间" prop="maintenanceEndTime">
              <el-date-picker
                clearable
                v-model="form.maintenanceEndTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择大检修实际结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否摘除联锁" prop="whetherRemove">
              <el-radio-group v-model="form.whetherRemove" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前状态" prop="operationStatus">
              <el-radio-group v-model="form.operationStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_device_maintenance_info_operation_status" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="检修内容" prop="maintenanceContent">
              <el-input v-model="form.maintenanceContent" type="textarea" :rows="3" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应急预案文件" prop="emergencyFile">
              <file-upload v-model="form.emergencyFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大检修方案" prop="planFile">
              <file-upload v-model="form.planFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DeviceMaintenanceInfoDetail" lang="ts">
import { getDeviceMaintenanceInfo, addDeviceMaintenanceInfo, updateDeviceMaintenanceInfo } from '@/api/base/deviceMaintenanceInfo';
import { DeviceMaintenanceInfoForm } from '@/api/base/deviceMaintenanceInfo/types';
import { listAllProductionFacility } from '@/api/base/productionFacility';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_device_maintenance_info_operation_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_device_maintenance_info_operation_status', 'bus_yes_no')
);
const title = ref('装置大检修详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const deviceMaintenanceInfoFormRef = ref<ElFormInstance>();
const facilityOptions = ref<any[]>([]);
const initFormData: DeviceMaintenanceInfoForm = {
  id: undefined,
  productionFacilityId: undefined,
  productionFacilityCode: undefined,
  productionFacilityName: undefined,
  hazardCode: undefined,
  deviceOwner: undefined,
  deviceOwnerTelephone: undefined,
  maintenanceName: undefined,
  maintenanceContent: undefined,
  maintenanceStartTime: undefined,
  maintenanceExpireTime: undefined,
  maintenanceEndTime: undefined,
  maintenanceResponsiblePerson: undefined,
  contactInformation: undefined,
  whetherRemove: undefined,
  operationStatus: undefined,
  emergencyFile: undefined,
  planFile: undefined
};
const form = ref<DeviceMaintenanceInfoForm>({ ...initFormData });
const rules = reactive({
  id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
  productionFacilityId: [{ required: true, message: '装置id不能为空', trigger: 'blur' }],
  productionFacilityCode: [{ required: true, message: '装置编号不能为空', trigger: 'blur' }],
  productionFacilityName: [{ required: true, message: '装置名称不能为空', trigger: 'blur' }],
  deviceOwner: [{ required: true, message: '装置责任人不能为空', trigger: 'blur' }],
  deviceOwnerTelephone: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  maintenanceName: [{ required: true, message: '检修名称不能为空', trigger: 'blur' }],
  maintenanceContent: [{ required: true, message: '检修内容不能为空', trigger: 'blur' }],
  maintenanceStartTime: [{ required: true, message: '大检修开始时间不能为空', trigger: 'blur' }],
  maintenanceExpireTime: [{ required: true, message: '大检修计划结束时间不能为空', trigger: 'blur' }],
  maintenanceEndTime: [{ required: true, message: '大检修实际结束时间不能为空', trigger: 'blur' }],
  maintenanceResponsiblePerson: [{ required: true, message: '大检修责任人不能为空', trigger: 'blur' }],
  contactInformation: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  whetherRemove: [{ required: true, message: '是否摘除联锁不能为空', trigger: 'change' }],
  operationStatus: [{ required: true, message: '当前状态不能为空', trigger: 'change' }],
  planFile: [{ required: true, message: '大检修方案不能为空', trigger: 'blur' }]
});
/** 查询装置列表 */
const getFacilityList = async () => {
  const res = await listAllProductionFacility();
  facilityOptions.value = res.data || [];
};
/** 装置切换处理 */
const handleFacilityChange = (val: string | number) => {
  const facility = facilityOptions.value.find((item) => item.id === val);
  if (facility) {
    form.value.productionFacilityCode = facility.productionFacilityCode;
    form.value.productionFacilityName = facility.productionFacilityName;
    form.value.hazardCode = facility.hazardCode;
  }
};
/** 提交按钮 */
const submitForm = () => {
  deviceMaintenanceInfoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateDeviceMaintenanceInfo(form.value);
        } else {
          await addDeviceMaintenanceInfo(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/base/overhaulParking/deviceMaintenanceInfo' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getDeviceMaintenanceInfo(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getFacilityList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:deviceMaintenanceInfo:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改装置大检修备案信息' : '查看装置大检修详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加装置大检修备案信息';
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