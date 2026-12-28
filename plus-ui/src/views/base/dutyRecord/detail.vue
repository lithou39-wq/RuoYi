<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="dutyRecordFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="值班记录" prop="dutyId">
              <el-select v-model="form.dutyId" :disabled="!isEdit" placeholder="请选择值班记录" clearable class="w-full" @change="handleDutyChange">
                <el-option
                  v-for="item in dutyOptions"
                  :key="item.id"
                  :label="`${parseTime(item.dutyDate, '{y}-{m}-{d}')} (${item.dutyNumName})`"
                  :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="值班时间">
              <el-date-picker v-model="manageInfo.dutyDate" type="date" disabled class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="值班班次">
              <el-select v-model="manageInfo.dutyNum" disabled class="w-full">
                <el-option v-for="dict in base_duty_manage_duty_num" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="上岗时间">
              <el-date-picker v-model="manageInfo.startTime" type="datetime" disabled value-format="YYYY-MM-DD HH:mm:ss" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="离岗时间">
              <el-date-picker v-model="manageInfo.endTime" type="datetime" disabled value-format="YYYY-MM-DD HH:mm:ss" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="星期">
              <el-select v-model="manageInfo.week" disabled class="w-full">
                <el-option v-for="dict in base_duty_manage_week" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="部门">
              <el-tree-select
                v-model="manageInfo.deptId"
                :data="enabledDeptOptions"
                disabled
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">
              <span>带班领导</span>
              <el-tag size="small" type="primary" effect="plain" style="margin-left: 8px">{{ shiftLeaders.length }}人</el-tag>
            </div>
            <el-table :data="shiftLeaders" border stripe size="default" class="custom-table mb-6">
              <el-table-column type="index" label="序号" width="60" align="center" />
              <el-table-column label="姓名" prop="personName" align="center" show-overflow-tooltip />
              <el-table-column label="岗位" prop="personPost" align="center" show-overflow-tooltip />
              <el-table-column label="联系电话" prop="personTel" align="center" show-overflow-tooltip />
            </el-table>
            <div class="form-section-title">
              <span>值班领导</span>
              <el-tag size="small" type="success" effect="plain" style="margin-left: 8px">{{ dutyLeaders.length }}人</el-tag>
            </div>
            <el-table :data="dutyLeaders" border stripe size="default" class="custom-table mb-6">
              <el-table-column type="index" label="序号" width="60" align="center" />
              <el-table-column label="姓名" prop="personName" align="center" show-overflow-tooltip />
              <el-table-column label="岗位" prop="personPost" align="center" show-overflow-tooltip />
              <el-table-column label="联系电话" prop="personTel" align="center" show-overflow-tooltip />
            </el-table>
            <div class="form-section-title">
              <span>值班员</span>
              <el-tag size="small" type="info" effect="plain" style="margin-left: 8px">{{ dutyStaffs.length }}人</el-tag>
            </div>
            <el-table :data="dutyStaffs" border stripe size="default" class="custom-table mb-6">
              <el-table-column type="index" label="序号" width="60" align="center" />
              <el-table-column label="姓名" prop="personName" align="center" show-overflow-tooltip />
              <el-table-column label="岗位" prop="personPost" align="center" show-overflow-tooltip />
              <el-table-column label="联系电话" prop="personTel" align="center" show-overflow-tooltip />
            </el-table>
          </el-col>
          <el-col :span="12">
            <el-form-item label="在岗状态" prop="workerStatus">
              <el-radio-group v-model="form.workerStatus" :disabled="!isEdit">
                <el-radio v-for="dict in base_duty_park_worker_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">工作记录</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="值班记录" prop="workRecord">
              <el-input v-model="form.workRecord" :disabled="!isEdit" type="textarea" :rows="3" placeholder="请输入值班记录" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="工作内容" prop="workContent">
              <el-input v-model="form.workContent" :disabled="!isEdit" type="textarea" :rows="3" placeholder="请输入工作内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">交接与事项</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="交接内容" prop="handoverContent">
              <el-input v-model="form.handoverContent" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入交接内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注意事项" prop="precautions">
              <el-input v-model="form.precautions" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入注意事项" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="领导指示" prop="leaderInstructions">
              <el-input v-model="form.leaderInstructions" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入领导指示" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重要事项" prop="importantItems">
              <el-input v-model="form.importantItems" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入重要事项" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">其他信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="值班附件" prop="dutyAttachment">
              <file-upload v-model="form.dutyAttachment" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DutyRecordDetail" lang="ts">
