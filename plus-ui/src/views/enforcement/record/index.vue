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
                <el-form-item label="关联执法检查计划" prop="enforcementId">
                  <el-select v-model="queryParams.enforcementId" placeholder="请选择执法检查计划" clearable filterable>
                    <el-option v-for="item in planList" :key="item.id" :label="item.enforcementCode" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="执法检查人员" prop="lawEnforcementOfficalsId">
                  <el-select v-model="queryParams.lawEnforcementOfficalsId" placeholder="请选择执法检查人员" clearable filterable>
                    <el-option v-for="item in personnelList" :key="item.id" :label="item.personnelName" :value="item.id" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['enforcement:record:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['enforcement:record:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['enforcement:record:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['enforcement:record:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="recordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="关联执法检查计划" align="center" prop="enforcementCode" />
            <el-table-column label="执法检查人员" align="center" prop="lawEnforcementOfficalsName" />
            <el-table-column label="执法检查日期" align="center" prop="lawEnforcementDate">
              <template #default="scope">
                <span>{{ parseTime(scope.row.lawEnforcementDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="执法检查情况描述" align="center" prop="lawEnforcementContent" show-overflow-tooltip />
            <el-table-column label="是否执法" align="center" prop="isLawEnforcement">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isLawEnforcement" />
              </template>
            </el-table-column>
            <el-table-column label="是否责令停产整顿" align="center" prop="isSuspendReorganization">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isSuspendReorganization" />
              </template>
            </el-table-column>
            <el-table-column label="是否提请关闭" align="center" prop="isRequestClose">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isRequestClose" />
              </template>
            </el-table-column>
            <el-table-column label="是否给予经济处罚" align="center" prop="isEconomicPenalty">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.isEconomicPenalty" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['enforcement:record:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['enforcement:record:remove']"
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
        <!-- 添加或修改执法检查记录内容对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="900px" append-to-body>
          <el-form ref="recordFormRef" :model="form" :rules="rules" label-width="160px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="关联执法检查计划" prop="enforcementId">
                  <el-select v-model="form.enforcementId" placeholder="请选择执法检查计划" clearable filterable class="w-full">
                    <el-option v-for="item in planList" :key="item.id" :label="item.enforcementCode" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查人员" prop="lawEnforcementOfficalsId">
                  <el-select v-model="form.lawEnforcementOfficalsId" placeholder="请选择执法检查人员" clearable filterable class="w-full">
                    <el-option v-for="item in personnelList" :key="item.id" :label="item.personnelName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法检查日期" prop="lawEnforcementDate">
                  <el-date-picker
                    clearable
                    v-model="form.lawEnforcementDate"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择执法检查日期"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="罚款金额（元）" prop="fineAmount">
                  <el-input-number
                    v-model="form.fineAmount"
                    placeholder="请输入罚款金额（元）"
                    :controls="false"
                    :precision="2"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否执法" prop="isLawEnforcement">
                  <el-radio-group v-model="form.isLawEnforcement">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否责令停产整顿" prop="isSuspendReorganization">
                  <el-radio-group v-model="form.isSuspendReorganization">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否提请关闭" prop="isRequestClose">
                  <el-radio-group v-model="form.isRequestClose">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否给予经济处罚" prop="isEconomicPenalty">
                  <el-radio-group v-model="form.isEconomicPenalty">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否立案" prop="register">
                  <el-radio-group v-model="form.register">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="dict.value">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法检查情况描述" prop="lawEnforcementContent">
                  <el-input v-model="form.lawEnforcementContent" type="textarea" :rows="3" placeholder="请输入内容" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="查封扣押决定书" prop="sealConfiscationDecision">
                  <file-upload v-model="form.sealConfiscationDecision" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="调查询问笔录" prop="inquiryRecord">
                  <file-upload v-model="form.inquiryRecord" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="行政当场处罚决定书" prop="administrativeOnsitePenaltyDecision">
                  <file-upload v-model="form.administrativeOnsitePenaltyDecision" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法检查现场照片" prop="enforcePic">
                  <image-upload v-model="form.enforcePic" />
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
<script setup name="Record" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listRecord, getRecord, delRecord, addRecord, updateRecord } from '@/api/enforcement/record';
import { listAllPlan } from '@/api/enforcement/plan';
import { listAllPersonnel } from '@/api/enforcement/personnel';
import { RecordVO, RecordQuery, RecordForm } from '@/api/enforcement/record/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const recordList = ref<RecordVO[]>([]);
const planList = ref<any[]>([]);
const personnelList = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const recordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: RecordForm = {
  id: undefined,
  enforcementId: undefined,
  lawEnforcementOfficalsId: undefined,
  lawEnforcementDate: undefined,
  lawEnforcementContent: undefined,
  isLawEnforcement: undefined,
  isSuspendReorganization: undefined,
  isRequestClose: undefined,
  isEconomicPenalty: undefined,
  register: undefined,
  fineAmount: undefined,
  sealConfiscationDecision: undefined,
  inquiryRecord: undefined,
  administrativeOnsitePenaltyDecision: undefined,
  enforcePic: undefined
};
const data = reactive<PageData<RecordForm, RecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    enforcementId: undefined,
    lawEnforcementOfficalsId: undefined,
    params: {}
  },
  rules: {
    enforcementId: [{ required: true, message: '关联执法检查计划不能为空', trigger: 'blur' }],
    lawEnforcementOfficalsId: [{ required: true, message: '执法检查人员不能为空', trigger: 'blur' }],
    lawEnforcementDate: [{ required: true, message: '执法检查日期不能为空', trigger: 'blur' }],
    lawEnforcementContent: [{ required: true, message: '执法检查情况描述不能为空', trigger: 'blur' }],
    isLawEnforcement: [{ required: true, message: '是否执法不能为空', trigger: 'change' }],
    isSuspendReorganization: [{ required: true, message: '是否责令停产整顿不能为空', trigger: 'change' }],
    isRequestClose: [{ required: true, message: '是否提请关闭不能为空', trigger: 'change' }],
    isEconomicPenalty: [{ required: true, message: '是否给予经济处罚不能为空', trigger: 'change' }],
    sealConfiscationDecision: [{ required: true, message: '查封扣押决定书不能为空', trigger: 'blur' }],
    inquiryRecord: [{ required: true, message: '调查询问笔录不能为空', trigger: 'blur' }],
    administrativeOnsitePenaltyDecision: [{ required: true, message: '行政当场处罚决定书不能为空', trigger: 'blur' }],
    enforcePic: [{ required: true, message: '执法检查现场照片不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询执法检查记录内容列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRecord(queryParams.value);
  recordList.value = res.rows;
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
  recordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: RecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加执法检查记录内容';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: RecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改执法检查记录内容';
};
/** 提交按钮 */
const submitForm = () => {
  recordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: RecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除执法检查记录内容编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'enforcement/record/export',
    {
      ...queryParams.value
    },
    `执法检查记录内容${new Date().getTime()}.xlsx`
  );
};
/** 查询全部计划 */
const getPlanList = async () => {
  const res = await listAllPlan();
  planList.value = res.data || [];
};
/** 查询全部执法人员 */
const getPersonnelList = async () => {
  const res = await listAllPersonnel();
  personnelList.value = res.data || [];
};
onMounted(() => {
  getPlanList();
  getPersonnelList();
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