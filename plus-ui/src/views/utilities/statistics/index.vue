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
                <el-form-item label="汇总编号" prop="consumptionCode">
                  <el-input v-model="queryParams.consumptionCode" placeholder="请输入汇总编号" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['utilities:statistics:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['utilities:statistics:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['utilities:statistics:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['utilities:statistics:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="statisticsList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="汇总时间" align="center" prop="statisticsDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.statisticsDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="汇总编号" align="center" prop="consumptionCode" />
            <el-table-column label="周期" align="center" prop="sCucle">
              <template #default="scope">
                <dict-tag :options="utilities_statistics_s_cucle" :value="scope.row.sCucle" />
              </template>
            </el-table-column>
            <el-table-column label="耗水量/万立方米" align="center" prop="consumptionWater" />
            <el-table-column label="耗电量/万千瓦时" align="center" prop="consumptionWire" />
            <el-table-column label="耗煤量/万吨" align="center" prop="consumptionCoal" />
            <el-table-column label="耗气量/万立方米" align="center" prop="consumptionGas" />
            <el-table-column label="耗热量/万吨" align="center" prop="consumptionHeat" />
            <el-table-column label="能耗(标煤)/ 万吨" align="center" prop="consumptionEc" />
            <el-table-column label="中水回用率(%)" align="center" prop="consumptionRwater" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['utilities:statistics:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['utilities:statistics:remove']"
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
        <!-- 添加或修改公用工程汇总统计数据对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="statisticsFormRef" :model="form" :rules="rules" label-width="140px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="汇总时间" prop="statisticsDate">
                  <el-date-picker
                    clearable
                    v-model="form.statisticsDate"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择汇总时间"
                    class="w-full"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="汇总编号" prop="consumptionCode">
                  <el-input v-model="form.consumptionCode" placeholder="请输入汇总编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="周期" prop="sCucle">
                  <el-select v-model="form.sCucle" placeholder="请选择周期" class="w-full">
                    <el-option
                      v-for="dict in utilities_statistics_s_cucle"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耗水量/万立方米" prop="consumptionWater">
                  <el-input-number
                    v-model="form.consumptionWater"
                    placeholder="请输入耗水量/万立方米"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耗电量/万千瓦时" prop="consumptionWire">
                  <el-input-number
                    v-model="form.consumptionWire"
                    placeholder="请输入耗电量/万千瓦时"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耗煤量/万吨" prop="consumptionCoal">
                  <el-input-number
                    v-model="form.consumptionCoal"
                    placeholder="请输入耗煤量/万吨"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耗气量/万立方米" prop="consumptionGas">
                  <el-input-number
                    v-model="form.consumptionGas"
                    placeholder="请输入耗气量/万立方米"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耗热量/万吨" prop="consumptionHeat">
                  <el-input-number
                    v-model="form.consumptionHeat"
                    placeholder="请输入耗热量/万吨"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="能耗(标煤)/万吨" prop="consumptionEc">
                  <el-input-number
                    v-model="form.consumptionEc"
                    placeholder="请输入能耗(标煤)/万吨"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="中水回用率(%)" prop="consumptionRwater">
                  <el-input-number
                    v-model="form.consumptionRwater"
                    placeholder="请输入中水回用率(%)"
                    :controls="false"
                    :precision="4"
                    align="left"
                    class="w-full"
                  />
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
<script setup name="Statistics" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listStatistics, getStatistics, delStatistics, addStatistics, updateStatistics } from '@/api/utilities/statistics';
import { StatisticsVO, StatisticsQuery, StatisticsForm } from '@/api/utilities/statistics/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { utilities_statistics_s_cucle } = toRefs<any>(proxy?.useDict('utilities_statistics_s_cucle'));
const statisticsList = ref<StatisticsVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const statisticsFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: StatisticsForm = {
  id: undefined,
  statisticsDate: undefined,
  consumptionCode: undefined,
  sCucle: undefined,
  consumptionWater: undefined,
  consumptionWire: undefined,
  consumptionCoal: undefined,
  consumptionGas: undefined,
  consumptionHeat: undefined,
  consumptionEc: undefined,
  consumptionRwater: undefined
};
const data = reactive<PageData<StatisticsForm, StatisticsQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    consumptionCode: undefined,
    params: {}
  },
  rules: {
    statisticsDate: [{ required: true, message: '汇总时间不能为空', trigger: 'blur' }],
    consumptionCode: [{ required: true, message: '汇总编号不能为空', trigger: 'blur' }],
    sCucle: [{ required: true, message: '周期不能为空', trigger: 'change' }],
    consumptionWater: [{ required: true, message: '耗水量/万立方米不能为空', trigger: 'blur' }],
    consumptionWire: [{ required: true, message: '耗电量/万千瓦时不能为空', trigger: 'blur' }],
    consumptionCoal: [{ required: true, message: '耗煤量/万吨不能为空', trigger: 'blur' }],
    consumptionGas: [{ required: true, message: '耗气量/万立方米不能为空', trigger: 'blur' }],
    consumptionHeat: [{ required: true, message: '耗热量/万吨不能为空', trigger: 'blur' }],
    consumptionEc: [{ required: true, message: '能耗(标煤)/ 万吨不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询公用工程汇总统计数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await listStatistics(queryParams.value);
  statisticsList.value = res.rows;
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
  statisticsFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: StatisticsVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加公用工程汇总统计数据';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: StatisticsVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getStatistics(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改公用工程汇总统计数据';
};
/** 提交按钮 */
const submitForm = () => {
  statisticsFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateStatistics(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addStatistics(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: StatisticsVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除公用工程汇总统计数据编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delStatistics(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'utilities/statistics/export',
    {
      ...queryParams.value
    },
    `公用工程汇总统计数据${new Date().getTime()}.xlsx`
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
<style scoped>
.w-full {
  width: 100%;
}
</style>