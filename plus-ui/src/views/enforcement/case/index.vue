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
                <el-form-item label="关联执法计划" prop="enforcementId">
                  <el-select v-model="queryParams.enforcementId" placeholder="请选择执法计划" clearable filterable>
                    <el-option v-for="item in planList" :key="item.id" :label="item.enforcementCode" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="案件名称" prop="caseName">
                  <el-input v-model="queryParams.caseName" placeholder="请输入案件名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="执法人员" prop="inspectionPersonId">
                  <el-select v-model="queryParams.inspectionPersonId" placeholder="请选择执法人员" clearable filterable>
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['enforcement:case:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['enforcement:case:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['enforcement:case:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['enforcement:case:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="caseList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="关联执法计划" align="center" prop="enforcementCode" />
            <el-table-column label="案件名称" align="center" prop="caseName" />
            <el-table-column label="案件编号" align="center" prop="caseCode" />
            <el-table-column label="执法部门" align="center" prop="lawEnforcementDepartment" />
            <el-table-column label="执法人员" align="center" prop="inspectionPersonName" />
            <el-table-column label="立案时间" align="center" prop="ilingTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.ilingTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="整改时间" align="center" prop="closingTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.closingTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['enforcement:case:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['enforcement:case:remove']"></el-button>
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
        <!-- 添加或修改执法案件管理对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="caseFormRef" :model="form" :rules="rules" label-width="120px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="关联执法计划" prop="enforcementId">
                  <el-select v-model="form.enforcementId" placeholder="请选择执法计划" clearable filterable class="w-full">
                    <el-option v-for="item in planList" :key="item.id" :label="item.enforcementCode" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="案件名称" prop="caseName">
                  <el-input v-model="form.caseName" placeholder="请输入案件名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="案件编号" prop="caseCode">
                  <el-input v-model="form.caseCode" placeholder="请输入案件编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="执法人员" prop="inspectionPersonId">
                  <el-select v-model="form.inspectionPersonId" placeholder="请选择执法人员" clearable filterable class="w-full">
                    <el-option v-for="item in personnelList" :key="item.id" :label="item.personnelName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="立案时间" prop="ilingTime">
                  <el-date-picker
                    clearable
                    v-model="form.ilingTime"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择立案时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="整改时间" prop="closingTime">
                  <el-date-picker
                    clearable
                    v-model="form.closingTime"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择整改时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法部门" prop="lawEnforcementDepartment">
                  <el-input v-model="form.lawEnforcementDepartment" placeholder="请输入执法部门" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="执法文书附件" prop="enforceDoc">
                  <file-upload v-model="form.enforceDoc" />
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
<script setup name="Case" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listCase, getCase, delCase, addCase, updateCase } from '@/api/enforcement/case';
import { listAllPlan } from '@/api/enforcement/plan';
import { listAllPersonnel } from '@/api/enforcement/personnel';
import { CaseVO, CaseQuery, CaseForm } from '@/api/enforcement/case/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const caseList = ref<CaseVO[]>([]);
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
const caseFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: CaseForm = {
  id: undefined,
  enforcementId: undefined,
  caseName: undefined,
  caseCode: undefined,
  lawEnforcementDepartment: undefined,
  inspectionPersonId: undefined,
  ilingTime: undefined,
  closingTime: undefined,
  enforceDoc: undefined
};
const data = reactive<PageData<CaseForm, CaseQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    enforcementId: undefined,
    caseName: undefined,
    inspectionPersonId: undefined,
    params: {}
  },
  rules: {
    enforcementId: [{ required: true, message: '关联执法检查计划不能为空', trigger: 'blur' }],
    caseName: [{ required: true, message: '案件名称不能为空', trigger: 'blur' }],
    caseCode: [{ required: true, message: '案件编号不能为空', trigger: 'blur' }],
    lawEnforcementDepartment: [{ required: true, message: '执法部门不能为空', trigger: 'blur' }],
    inspectionPersonId: [{ required: true, message: '执法人员不能为空', trigger: 'blur' }],
    ilingTime: [{ required: true, message: '立案时间不能为空', trigger: 'blur' }],
    closingTime: [{ required: true, message: '整改时间不能为空', trigger: 'blur' }],
    enforceDoc: [{ required: true, message: '执法文书附件不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询执法案件管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listCase(queryParams.value);
  caseList.value = res.rows;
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
  caseFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: CaseVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加执法案件管理';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: CaseVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getCase(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改执法案件管理';
};
/** 提交按钮 */
const submitForm = () => {
  caseFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateCase(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addCase(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: CaseVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除执法案件管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delCase(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'enforcement/case/export',
    {
      ...queryParams.value
    },
    `执法案件${new Date().getTime()}.xlsx`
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
  personnelList.value = res.data;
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