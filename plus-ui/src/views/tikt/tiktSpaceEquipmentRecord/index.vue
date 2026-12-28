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
                <el-form-item label="关联的特殊作业基础信息id" prop="ticketid">
                  <el-input v-model="queryParams.ticketid" placeholder="请输入关联的特殊作业基础信息id" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="工器具进入时间" prop="enterTime">
                  <el-date-picker
                    clearable
                    v-model="queryParams.enterTime"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择工器具进入时间"
                  />
                </el-form-item>
                <el-form-item label="工器具出来时间" prop="outTime">
                  <el-date-picker clearable v-model="queryParams.outTime" type="date" value-format="YYYY-MM-DD" placeholder="请选择工器具出来时间" />
                </el-form-item>
                <el-form-item label="工器具名称" prop="toolsName">
                  <el-input v-model="queryParams.toolsName" placeholder="请输入工器具名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="工器具数量" prop="number">
                  <el-input v-model="queryParams.number" placeholder="请输入工器具数量" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="确认人签字" prop="confirmerSign">
                  <el-input v-model="queryParams.confirmerSign" placeholder="请输入确认人签字" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:tiktSpaceEquipmentRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="success"
                  plain
                  icon="Edit"
                  :disabled="single"
                  @click="handleUpdate()"
                  v-hasPermi="['tikt:tiktSpaceEquipmentRecord:edit']"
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
                  v-hasPermi="['tikt:tiktSpaceEquipmentRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:tiktSpaceEquipmentRecord:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tiktSpaceEquipmentRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="true" />
            <el-table-column label="关联的特殊作业基础信息id" align="center" prop="ticketid" />
            <el-table-column label="工器具进入时间" align="center" prop="enterTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.enterTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="工器具出来时间" align="center" prop="outTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.outTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="工器具名称" align="center" prop="toolsName" />
            <el-table-column label="工器具数量" align="center" prop="number" />
            <el-table-column label="确认人签字" align="center" prop="confirmerSign" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['tikt:tiktSpaceEquipmentRecord:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['tikt:tiktSpaceEquipmentRecord:remove']"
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
        <!-- 添加或修改受限空间器具记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="tiktSpaceEquipmentRecordFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="关联的特殊作业基础信息id" prop="ticketid">
              <el-input v-model="form.ticketid" placeholder="请输入关联的特殊作业基础信息id" />
            </el-form-item>
            <el-form-item label="工器具进入时间" prop="enterTime">
              <el-date-picker
                clearable
                v-model="form.enterTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择工器具进入时间"
              >
              </el-date-picker>
            </el-form-item>
            <el-form-item label="工器具出来时间" prop="outTime">
              <el-date-picker clearable v-model="form.outTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择工器具出来时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="工器具名称" prop="toolsName">
              <el-input v-model="form.toolsName" placeholder="请输入工器具名称" />
            </el-form-item>
            <el-form-item label="工器具数量" prop="number">
              <el-input v-model="form.number" placeholder="请输入工器具数量" />
            </el-form-item>
            <el-form-item label="确认人签字" prop="confirmerSign">
              <el-input v-model="form.confirmerSign" type="textarea" placeholder="请输入内容" />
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
<script setup name="TiktSpaceEquipmentRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listTiktSpaceEquipmentRecord,
  getTiktSpaceEquipmentRecord,
  delTiktSpaceEquipmentRecord,
  addTiktSpaceEquipmentRecord,
  updateTiktSpaceEquipmentRecord
} from '@/api/tikt/tiktSpaceEquipmentRecord';
import { TiktSpaceEquipmentRecordVO, TiktSpaceEquipmentRecordQuery, TiktSpaceEquipmentRecordForm } from '@/api/tikt/tiktSpaceEquipmentRecord/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const tiktSpaceEquipmentRecordList = ref<TiktSpaceEquipmentRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const tiktSpaceEquipmentRecordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: TiktSpaceEquipmentRecordForm = {
  id: undefined,
  ticketid: undefined,
  enterTime: undefined,
  outTime: undefined,
  toolsName: undefined,
  number: undefined,
  confirmerSign: undefined
};
const data = reactive<PageData<TiktSpaceEquipmentRecordForm, TiktSpaceEquipmentRecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    ticketid: undefined,
    enterTime: undefined,
    outTime: undefined,
    toolsName: undefined,
    number: undefined,
    confirmerSign: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    ticketid: [{ required: true, message: '关联的特殊作业基础信息id不能为空', trigger: 'blur' }],
    enterTime: [{ required: true, message: '工器具进入时间不能为空', trigger: 'blur' }],
    outTime: [{ required: true, message: '工器具出来时间不能为空', trigger: 'blur' }],
    toolsName: [{ required: true, message: '工器具名称不能为空', trigger: 'blur' }],
    number: [{ required: true, message: '工器具数量不能为空', trigger: 'blur' }],
    confirmerSign: [{ required: true, message: '确认人签字不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询受限空间器具记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTiktSpaceEquipmentRecord(queryParams.value);
  tiktSpaceEquipmentRecordList.value = res.rows;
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
  tiktSpaceEquipmentRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TiktSpaceEquipmentRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加受限空间器具记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: TiktSpaceEquipmentRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getTiktSpaceEquipmentRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改受限空间器具记录';
};
/** 提交按钮 */
const submitForm = () => {
  tiktSpaceEquipmentRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTiktSpaceEquipmentRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTiktSpaceEquipmentRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: TiktSpaceEquipmentRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除受限空间器具记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTiktSpaceEquipmentRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'tikt/tiktSpaceEquipmentRecord/export',
    {
      ...queryParams.value
    },
    `tiktSpaceEquipmentRecord_${new Date().getTime()}.xlsx`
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