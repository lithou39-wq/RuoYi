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
      <el-form ref="safetySystemFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="小组名称" prop="groupName">
              <el-input v-model="form.groupName" :disabled="!isEdit" placeholder="请输入小组名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="层级" prop="level">
              <el-select v-model="form.level" :disabled="!isEdit" placeholder="请选择层级" class="w-full">
                <el-option v-for="dict in park_safety_system_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="编号" prop="serialNumber">
              <el-input-number
                v-model="form.serialNumber"
                :disabled="!isEdit"
                placeholder="请输入编号"
                align="left"
                :controls="false"
                :precision="0"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="文件名称" prop="fileName">
              <el-input v-model="form.fileName" :disabled="!isEdit" placeholder="请输入文件名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附件" prop="attachment">
              <file-upload v-model="form.attachment" :file-type="['pdf']" :limit="5" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="SafetySystemDetail" lang="ts">
import { getSafetySystem, addSafetySystem, updateSafetySystem } from '@/api/park/safetySystem';
import { SafetySystemForm } from '@/api/park/safetySystem/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { park_safety_system_level } = toRefs<any>(proxy?.useDict('park_safety_system_level'));
const title = ref('园区安全管理体系详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const safetySystemFormRef = ref<ElFormInstance>();
const initFormData: SafetySystemForm = {
  id: undefined,
  groupName: undefined,
  level: undefined,
  serialNumber: undefined,
  fileName: undefined,
  attachment: undefined
};
const form = ref<SafetySystemForm>({ ...initFormData });
const rules = reactive({
  groupName: [{ required: true, message: '小组名称不能为空', trigger: 'blur' }],
  level: [{ required: true, message: '层级不能为空', trigger: 'change' }]
});
/** 提交按钮 */
const submitForm = () => {
  safetySystemFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateSafetySystem(form.value);
        } else {
          await addSafetySystem(form.value);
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
  const obj = { path: '/park/safetySystem' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getSafetySystem(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['park:safetySystem:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改园区安全管理体系' : '查看园区安全管理体系';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增园区安全管理体系';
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