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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="100px">
                <el-form-item label="隐患" prop="troubleId">
                  <el-select v-model="queryParams.troubleId" placeholder="请选择隐患" clearable filterable>
                    <el-option v-for="item in troubleList" :key="item.id" :label="item.dangerName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="专项检查任务" prop="govTaskId">
                  <el-select v-model="queryParams.govTaskId" placeholder="请选择专项检查任务" clearable filterable>
                    <el-option v-for="item in govTaskList" :key="item.id" :label="item.govTaskName" :value="item.id" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:govDangerTrouble:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['prev:govDangerTrouble:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="danger"
                  plain
                  icon="Delete"
                  :disabled="multiple"
                  @click="handleDelete()"
                  v-hasPermi="['prev:govDangerTrouble:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:govDangerTrouble:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="govDangerTroubleList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="隐患名称" align="center" prop="troubleName" />
            <el-table-column label="专项检查任务" align="center" prop="govTaskName" />
            <el-table-column label="专项检查项ID" align="center" prop="govCheckItemId" />
            <el-table-column label="专项检查项" align="center" prop="govCheckItemName" />
            <el-table-column label="专项检查项评分ID" align="center" prop="govCheckScoreId" />
            <el-table-column label="专项检查项评分" align="center" prop="govCheckScore" />
            <el-table-column label="检查类型" align="center" prop="checkType">
              <template #default="scope">
                <dict-tag :options="prev_gov_check_record_check_type" :value="scope.row.checkType" />
              </template>
            </el-table-column>
            <el-table-column label="检查时间" align="center" prop="checkDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.checkDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="罚款金额（元）" align="center" prop="checkPay" />
            <el-table-column label="危害类型" align="center" prop="harmType">
              <template #default="scope">
                <dict-tag :options="prev_danger_investigation_hazard_danger_type" :value="scope.row.harmType" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['prev:govDangerTrouble:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['prev:govDangerTrouble:remove']"
                  ></el-button>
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
        <!-- 添加或修改专项检查隐患信息对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="govDangerTroubleFormRef" :model="form" :rules="rules" label-width="140px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="隐患ID" prop="troubleId">
                  <el-select v-model="form.troubleId" placeholder="请选择隐患" clearable filterable class="w-full" @change="handleTroubleChange">
                    <el-option v-for="item in troubleList" :key="item.id" :label="item.dangerName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="隐患名称" prop="troubleName">
                  <el-input v-model="form.troubleName" placeholder="请输入隐患名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查任务ID" prop="govTaskId">
                  <el-select
                    v-model="form.govTaskId"
                    placeholder="请选择专项检查任务"
                    clearable
                    filterable
                    class="w-full"
                    @change="handleGovTaskChange"
                  >
                    <el-option v-for="item in govTaskList" :key="item.id" :label="item.govTaskName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查任务名称" prop="govTaskName">
                  <el-input v-model="form.govTaskName" placeholder="请输入专项检查任务名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查项ID" prop="govCheckItemName">
                  <el-input v-model="form.govCheckItemId" placeholder="请输入专项检查项" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查项" prop="govCheckItemName">
                  <el-input v-model="form.govCheckItemName" placeholder="请输入专项检查项" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查项评分ID" prop="govCheckScore">
                  <el-input v-model="form.govCheckScoreId" placeholder="请输入专项检查项评分细" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="专项检查项评分" prop="govCheckScore">
                  <el-input v-model="form.govCheckScore" placeholder="请输入专项检查项评分细" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="检查类型" prop="checkType">
                  <el-select v-model="form.checkType" placeholder="请选择检查类型" class="w-full">
                    <el-option
                      v-for="dict in prev_gov_check_record_check_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="检查时间" prop="checkDate">
                  <el-date-picker
                    clearable
                    v-model="form.checkDate"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择检查时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="罚款金额（元）" prop="checkPay">
                  <el-input-number
                    v-model="form.checkPay"
                    placeholder="请输入罚款金额（元）"
                    :controls="false"
                    :precision="2"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="危害类型" prop="harmType">
                  <el-select v-model="form.harmType" placeholder="请选择危害类型" class="w-full">
                    <el-option
                      v-for="dict in prev_danger_investigation_hazard_danger_type"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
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
<script setup name="GovDangerTrouble" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listGovDangerTrouble,
  getGovDangerTrouble,
  delGovDangerTrouble,
  addGovDangerTrouble,
  updateGovDangerTrouble
} from '@/api/prev/govDangerTrouble';
import { listAllDangerInvestigation } from '@/api/prev/dangerInvestigation';
import { listAllGovCheckRecord } from '@/api/prev/govCheckRecord';
import { GovDangerTroubleVO, GovDangerTroubleQuery, GovDangerTroubleForm } from '@/api/prev/govDangerTrouble/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_danger_investigation_hazard_danger_type, prev_gov_check_record_check_type } = toRefs<any>(
  proxy?.useDict('prev_danger_investigation_hazard_danger_type', 'prev_gov_check_record_check_type')
);
const govDangerTroubleList = ref<GovDangerTroubleVO[]>([]);
const troubleList = ref<any[]>([]);
const govTaskList = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const govDangerTroubleFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: GovDangerTroubleForm = {
  id: undefined,
  troubleId: undefined,
  troubleName: undefined,
  govTaskId: undefined,
  govTaskName: undefined,
  govCheckItemId: undefined,
  govCheckItemName: undefined,
  govCheckScoreId: undefined,
  govCheckScore: undefined,
  checkType: undefined,
  checkDate: undefined,
  checkPay: undefined,
  harmType: undefined
};
const data = reactive<PageData<GovDangerTroubleForm, GovDangerTroubleQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    troubleId: undefined,
    govTaskId: undefined,
    params: {}
  },
  rules: {
    troubleId: [{ required: true, message: '隐患id不能为空', trigger: 'blur' }],
    troubleName: [{ required: true, message: '隐患名称不能为空', trigger: 'blur' }],
    govTaskId: [{ required: true, message: '专项检查任务ID不能为空', trigger: 'blur' }],
    govTaskName: [{ required: true, message: '专项检查任务不能为空', trigger: 'blur' }],
    govCheckItemId: [{ required: true, message: '专项检查项ID不能为空', trigger: 'blur' }],
    govCheckItemName: [{ required: true, message: '专项检查项不能为空', trigger: 'blur' }],
    govCheckScoreId: [{ required: true, message: '检查项评分细ID不能为空', trigger: 'blur' }],
    govCheckScore: [{ required: true, message: '专项检查项评分细不能为空', trigger: 'blur' }],
    checkType: [{ required: true, message: '检查类型不能为空', trigger: 'change' }],
    checkDate: [{ required: true, message: '检查时间不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询专项检查隐患信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listGovDangerTrouble(queryParams.value);
  govDangerTroubleList.value = res.rows;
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
  govDangerTroubleFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: GovDangerTroubleVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加专项检查隐患信息';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: GovDangerTroubleVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getGovDangerTrouble(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改专项检查隐患信息';
};
/** 提交按钮 */
const submitForm = () => {
  govDangerTroubleFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateGovDangerTrouble(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addGovDangerTrouble(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 隐患选择联动 */
const handleTroubleChange = (val: any) => {
  const item = troubleList.value.find((i) => i.id === val);
  if (item) {
    form.value.troubleName = item.dangerName;
  }
};
/** 专项检查任务选择联动 */
const handleGovTaskChange = (val: any) => {
  const item = govTaskList.value.find((i) => i.id === val);
  if (item) {
    form.value.govTaskName = item.govTaskName;
  }
};
/** 删除按钮操作 */
const handleDelete = async (row?: GovDangerTroubleVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除专项检查隐患信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delGovDangerTrouble(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/govDangerTrouble/export',
    {
      ...queryParams.value
    },
    `专项检查隐患信息${new Date().getTime()}.xlsx`
  );
};
/** 查询全部隐患 */
const getTroubleList = async () => {
  const res = await listAllDangerInvestigation();
  troubleList.value = res.data || [];
};
/** 查询全部专项检查任务 */
const getGovTaskList = async () => {
  const res = await listAllGovCheckRecord();
  govTaskList.value = res.data || [];
};
onMounted(() => {
  getTroubleList();
  getGovTaskList();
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