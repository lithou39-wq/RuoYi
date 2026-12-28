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
      <el-form ref="sdsFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="化学品名称" prop="sdsName">
              <el-input v-model="form.sdsName" :disabled="!isEdit" placeholder="请输入化学品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="英文名" prop="englishName">
              <el-input v-model="form.englishName" :disabled="!isEdit" placeholder="请输入英文名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="CAS号" prop="casNo">
              <el-input v-model="form.casNo" :disabled="!isEdit" placeholder="请输入CAS号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="别名" prop="alias">
              <el-input v-model="form.alias" :disabled="!isEdit" placeholder="请输入别名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="化学品类型" prop="chemicalType">
              <el-select v-model="form.chemicalType" :disabled="!isEdit" placeholder="请选择化学品类型" class="w-full">
                <el-option v-for="dict in base_sds_chemical_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="化学品状态" prop="chemicalStatus">
              <el-select v-model="form.chemicalStatus" :disabled="!isEdit" placeholder="请选择化学品状态" class="w-full">
                <el-option v-for="dict in base_sds_chemical_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作用" prop="chemicalFunction">
              <el-select v-model="form.chemicalFunction" :disabled="!isEdit" placeholder="请选择作用" class="w-full">
                <el-option v-for="dict in base_sds_chemical_function" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">监管分类</div>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否重点监管" prop="keySupervisionStatus">
              <el-radio-group v-model="form.keySupervisionStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否易制毒" prop="makePoisonStatus">
              <el-radio-group v-model="form.makePoisonStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否剧毒" prop="hypertoxicStatus">
              <el-radio-group v-model="form.hypertoxicStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否易制爆" prop="explosiveStatus">
              <el-radio-group v-model="form.explosiveStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">量化管理(顿/方)</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最大储存量" prop="reserve">
              <el-input-number
                v-model="form.reserve"
                :disabled="!isEdit"
                placeholder="请输入最大储存量"
                :precision="2"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实际存储量" prop="actualCapacity">
              <el-input-number
                v-model="form.actualCapacity"
                :disabled="!isEdit"
                placeholder="请输入实际存储量"
                :precision="2"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品生产能力" prop="capacity">
              <el-input-number
                v-model="form.capacity"
                :disabled="!isEdit"
                placeholder="请输入产品生产能力"
                :precision="2"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品最大储量" prop="annualMaxCapacity">
              <el-input-number
                v-model="form.annualMaxCapacity"
                :disabled="!isEdit"
                placeholder="请输入产品最大储量"
                :precision="2"
                align="left"
                :controls="false"
                class="w-full"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="SdsDetail" lang="ts">
import { getSds, addSds, updateSds } from '@/api/base/sds';
import { SdsForm } from '@/api/base/sds/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_sds_chemical_function, base_sds_chemical_type, base_sds_chemical_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_sds_chemical_function', 'base_sds_chemical_type', 'base_sds_chemical_status', 'bus_yes_no')
);
const title = ref('重点监管化学品详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const sdsFormRef = ref<ElFormInstance>();
const initFormData: SdsForm = {
  id: undefined,
  sdsName: undefined,
  casNo: undefined,
  alias: undefined,
  englishName: undefined,
  keySupervisionStatus: undefined,
  makePoisonStatus: undefined,
  hypertoxicStatus: undefined,
  explosiveStatus: undefined,
  chemicalType: undefined,
  chemicalStatus: undefined,
  chemicalFunction: undefined,
  reserve: undefined,
  capacity: undefined,
  annualMaxCapacity: undefined,
  actualCapacity: undefined
};
const form = ref<SdsForm>({ ...initFormData });
const rules = reactive({
  sdsName: [{ required: true, message: '化学品名称不能为空', trigger: 'blur' }],
  chemicalType: [{ required: true, message: '化学品类型不能为空', trigger: 'change' }],
  chemicalFunction: [{ required: true, message: '作用不能为空', trigger: 'change' }],
  reserve: [{ required: true, message: '最大储存量不能为空', trigger: 'blur' }],
  capacity: [{ required: true, message: '产品生产能力不能为空', trigger: 'blur' }],
  annualMaxCapacity: [{ required: true, message: '产品最大储量不能为空', trigger: 'blur' }],
  actualCapacity: [{ required: true, message: '实际存储量不能为空', trigger: 'blur' }],
  keySupervisionStatus: [{ required: true, message: '是否重点监管不能为空', trigger: 'change' }],
  makePoisonStatus: [{ required: true, message: '是否易制毒不能为空', trigger: 'change' }],
  hypertoxicStatus: [{ required: true, message: '是否剧毒不能为空', trigger: 'change' }],
  explosiveStatus: [{ required: true, message: '是否易制爆不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  sdsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateSds(form.value);
        } else {
          await addSds(form.value);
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
  const obj = { path: '/danger/sds' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getSds(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:sds:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改化学品 SDS 信息' : '查看化学品 SDS 详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加化学品 SDS';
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