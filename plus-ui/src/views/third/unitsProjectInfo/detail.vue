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
      <el-form ref="unitsProjectInfoFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectCode">
              <el-input v-model="form.projectCode" :disabled="!isEdit" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" :disabled="!isEdit" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" :disabled="!isEdit" placeholder="请选择单位" class="w-full" filterable>
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目状态" prop="projectStatus">
              <el-select v-model="form.projectStatus" :disabled="!isEdit" placeholder="请选择状态" class="w-full">
                <el-option
                  v-for="dict in third_units_project_info_project_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">负责人与周期</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目负责人" prop="owner">
              <el-input v-model="form.owner" :disabled="!isEdit" placeholder="请输入项目负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人联系方式" prop="ownerTel">
              <el-input v-model="form.ownerTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目开始时间" prop="startTime">
              <el-date-picker
                clearable
                v-model="form.startTime"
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
            <el-form-item label="项目结束时间" prop="endTime">
              <el-date-picker
                clearable
                v-model="form.endTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择结束时间"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">其他详情</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目投资总额" prop="projectMoney">
              <el-input v-model="form.projectMoney" :disabled="!isEdit" placeholder="请输入投资总额" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案机关" prop="filingAuthority">
              <el-input v-model="form.filingAuthority" :disabled="!isEdit" placeholder="请输入备案机关" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="项目地址" prop="projectAddress">
              <el-input v-model="form.projectAddress" :disabled="!isEdit" placeholder="请输入项目地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="项目规模及内容" prop="projectContent">
              <el-input v-model="form.projectContent" type="textarea" :disabled="!isEdit" placeholder="请输入项目规模及内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsProjectInfoDetail" lang="ts">
import { getUnitsProjectInfo, addUnitsProjectInfo, updateUnitsProjectInfo } from '@/api/third/unitsProjectInfo';
import { UnitsProjectInfoForm } from '@/api/third/unitsProjectInfo/types';
import { listAllUnits } from '@/api/third/units';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_project_info_project_status } = toRefs<any>(proxy?.useDict('third_units_project_info_project_status'));
const title = ref('项目详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsProjectInfoFormRef = ref<ElFormInstance>();
const unitOptions = ref<any[]>([]);
const initFormData: UnitsProjectInfoForm = {
  id: undefined,
  projectCode: undefined,
  projectName: undefined,
  thirdUnitId: undefined,
  owner: undefined,
  ownerTel: undefined,
  projectStatus: undefined,
  filingAuthority: undefined,
  startTime: undefined,
  endTime: undefined,
  projectMoney: undefined,
  projectAddress: undefined,
  projectContent: undefined
};
const form = ref<UnitsProjectInfoForm>({ ...initFormData });
const rules = reactive({
  projectCode: [{ required: true, message: '项目编号不能为空', trigger: 'blur' }],
  projectName: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }],
  thirdUnitId: [{ required: true, message: '供应商不能为空', trigger: 'change' }],
  owner: [{ required: true, message: '项目负责人不能为空', trigger: 'blur' }],
  ownerTel: [
    { required: true, message: '负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  projectStatus: [{ required: true, message: '项目状态不能为空', trigger: 'change' }],
  startTime: [{ required: true, message: '项目开始时间不能为空', trigger: 'blur' }],
  endTime: [{ required: true, message: '项目结束时间不能为空', trigger: 'blur' }]
});
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  unitsProjectInfoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsProjectInfo(form.value);
        } else {
          await addUnitsProjectInfo(form.value);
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
  const obj = { path: '/third/unitsProjectInfo' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsProjectInfo(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsProjectInfo:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改项目信息' : '查看项目详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加项目基本信息';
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