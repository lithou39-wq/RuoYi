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
      <el-form ref="facilityFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产装置名称" prop="productionFacilityName">
              <el-input v-model="form.productionFacilityName" :disabled="!isEdit" placeholder="请输入生产装置名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产装置编码" prop="productionFacilityCode">
              <el-input v-model="form.productionFacilityCode" :disabled="!isEdit" placeholder="请输入生产装置编码" />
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
            <el-form-item label="是否关键装置" prop="isKeyImport">
              <el-radio-group v-model="form.isKeyImport" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择重大危险源" clearable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投用时间" prop="useDate">
              <el-date-picker
                clearable
                v-model="form.useDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投用时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产能力" prop="productionCapacity">
              <el-input v-model="form.productionCapacity" :disabled="!isEdit" placeholder="请输入生产能力" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="位置信息" prop="location">
              <el-input v-model="form.location" :disabled="!isEdit" placeholder="请输入位置信息" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">扩展信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="涉及危化品" prop="sdsId">
              <el-select v-model="form.sdsId" :disabled="!isEdit" placeholder="请选择危化品" clearable filterable class="w-full">
                <el-option v-for="item in sdsOptions" :key="item.id" :label="item.sdsName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="涉及重点工艺" prop="processId">
              <el-select v-model="form.processId" :disabled="!isEdit" placeholder="请选择重点工艺" clearable filterable class="w-full">
                <el-option v-for="item in processOptions" :key="item.id" :label="item.processName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联设备" prop="equipmentId">
              <el-select v-model="form.equipmentId" :disabled="!isEdit" placeholder="请选择关联设备" clearable filterable class="w-full">
                <el-option v-for="item in equipmentOptions" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="自动化控制方式" prop="autoControlMethod">
              <el-input v-model="form.autoControlMethod" type="textarea" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="装置功能" prop="function">
              <el-input v-model="form.function" type="textarea" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">安全仪表</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全仪表系统投用状态的指标编码" prop="mainSwitchStatusTargetCode">
              <el-input v-model="form.mainSwitchStatusTargetCode" :disabled="!isEdit" placeholder="请输入安全仪表系统投用状态的指标编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全仪表联锁回路旁路数的指标编码" prop="bypassSwitchTotalTargetCode">
              <el-input v-model="form.bypassSwitchTotalTargetCode" :disabled="!isEdit" placeholder="请输入安全仪表联锁回路旁路数的指标编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全仪表联锁回路总数" prop="interlockingCount">
              <el-input-number
                v-model="form.interlockingCount"
                :min="0"
                :disabled="!isEdit"
                placeholder="请输入安全仪表联锁回路总数"
                class="w-full"
                :controls="false"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">地理信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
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
<script setup name="ProductionFacilityDetail" lang="ts">
import { getProductionFacility, addProductionFacility, updateProductionFacility } from '@/api/base/productionFacility';
import { listAllDanger } from '@/api/base/danger';
import { listAllSds } from '@/api/base/sds';
import { listAllProcess } from '@/api/base/process';
import { listAllEquipmentRecord } from '@/api/base/equipmentRecord';
import { ProductionFacilityForm } from '@/api/base/productionFacility/types';
import { DangerVO } from '@/api/base/danger/types';
import { SdsVO } from '@/api/base/sds/types';
import { ProcessVO } from '@/api/base/process/types';
import { EquipmentRecordVO } from '@/api/base/equipmentRecord/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_tank_equip_status, bus_yes_no } = toRefs<any>(proxy?.useDict('base_tank_equip_status', 'bus_yes_no'));
const title = ref('生产装置详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const facilityFormRef = ref<ElFormInstance>();
const dangerOptions = ref<DangerVO[]>([]);
const sdsOptions = ref<SdsVO[]>([]);
const processOptions = ref<ProcessVO[]>([]);
const equipmentOptions = ref<EquipmentRecordVO[]>([]);
const initFormData: ProductionFacilityForm = {
  id: undefined,
  productionFacilityName: undefined,
  productionFacilityCode: undefined,
  dangerId: undefined,
  useDate: undefined,
  runningStatus: undefined,
  isKeyImport: undefined,
  productionCapacity: undefined,
  location: undefined,
  sdsId: undefined,
  processId: undefined,
  autoControlMethod: undefined,
  mainSwitchStatusTargetCode: undefined,
  bypassSwitchTotalTargetCode: undefined,
  function: undefined,
  interlockingCount: undefined,
  equipmentId: undefined,
  geo: undefined
};
const form = ref<ProductionFacilityForm>({ ...initFormData });
const rules = reactive({
  productionFacilityName: [{ required: true, message: '生产装置名称不能为空', trigger: 'blur' }],
  productionFacilityCode: [{ required: true, message: '生产装置编码不能为空', trigger: 'blur' }],
  useDate: [{ required: true, message: '投用时间不能为空', trigger: 'blur' }],
  runningStatus: [{ required: true, message: '运行状态不能为空', trigger: 'change' }],
  isKeyImport: [{ required: true, message: '是否关键装置不能为空', trigger: 'change' }],
  productionCapacity: [{ required: true, message: '生产能力不能为空', trigger: 'blur' }],
  location: [{ required: true, message: '位置信息不能为空', trigger: 'blur' }],
  function: [{ required: true, message: '装置功能不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
});
/** 获取选项列表 */
const getOptions = async () => {
  // 同时获取多个列表
  const [dangerRes, sdsRes, processRes, equipmentRes] = await Promise.all([
    listAllDanger(),
    listAllSds(),
    listAllProcess(),
    listAllEquipmentRecord()
  ]);
  dangerOptions.value = dangerRes.data || [];
  sdsOptions.value = sdsRes.data || [];
  processOptions.value = processRes.data || [];
  equipmentOptions.value = equipmentRes.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  facilityFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateProductionFacility(form.value);
        } else {
          await addProductionFacility(form.value);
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
  const obj = { path: '/base/importDevice/productionFacility' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getProductionFacility(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:productionFacility:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改生产装置信息' : '查看生产装置详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加生产装置';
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