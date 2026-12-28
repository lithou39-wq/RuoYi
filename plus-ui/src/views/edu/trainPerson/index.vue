<template>
  <div class="p-2">
    <el-row :gutter="20">
      <!-- 左侧企业树 (仅当开关开启且是超级租户 000000 时渲染) -->
      <el-col v-if="showCompanyTree && isSuperTenant" :lg="4" :xs="24" class="mb-[10px]">
        <CompanyTree @tenant-change="handleTenantChange" />
      </el-col>
      <!-- 右侧纵向上下结构 (上面搜索栏，下面列表) -->
      <el-col :lg="showCompanyTree && isSuperTenant ? 20 : 24" :xs="24">
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
          <div v-show="showSearch" class="mb-[10px]">
            <el-card shadow="hover">
              <el-form ref="queryFormRef" :model="queryParams" :inline="true">
                <el-form-item label="培训计划" prop="trainId">
                  <el-select v-model="queryParams.trainId" placeholder="请选择培训计划" clearable filterable>
                    <el-option v-for="item in trainPlanOptions" :key="item.id" :label="item.trainName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="培训人员" prop="personName">
                  <el-input v-model="queryParams.personName" placeholder="请输入培训人员" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
                  <el-button icon="Refresh" @click="resetQuery">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </div>
        </transition>
        <el-card shadow="never">
          <template #header>
            <el-row :gutter="10" class="mb8">
              <!-- 企业选择树开关按钮 (仅超级租户 000000 展示) -->
              <el-col :span="1.5" v-if="isSuperTenant">
                <el-button type="info" plain :icon="showCompanyTree ? Fold : Expand" @click="showCompanyTree = !showCompanyTree">
                  {{ showCompanyTree ? '隐藏企业' : '企业树' }}
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['edu:trainPerson:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['edu:trainPerson:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['edu:trainPerson:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['edu:trainPerson:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="trainPersonList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="培训计划" align="center" prop="trainName" />
            <el-table-column label="培训人员" align="center" prop="personName" />
            <el-table-column label="培训考试时间" align="center" prop="examDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.examDate) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="考核结果" align="center" prop="exameResult">
              <template #default="scope">
                <dict-tag :options="edu_train_plan_exame_result" :value="scope.row.exameResult" />
              </template>
            </el-table-column>
            <el-table-column label="考试总分" align="center" prop="totalScore" />
            <el-table-column label="及格分数" align="center" prop="passScore" />
            <el-table-column label="考试得分" align="center" prop="exameScore" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['edu:trainPerson:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['edu:trainPerson:remove']"></el-button>
                </el-tooltip>
              </template>
            </el-table-column>
          </el-table>
          <pagination
            v-show="total > 0"
            :total="total"
            v-model:page="queryParams.pageNum"
            v-model:limit="queryParams.pageSize"
            @pagination="getList"
          />
        </el-card>
        <!-- 添加或修改安全培训人员考试记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="trainPersonFormRef" :model="form" :rules="rules" label-width="120px">
            <el-form-item label="培训计划" prop="trainId">
              <el-select v-model="form.trainId" placeholder="请选择培训计划" clearable filterable class="w-full">
                <el-option v-for="item in trainPlanOptions" :key="item.id" :label="item.trainName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="培训人员" prop="personName">
              <el-input v-model="form.personName" placeholder="请输入培训人员" />
            </el-form-item>
            <el-form-item label="培训考试时间" prop="examDate">
              <el-date-picker clearable v-model="form.examDate" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择培训考试时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="考核结果" prop="exameResult">
              <el-select v-model="form.exameResult" placeholder="请选择考核结果">
                <el-option
                  v-for="dict in edu_train_plan_exame_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="考试总分" prop="totalScore">
              <el-input-number
                v-model="form.totalScore"
                placeholder="请输入考试总分"
                :min="0"
                :precision="0"
                :controls="false"
                align="left"
                class="w-full"
              />
            </el-form-item>
            <el-form-item label="及格分数" prop="passScore">
              <el-input-number
                v-model="form.passScore"
                placeholder="请输入及格分数"
                :min="0"
                :precision="0"
                :controls="false"
                align="left"
                class="w-full"
              />
            </el-form-item>
            <el-form-item label="考试得分" prop="exameScore">
              <el-input-number
                v-model="form.exameScore"
                placeholder="请输入考试得分"
                :min="0"
                :precision="0"
                :controls="false"
                align="left"
                class="w-full"
              />
            </el-form-item>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
              <el-button @click="cancel">取 消</el-button>
            </div>
          </template>
        </el-dialog>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="TrainPerson" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTrainPerson, getTrainPerson, delTrainPerson, addTrainPerson, updateTrainPerson } from '@/api/edu/trainPerson';
import { listAllTrainPlan } from '@/api/edu/trainPlan';
import { TrainPersonVO, TrainPersonQuery, TrainPersonForm } from '@/api/edu/trainPerson/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { edu_train_plan_exame_result } = toRefs<any>(proxy?.useDict('edu_train_plan_exame_result'));
const trainPersonList = ref<TrainPersonVO[]>([]);
const trainPlanOptions = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const trainPersonFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: TrainPersonForm = {
  id: undefined,
  trainId: undefined,
  personName: undefined,
  examDate: undefined,
  exameResult: undefined,
  totalScore: undefined,
  passScore: undefined,
  exameScore: undefined
};
const data = reactive<PageData<TrainPersonForm, TrainPersonQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    trainId: undefined,
    personName: undefined,
    params: {}
  },
  rules: {
    trainId: [{ required: true, message: '培训计划不能为空', trigger: 'blur' }],
    personName: [{ required: true, message: '培训人员不能为空', trigger: 'blur' }],
    examDate: [{ required: true, message: '培训考试时间不能为空', trigger: 'blur' }],
    exameResult: [{ required: true, message: '考核结果不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询安全培训人员考试记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTrainPerson(queryParams.value);
  trainPersonList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  trainPersonFormRef.value?.resetFields();
};
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (!showCompanyTree.value || !queryParamsObj?.value?.tenantId) {
    if (queryParamsObj && queryParamsObj.value) {
      queryParamsObj.value.tenantId = undefined;
    }
  }
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: TrainPersonVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加安全培训人员考试记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: TrainPersonVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getTrainPerson(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改安全培训人员考试记录';
};
/** 提交按钮 */
const submitForm = () => {
  trainPersonFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTrainPerson(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTrainPerson(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: TrainPersonVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除安全培训人员考试记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTrainPerson(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'edu/trainPerson/export',
    {
      ...queryParams.value
    },
    `安全培训人员考试记录${new Date().getTime()}.xlsx`
  );
};
/** 查询所有培训计划 */
const getTrainPlanOptions = async () => {
  const res = await listAllTrainPlan();
  trainPlanOptions.value = res.data || [];
};
onMounted(() => {
  getTrainPlanOptions();
  getList();
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const userStore = useUserStore();
const isSuperTenant = computed(() => userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj && queryParamsObj.value) {
    queryParamsObj.value.tenantId = tenantId;
  }
  if (typeof handleQuery === 'function') {
    handleQuery();
  } else if (typeof getList === 'function') {
    getList();
  }
};
</script>
<style scoped>
.w-full {
  width: 100%;
}
</style>