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
                <el-form-item label="事故id" prop="accidentId">
                  <el-input v-model="queryParams.accidentId" placeholder="请输入事故id" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeAccidenttResubmit:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['eme:emeAccidenttResubmit:edit']"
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
                  v-hasPermi="['eme:emeAccidenttResubmit:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeAccidenttResubmit:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeAccidenttResubmitList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="true" />
            <el-table-column label="事故id" align="center" prop="accidentId" />
            <el-table-column label="事故最新情况" align="center" prop="accidentLastSituation" />
            <el-table-column label="影响半径(米)" align="center" prop="radiusInfluence" />
            <el-table-column label="经济损失(万元)" align="center" prop="lossEconomic" />
            <el-table-column label="损失程度描述" align="center" prop="lossDegreeDesc" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['eme:emeAccidenttResubmit:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['eme:emeAccidenttResubmit:remove']"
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
        <!-- 添加或修改事故续报记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="emeAccidenttResubmitFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="事故id" prop="accidentId">
              <el-input v-model="form.accidentId" placeholder="请输入事故id" />
            </el-form-item>
            <el-form-item label="事故现场图片" prop="accidentPic">
              <image-upload v-model="form.accidentPic" />
            </el-form-item>
            <el-form-item label="事故最新情况" prop="accidentLastSituation">
              <el-input v-model="form.accidentLastSituation" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="死亡人数" prop="deathToll">
              <el-input v-model="form.deathToll" placeholder="请输入死亡人数" />
            </el-form-item>
            <el-form-item label="重伤人数" prop="seriouslyInjuredNumber">
              <el-input v-model="form.seriouslyInjuredNumber" placeholder="请输入重伤人数" />
            </el-form-item>
            <el-form-item label="轻伤人数" prop="minorInjuriesNumber">
              <el-input v-model="form.minorInjuriesNumber" placeholder="请输入轻伤人数" />
            </el-form-item>
            <el-form-item label="失踪人数" prop="missingNumber">
              <el-input v-model="form.missingNumber" placeholder="请输入失踪人数" />
            </el-form-item>
            <el-form-item label="受困人数" prop="trappedNumber">
              <el-input v-model="form.trappedNumber" placeholder="请输入受困人数" />
            </el-form-item>
            <el-form-item label="影响半径(米)" prop="radiusInfluence">
              <el-input v-model="form.radiusInfluence" placeholder="请输入影响半径(米)" />
            </el-form-item>
            <el-form-item label="经济损失(万元)" prop="lossEconomic">
              <el-input v-model="form.lossEconomic" placeholder="请输入经济损失(万元)" />
            </el-form-item>
            <el-form-item label="损失程度描述" prop="lossDegreeDesc">
              <el-input v-model="form.lossDegreeDesc" type="textarea" placeholder="请输入内容" />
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
<script setup name="EmeAccidenttResubmit" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listEmeAccidenttResubmit,
  getEmeAccidenttResubmit,
  delEmeAccidenttResubmit,
  addEmeAccidenttResubmit,
  updateEmeAccidenttResubmit
} from '@/api/eme/emeAccidenttResubmit';
import { EmeAccidenttResubmitVO, EmeAccidenttResubmitQuery, EmeAccidenttResubmitForm } from '@/api/eme/emeAccidenttResubmit/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const emeAccidenttResubmitList = ref<EmeAccidenttResubmitVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const emeAccidenttResubmitFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: EmeAccidenttResubmitForm = {
  id: undefined,
  accidentId: undefined,
  accidentPic: undefined,
  accidentLastSituation: undefined,
  deathToll: undefined,
  seriouslyInjuredNumber: undefined,
  minorInjuriesNumber: undefined,
  missingNumber: undefined,
  trappedNumber: undefined,
  radiusInfluence: undefined,
  lossEconomic: undefined,
  lossDegreeDesc: undefined
};
const data = reactive<PageData<EmeAccidenttResubmitForm, EmeAccidenttResubmitQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    accidentId: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    accidentPic: [{ required: true, message: '事故现场图片不能为空', trigger: 'blur' }],
    accidentLastSituation: [{ required: true, message: '事故最新情况不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询事故续报记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeAccidenttResubmit(queryParams.value);
  emeAccidenttResubmitList.value = res.rows;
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
  emeAccidenttResubmitFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: EmeAccidenttResubmitVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加事故续报记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: EmeAccidenttResubmitVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getEmeAccidenttResubmit(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改事故续报记录';
};
/** 提交按钮 */
const submitForm = () => {
  emeAccidenttResubmitFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEmeAccidenttResubmit(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addEmeAccidenttResubmit(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeAccidenttResubmitVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除事故续报记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeAccidenttResubmit(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeAccidenttResubmit/export',
    {
      ...queryParams.value
    },
    `emeAccidenttResubmit_${new Date().getTime()}.xlsx`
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