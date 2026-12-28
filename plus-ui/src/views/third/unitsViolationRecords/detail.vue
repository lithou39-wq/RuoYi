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
      <el-form ref="unitsViolationRecordsFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" :disabled="!isEdit" placeholder="请选择单位" class="w-full" filterable>
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="地点" prop="place">
              <el-input v-model="form.place" :disabled="!isEdit" placeholder="请输入地点" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发生时间" prop="startTime">
              <el-date-picker
                clearable
                v-model="form.startTime"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择发生时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="提交人" prop="submiter">
              <el-input v-model="form.submiter" :disabled="!isEdit" placeholder="请输入提交人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分析原因" prop="analyzeCause">
              <el-input v-model="form.analyzeCause" :disabled="!isEdit" placeholder="请输入分析原因" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="违规描述" prop="violentDescribe">
              <el-input v-model="form.violentDescribe" type="textarea" :rows="3" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="处理过程" prop="disposeProcess">
              <el-input v-model="form.disposeProcess" type="textarea" :rows="3" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsViolationRecordsDetail" lang="ts">
import { getUnitsViolationRecords, addUnitsViolationRecords, updateUnitsViolationRecords } from '@/api/third/unitsViolationRecords';
import { UnitsViolationRecordsForm } from '@/api/third/unitsViolationRecords/types';
import { listAllUnits } from '@/api/third/units';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('违规记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsViolationRecordsFormRef = ref<ElFormInstance>();
const unitOptions = ref<any[]>([]);
const initFormData: UnitsViolationRecordsForm = {
  id: undefined,
  thirdUnitId: undefined,
  place: undefined,
  violentDescribe: undefined,
  disposeProcess: undefined,
  startTime: undefined,
  submiter: undefined,
  analyzeCause: undefined
};
const form = ref<UnitsViolationRecordsForm>({ ...initFormData });
const rules = reactive({
  id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
  thirdUnitId: [{ required: true, message: '第三方单位不能为空', trigger: 'blur' }],
  place: [{ required: true, message: '地点不能为空', trigger: 'blur' }],
  violentDescribe: [{ required: true, message: '违规描述不能为空', trigger: 'blur' }],
  disposeProcess: [{ required: true, message: '处理过程不能为空', trigger: 'blur' }],
  startTime: [{ required: true, message: '发生时间不能为空', trigger: 'blur' }],
  submiter: [{ required: true, message: '提交人不能为空', trigger: 'blur' }],
  analyzeCause: [{ required: true, message: '分析原因不能为空', trigger: 'blur' }]
});
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsViolationRecordsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsViolationRecords(form.value);
        } else {
          await addUnitsViolationRecords(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/third/unitsViolationRecords' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsViolationRecords(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsViolationRecords:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改第三方违规记录登记' : '查看第三方违规记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加第三方违规记录登记';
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