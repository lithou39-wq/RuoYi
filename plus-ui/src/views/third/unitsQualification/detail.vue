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
      <el-form ref="unitsQualificationFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">资质基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" :disabled="!isEdit" placeholder="请选择单位" class="w-full" filterable>
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资质名称" prop="certificateName">
              <el-input v-model="form.certificateName" :disabled="!isEdit" placeholder="请输入资质名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书编号" prop="certificateNo">
              <el-input v-model="form.certificateNo" :disabled="!isEdit" placeholder="请输入证书编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资质等级" prop="qualificationGrade">
              <el-input v-model="form.qualificationGrade" :disabled="!isEdit" placeholder="请输入资质等级" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">有效期与附件</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效期起" prop="startingFromValidity">
              <el-date-picker
                clearable
                v-model="form.startingFromValidity"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择有效期起"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效期止" prop="expiryDate">
              <el-date-picker
                clearable
                v-model="form.expiryDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择有效期止"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="证书附件" prop="certificateFile">
              <file-upload v-model="form.certificateFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsQualificationDetail" lang="ts">
import { getUnitsQualification, addUnitsQualification, updateUnitsQualification } from '@/api/third/unitsQualification';
import { UnitsQualificationForm } from '@/api/third/unitsQualification/types';
import { listAllUnits } from '@/api/third/units';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('第三方单位资质详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsQualificationFormRef = ref<ElFormInstance>();
const unitOptions = ref<any[]>([]);
const initFormData: UnitsQualificationForm = {
  id: undefined,
  thirdUnitId: undefined,
  certificateName: undefined,
  certificateNo: undefined,
  qualificationGrade: undefined,
  startingFromValidity: undefined,
  expiryDate: undefined,
  certificateFile: undefined
};
const form = ref<UnitsQualificationForm>({ ...initFormData });
const rules = reactive({
  thirdUnitId: [{ required: true, message: '第三方单位不能为空', trigger: 'change' }],
  certificateName: [{ required: true, message: '资质名称不能为空', trigger: 'blur' }],
  certificateNo: [{ required: true, message: '证书编号不能为空', trigger: 'blur' }],
  qualificationGrade: [{ required: true, message: '资质等级不能为空', trigger: 'blur' }],
  startingFromValidity: [{ required: true, message: '有效期起不能为空', trigger: 'blur' }],
  expiryDate: [{ required: true, message: '有效期止不能为空', trigger: 'blur' }],
  certificateFile: [{ required: true, message: '证书附件不能为空', trigger: 'blur' }]
});
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsQualificationFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsQualification(form.value);
        } else {
          await addUnitsQualification(form.value);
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
  const obj = { path: '/third/unitsQualification' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsQualification(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsQualification:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改第三方单位资质' : '查看第三方单位资质详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加第三方单位资质';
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