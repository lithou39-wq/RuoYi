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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['three:inputTaskCheckItem:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['three:inputTaskCheckItem:edit']"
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
                  v-hasPermi="['three:inputTaskCheckItem:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['three:inputTaskCheckItem:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="inputTaskCheckItemList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="" align="center" prop="id" v-if="true" />
            <el-table-column label="省厅下发专项检测项ID" align="center" prop="govCheckId" />
            <el-table-column label="任务ID " align="center" prop="taskId" />
            <el-table-column label="检查序号,与专项检查细则一致" align="center" prop="checkName" />
            <el-table-column label="检查内容" align="center" prop="checkContent" />
            <el-table-column label="检查方式" align="center" prop="checkWay" />
            <el-table-column label="检查依据" align="center" prop="checkBasis" />
            <el-table-column label="适用场所" align="center" prop="applicablePlace" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['three:inputTaskCheckItem:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['three:inputTaskCheckItem:remove']"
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
        <!-- 添加或修改三录入-检查项信息对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="inputTaskCheckItemFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="省厅下发专项检测项ID" prop="govCheckId">
              <el-input v-model="form.govCheckId" placeholder="请输入省厅下发专项检测项ID" />
            </el-form-item>
            <el-form-item label="任务ID " prop="taskId">
              <el-input v-model="form.taskId" placeholder="请输入任务ID " />
            </el-form-item>
            <el-form-item label="检查序号,与专项检查细则一致" prop="checkName">
              <el-input v-model="form.checkName" placeholder="请输入检查序号,与专项检查细则一致" />
            </el-form-item>
            <el-form-item label="检查内容" prop="checkContent">
              <el-input v-model="form.checkContent" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="检查方式" prop="checkWay">
              <el-input v-model="form.checkWay" placeholder="请输入检查方式" />
            </el-form-item>
            <el-form-item label="检查依据" prop="checkBasis">
              <el-input v-model="form.checkBasis" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="适用场所" prop="applicablePlace">
              <el-input v-model="form.applicablePlace" type="textarea" placeholder="请输入内容" />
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
<script setup name="InputTaskCheckItem" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listInputTaskCheckItem,
  getInputTaskCheckItem,
  delInputTaskCheckItem,
  addInputTaskCheckItem,
  updateInputTaskCheckItem
} from '@/api/three/inputTaskCheckItem';
import { InputTaskCheckItemVO, InputTaskCheckItemQuery, InputTaskCheckItemForm } from '@/api/three/inputTaskCheckItem/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const inputTaskCheckItemList = ref<InputTaskCheckItemVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const inputTaskCheckItemFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: InputTaskCheckItemForm = {
  id: undefined,
  govCheckId: undefined,
  taskId: undefined,
  checkName: undefined,
  checkContent: undefined,
  checkWay: undefined,
  checkBasis: undefined,
  applicablePlace: undefined
};
const data = reactive<PageData<InputTaskCheckItemForm, InputTaskCheckItemQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '不能为空', trigger: 'blur' }],
    taskId: [{ required: true, message: '任务ID 不能为空', trigger: 'blur' }],
    checkName: [{ required: true, message: '检查序号,与专项检查细则一致不能为空', trigger: 'blur' }],
    checkContent: [{ required: true, message: '检查内容不能为空', trigger: 'blur' }],
    checkWay: [{ required: true, message: '检查方式不能为空', trigger: 'blur' }],
    checkBasis: [{ required: true, message: '检查依据不能为空', trigger: 'blur' }],
    applicablePlace: [{ required: true, message: '适用场所不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询三录入-检查项信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listInputTaskCheckItem(queryParams.value);
  inputTaskCheckItemList.value = res.rows;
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
  inputTaskCheckItemFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: InputTaskCheckItemVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加三录入-检查项信息';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: InputTaskCheckItemVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getInputTaskCheckItem(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改三录入-检查项信息';
};
/** 提交按钮 */
const submitForm = () => {
  inputTaskCheckItemFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateInputTaskCheckItem(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addInputTaskCheckItem(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: InputTaskCheckItemVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除三录入-检查项信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delInputTaskCheckItem(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'three/inputTaskCheckItem/export',
    {
      ...queryParams.value
    },
    `inputTaskCheckItem_${new Date().getTime()}.xlsx`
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