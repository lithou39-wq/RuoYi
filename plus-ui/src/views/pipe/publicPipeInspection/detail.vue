<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="publicPipeInspectionFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="巡检管廊" prop="pipeId">
              <el-select v-model="form.pipeId" placeholder="请选择巡检管廊" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipeList" :key="item.id" :label="item.pipeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检人" prop="inspectionPerson">
              <el-input v-model="form.inspectionPerson" placeholder="请输入巡检人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检单位" prop="inspectionOrg">
              <el-input v-model="form.inspectionOrg" placeholder="请输入巡检单位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检开始时间" prop="inspectionStartTime">
              <el-date-picker
                clearable
                v-model="form.inspectionStartTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择巡检开始时间"
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检结束时间" prop="inspectionEndTime">
              <el-date-picker
                clearable
                v-model="form.inspectionEndTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择巡检结束时间"
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="巡检结果" prop="inspectionResult">
              <el-input
                v-model="form.inspectionResult"
                type="textarea"
                :rows="3"
                maxlength="500"
                show-word-limit
                placeholder="请输入内容"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="巡检记录附件" prop="inspectionRecord">
              <file-upload v-model="form.inspectionRecord" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PublicPipeInspectionDetail" lang="ts">
import { getPublicPipeInspection, addPublicPipeInspection, updatePublicPipeInspection } from '@/api/pipe/publicPipeInspection';
import { PublicPipeInspectionForm } from '@/api/pipe/publicPipeInspection/types';
import { listAllPublicPipe } from '@/api/pipe/publicPipe';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipeInspectionFormRef = ref<ElFormInstance>();
const form = ref<PublicPipeInspectionForm>({
  id: undefined,
  pipeId: undefined,
  inspectionStartTime: undefined,
  inspectionEndTime: undefined,
  inspectionPerson: undefined,
  inspectionOrg: undefined,
  inspectionResult: undefined,
  inspectionRecord: undefined
});
const rules = reactive({
  pipeId: [{ required: true, message: '巡检管廊不能为空', trigger: 'change' }],
  inspectionStartTime: [{ required: true, message: '巡检开始时间不能为空', trigger: 'blur' }],
  inspectionEndTime: [{ required: true, message: '巡检结束时间不能为空', trigger: 'blur' }],
  inspectionPerson: [{ required: true, message: '巡检人不能为空', trigger: 'blur' }],
  inspectionOrg: [{ required: true, message: '巡检单位不能为空', trigger: 'blur' }],
  inspectionResult: [{ required: true, message: '巡检结果不能为空', trigger: 'blur' }]
});
const pipeList = ref<any[]>([]);
/** 查询所有相关数据 */
const getPipeList = async () => {
  const res = await listAllPublicPipe();
  pipeList.value = res.data || [];
};
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipeInspection(id);
  const data = res.data;
  Object.assign(form.value, data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipeInspection' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipeInspectionFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePublicPipeInspection(form.value);
        } else {
          await addPublicPipeInspection(form.value);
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
  const editParam = route.query.edit;
  await getPipeList();
  if (id && id !== 'add') {
    await getDetail(id);
    const hasEditPermi = checkPermi(['base:publicPipeInspection:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改巡检记录' : '查看巡检记录';
  } else {
    if (checkPermi(['base:publicPipeInspection:add'])) {
      title.value = '新增巡检记录';
      isEdit.value = true;
    } else {
      proxy?.$modal.msgError('没有新增权限');
      router.back();
    }
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>