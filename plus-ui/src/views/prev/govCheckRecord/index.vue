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
                <el-form-item label="危险源编码" prop="hazardCode">
                  <el-select v-model="queryParams.hazardCode" placeholder="请选择危险源编码" clearable filterable>
                    <el-option v-for="item in dangerList" :key="item.id" :label="item.hazardCode" :value="item.hazardCode" />
                  </el-select>
                </el-form-item>
                <el-form-item label="检查任务ID" prop="govTaskId">
                  <el-input v-model="queryParams.govTaskId" placeholder="请输入检查任务ID" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:govCheckRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['prev:govCheckRecord:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['prev:govCheckRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:govCheckRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="govCheckRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="危险源编码" align="center" prop="hazardCode" />
            <el-table-column label="检查任务ID" align="center" prop="govTaskId" />
            <el-table-column label="检查类型" align="center" prop="checkType">
              <template #default="scope">
                <dict-tag :options="prev_gov_check_record_check_type" :value="scope.row.checkType" />
              </template>
            </el-table-column>
            <el-table-column label="检查任务名称" align="center" prop="govTaskName" />
            <el-table-column label="检查日期" align="center" prop="checkDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.checkDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="是否停产整顿" align="center" prop="resultStatus">
              <template #default="scope">
                <dict-tag :options="prev_gov_check_record_result_status" :value="scope.row.resultStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['prev:govCheckRecord:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['prev:govCheckRecord:remove']"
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
        <!-- 添加或修改专项检查记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="govCheckRecordFormRef" :model="form" :rules="rules" label-width="120px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="危险源" prop="hazardCode">
                  <el-select v-model="form.hazardCode" placeholder="请选择危险源" clearable filterable class="w-full">
                    <el-option v-for="item in dangerList" :key="item.id" :label="item.hazardCode" :value="item.hazardCode" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="检查任务ID" prop="govTaskId">
                  <el-input v-model="form.govTaskId" placeholder="请输入检查任务ID" />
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
                <el-form-item label="检查日期" prop="checkDate">
                  <el-date-picker
                    clearable
                    v-model="form.checkDate"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择检查日期"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否停产整顿" prop="resultStatus">
                  <el-select v-model="form.resultStatus" placeholder="请选择是否停产整顿" class="w-full">
                    <el-option
                      v-for="dict in prev_gov_check_record_result_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="检查任务名称" prop="govTaskName">
                  <el-input v-model="form.govTaskName" type="textarea" :rows="3" maxlength="500" show-word-limit placeholder="请输入内容" />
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
<script setup name="GovCheckRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listGovCheckRecord, getGovCheckRecord, delGovCheckRecord, addGovCheckRecord, updateGovCheckRecord } from '@/api/prev/govCheckRecord';
import { listAllDanger } from '@/api/base/danger';
import { GovCheckRecordVO, GovCheckRecordQuery, GovCheckRecordForm } from '@/api/prev/govCheckRecord/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_gov_check_record_result_status, prev_gov_check_record_check_type } = toRefs<any>(
  proxy?.useDict('prev_gov_check_record_result_status', 'prev_gov_check_record_check_type')
);
const govCheckRecordList = ref<GovCheckRecordVO[]>([]);
const dangerList = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const govCheckRecordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: GovCheckRecordForm = {
  id: undefined,
  hazardCode: undefined,
  govTaskId: undefined,
  checkType: undefined,
  govTaskName: undefined,
  checkDate: undefined,
  resultStatus: undefined
};
const data = reactive<PageData<GovCheckRecordForm, GovCheckRecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    hazardCode: undefined,
    govTaskId: undefined,
    params: {}
  },
  rules: {
    hazardCode: [{ required: true, message: '危险源编码不能为空', trigger: 'blur' }],
    govTaskId: [{ required: true, message: '检查任务ID不能为空', trigger: 'blur' }],
    checkType: [{ required: true, message: '检查类型不能为空', trigger: 'change' }],
    govTaskName: [{ required: true, message: '检查任务名称不能为空', trigger: 'blur' }],
    checkDate: [{ required: true, message: '检查日期不能为空', trigger: 'blur' }],
    resultStatus: [{ required: true, message: '是否停产整顿不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询专项检查记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listGovCheckRecord(queryParams.value);
  govCheckRecordList.value = res.rows;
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
  govCheckRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: GovCheckRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加专项检查记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: GovCheckRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getGovCheckRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改专项检查记录';
};
/** 提交按钮 */
const submitForm = () => {
  govCheckRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateGovCheckRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addGovCheckRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: GovCheckRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除专项检查记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delGovCheckRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/govCheckRecord/export',
    {
      ...queryParams.value
    },
    `专项检查记录${new Date().getTime()}.xlsx`
  );
};
/** 查询全部危险源 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerList.value = res.data || [];
};
onMounted(() => {
  getDangerList();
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