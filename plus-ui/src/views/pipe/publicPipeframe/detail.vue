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
      <el-form ref="publicPipeframeFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属管廊" prop="pipeId">
              <el-select v-model="form.pipeId" placeholder="请选择所属管廊" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipeList" :key="item.id" :label="item.pipeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管架编号" prop="pipeframeCode">
              <el-input v-model="form.pipeframeCode" placeholder="请输入管架编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管架名称" prop="pipeframeName">
              <el-input v-model="form.pipeframeName" placeholder="请输入管架名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管架类型" prop="pipeframeType">
              <el-select v-model="form.pipeframeType" placeholder="请选择管架类型" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in base_public_pipeframe_pipeframe_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投用日期" prop="pipeframeUdate">
              <el-date-picker
                clearable
                v-model="form.pipeframeUdate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投用日期"
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="pipeState">
              <el-radio-group v-model="form.pipeState" :disabled="!isEdit">
                <el-radio v-for="dict in sys_pipe_state" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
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
<script setup name="PublicPipeframeDetail" lang="ts">
import { getPublicPipeframe, addPublicPipeframe, updatePublicPipeframe } from '@/api/pipe/publicPipeframe';
import { PublicPipeframeForm } from '@/api/pipe/publicPipeframe/types';
import { listAllPublicPipe } from '@/api/pipe/publicPipe';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const { sys_pipe_state, base_public_pipeframe_pipeframe_type } = toRefs<any>(
  proxy?.useDict('sys_pipe_state', 'base_public_pipeframe_pipeframe_type')
);
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipeframeFormRef = ref<ElFormInstance>();
const form = ref<PublicPipeframeForm>({
  id: undefined,
  pipeId: undefined,
  pipeframeCode: undefined,
  pipeframeName: undefined,
  pipeframeType: undefined,
  pipeframeUdate: undefined,
  pipeState: undefined,
  pipeRemarks: undefined,
  pipeInfomation: undefined
});
const rules = reactive({
  pipeId: [{ required: true, message: '所属管廊不能为空', trigger: 'change' }],
  pipeframeCode: [{ required: true, message: '管架编号不能为空', trigger: 'blur' }],
  pipeframeName: [{ required: true, message: '管架名称不能为空', trigger: 'blur' }],
  pipeframeType: [{ required: true, message: '管架类型不能为空', trigger: 'change' }],
  pipeframeUdate: [{ required: true, message: '投用日期不能为空', trigger: 'blur' }],
  pipeState: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  pipeRemarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
  pipeInfomation: [{ required: true, message: '资料附件不能为空', trigger: 'blur' }]
});
const pipeList = ref<any[]>([]);
/** 查询所有相关数据 */
const getPipeList = async () => {
  const res = await listAllPublicPipe();
  pipeList.value = res.data || [];
};
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipeframe(id);
  const data = res.data;
  if (data.pipeId) {
    const num = Number(data.pipeId);
    data.pipeId = isNaN(num) ? data.pipeId : num;
  }
  Object.assign(form.value, data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipeframe' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipeframeFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePublicPipeframe(form.value);
        } else {
          await addPublicPipeframe(form.value);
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
    const hasEditPermi = checkPermi(['base:publicPipeframe:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改公共管架信息' : '查看公共管架信息';
  } else {
    if (checkPermi(['base:publicPipeframe:add'])) {
      title.value = '新增公共管架信息';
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