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
      <el-tabs v-model="activeTab" class="detail-tabs">
        <el-tab-pane label="基础信息" name="base">
          <el-form ref="inputTaskFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="form-section-title">基础信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="任务名称" prop="taskName">
                  <el-input v-model="form.taskName" :disabled="!isEdit" placeholder="请输入任务名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="省厅下发任务ID" prop="govTaskId">
                  <el-input v-model="form.govTaskId" :disabled="!isEdit" placeholder="请输入省厅下发任务ID" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="任务类型" prop="taskType">
                  <el-select v-model="form.taskType" :disabled="!isEdit" placeholder="请选择任务类型" class="w-full" clearable>
                    <el-option v-for="dict in three_input_task_task_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="任务开始时间" prop="taskStartTime">
                  <el-date-picker
                    v-model="form.taskStartTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择任务开始时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="任务结束时间" prop="taskEndTime">
                  <el-date-picker
                    v-model="form.taskEndTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择任务结束时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="任务描述" prop="taskContent">
                  <el-input
                    v-model="form.taskContent"
                    type="textarea"
                    :rows="3"
                    maxlength="500"
                    show-word-limit
                    :disabled="!isEdit"
                    placeholder="请输入任务描述"
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="检查项信息" name="checkItem" :disabled="!form.id">
          <div class="mb-4 flex justify-end">
            <el-button type="primary" plain icon="Plus" @click="handleAddCheckItem" v-if="isEdit">新增检查项</el-button>
          </div>
          <el-table :data="checkItemList" border stripe v-loading="checkItemLoading">
            <el-table-column label="检查序号" align="center" prop="checkName" show-overflow-tooltip />
            <el-table-column label="省厅下发专项检测项ID" align="center" prop="govCheckId" show-overflow-tooltip />
            <el-table-column label="检查内容" align="center" prop="checkContent" show-overflow-tooltip />
            <el-table-column label="检查方式" align="center" prop="checkWay" show-overflow-tooltip />
            <el-table-column label="检查依据" align="center" prop="checkBasis" show-overflow-tooltip />
            <el-table-column label="适用场所" align="center" prop="applicablePlace" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="150" v-if="isEdit">
              <template #default="scope">
                <el-button link type="primary" icon="Edit" @click="handleUpdateCheckItem(scope.row)">修改</el-button>
                <el-button link type="danger" icon="Delete" @click="handleDeleteCheckItem(scope.row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="评分细则" name="checkScore" :disabled="!form.id">
          <div class="mb-4 flex justify-end">
            <el-button type="primary" plain icon="Plus" @click="handleAddCheckScore" v-if="isEdit">新增评分细则</el-button>
          </div>
          <el-table :data="checkScoreList" border stripe v-loading="checkScoreLoading">
            <el-table-column label="检查序号" align="center" prop="checkName" show-overflow-tooltip />
            <el-table-column label="省厅下发专项检查项细分ID" align="center" prop="scoreId" show-overflow-tooltip />
            <el-table-column label="扣分分值" align="center" prop="deductPoint" />
            <el-table-column label="扣分说明" align="center" prop="deductiIlustrate" show-overflow-tooltip />
            <el-table-column label="是否否决项" align="center" prop="isReject">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isReject" />
              </template>
            </el-table-column>
            <el-table-column label="检查依据" align="center" prop="checkBasis" show-overflow-tooltip />
            <el-table-column label="适用场所" align="center" prop="applicablePlace" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="150" v-if="isEdit">
              <template #default="scope">
                <el-button link type="primary" icon="Edit" @click="handleUpdateCheckScore(scope.row)">修改</el-button>
                <el-button link type="danger" icon="Delete" @click="handleDeleteCheckScore(scope.row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
    <!-- 检查项对话框 -->
    <el-dialog :title="checkItemDialog.title" v-model="checkItemDialog.visible" width="800px" append-to-body>
      <el-form ref="checkItemFormRef" :model="checkItemForm" :rules="checkItemRules" label-width="160px">
        <el-form-item label="检查序号" prop="checkName">
          <el-input v-model="checkItemForm.checkName" placeholder="请输入检查序号" />
        </el-form-item>
        <el-form-item label="省厅下发专项检测项ID" prop="govCheckId">
          <el-input v-model="checkItemForm.govCheckId" placeholder="请输入省厅下发专项检测项ID" />
        </el-form-item>
        <el-form-item label="检查内容" prop="checkContent">
          <el-input v-model="checkItemForm.checkContent" type="textarea" maxlength="2000" show-word-limit placeholder="请输入检查内容" />
        </el-form-item>
        <el-form-item label="检查方式" prop="checkWay">
          <el-input v-model="checkItemForm.checkWay" placeholder="请输入检查方式" />
        </el-form-item>
        <el-form-item label="检查依据" prop="checkBasis">
          <el-input v-model="checkItemForm.checkBasis" type="textarea" maxlength="500" show-word-limit placeholder="请输入检查依据" />
        </el-form-item>
        <el-form-item label="适用场所" prop="applicablePlace">
          <el-input v-model="checkItemForm.applicablePlace" placeholder="请输入适用场所" type="textarea" maxlength="255" show-word-limit />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitCheckItemForm">确 定</el-button>
          <el-button @click="checkItemDialog.visible = false">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 评分细则对话框 -->
    <el-dialog :title="checkScoreDialog.title" v-model="checkScoreDialog.visible" width="800px" append-to-body>
      <el-form ref="checkScoreFormRef" :model="checkScoreForm" :rules="checkScoreRules" label-width="200px">
        <el-form-item label="检查序号" prop="checkItemId">
          <el-select v-model="checkScoreForm.checkItemId" placeholder="请选择检查序号">
            <el-option v-for="item in checkItemList" :key="item.id" :label="item.checkName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="省厅下发专项检查项细分ID" prop="scoreId">
          <el-input v-model="checkScoreForm.scoreId" placeholder="请输入省厅下发专项检查项细分ID" />
        </el-form-item>
        <el-form-item label="扣分分值" prop="deductPoint">
          <el-input-number
            v-model="checkScoreForm.deductPoint"
            :controls="false"
            :precision="0"
            align="left"
            class="!w-full"
            placeholder="请输入扣分分值"
          />
        </el-form-item>
        <el-form-item label="是否否决项" prop="isReject">
          <el-radio-group v-model="checkScoreForm.isReject">
            <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="扣分说明" prop="deductiIlustrate">
          <el-input v-model="checkScoreForm.deductiIlustrate" type="textarea" maxlength="500" show-word-limit placeholder="请输入扣分说明" />
        </el-form-item>
        <el-form-item label="检查依据" prop="checkBasis">
          <el-input v-model="checkScoreForm.checkBasis" type="textarea" maxlength="500" show-word-limit placeholder="请输入检查依据" />
        </el-form-item>
        <el-form-item label="适用场所" prop="applicablePlace">
          <el-input v-model="checkScoreForm.applicablePlace" type="textarea" maxlength="255" show-word-limit placeholder="请输入适用场所" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitCheckScoreForm">确 定</el-button>
          <el-button @click="checkScoreDialog.visible = false">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>
