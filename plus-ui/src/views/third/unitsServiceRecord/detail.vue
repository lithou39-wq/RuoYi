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
      <el-form ref="unitsServiceRecordFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" :disabled="!isEdit" placeholder="请选择单位" class="w-full" filterable @change="handleUnitChange">
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方项目" prop="thirdUnitProjectId">
              <el-select v-model="form.thirdUnitProjectId" :disabled="!isEdit" placeholder="请选择项目" class="w-full" filterable>
                <el-option v-for="item in projectOptions" :key="item.id" :label="item.projectName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="服务名称" prop="serviceName">
              <el-input v-model="form.serviceName" :disabled="!isEdit" placeholder="请输入服务名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="服务开始时间" prop="serviceStartDate">
              <el-date-picker
                clearable
                v-model="form.serviceStartDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择开始时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="服务结束时间" prop="serviceEndDate">
              <el-date-picker
                clearable
                v-model="form.serviceEndDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="!isEdit" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="服务内容" prop="serviceContent">
              <el-input v-model="form.serviceContent" type="textarea" :rows="3" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="服务附件" prop="attachment">
              <file-upload v-model="form.attachment" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsServiceRecordDetail" lang="ts">
import { getUnitsServiceRecord, addUnitsServiceRecord, updateUnitsServiceRecord } from '@/api/third/unitsServiceRecord';
import { UnitsServiceRecordForm } from '@/api/third/unitsServiceRecord/types';
import { listAllUnits } from '@/api/third/units';
import { listAllUnitsProjectInfo } from '@/api/third/unitsProjectInfo';
import { UnitsVO } from '@/api/third/units/types';
import { UnitsProjectInfoVO } from '@/api/third/unitsProjectInfo/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('服务记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsServiceRecordFormRef = ref<ElFormInstance>();
const unitOptions = ref<UnitsVO[]>([]);
const projectOptions = ref<UnitsProjectInfoVO[]>([]);
const initFormData: UnitsServiceRecordForm = {
  id: undefined,
  thirdUnitProjectId: undefined,
  thirdUnitId: undefined,
  serviceName: undefined,
  serviceContent: undefined,
  serviceStartDate: undefined,
  serviceEndDate: undefined,
  remark: undefined,
  attachment: undefined
};
const form = ref<UnitsServiceRecordForm>({ ...initFormData });
const rules = reactive({
  thirdUnitId: [{ required: true, message: '第三方单位不能为空', trigger: 'change' }],
  thirdUnitProjectId: [{ required: true, message: '第三方项目不能为空', trigger: 'change' }],
  serviceName: [{ required: true, message: '服务名称不能为空', trigger: 'blur' }],
  serviceContent: [{ required: true, message: '服务内容不能为空', trigger: 'blur' }],
  serviceStartDate: [{ required: true, message: '服务开始时间不能为空', trigger: 'change' }]
});
/** 查询单位项目列表 */
const getProjectList = async (val: string | number) => {
  if (val) {
    const res = await listAllUnitsProjectInfo({ thirdUnitId: val } as any);
    projectOptions.value = res.data || [];
  } else {
    projectOptions.value = [];
  }
};
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 单位切换处理 */
const handleUnitChange = async (val: string | number, clear = true) => {
  if (clear) {
    form.value.thirdUnitProjectId = undefined;
  }
  await getProjectList(val);
};
/** 提交按钮 */
const submitForm = () => {
  unitsServiceRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsServiceRecord(form.value);
        } else {
          await addUnitsServiceRecord(form.value);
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
  const obj = { path: '/third/unitsServiceRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsServiceRecord(idValue);
    Object.assign(form.value, res.data);
    if (form.value.thirdUnitId) {
      await handleUnitChange(form.value.thirdUnitId, false);
    }
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsServiceRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改服务记录' : '查看服务记录详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加服务记录';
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