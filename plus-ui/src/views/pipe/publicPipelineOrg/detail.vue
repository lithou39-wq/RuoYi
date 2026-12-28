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
      <el-form ref="publicPipelineOrgFormRef" :model="form" :rules="rules" label-width="150px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属管线" prop="pipelineId">
              <el-select v-model="form.pipelineId" placeholder="请选择所属管线" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipelineList" :key="item.id" :label="item.pipelineName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管线使用单位编号" prop="useCode">
              <el-input v-model="form.useCode" placeholder="请输入管线使用单位编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属单位编号" prop="companyCode">
              <el-input v-model="form.companyCode" placeholder="请输入所属单位编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属单位" prop="companyName">
              <el-input v-model="form.companyName" placeholder="请输入所属单位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="使用类型" prop="useType">
              <el-select v-model="form.useType" placeholder="请选择使用类型" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in base_public_pipeline_org_use_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PublicPipelineOrgDetail" lang="ts">
import { getPublicPipelineOrg, addPublicPipelineOrg, updatePublicPipelineOrg } from '@/api/pipe/publicPipelineOrg';
import { PublicPipelineOrgForm } from '@/api/pipe/publicPipelineOrg/types';
import { listAllPublicPipeline } from '@/api/pipe/publicPipeline';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const { base_public_pipeline_org_use_type } = toRefs<any>(proxy?.useDict('base_public_pipeline_org_use_type'));
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipelineOrgFormRef = ref<ElFormInstance>();
const form = ref<PublicPipelineOrgForm>({
  id: undefined,
  pipelineId: undefined,
  useCode: undefined,
  companyCode: undefined,
  companyName: undefined,
  useType: undefined
});
const rules = reactive({
  pipelineId: [{ required: true, message: '所属管线不能为空', trigger: 'change' }],
  useCode: [{ required: true, message: '管线使用单位编号不能为空', trigger: 'blur' }],
  companyCode: [{ required: true, message: '所属单位编号不能为空', trigger: 'blur' }],
  companyName: [{ required: true, message: '所属单位不能为空', trigger: 'blur' }],
  useType: [{ required: true, message: '使用类型不能为空', trigger: 'change' }]
});
const pipelineList = ref<any[]>([]);
/** 查询所有相关数据 */
const getPipelineList = async () => {
  const res = await listAllPublicPipeline();
  pipelineList.value = res.data || [];
};
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipelineOrg(id);
  const data = res.data;
  Object.assign(form.value, data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipelineOrg' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipelineOrgFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePublicPipelineOrg(form.value);
        } else {
          await addPublicPipelineOrg(form.value);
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
  await getPipelineList();
  if (id && id !== 'add') {
    await getDetail(id);
    const hasEditPermi = checkPermi(['base:publicPipelineOrg:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改单位管理' : '查看单位管理';
  } else {
    if (checkPermi(['base:publicPipelineOrg:add'])) {
      title.value = '新增单位管理';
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