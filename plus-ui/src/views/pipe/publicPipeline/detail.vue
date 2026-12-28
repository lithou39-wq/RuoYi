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
      <el-form ref="publicPipelineFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属管廊" prop="pipeId">
              <el-select v-model="form.pipeId" placeholder="请选择所属管廊" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipeList" :key="item.id" :label="item.pipeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管线编号" prop="pipelineCode">
              <el-input v-model="form.pipelineCode" placeholder="请输入管线编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管线名称" prop="pipelineName">
              <el-input v-model="form.pipelineName" placeholder="请输入管线名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所在层数" prop="pipelineCs">
              <el-input-number
                v-model="form.pipelineCs"
                placeholder="请输入所在层数"
                :disabled="!isEdit"
                :controls="false"
                :precision="0"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管位" prop="pipelinePosition">
              <el-input v-model="form.pipelinePosition" placeholder="请输入管位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="介质名称" prop="pipelineMedianame">
              <el-input v-model="form.pipelineMedianame" placeholder="请输入介质名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="pipeState">
              <el-radio-group v-model="form.pipeState" :disabled="!isEdit">
                <el-radio v-for="dict in sys_pipe_state" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="涉及危化品" prop="sdsIds">
              <el-select
                v-model="form.sdsIds"
                multiple
                collapse-tags
                collapse-tags-tooltip
                placeholder="请选择涉及危化品"
                clearable
                filterable
                class="w-full"
                :disabled="!isEdit"
              >
                <el-option v-for="item in sdsList" :key="item.id" :label="item.sdsName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="pipeRemarks">
              <el-input
                v-model="form.pipeRemarks"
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
            <el-form-item label="资料附件" prop="pipeInfomation">
              <file-upload v-model="form.pipeInfomation" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PublicPipelineDetail" lang="ts">
import { getPublicPipeline, addPublicPipeline, updatePublicPipeline } from '@/api/pipe/publicPipeline';
import { PublicPipelineForm } from '@/api/pipe/publicPipeline/types';
import { listAllPublicPipe } from '@/api/pipe/publicPipe';
import { listAllEmeSds } from '@/api/eme/emeSds';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const { sys_pipe_state } = toRefs<any>(proxy?.useDict('sys_pipe_state'));
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipelineFormRef = ref<ElFormInstance>();
const form = ref<PublicPipelineForm>({
  id: undefined,
  pipeId: undefined,
  pipelineCode: undefined,
  pipelineName: undefined,
  pipelineCs: undefined,
  pipelinePosition: undefined,
  sdsIds: undefined,
  pipelineMedianame: undefined,
  pipeState: undefined,
  pipeRemarks: undefined,
  pipeInfomation: undefined
});
const rules = reactive({
  pipeId: [{ required: true, message: '所属管廊不能为空', trigger: 'blur' }],
  pipelineCode: [{ required: true, message: '管线编号不能为空', trigger: 'blur' }],
  pipelineName: [{ required: true, message: '管线名称不能为空', trigger: 'blur' }],
  pipelineCs: [{ required: true, message: '所在层数不能为空', trigger: 'blur' }],
  pipelinePosition: [{ required: true, message: '管位不能为空', trigger: 'blur' }],
  sdsIds: [{ required: true, message: '涉及危化品不能为空', trigger: 'change' }],
  pipelineMedianame: [{ required: true, message: '介质名称不能为空', trigger: 'blur' }],
  pipeState: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  pipeRemarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
  pipeInfomation: [{ required: true, message: '资料附件不能为空', trigger: 'blur' }]
});
const pipeList = ref<any[]>([]);
const sdsList = ref<any[]>([]);
/** 查询所有相关数据 */
const getAllData = async () => {
  const [pipeRes, sdsRes] = await Promise.all([listAllPublicPipe(), listAllEmeSds()]);
  pipeList.value = pipeRes.data || [];
  sdsList.value = sdsRes.data || [];
};
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipeline(id);
  const data = res.data;
  if (data.sdsIds) {
    data.sdsIds = String(data.sdsIds)
      .split(',')
      .filter(Boolean)
      .map((item) => {
        // 尝试转为数字，如果转换后还是原来的值（说明是数字ID），则保留为数字
        const num = Number(item);
        return isNaN(num) ? item : num;
      }) as any;
  } else {
    data.sdsIds = [] as any;
  }
  Object.assign(form.value, data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipeline' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipelineFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      const data = { ...form.value };
      if (Array.isArray(data.sdsIds)) {
        data.sdsIds = data.sdsIds.join(',');
      }
      try {
        if (data.id) {
          await updatePublicPipeline(data);
        } else {
          await addPublicPipeline(data);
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
  await getAllData();
  if (id && id !== 'add') {
    await getDetail(id);
    const hasEditPermi = checkPermi(['base:publicPipeline:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改公共管线信息' : '查看公共管线信息';
  } else {
    if (checkPermi(['base:publicPipeline:add'])) {
      title.value = '新增公共管线信息';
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