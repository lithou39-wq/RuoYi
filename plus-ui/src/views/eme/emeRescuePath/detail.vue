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
      <el-form ref="emeRescuePathFormRef" :model="form" :rules="rules" label-width="120px" class="mt-4">
        <div class="form-section-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标绘名称" prop="name">
              <el-input v-model="form.name" :disabled="!isEdit" placeholder="请输入标绘名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标绘编码" prop="plotNo">
              <el-input v-model="form.plotNo" :disabled="!isEdit" placeholder="请输入标绘编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标绘类型" prop="plotType">
              <el-select v-model="form.plotType" :disabled="!isEdit" placeholder="请选择标绘类型" class="w-full">
                <el-option v-for="dict in eme_eme_rescue_path_plot_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="通行类型" prop="passType">
              <el-select v-model="form.passType" :disabled="!isEdit" placeholder="请选择通行类型" class="w-full">
                <el-option v-for="dict in eme_eme_rescue_path_pass_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">附件资料</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="救援路径附件" prop="rescueFile">
              <file-upload v-model="form.rescueFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="EmeRescuePathDetail" lang="ts">
import { getEmeRescuePath, addEmeRescuePath, updateEmeRescuePath } from '@/api/eme/emeRescuePath';
import { EmeRescuePathForm } from '@/api/eme/emeRescuePath/types';
import { checkPermi } from '@/utils/permission';
const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { eme_eme_rescue_path_plot_type, eme_eme_rescue_path_pass_type } = toRefs<any>(
  proxy?.useDict('eme_eme_rescue_path_plot_type', 'eme_eme_rescue_path_pass_type')
);
const loading = ref(false);
const buttonLoading = ref(false);
const isEdit = ref(false);
const title = ref('');
const emeRescuePathFormRef = ref<ElFormInstance>();
const initFormData: EmeRescuePathForm = {
  id: undefined,
  name: undefined,
  plotNo: undefined,
  plotType: undefined,
  passType: undefined,
  rescueFile: undefined
};
const form = ref<EmeRescuePathForm>({ ...initFormData });
const rules = reactive({
  name: [{ required: true, message: '标绘名称不能为空', trigger: 'blur' }],
  plotNo: [{ required: true, message: '标绘编码不能为空', trigger: 'blur' }],
  plotType: [{ required: true, message: '标绘类型不能为空', trigger: 'change' }],
  passType: [{ required: true, message: '通行类型不能为空', trigger: 'change' }],
  rescueFile: [{ required: true, message: '救援路径附件不能为空', trigger: 'blur' }]
});
/** 获取详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeRescuePath(id);
    form.value = res.data;
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/emePlan/emeRescuePath' });
};
/** 提交按钮 */
const submitForm = () => {
  emeRescuePathFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeRescuePath(form.value);
        } else {
          await addEmeRescuePath(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeRescuePath:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急救援路径' : '应急救援路径详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '新增应急救援路径';
    isEdit.value = true;
  }
});
</script>
<style scoped>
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
.mt-4 {
  margin-top: 1rem;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>