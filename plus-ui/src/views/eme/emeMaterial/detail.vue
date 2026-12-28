<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="emeMaterialFormRef" :model="form" :rules="rules" label-width="120px">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="物资名称" prop="materialName">
              <el-input v-model="form.materialName" :disabled="!isEdit" placeholder="请输入物资名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物资编码" prop="materialCode">
              <el-input v-model="form.materialCode" :disabled="!isEdit" placeholder="请输入物资编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入所属行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物资大类" prop="materialOneType">
              <el-select v-model="form.materialOneType" :disabled="!isEdit" placeholder="请选择物资大类" class="w-full" @change="handleOneTypeChange">
                <el-option v-for="dict in eme_eme_material_material_one_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物资小类" prop="materialTwoType">
              <el-select v-model="form.materialTwoType" :disabled="!isEdit" placeholder="请选择物资小类" class="w-full">
                <el-option v-for="dict in materialTwoTypeOptions" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用途" prop="materialUse">
              <el-select v-model="form.materialUse" :disabled="!isEdit" placeholder="请选择用途" class="w-full">
                <el-option v-for="dict in eme_eme_material_material_use" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物资状态" prop="materialStatus">
              <el-select v-model="form.materialStatus" :disabled="!isEdit" placeholder="请选择状态" class="w-full">
                <el-option v-for="dict in eme_eme_material_material_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数量" prop="number">
              <el-input-number
                v-model="form.number"
                :disabled="!isEdit"
                :controls="false"
                :precision="0"
                placeholder="请输入数量"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">管理与描述</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="物资仓库" prop="emeWarehouseId">
              <el-select v-model="form.emeWarehouseId" :disabled="!isEdit" placeholder="请选择对应仓库" class="w-full" filterable>
                <el-option v-for="item in warehouseOptions" :key="item.id" :label="item.warehouseName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应急队伍" prop="emeTeamId">
              <el-select v-model="form.emeTeamId" :disabled="!isEdit" placeholder="请选择对应队伍" class="w-full" filterable>
                <el-option v-for="item in teamOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入负责人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="leaderTel">
              <el-input v-model="form.leaderTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="存放位置" prop="address">
              <el-input
                v-model="form.address"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="详细存放位置描述"
                maxlength="255"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="储运要求" prop="storageTransportRequirement">
              <el-input
                v-model="form.storageTransportRequirement"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                placeholder="存储和运输具体要求"
                maxlength="1000"
                show-word-limit
              />
            </el-form-item>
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
<script setup name="EmeMaterialDetail" lang="ts">
import { getEmeMaterial, addEmeMaterial, updateEmeMaterial } from '@/api/eme/emeMaterial';
import { listAllEmeWarehouse } from '@/api/eme/emeWarehouse';
import { listAllEmeTeam } from '@/api/eme/emeTeam';
import { EmeWarehouseVO } from '@/api/eme/emeWarehouse/types';
import { EmeTeamVO } from '@/api/eme/emeTeam/types';
import { EmeMaterialForm } from '@/api/eme/emeMaterial/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_material_material_status, eme_eme_material_material_use, eme_eme_material_material_one_type, eme_eme_material_material_two_type } =
  toRefs<any>(
    proxy?.useDict(
      'eme_eme_material_material_status',
      'eme_eme_material_material_use',
      'eme_eme_material_material_one_type',
      'eme_eme_material_material_two_type'
    )
  );
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeMaterialFormRef = ref<ElFormInstance>();
const warehouseOptions = ref<EmeWarehouseVO[]>([]);
const teamOptions = ref<EmeTeamVO[]>([]);
const initFormData: EmeMaterialForm = {
  id: undefined,
  materialName: undefined,
  materialCode: undefined,
  areaCode: undefined,
  materialOneType: undefined,
  materialTwoType: undefined,
  materialUse: undefined,
  materialStatus: undefined,
  number: undefined,
  emeWarehouseId: undefined,
  emeTeamId: undefined,
  storageTransportRequirement: undefined,
  address: undefined,
  geo: undefined,
  leader: undefined,
  leaderTel: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    materialName: [{ required: true, message: '物资名称不能为空', trigger: 'blur' }],
    materialCode: [{ required: true, message: '物资编码不能为空', trigger: 'blur' }],
    areaCode: [{ required: true, message: '所属行政区划不能为空', trigger: 'blur' }],
    materialOneType: [{ required: true, message: '物资大类不能为空', trigger: 'blur' }],
    materialTwoType: [{ required: true, message: '物资小类不能为空', trigger: 'blur' }],
    materialUse: [{ required: true, message: '用途不能为空', trigger: 'change' }],
    materialStatus: [{ required: true, message: '物资状态不能为空', trigger: 'change' }],
    number: [{ required: true, message: '数量不能为空', trigger: 'blur' }],
    address: [{ required: true, message: '地址不能为空', trigger: 'blur' }],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ]
  }
});
const { form, rules } = toRefs(data);
/** 计算物资小类可选项 */
const materialTwoTypeOptions = computed(() => {
  if (!form.value.materialOneType) {
    return eme_eme_material_material_two_type.value;
  }
  // 联动逻辑：过滤 remark 等于选中大类值的项
  return eme_eme_material_material_two_type.value.filter((item: any) => {
    const oneType = item.value.split('-')[0];
    return oneType == form.value.materialOneType;
  });
});
/** 物资大类切换处理 */
const handleOneTypeChange = () => {
  form.value.materialTwoType = undefined;
};
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeMaterial(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeMaterial' });
};
/** 提交按钮 */
const submitForm = () => {
  emeMaterialFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeMaterial(form.value);
        } else {
          await addEmeMaterial(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 查询选项列表 */
const getOptions = async () => {
  const warehouseRes = await listAllEmeWarehouse();
  warehouseOptions.value = warehouseRes.data || [];
  const teamRes = await listAllEmeTeam();
  teamOptions.value = teamRes.data || [];
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeMaterial:edit']);
  await getOptions();
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改物资信息' : '物资详情信息';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急物资';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>