<script setup name="InputTaskDetail" lang="ts">
import { getInputTask, addInputTask, updateInputTask } from '@/api/three/inputTask';
import { InputTaskForm } from '@/api/three/inputTask/types';
import { listInputTaskCheckItem, addInputTaskCheckItem, updateInputTaskCheckItem, delInputTaskCheckItem } from '@/api/three/inputTaskCheckItem';
import { InputTaskCheckItemVO, InputTaskCheckItemForm } from '@/api/three/inputTaskCheckItem/types';
import { listInputTaskCheckScore, addInputTaskCheckScore, updateInputTaskCheckScore, delInputTaskCheckScore } from '@/api/three/inputTaskCheckScore';
import { InputTaskCheckScoreVO, InputTaskCheckScoreForm } from '@/api/three/inputTaskCheckScore/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { three_input_task_task_type, bus_yes_no } = toRefs<any>(proxy?.useDict('three_input_task_task_type', 'bus_yes_no'));
const title = ref('任务详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const inputTaskFormRef = ref<ElFormInstance>();
const activeTab = ref('base');
const initFormData: InputTaskForm = {
  id: undefined,
  govTaskId: undefined,
  taskName: undefined,
  taskStartTime: undefined,
  taskEndTime: undefined,
  taskContent: undefined,
  taskType: undefined
};
const form = ref<InputTaskForm>({ ...initFormData });
const rules = reactive({
  taskName: [{ required: true, message: '任务名称不能为空', trigger: 'blur' }],
  taskStartTime: [{ required: true, message: '任务开始时间不能为空', trigger: 'blur' }],
  taskEndTime: [{ required: true, message: '任务结束时间不能为空', trigger: 'blur' }],
  taskContent: [{ required: true, message: '任务描述不能为空', trigger: 'blur' }],
  taskType: [{ required: true, message: '任务类型不能为空', trigger: 'change' }]
});
// --- 检查项逻辑 ---
const checkItemList = ref<InputTaskCheckItemVO[]>([]);
const checkItemLoading = ref(false);
const checkItemDialog = reactive({ visible: false, title: '' });
const checkItemFormRef = ref<ElFormInstance>();
const checkItemForm = ref<InputTaskCheckItemForm>({});
const checkItemRules = reactive({
  taskId: [{ required: true, message: '任务ID不能为空', trigger: 'blur' }],
  checkName: [{ required: true, message: '检查序号不能为空', trigger: 'blur' }],
  checkContent: [{ required: true, message: '检查内容不能为空', trigger: 'blur' }],
  checkWay: [{ required: true, message: '检查方式不能为空', trigger: 'blur' }],
  checkBasis: [{ required: true, message: '检查依据不能为空', trigger: 'blur' }],
  applicablePlace: [{ required: true, message: '适用场所不能为空', trigger: 'blur' }]
});
const getCheckItemList = async () => {
  if (!form.value.id) return;
  checkItemLoading.value = true;
  try {
    const res = await listInputTaskCheckItem({ taskId: form.value.id } as any);
    checkItemList.value = res.rows || [];
  } finally {
    checkItemLoading.value = false;
  }
};
const handleAddCheckItem = () => {
  checkItemForm.value = { taskId: form.value.id };
  checkItemDialog.title = '新增检查项';
  checkItemDialog.visible = true;
};
const handleUpdateCheckItem = (row: InputTaskCheckItemVO) => {
  checkItemForm.value = { ...row };
  checkItemDialog.title = '修改检查项';
  checkItemDialog.visible = true;
};
const handleDeleteCheckItem = async (row: InputTaskCheckItemVO) => {
  await proxy?.$modal.confirm('是否确认删除该检查项？');
  await delInputTaskCheckItem(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  getCheckItemList();
};
const submitCheckItemForm = () => {
  checkItemFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (checkItemForm.value.id) {
        await updateInputTaskCheckItem(checkItemForm.value);
      } else {
        await addInputTaskCheckItem(checkItemForm.value);
      }
      proxy?.$modal.msgSuccess('操作成功');
      checkItemDialog.visible = false;
      getCheckItemList();
    }
  });
};
// --- 评分细则逻辑 ---
const checkScoreList = ref<(InputTaskCheckScoreVO & { checkItemName?: string })[]>([]);
const checkScoreLoading = ref(false);
const checkScoreDialog = reactive({ visible: false, title: '' });
const checkScoreFormRef = ref<ElFormInstance>();
const checkScoreForm = ref<InputTaskCheckScoreForm>({});
const checkScoreRules = reactive({
  taskId: [{ required: true, message: '任务ID不能为空', trigger: 'blur' }],
  checkItemId: [{ required: true, message: '检查序号不能为空', trigger: 'blur' }],
  isReject: [{ required: true, message: '是否为否决项不能为空', trigger: 'change' }],
  deductPoint: [{ required: true, message: '扣分分值不能为空', trigger: 'blur' }],
  deductiIlustrate: [{ required: true, message: '扣分说明不能为空', trigger: 'blur' }],
  checkBasis: [{ required: true, message: '检查依据不能为空', trigger: 'blur' }],
  applicablePlace: [{ required: true, message: '适用场所不能为空', trigger: 'blur' }]
});
const getCheckScoreList = async () => {
  if (!form.value.id) return;
  checkScoreLoading.value = true;
  try {
    const res = await listInputTaskCheckScore({ taskId: form.value.id } as any);
    // 注入检查项名称
    checkScoreList.value = res.rows || [];
  } finally {
    checkScoreLoading.value = false;
  }
};
const handleAddCheckScore = () => {
  checkScoreForm.value = { taskId: form.value.id };
  checkScoreDialog.title = '新增评分细则';
  checkScoreDialog.visible = true;
};
const handleUpdateCheckScore = (row: InputTaskCheckScoreVO) => {
  checkScoreForm.value = { ...row };
  checkScoreDialog.title = '修改评分细则';
  checkScoreDialog.visible = true;
};
const handleDeleteCheckScore = async (row: InputTaskCheckScoreVO) => {
  await proxy?.$modal.confirm('是否确认删除该评分细则？');
  await delInputTaskCheckScore(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  getCheckScoreList();
};
const submitCheckScoreForm = () => {
  checkScoreFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (checkScoreForm.value.id) {
        await updateInputTaskCheckScore(checkScoreForm.value);
      } else {
        await addInputTaskCheckScore(checkScoreForm.value);
      }
      proxy?.$modal.msgSuccess('操作成功');
      checkScoreDialog.visible = false;
      getCheckScoreList();
    }
  });
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getInputTask(idValue);
    Object.assign(form.value, res.data);
    // 获取关联列表
    await getCheckItemList();
    await getCheckScoreList();
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  inputTaskFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateInputTask(form.value);
        } else {
          const res = (await addInputTask(form.value)) as any;
          form.value.id = res.data; // 假设返回了ID
        }
        proxy?.$modal.msgSuccess('保存成功');
        // handleCancel(); // 保存后不立即返回，以便操作关联表
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/danger/three/inputTask' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['three:inputTask:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改检查任务' : '查看检查任务详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加检查任务';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
watch(
  () => activeTab.value,
  (val) => {
    if (val === 'checkItem') getCheckItemList();
    if (val === 'checkScore') getCheckScoreList();
  }
);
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
.detail-tabs {
  margin-top: 20px;
}
</style>