import { getDutyRecord, addDutyRecord, updateDutyRecord } from '@/api/base/dutyRecord';
import { DutyRecordForm } from '@/api/base/dutyRecord/types';
import { listAllDutyManage } from '@/api/base/dutyManage';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_duty_park_worker_status, base_duty_manage_duty_num, base_duty_manage_week } = toRefs<any>(
  proxy?.useDict('base_duty_park_worker_status', 'base_duty_manage_duty_num', 'base_duty_manage_week')
);
const title = ref('值班记录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const loading = ref(false);
const buttonLoading = ref(false);
const dutyRecordFormRef = ref<ElFormInstance>();
const dutyOptions = ref<any[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const manageInfo = ref<any>({});
const shiftLeaders = ref<any[]>([]);
const dutyLeaders = ref<any[]>([]);
const dutyStaffs = ref<any[]>([]);
const initFormData: DutyRecordForm = {
  id: undefined,
  dutyId: undefined,
  workerStatus: undefined,
  workRecord: undefined,
  handoverContent: undefined,
  precautions: undefined,
  leaderInstructions: undefined,
  importantItems: undefined,
  workContent: undefined,
  dutyAttachment: undefined,
  deptId: undefined
};
const form = ref<DutyRecordForm>({ ...initFormData });
const rules = reactive({
  dutyId: [{ required: true, message: '值班记录不能为空', trigger: 'change' }],
  workerStatus: [{ required: true, message: '在岗状态不能为空', trigger: 'change' }],
  workRecord: [{ required: true, message: '值班记录不能为空', trigger: 'blur' }],
  precautions: [{ required: true, message: '注意事项不能为空', trigger: 'blur' }]
});
/** 查询值班列表 */
const getDutyOptions = async () => {
  const res = await listAllDutyManage();
  dutyOptions.value = (res.data || []).map((item) => {
    const dict = base_duty_manage_duty_num.value.find((d: any) => d.value == item.dutyNum);
    return {
      ...item,
      dutyNumName: dict ? dict.label : item.dutyNum
    };
  });
};
/** 监听值班记录变更 */
const handleDutyChange = (val: string | number) => {
  const manage = dutyOptions.value.find((m) => m.id === val);
  if (manage) {
    manageInfo.value = { ...manage };
    const personList = manage.personList || manage.personBoList || [];
    shiftLeaders.value = personList.filter((p: any) => p.personType === 1);
    dutyLeaders.value = personList.filter((p: any) => p.personType === 2);
    dutyStaffs.value = personList.filter((p: any) => p.personType === 3);
  } else {
    manageInfo.value = {};
    shiftLeaders.value = [];
    dutyLeaders.value = [];
    dutyStaffs.value = [];
  }
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 提交按钮 */
const submitForm = () => {
  dutyRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateDutyRecord(form.value);
        } else {
          await addDutyRecord(form.value);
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
  const obj = { path: '/base/duty/dutyRecord' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 初始化详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getDutyRecord(idValue);
    Object.assign(form.value, res.data);
    if (form.value.dutyId) {
      handleDutyChange(form.value.dutyId);
    }
  } finally {
    loading.value = false;
  }
};
onMounted(async () => {
  loading.value = true;
  await getDutyOptions();
  await getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:dutyRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改值班记录' : '查看值班记录';
    isEdit.value = isEditMode;
    await getDetail(routeId);
  } else {
    title.value = '新增值班信息';
    isEdit.value = true;
    form.value = { ...initFormData };
    loading.value = false;
  }
});
</script>
<style scoped>
.personnel-section {
  background-color: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.custom-table {
  border-radius: 4px;
  overflow: hidden;
}
:deep(.custom-table .el-table__header th) {
  background-color: #f8f9fb !important;
  color: #606266;
  font-weight: 600;
}
.person-name {
  color: var(--el-color-primary);
  font-weight: 500;
}
.mb-6 {
  margin-bottom: 24px;
}
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.justify-center {
  justify-content: center;
}
.font-bold {
  font-weight: bold;
}
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 24px;
}
</style>