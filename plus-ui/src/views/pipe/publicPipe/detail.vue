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
      <el-form ref="publicPipeFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="管理单位" prop="manageOrgName">
              <el-input v-model="form.manageOrgName" placeholder="请输入管理单位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊编号" prop="pipeCode">
              <el-input v-model="form.pipeCode" placeholder="请输入管廊编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊名称" prop="pipeName">
              <el-input v-model="form.pipeName" placeholder="请输入管廊名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入管廊负责人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人电话" prop="leaderTel">
              <el-input v-model="form.leaderTel" placeholder="请输入负责人电话" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊分类" prop="pipeType">
              <el-select v-model="form.pipeType" placeholder="请选择管廊分类" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in base_public_pipe_pipe_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="空间位置" prop="pipeSpaceaddress">
              <el-select v-model="form.pipeSpaceaddress" placeholder="请选择空间位置" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in base_public_pipe_pipe_spaceaddress"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊层数" prop="pipePcs">
              <el-input-number
                v-model="form.pipePcs"
                placeholder="请输入管廊层数"
                :disabled="!isEdit"
                :controls="false"
                :precision="0"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊宽度（m）" prop="pipeWidth">
              <el-input-number
                v-model="form.pipeWidth"
                placeholder="请输入管廊宽度"
                :disabled="!isEdit"
                :controls="false"
                :precision="4"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管廊长度（m）" prop="pipeLength">
              <el-input-number
                v-model="form.pipeLength"
                placeholder="请输入管廊长度"
                :disabled="!isEdit"
                :controls="false"
                :precision="4"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="管控距离（m）" prop="pipeDistance">
              <el-input-number
                v-model="form.pipeDistance"
                placeholder="请输入管控距离"
                :disabled="!isEdit"
                :controls="false"
                :precision="4"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设单位" prop="pipeJunit">
              <el-input v-model="form.pipeJunit" placeholder="请输入建设单位" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投用日期" prop="pipeUdate">
              <el-date-picker
                clearable
                v-model="form.pipeUdate"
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
          <el-col :span="24">
            <el-form-item label="坐标线" prop="geo">
              <div class="map-container">
                <CesiumMap v-model:geo="form.geo" :draw-mode="isEdit ? 'draw' : 'view'" limitType="line" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PublicPipeDetail" lang="ts">
import { getPublicPipe, addPublicPipe, updatePublicPipe } from '@/api/pipe/publicPipe';
import { PublicPipeForm } from '@/api/pipe/publicPipe/types';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const { sys_pipe_state, base_public_pipe_pipe_type, base_public_pipe_pipe_spaceaddress } = toRefs<any>(
  proxy?.useDict('sys_pipe_state', 'base_public_pipe_pipe_type', 'base_public_pipe_pipe_spaceaddress')
);
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipeFormRef = ref<ElFormInstance>();
const form = ref<PublicPipeForm>({
  id: undefined,
  manageOrgName: undefined,
  pipeCode: undefined,
  pipeName: undefined,
  leader: undefined,
  leaderTel: undefined,
  pipeType: undefined,
  pipeSpaceaddress: undefined,
  pipePcs: undefined,
  pipeWidth: undefined,
  pipeLength: undefined,
  pipeDistance: undefined,
  pipeJunit: undefined,
  pipeUdate: undefined,
  pipeState: undefined,
  pipeRemarks: undefined,
  pipeInfomation: undefined,
  geo: undefined
});
const rules = reactive({
  manageOrgName: [{ required: true, message: '管理单位不能为空', trigger: 'blur' }],
  pipeCode: [{ required: true, message: '管廊编号不能为空', trigger: 'blur' }],
  pipeName: [{ required: true, message: '管廊名称不能为空', trigger: 'blur' }],
  pipeType: [{ required: true, message: '管廊分类不能为空', trigger: 'change' }],
  pipeSpaceaddress: [{ required: true, message: '空间位置不能为空', trigger: 'change' }],
  pipePcs: [{ required: true, message: '管廊层数不能为空', trigger: 'blur' }],
  pipeWidth: [{ required: true, message: '管廊宽度不能为空', trigger: 'blur' }],
  pipeLength: [{ required: true, message: '管廊长度不能为空', trigger: 'blur' }],
  pipeDistance: [{ required: true, message: '管控距离不能为空', trigger: 'blur' }],
  pipeJunit: [{ required: true, message: '建设单位不能为空', trigger: 'blur' }],
  pipeUdate: [{ required: true, message: '投用日期不能为空', trigger: 'blur' }],
  pipeState: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  pipeRemarks: [{ required: true, message: '备注不能为空', trigger: 'blur' }],
  pipeInfomation: [{ required: true, message: '资料附件不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标线不能为空', trigger: 'blur' }],
  leaderTel: [{ pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }]
});
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipe(id);
  Object.assign(form.value, res.data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipe' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipeFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePublicPipe(form.value);
        } else {
          await addPublicPipe(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(() => {
  const id = route.params.id as string;
  const editParam = route.query.edit;
  if (id && id !== 'add') {
    getDetail(id);
    const hasEditPermi = checkPermi(['base:publicPipe:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改公共管廊信息' : '查看公共管廊信息';
  } else {
    if (checkPermi(['base:publicPipe:add'])) {
      title.value = '新增公共管廊信息';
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
.map-container {
  width: 100%;
  height: 400px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  overflow: hidden;
}
</style>