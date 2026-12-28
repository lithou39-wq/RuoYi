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
      <el-form ref="unitsProjectContractFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">合同信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方项目" prop="thirdUnitProjectId">
              <el-select v-model="form.thirdUnitProjectId" :disabled="!isEdit" placeholder="请选择项目" class="w-full" filterable>
                <el-option v-for="item in projectOptions" :key="item.id" :label="item.projectName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同时间" prop="sginDate">
              <el-date-picker
                clearable
                v-model="form.sginDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择合同时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="合同名称" prop="contractName">
              <el-input v-model="form.contractName" type="textarea" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="合同附件" prop="contractFile">
              <file-upload v-model="form.contractFile" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsProjectContractDetail" lang="ts">
import { getUnitsProjectContract, addUnitsProjectContract, updateUnitsProjectContract } from '@/api/third/unitsProjectContract';
import { UnitsProjectContractForm } from '@/api/third/unitsProjectContract/types';
import { listAllUnitsProjectInfo } from '@/api/third/unitsProjectInfo';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('合同详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsProjectContractFormRef = ref<ElFormInstance>();
const projectOptions = ref<any[]>([]);
const initFormData: UnitsProjectContractForm = {
  id: undefined,
  thirdUnitProjectId: undefined,
  contractName: undefined,
  sginDate: undefined,
  contractFile: undefined
};
const form = ref<UnitsProjectContractForm>({ ...initFormData });
const rules = reactive({
  thirdUnitProjectId: [{ required: true, message: '项目不能为空', trigger: 'change' }],
  contractName: [{ required: true, message: '合同名称不能为空', trigger: 'blur' }],
  sginDate: [{ required: true, message: '合同时间不能为空', trigger: 'blur' }],
  contractFile: [{ required: true, message: '合同附件不能为空', trigger: 'blur' }]
});
/** 查询项目列表 */
const getProjectList = async () => {
  const res = await listAllUnitsProjectInfo();
  projectOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsProjectContractFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsProjectContract(form.value);
        } else {
          await addUnitsProjectContract(form.value);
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
  const obj = { path: '/third/unitsProjectContract' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsProjectContract(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getProjectList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsProjectContract:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改合同信息' : '查看合同详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加项目合同';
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