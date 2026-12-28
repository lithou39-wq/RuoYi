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
                <el-form-item label="预案ID" prop="planId">
                  <el-input v-model="queryParams.planId" placeholder="请输入预案ID" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止" prop="taskType">
                  <el-select v-model="queryParams.taskType" placeholder="请选择任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止" clearable>
                    <el-option v-for="dict in eme_eme_plan_task_task_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="任务名称" prop="taskName">
                  <el-input v-model="queryParams.taskName" placeholder="请输入任务名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径" prop="type">
                  <el-select
                    v-model="queryParams.type"
                    placeholder="请选择类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径"
                    clearable
                  >
                    <el-option v-for="dict in eme_eme_plan_task_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="关联id，根据type不同，关联不同" prop="relationId">
                  <el-input
                    v-model="queryParams.relationId"
                    placeholder="请输入关联id，根据type不同，关联不同"
                    clearable
                    @keyup.enter="handleQuery"
                  />
                </el-form-item>
                <el-form-item label="数量" prop="goodsNum">
                  <el-input v-model="queryParams.goodsNum" placeholder="请输入数量" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="主要责任" prop="duty">
                  <el-input v-model="queryParams.duty" placeholder="请输入主要责任" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emePlanTask:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['eme:emePlanTask:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emePlanTask:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emePlanTask:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emePlanTaskList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="true" />
            <el-table-column label="预案ID" align="center" prop="planId" />
            <el-table-column label="任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止" align="center" prop="taskType">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_task_type" :value="scope.row.taskType" />
              </template>
            </el-table-column>
            <el-table-column label="任务名称" align="center" prop="taskName" />
            <el-table-column label="类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径" align="center" prop="type">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_type" :value="scope.row.type" />
              </template>
            </el-table-column>
            <el-table-column label="关联id，根据type不同，关联不同" align="center" prop="relationId" />
            <el-table-column label="数量" align="center" prop="goodsNum" />
            <el-table-column label="主要责任" align="center" prop="duty" />
            <el-table-column label="备注" align="center" prop="remark" />
            <el-table-column label="任务接收人" align="center" prop="issueId" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['eme:emePlanTask:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emePlanTask:remove']"></el-button>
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
        <!-- 添加或修改预案节点任务对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="emePlanTaskFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="预案ID" prop="planId">
              <el-input v-model="form.planId" placeholder="请输入预案ID" />
            </el-form-item>
            <el-form-item label="任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止" prop="taskType">
              <el-select v-model="form.taskType" placeholder="请选择任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止">
                <el-option
                  v-for="dict in eme_eme_plan_task_task_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="form.taskName" placeholder="请输入任务名称" />
            </el-form-item>
            <el-form-item label="类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径" prop="type">
              <el-select v-model="form.type" placeholder="请选择类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径">
                <el-option v-for="dict in eme_eme_plan_task_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="关联id，根据type不同，关联不同" prop="relationId">
              <el-input v-model="form.relationId" placeholder="请输入关联id，根据type不同，关联不同" />
            </el-form-item>
            <el-form-item label="数量" prop="goodsNum">
              <el-input v-model="form.goodsNum" placeholder="请输入数量" />
            </el-form-item>
            <el-form-item label="主要责任" prop="duty">
              <el-input v-model="form.duty" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="任务接收人" prop="issueId">
              <el-input v-model="form.issueId" placeholder="请输入任务接收人" />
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
<script setup name="EmePlanTask" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmePlanTask, getEmePlanTask, delEmePlanTask, addEmePlanTask, updateEmePlanTask } from '@/api/eme/emePlanTask';
import { EmePlanTaskVO, EmePlanTaskQuery, EmePlanTaskForm } from '@/api/eme/emePlanTask/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { eme_eme_plan_task_task_type, eme_eme_plan_task_type } = toRefs<any>(proxy?.useDict('eme_eme_plan_task_task_type', 'eme_eme_plan_task_type'));
const emePlanTaskList = ref<EmePlanTaskVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const emePlanTaskFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: EmePlanTaskForm = {
  id: undefined,
  planId: undefined,
  taskType: undefined,
  taskName: undefined,
  type: undefined,
  relationId: undefined,
  goodsNum: undefined,
  duty: undefined,
  remark: undefined,
  issueId: undefined
};
const data = reactive<PageData<EmePlanTaskForm, EmePlanTaskQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    planId: undefined,
    taskType: undefined,
    taskName: undefined,
    type: undefined,
    relationId: undefined,
    goodsNum: undefined,
    duty: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    planId: [{ required: true, message: '预案ID不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径不能为空', trigger: 'change' }],
    relationId: [{ required: true, message: '关联id，根据type不同，关联不同不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询预案节点任务列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmePlanTask(queryParams.value);
  emePlanTaskList.value = res.rows;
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
  emePlanTaskFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: EmePlanTaskVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加预案节点任务';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: EmePlanTaskVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getEmePlanTask(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改预案节点任务';
};
/** 提交按钮 */
const submitForm = () => {
  emePlanTaskFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEmePlanTask(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addEmePlanTask(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmePlanTaskVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除预案节点任务编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmePlanTask(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emePlanTask/export',
    {
      ...queryParams.value
    },
    `emePlanTask_${new Date().getTime()}.xlsx`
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