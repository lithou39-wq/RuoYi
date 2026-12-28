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
      <el-form ref="publicPipeSensorFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="指标编码" prop="indicatorCode">
              <el-input v-model="form.indicatorCode" placeholder="请输入指标编码" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="指标名称" prop="indicatorName">
              <el-input v-model="form.indicatorName" placeholder="请输入指标名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属管廊" prop="pipeId">
              <el-select v-model="form.pipeId" placeholder="请选择所属管廊" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipeList" :key="item.id" :label="item.pipeName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属管线" prop="pipelineId">
              <el-select v-model="form.pipelineId" placeholder="请选择所属管线" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in pipelineList" :key="item.id" :label="item.pipelineName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联设备类别" prop="relatedDeviceCategory">
              <el-select v-model="form.relatedDeviceCategory" placeholder="请选择关联设备类别" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in base_public_pipe_sensor_related_device_category"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="位号" prop="tagNumber">
              <el-input-number
                v-model="form.tagNumber"
                :controls="false"
                :precision="0"
                align="left"
                class="w-full"
                placeholder="请输入位号"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="监测项" prop="indicatorType">
              <el-select v-model="form.indicatorType" placeholder="请选择监测项" class="w-full" :disabled="!isEdit">
                <el-option
                  v-for="dict in base_public_pipe_sensor_indicator_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计量单位" prop="unitOfMeasurement">
              <el-input v-model="form.unitOfMeasurement" placeholder="请输入计量单位" :disabled="!isEdit" maxlength="255" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="一级阈值上限" prop="firstLevelThresholdUpper">
              <el-input v-model="form.firstLevelThresholdUpper" placeholder="请输入一级阈值上限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="一级阈值下限" prop="firstLevelThresholdLower">
              <el-input v-model="form.firstLevelThresholdLower" placeholder="请输入一级阈值下限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="二级阈值上限" prop="secondLevelThresholdUpper">
              <el-input v-model="form.secondLevelThresholdUpper" placeholder="请输入二级阈值上限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="二级阈值下限" prop="secondLevelThresholdLower">
              <el-input v-model="form.secondLevelThresholdLower" placeholder="请输入二级阈值下限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="量程上限" prop="rangeUpperLimit">
              <el-input v-model="form.rangeUpperLimit" placeholder="请输入量程上限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="量程下限" prop="rangeLowerLimit">
              <el-input v-model="form.rangeLowerLimit" placeholder="请输入量程下限" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="指标描述" prop="indicatorDescription">
              <el-input
                v-model="form.indicatorDescription"
                type="textarea"
                :rows="3"
                maxlength="255"
                show-word-limit
                placeholder="请输入指标描述"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PublicPipeSensorDetail" lang="ts">
import { getPublicPipeSensor, addPublicPipeSensor, updatePublicPipeSensor } from '@/api/pipe/publicPipeSensor';
import { PublicPipeSensorForm } from '@/api/pipe/publicPipeSensor/types';
import { listAllPublicPipe } from '@/api/pipe/publicPipe';
import { listAllPublicPipeline } from '@/api/pipe/publicPipeline';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();
const { base_public_pipe_sensor_indicator_type, base_public_pipe_sensor_related_device_category } = toRefs<any>(
  proxy?.useDict('base_public_pipe_sensor_indicator_type', 'base_public_pipe_sensor_related_device_category')
);
const buttonLoading = ref(false);
const title = ref('');
const isEdit = ref(true);
const publicPipeSensorFormRef = ref<ElFormInstance>();
const form = ref<PublicPipeSensorForm>({
  id: undefined,
  indicatorCode: undefined,
  indicatorName: undefined,
  relatedDeviceCategory: undefined,
  tagNumber: undefined,
  indicatorType: undefined,
  unitOfMeasurement: undefined,
  indicatorDescription: undefined,
  firstLevelThresholdUpper: undefined,
  secondLevelThresholdUpper: undefined,
  firstLevelThresholdLower: undefined,
  secondLevelThresholdLower: undefined,
  rangeUpperLimit: undefined,
  rangeLowerLimit: undefined,
  pipeId: undefined,
  pipelineId: undefined
});
const rules = reactive({
  indicatorCode: [{ required: true, message: '指标编码不能为空', trigger: 'blur' }],
  indicatorName: [{ required: true, message: '指标名称不能为空', trigger: 'blur' }],
  relatedDeviceCategory: [{ required: true, message: '关联设备类别不能为空', trigger: 'change' }],
  pipeId: [{ required: true, message: '所属管廊不能为空', trigger: 'change' }],
  pipelineId: [{ required: true, message: '所属管线不能为空', trigger: 'change' }]
});
const pipeList = ref<any[]>([]);
const pipelineList = ref<any[]>([]);
/** 查询所有相关数据 */
const getAllData = async () => {
  const [pipeRes, pipelineRes] = await Promise.all([listAllPublicPipe(), listAllPublicPipeline()]);
  pipeList.value = pipeRes.data || [];
  pipelineList.value = pipelineRes.data || [];
};
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getPublicPipeSensor(id);
  const data = res.data;
  if (data.pipeId) {
    const num = Number(data.pipeId);
    data.pipeId = isNaN(num) ? data.pipeId : num;
  }
  if (data.pipelineId) {
    const num = Number(data.pipelineId);
    data.pipelineId = isNaN(num) ? data.pipelineId : num;
  }
  Object.assign(form.value, data);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/pipe/publicPipeSensor' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  publicPipeSensorFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePublicPipeSensor(form.value);
        } else {
          await addPublicPipeSensor(form.value);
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
    const hasEditPermi = checkPermi(['base:publicPipeSensor:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改检测指标' : '查看检测指标';
  } else {
    if (checkPermi(['base:publicPipeSensor:add'])) {
      title.value = '新增检测指标';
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