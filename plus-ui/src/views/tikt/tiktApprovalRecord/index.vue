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
                <el-form-item
                  label="作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业"
                  prop="ticketType"
                >
                  <el-select
                    v-model="queryParams.ticketType"
                    placeholder="请选择作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业"
                    clearable
                  >
                    <el-option v-for="dict in prev_risk_unit_special_work_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="关联的特殊作业基础信息id" prop="ticketId">
                  <el-input v-model="queryParams.ticketId" placeholder="请输入关联的特殊作业基础信息id" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="审核节点编码" prop="nodeNo">
                  <el-input v-model="queryParams.nodeNo" placeholder="请输入审核节点编码" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="审核节点名称" prop="nodeName">
                  <el-input v-model="queryParams.nodeName" placeholder="请输入审核节点名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="火种残留情况1=无残留2=有残留" prop="hzwclqk">
                  <el-select v-model="queryParams.hzwclqk" placeholder="请选择火种残留情况1=无残留2=有残留" clearable>
                    <el-option v-for="dict in tikt_tikt_approval_record_hzwclqk" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="确认人" prop="reviewer">
                  <el-input v-model="queryParams.reviewer" placeholder="请输入确认人" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="确认人签字" prop="reviewSign">
                  <el-input v-model="queryParams.reviewSign" placeholder="请输入确认人签字" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="处理意见" prop="opinion">
                  <el-input v-model="queryParams.opinion" placeholder="请输入处理意见" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:tiktApprovalRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tikt:tiktApprovalRecord:edit']"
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
                  v-hasPermi="['tikt:tiktApprovalRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:tiktApprovalRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tiktApprovalRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="true" />
            <el-table-column
              label="作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业"
              align="center"
              prop="ticketType"
            >
              <template #default="scope">
                <dict-tag :options="prev_risk_unit_special_work_type" :value="scope.row.ticketType" />
              </template>
            </el-table-column>
            <el-table-column label="关联的特殊作业基础信息id" align="center" prop="ticketId" />
            <el-table-column label="审核节点编码" align="center" prop="nodeNo" />
            <el-table-column label="审核节点名称" align="center" prop="nodeName" />
            <el-table-column label="火种残留情况1=无残留2=有残留" align="center" prop="hzwclqk">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_approval_record_hzwclqk" :value="scope.row.hzwclqk" />
              </template>
            </el-table-column>
            <el-table-column label="确认人" align="center" prop="reviewer" />
            <el-table-column label="确认人签字" align="center" prop="reviewSign" />
            <el-table-column label="处理意见" align="center" prop="opinion" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['tikt:tiktApprovalRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['tikt:tiktApprovalRecord:remove']"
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
        <!-- 添加或修改审批流转记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="tiktApprovalRecordFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="审核节点编码" prop="nodeNo">
              <el-input v-model="form.nodeNo" placeholder="请输入审核节点编码" />
            </el-form-item>
            <el-form-item label="审核节点名称" prop="nodeName">
              <el-input v-model="form.nodeName" placeholder="请输入审核节点名称" />
            </el-form-item>
            <el-form-item label="火种残留情况1=无残留2=有残留" prop="hzwclqk">
              <el-select v-model="form.hzwclqk" placeholder="请选择火种残留情况1=无残留2=有残留">
                <el-option
                  v-for="dict in tikt_tikt_approval_record_hzwclqk"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="确认人" prop="reviewer">
              <el-input v-model="form.reviewer" placeholder="请输入确认人" />
            </el-form-item>
            <el-form-item label="确认人签字" prop="reviewSign">
              <el-input v-model="form.reviewSign" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="处理意见" prop="opinion">
              <el-input v-model="form.opinion" type="textarea" placeholder="请输入内容" />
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
<script setup name="TiktApprovalRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listTiktApprovalRecord,
  getTiktApprovalRecord,
  delTiktApprovalRecord,
  addTiktApprovalRecord,
  updateTiktApprovalRecord
} from '@/api/tikt/tiktApprovalRecord';
import { TiktApprovalRecordVO, TiktApprovalRecordQuery, TiktApprovalRecordForm } from '@/api/tikt/tiktApprovalRecord/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_unit_special_work_type, tikt_tikt_approval_record_hzwclqk } = toRefs<any>(
  proxy?.useDict('prev_risk_unit_special_work_type', 'tikt_tikt_approval_record_hzwclqk')
);
const tiktApprovalRecordList = ref<TiktApprovalRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const tiktApprovalRecordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: TiktApprovalRecordForm = {
  id: undefined,
  ticketType: undefined,
  ticketId: undefined,
  nodeNo: undefined,
  nodeName: undefined,
  hzwclqk: undefined,
  reviewer: undefined,
  reviewSign: undefined,
  opinion: undefined
};
const data = reactive<PageData<TiktApprovalRecordForm, TiktApprovalRecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    ticketType: undefined,
    ticketId: undefined,
    nodeNo: undefined,
    nodeName: undefined,
    hzwclqk: undefined,
    reviewer: undefined,
    reviewSign: undefined,
    opinion: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    ticketId: [{ required: true, message: '关联的特殊作业基础信息id不能为空', trigger: 'blur' }],
    nodeNo: [{ required: true, message: '审核节点编码不能为空', trigger: 'blur' }],
    nodeName: [{ required: true, message: '审核节点名称不能为空', trigger: 'blur' }],
    reviewer: [{ required: true, message: '确认人不能为空', trigger: 'blur' }],
    reviewSign: [{ required: true, message: '确认人签字不能为空', trigger: 'blur' }],
    opinion: [{ required: true, message: '处理意见不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询审批流转记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTiktApprovalRecord(queryParams.value);
  tiktApprovalRecordList.value = res.rows;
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
  tiktApprovalRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TiktApprovalRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加审批流转记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: TiktApprovalRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getTiktApprovalRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改审批流转记录';
};
/** 提交按钮 */
const submitForm = () => {
  tiktApprovalRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTiktApprovalRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTiktApprovalRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: TiktApprovalRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除审批流转记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTiktApprovalRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'tikt/tiktApprovalRecord/export',
    {
      ...queryParams.value
    },
    `tiktApprovalRecord_${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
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