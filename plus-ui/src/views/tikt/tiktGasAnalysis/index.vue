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
                <el-form-item label="特殊作业基础信息id" prop="ticketId">
                  <el-input v-model="queryParams.ticketId" placeholder="请输入特殊作业基础信息id" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="采样分析部位1=上部2=中部3=下部" prop="analysisSite">
                  <el-select v-model="queryParams.analysisSite" placeholder="请选择采样分析部位1=上部2=中部3=下部" clearable>
                    <el-option v-for="dict in tikt_tikt_gas_analysis_analysis_site" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="采样地点" prop="sampPosition">
                  <el-input v-model="queryParams.sampPosition" placeholder="请输入采样地点" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="气体名称" prop="gasName">
                  <el-input v-model="queryParams.gasName" placeholder="请输入气体名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="合理标准【气体上限-下限】" prop="eligibility">
                  <el-input v-model="queryParams.eligibility" placeholder="请输入合理标准【气体上限-下限】" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="气体cas号" prop="gasCash">
                  <el-input v-model="queryParams.gasCash" placeholder="请输入气体cas号" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="气体类型1=有毒2=可燃3=氧气" prop="gasType">
                  <el-select v-model="queryParams.gasType" placeholder="请选择气体类型1=有毒2=可燃3=氧气" clearable>
                    <el-option v-for="dict in tikt_tikt_gas_analysis_gas_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="采样时间" prop="sampTime">
                  <el-date-picker clearable v-model="queryParams.sampTime" type="date" value-format="YYYY-MM-DD" placeholder="请选择采样时间" />
                </el-form-item>
                <el-form-item label="分析结果:1=合格2=不合格" prop="analyticResult">
                  <el-select v-model="queryParams.analyticResult" placeholder="请选择分析结果:1=合格2=不合格" clearable>
                    <el-option v-for="dict in tikt_tikt_gas_analysis_analytic_result" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="分析人" prop="assayer">
                  <el-input v-model="queryParams.assayer" placeholder="请输入分析人" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="签名" prop="sign">
                  <el-input v-model="queryParams.sign" placeholder="请输入签名" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="采集数值" prop="value">
                  <el-input v-model="queryParams.value" placeholder="请输入采集数值" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol" prop="unit">
                  <el-select
                    v-model="queryParams.unit"
                    placeholder="请选择分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol"
                    clearable
                  >
                    <el-option v-for="dict in tikt_tikt_gas_analysis_unit" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tikt:tiktGasAnalysis:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tikt:tiktGasAnalysis:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tikt:tiktGasAnalysis:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tikt:tiktGasAnalysis:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="tiktGasAnalysisList" @selection-change="handleSelectionChange">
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
            <el-table-column label="特殊作业基础信息id" align="center" prop="ticketId" />
            <el-table-column label="采样分析部位1=上部2=中部3=下部" align="center" prop="analysisSite">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_gas_analysis_analysis_site" :value="scope.row.analysisSite" />
              </template>
            </el-table-column>
            <el-table-column label="采样地点" align="center" prop="sampPosition" />
            <el-table-column label="气体名称" align="center" prop="gasName" />
            <el-table-column label="合理标准【气体上限-下限】" align="center" prop="eligibility" />
            <el-table-column label="气体cas号" align="center" prop="gasCash" />
            <el-table-column label="气体类型1=有毒2=可燃3=氧气" align="center" prop="gasType">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_gas_analysis_gas_type" :value="scope.row.gasType" />
              </template>
            </el-table-column>
            <el-table-column label="采样时间" align="center" prop="sampTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.sampTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="分析结果:1=合格2=不合格" align="center" prop="analyticResult">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_gas_analysis_analytic_result" :value="scope.row.analyticResult" />
              </template>
            </el-table-column>
            <el-table-column label="分析人" align="center" prop="assayer" />
            <el-table-column label="签名" align="center" prop="sign" />
            <el-table-column label="采集数值" align="center" prop="value" />
            <el-table-column label="分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol" align="center" prop="unit">
              <template #default="scope">
                <dict-tag :options="tikt_tikt_gas_analysis_unit" :value="scope.row.unit" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tikt:tiktGasAnalysis:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['tikt:tiktGasAnalysis:remove']"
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
        <!-- 添加或修改气体分析数据对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="tiktGasAnalysisFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="采样分析部位1=上部2=中部3=下部" prop="analysisSite">
              <el-select v-model="form.analysisSite" placeholder="请选择采样分析部位1=上部2=中部3=下部">
                <el-option
                  v-for="dict in tikt_tikt_gas_analysis_analysis_site"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="采样地点" prop="sampPosition">
              <el-input v-model="form.sampPosition" placeholder="请输入采样地点" />
            </el-form-item>
            <el-form-item label="气体名称" prop="gasName">
              <el-input v-model="form.gasName" placeholder="请输入气体名称" />
            </el-form-item>
            <el-form-item label="合理标准【气体上限-下限】" prop="eligibility">
              <el-input v-model="form.eligibility" placeholder="请输入合理标准【气体上限-下限】" />
            </el-form-item>
            <el-form-item label="气体cas号" prop="gasCash">
              <el-input v-model="form.gasCash" placeholder="请输入气体cas号" />
            </el-form-item>
            <el-form-item label="气体类型1=有毒2=可燃3=氧气" prop="gasType">
              <el-select v-model="form.gasType" placeholder="请选择气体类型1=有毒2=可燃3=氧气">
                <el-option
                  v-for="dict in tikt_tikt_gas_analysis_gas_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="采样时间" prop="sampTime">
              <el-date-picker clearable v-model="form.sampTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择采样时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="分析结果:1=合格2=不合格" prop="analyticResult">
              <el-select v-model="form.analyticResult" placeholder="请选择分析结果:1=合格2=不合格">
                <el-option
                  v-for="dict in tikt_tikt_gas_analysis_analytic_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="分析人" prop="assayer">
              <el-input v-model="form.assayer" placeholder="请输入分析人" />
            </el-form-item>
            <el-form-item label="签名" prop="sign">
              <el-input v-model="form.sign" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="采集数值" prop="value">
              <el-input v-model="form.value" placeholder="请输入采集数值" />
            </el-form-item>
            <el-form-item label="分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol" prop="unit">
              <el-select v-model="form.unit" placeholder="请选择分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol">
                <el-option
                  v-for="dict in tikt_tikt_gas_analysis_unit"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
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
<script setup name="TiktGasAnalysis" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listTiktGasAnalysis, getTiktGasAnalysis, delTiktGasAnalysis, addTiktGasAnalysis, updateTiktGasAnalysis } from '@/api/tikt/tiktGasAnalysis';
import { TiktGasAnalysisVO, TiktGasAnalysisQuery, TiktGasAnalysisForm } from '@/api/tikt/tiktGasAnalysis/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  prev_risk_unit_special_work_type,
  tikt_tikt_gas_analysis_gas_type,
  tikt_tikt_gas_analysis_analytic_result,
  tikt_tikt_gas_analysis_unit,
  tikt_tikt_gas_analysis_analysis_site
} = toRefs<any>(
  proxy?.useDict(
    'prev_risk_unit_special_work_type',
    'tikt_tikt_gas_analysis_gas_type',
    'tikt_tikt_gas_analysis_analytic_result',
    'tikt_tikt_gas_analysis_unit',
    'tikt_tikt_gas_analysis_analysis_site'
  )
);
const tiktGasAnalysisList = ref<TiktGasAnalysisVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const tiktGasAnalysisFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: TiktGasAnalysisForm = {
  id: undefined,
  ticketType: undefined,
  ticketId: undefined,
  analysisSite: undefined,
  sampPosition: undefined,
  gasName: undefined,
  eligibility: undefined,
  gasCash: undefined,
  gasType: undefined,
  sampTime: undefined,
  analyticResult: undefined,
  assayer: undefined,
  sign: undefined,
  value: undefined,
  unit: undefined
};
const data = reactive<PageData<TiktGasAnalysisForm, TiktGasAnalysisQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    ticketType: undefined,
    ticketId: undefined,
    analysisSite: undefined,
    sampPosition: undefined,
    gasName: undefined,
    eligibility: undefined,
    gasCash: undefined,
    gasType: undefined,
    sampTime: undefined,
    analyticResult: undefined,
    assayer: undefined,
    sign: undefined,
    value: undefined,
    unit: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    ticketId: [{ required: true, message: '特殊作业基础信息id不能为空', trigger: 'blur' }],
    analysisSite: [{ required: true, message: '采样分析部位1=上部2=中部3=下部不能为空', trigger: 'change' }],
    sampPosition: [{ required: true, message: '采样地点不能为空', trigger: 'blur' }],
    gasName: [{ required: true, message: '气体名称不能为空', trigger: 'blur' }],
    eligibility: [{ required: true, message: '合理标准【气体上限-下限】不能为空', trigger: 'blur' }],
    gasCash: [{ required: true, message: '气体cas号不能为空', trigger: 'blur' }],
    gasType: [{ required: true, message: '气体类型1=有毒2=可燃3=氧气不能为空', trigger: 'change' }],
    sampTime: [{ required: true, message: '采样时间不能为空', trigger: 'blur' }],
    analyticResult: [{ required: true, message: '分析结果:1=合格2=不合格不能为空', trigger: 'change' }],
    assayer: [{ required: true, message: '分析人不能为空', trigger: 'blur' }],
    sign: [{ required: true, message: '签名不能为空', trigger: 'blur' }],
    value: [{ required: true, message: '采集数值不能为空', trigger: 'blur' }],
    unit: [{ required: true, message: '分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询气体分析数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTiktGasAnalysis(queryParams.value);
  tiktGasAnalysisList.value = res.rows;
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
  tiktGasAnalysisFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TiktGasAnalysisVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加气体分析数据';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: TiktGasAnalysisVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getTiktGasAnalysis(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改气体分析数据';
};
/** 提交按钮 */
const submitForm = () => {
  tiktGasAnalysisFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTiktGasAnalysis(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTiktGasAnalysis(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: TiktGasAnalysisVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除气体分析数据编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delTiktGasAnalysis(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'tikt/tiktGasAnalysis/export',
    {
      ...queryParams.value
    },
    `tiktGasAnalysis_${new Date().getTime()}.xlsx`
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