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
                <el-form-item label="隐患等级" prop="troubleLevel">
                  <el-select v-model="queryParams.troubleLevel" placeholder="请选择隐患等级" clearable>
                    <el-option v-for="dict in enforcement_trouble_trouble_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="隐患状态" prop="troubleStatus">
                  <el-select v-model="queryParams.troubleStatus" placeholder="请选择隐患状态" clearable>
                    <el-option v-for="dict in enforcement_trouble_trouble_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="隐患类型" prop="troubleType">
                  <el-select v-model="queryParams.troubleType" placeholder="请选择隐患类型" clearable>
                    <el-option v-for="dict in enforcement_trouble_trouble_type" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['enforcement:trouble:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['enforcement:trouble:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['enforcement:trouble:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['enforcement:trouble:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="troubleList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="关联执法检查计划" align="center" prop="enforcementCode" />
            <el-table-column label="隐患等级" align="center" prop="troubleLevel">
              <template #default="scope">
                <dict-tag :options="enforcement_trouble_trouble_level" :value="scope.row.troubleLevel" />
              </template>
            </el-table-column>
            <el-table-column label="隐患状态" align="center" prop="troubleStatus">
              <template #default="scope">
                <dict-tag :options="enforcement_trouble_trouble_status" :value="scope.row.troubleStatus" />
              </template>
            </el-table-column>
            <el-table-column label="隐患类型" align="center" prop="troubleType">
              <template #default="scope">
                <dict-tag :options="enforcement_trouble_trouble_type" :value="scope.row.troubleType" />
              </template>
            </el-table-column>
            <el-table-column label="检查日期" align="center" prop="checkDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.checkDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="隐患描述" align="center" prop="troubleContent" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['enforcement:trouble:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['enforcement:trouble:remove']"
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
        <!-- 添加或修改执法检查隐患对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="troubleFormRef" :model="form" :rules="rules" label-width="140px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="关联执法检查计划" prop="enforcementId">
                  <el-select v-model="form.enforcementId" placeholder="请选择执法检查计划" clearable filterable class="w-full">
                    <el-option v-for="item in planList" :key="item.id" :label="item.enforcementCode" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="隐患等级" prop="troubleLevel">
                  <el-select v-model="form.troubleLevel" placeholder="请选择隐患等级" class="w-full">
                    <el-option
                      v-for="dict in enforcement_trouble_trouble_level"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="隐患状态" prop="troubleStatus">
                  <el-select v-model="form.troubleStatus" placeholder="请选择隐患状态" class="w-full">
                    <el-option
                      v-for="dict in enforcement_trouble_trouble_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="隐患类型" prop="troubleType">
                  <el-select v-model="form.troubleType" placeholder="请选择隐患类型" class="w-full">
                    <el-option
                      v-for="dict in enforcement_trouble_trouble_type"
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
                <el-form-item label="整改时间" prop="dealTime">
                  <el-date-picker clearable v-model="form.dealTime" type="date" value-format="YYYY-MM-DD" placeholder="请选择整改时间" class="w-full">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="罚款金额" prop="pay">
                  <el-input-number v-model="form.pay" placeholder="请输入罚款金额" :controls="false" :precision="2" align="left" class="w-full" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="隐患描述" prop="troubleContent">
                  <el-input v-model="form.troubleContent" type="textarea" :rows="3" maxlength="500" show-word-limit placeholder="请输入内容" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="整改措施" prop="dealContent">
                  <el-input v-model="form.dealContent" type="textarea" :rows="3" maxlength="1000" show-word-limit placeholder="请输入内容" />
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
<script setup name="Trouble" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTrouble, getTrouble, delTrouble, addTrouble, updateTrouble } from '@/api/enforcement/trouble';
import { listAllPlan } from '@/api/enforcement/plan';
import { TroubleVO, TroubleQuery, TroubleForm } from '@/api/enforcement/trouble/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { enforcement_trouble_trouble_level, enforcement_trouble_trouble_type, enforcement_trouble_trouble_status } = toRefs<any>(
  proxy?.useDict('enforcement_trouble_trouble_level', 'enforcement_trouble_trouble_type', 'enforcement_trouble_trouble_status')
);
const troubleList = ref<TroubleVO[]>([]);
const planList = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const troubleFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: TroubleForm = {
  id: undefined,
  enforcementId: undefined,
  troubleLevel: undefined,
  troubleStatus: undefined,
  troubleType: undefined,
  troubleContent: undefined,
  checkDate: undefined,
  dealTime: undefined,
  dealContent: undefined,
  pay: undefined
};
const data = reactive<PageData<TroubleForm, TroubleQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    enforcementId: undefined,
    troubleLevel: undefined,
    troubleStatus: undefined,
    troubleType: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    enforcementId: [{ required: true, message: '关联执法检查计划编号不能为空', trigger: 'blur' }],
    troubleLevel: [{ required: true, message: '隐患等级0=一般隐患1=重大隐患不能为空', trigger: 'change' }],
    troubleStatus: [{ required: true, message: '隐患状态0=未整改1=整改中2=已整改不能为空', trigger: 'change' }],
    troubleType: [{ required: true, message: '隐患类型0=事故隐患;1=火灾隐患不能为空', trigger: 'change' }],
    checkDate: [{ required: true, message: '检查日期不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询执法检查隐患列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTrouble(queryParams.value);
  troubleList.value = res.rows;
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
  troubleFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TroubleVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加执法检查隐患';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: TroubleVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getTrouble(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改执法检查隐患';
};
/** 提交按钮 */
const submitForm = () => {
  troubleFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTrouble(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTrouble(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: TroubleVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除执法检查隐患编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTrouble(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'enforcement/trouble/export',
    {
      ...queryParams.value
    },
    `trouble_${new Date().getTime()}.xlsx`
  );
};
/** 查询全部计划 */
const getPlanList = async () => {
  const res = await listAllPlan();
  planList.value = res.data || [];
};
onMounted(() => {
  getPlanList();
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