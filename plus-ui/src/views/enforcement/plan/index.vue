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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="130px">
                <el-form-item label="执法检查单位" prop="enforcementUnit">
                  <el-select v-model="queryParams.enforcementUnit" placeholder="请选择执法检查单位" clearable filterable>
                    <el-option v-for="item in companyList" :key="item.id" :label="item.companyName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="执法检查计划类型" prop="enforcementType">
                  <el-select v-model="queryParams.enforcementType" placeholder="请选择计划类型" clearable>
                    <el-option v-for="dict in enforcement_plan_enforcement_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="执法检查状态" prop="lawEnTaskStatus">
                  <el-select v-model="queryParams.lawEnTaskStatus" placeholder="请选择执法检查状态" clearable>
                    <el-option v-for="dict in enforcement_plan_law_en_task_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['enforcement:plan:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['enforcement:plan:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['enforcement:plan:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['enforcement:plan:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="planList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="执法检查单位" align="center" prop="enforcementUnitName" />
            <el-table-column label="执法检查编号" align="center" prop="enforcementCode" />
            <el-table-column label="执法检查计划类型" align="center" prop="enforcementType">
              <template #default="scope">
                <dict-tag :options="enforcement_plan_enforcement_type" :value="scope.row.enforcementType" />
              </template>
            </el-table-column>
            <el-table-column label="执法检查状态" align="center" prop="lawEnTaskStatus">
              <template #default="scope">
                <dict-tag :options="enforcement_plan_law_en_task_status" :value="scope.row.lawEnTaskStatus" />
              </template>
            </el-table-column>
            <el-table-column label="发起人姓名" align="center" prop="initiatorName" />
            <el-table-column label="发起时间" align="center" prop="nitiatorTime" show-overflow-tooltip>
              <template #default="scope">
                <span>{{ parseTime(scope.row.nitiatorTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="执法检查任务描述" align="center" prop="lawEnTaskDes" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['enforcement:plan:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['enforcement:plan:remove']"></el-button>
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
        <!-- 添加或修改执法检查计划对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="planFormRef" :model="form" :rules="rules" label-width="140px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="执法检查单位" prop="enforcementUnit">
                  <el-select v-model="form.enforcementUnit" placeholder="请选择执法检查单位" clearable filterable class="w-full">
                    <el-option v-for="item in companyList" :key="item.id" :label="item.companyName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查编号" prop="enforcementCode">
                  <el-input v-model="form.enforcementCode" placeholder="请输入执法检查编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查计划类型" prop="enforcementType">
                  <el-select v-model="form.enforcementType" placeholder="请选择计划类型" class="w-full">
                    <el-option
                      v-for="dict in enforcement_plan_enforcement_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查开始时间" prop="enforcementStartTime">
                  <el-date-picker
                    clearable
                    v-model="form.enforcementStartTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择开始时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查结束时间" prop="enforcementEndTime">
                  <el-date-picker
                    clearable
                    v-model="form.enforcementEndTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择结束时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否明察暗访" prop="isCovertInspection">
                  <el-radio-group v-model="form.isCovertInspection">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否举报核实" prop="isReportVerification">
                  <el-radio-group v-model="form.isReportVerification">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查状态" prop="lawEnTaskStatus">
                  <el-select v-model="form.lawEnTaskStatus" placeholder="请选择执法检查状态" class="w-full">
                    <el-option
                      v-for="dict in enforcement_plan_law_en_task_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="发起人姓名" prop="initiatorName">
                  <el-input v-model="form.initiatorName" placeholder="请输入发起人姓名" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="发起时间" prop="nitiatorTime">
                  <el-date-picker
                    clearable
                    v-model="form.nitiatorTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择发起时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法检查任务描述" prop="lawEnTaskDes">
                  <el-input v-model="form.lawEnTaskDes" type="textarea" :rows="3" placeholder="请输入内容" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法检查任务附件" prop="lawEnTaskMission">
                  <file-upload v-model="form.lawEnTaskMission" />
                </el-form-item>
              </el-col>
            </el-row>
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
<script setup name="Plan" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPlan, getPlan, delPlan, addPlan, updatePlan } from '@/api/enforcement/plan';
import { listAllCompany } from '@/api/base/company';
import { PlanVO, PlanQuery, PlanForm } from '@/api/enforcement/plan/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { enforcement_plan_enforcement_type, enforcement_plan_law_en_task_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('enforcement_plan_enforcement_type', 'enforcement_plan_law_en_task_status', 'bus_yes_no')
);
const planList = ref<PlanVO[]>([]);
const companyList = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const planFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: PlanForm = {
  id: undefined,
  enforcementUnit: undefined,
  enforcementCode: undefined,
  enforcementType: undefined,
  enforcementStartTime: undefined,
  enforcementEndTime: undefined,
  isCovertInspection: undefined,
  isReportVerification: undefined,
  lawEnTaskStatus: undefined,
  initiatorName: undefined,
  nitiatorTime: undefined,
  lawEnTaskDes: undefined,
  lawEnTaskMission: undefined
};
const data = reactive<PageData<PlanForm, PlanQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    enforcementUnit: undefined,
    enforcementType: undefined,
    lawEnTaskStatus: undefined,
    params: {}
  },
  rules: {
    enforcementUnit: [{ required: true, message: '执法检查单位不能为空', trigger: 'blur' }],
    enforcementCode: [{ required: true, message: '执法检查编号不能为空', trigger: 'blur' }],
    enforcementType: [{ required: true, message: '执法检查计划类型不能为空', trigger: 'change' }],
    enforcementStartTime: [{ required: true, message: '执法检查开始时间不能为空', trigger: 'blur' }],
    enforcementEndTime: [{ required: true, message: '执法检查结束时间不能为空', trigger: 'blur' }],
    isCovertInspection: [{ required: true, message: '是否明察暗访不能为空', trigger: 'change' }],
    isReportVerification: [{ required: true, message: '是否举报核实不能为空', trigger: 'change' }],
    lawEnTaskStatus: [{ required: true, message: '执法检查状态不能为空', trigger: 'change' }],
    initiatorName: [{ required: true, message: '发起人姓名不能为空', trigger: 'blur' }],
    nitiatorTime: [{ required: true, message: '发起时间不能为空', trigger: 'blur' }],
    lawEnTaskDes: [{ required: true, message: '执法检查任务描述不能为空', trigger: 'blur' }],
    lawEnTaskMission: [{ required: true, message: '执法检查任务附件不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询执法检查计划列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPlan(queryParams.value);
  planList.value = res.rows;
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
  planFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: PlanVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加执法检查计划';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: PlanVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getPlan(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改执法检查计划';
};
/** 提交按钮 */
const submitForm = () => {
  planFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updatePlan(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addPlan(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: PlanVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除执法检查计划编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPlan(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'enforcement/plan/export',
    {
      ...queryParams.value
    },
    `执法检查计划${new Date().getTime()}.xlsx`
  );
};
/** 查询全部企业 */
const getCompanyList = async () => {
  const res = await listAllCompany();
  companyList.value = res.data || [];
};
onMounted(() => {
  getCompanyList();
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