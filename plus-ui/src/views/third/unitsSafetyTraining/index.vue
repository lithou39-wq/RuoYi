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
                <el-form-item label="第三方单位" prop="thirdUnitId">
                  <el-select v-model="queryParams.thirdUnitId" placeholder="请选择单位" clearable filterable>
                    <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="培训类型" prop="trainType">
                  <el-select v-model="queryParams.trainType" placeholder="请选择培训类型" clearable>
                    <el-option v-for="dict in third_units_safety_training_train_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="是否合格" prop="whetherValid">
                  <el-select v-model="queryParams.whetherValid" placeholder="请选择是否合格" clearable>
                    <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['third:unitsSafetyTraining:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['third:unitsSafetyTraining:edit']"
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
                  v-hasPermi="['third:unitsSafetyTraining:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['third:unitsSafetyTraining:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="unitsSafetyTrainingList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="false" />
            <el-table-column label="第三方单位" align="center" prop="thirdUnitName" show-overflow-tooltip />
            <el-table-column label="第三方人员" align="center" prop="thirdPersonName" show-overflow-tooltip />
            <el-table-column label="培训类型" align="center" prop="trainType">
              <template #default="scope">
                <dict-tag :options="third_units_safety_training_train_type" :value="scope.row.trainType" />
              </template>
            </el-table-column>
            <el-table-column label="培训名称" align="center" prop="trainName" />
            <el-table-column label="是否合格" align="center" prop="whetherValid">
              <template #default="scope">
                <dict-tag :options="bus_yes_no" :value="scope.row.whetherValid" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['third:unitsSafetyTraining:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['third:unitsSafetyTraining:remove']"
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
        <!-- 添加或修改第三方单位安全教育培训记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="unitsSafetyTrainingFormRef" :model="form" :rules="rules" label-width="120px">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" placeholder="请选择单位" class="w-full" filterable @change="handleFormUnitChange">
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="第三方人员" prop="thirdPersonId">
              <el-select v-model="form.thirdPersonId" placeholder="请选择人员" class="w-full" filterable>
                <el-option v-for="item in formPersonOptions" :key="item.id" :label="item.personName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="培训类型" prop="trainType">
              <el-select v-model="form.trainType" placeholder="请选择培训类型">
                <el-option
                  v-for="dict in third_units_safety_training_train_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="培训名称" prop="trainName">
              <el-input v-model="form.trainName" placeholder="请输入培训名称" />
            </el-form-item>
            <el-form-item label="培训内容" prop="trainContent">
              <el-input v-model="form.trainContent" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="培训时间" prop="trainTimed">
              <el-date-picker clearable v-model="form.trainTimed" type="date" value-format="YYYY-MM-DD" placeholder="请选择培训时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="培训成绩" prop="trainScore">
              <el-input-number v-model="form.trainScore" placeholder="请输入培训成绩" :controls="false" :precision="0" class="w-full" align="left" />
            </el-form-item>
            <el-form-item label="是否合格" prop="whetherValid">
              <el-radio-group v-model="form.whetherValid">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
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
<script setup name="UnitsSafetyTraining" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listUnitsSafetyTraining,
  getUnitsSafetyTraining,
  delUnitsSafetyTraining,
  addUnitsSafetyTraining,
  updateUnitsSafetyTraining
} from '@/api/third/unitsSafetyTraining';
import { UnitsSafetyTrainingVO, UnitsSafetyTrainingQuery, UnitsSafetyTrainingForm } from '@/api/third/unitsSafetyTraining/types';
import { listAllUnits } from '@/api/third/units';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_safety_training_train_type, bus_yes_no } = toRefs<any>(proxy?.useDict('third_units_safety_training_train_type', 'bus_yes_no'));
const unitsSafetyTrainingList = ref<UnitsSafetyTrainingVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const unitOptions = ref<any[]>([]);
const formPersonOptions = ref<any[]>([]);
const queryFormRef = ref<ElFormInstance>();
const unitsSafetyTrainingFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: UnitsSafetyTrainingForm = {
  id: undefined,
  thirdUnitId: undefined,
  thirdPersonId: undefined,
  trainType: undefined,
  trainName: undefined,
  trainContent: undefined,
  trainTimed: undefined,
  trainScore: undefined,
  whetherValid: undefined
};
const data = reactive<PageData<UnitsSafetyTrainingForm, UnitsSafetyTrainingQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    thirdUnitId: undefined,
    trainType: undefined,
    whetherValid: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }],
    thirdUnitId: [{ required: true, message: '第三方单位不能为空', trigger: 'blur' }],
    thirdPersonId: [{ required: true, message: '第三方人员不能为空', trigger: 'blur' }],
    trainType: [{ required: true, message: '培训类型不能为空', trigger: 'change' }],
    trainName: [{ required: true, message: '培训名称不能为空', trigger: 'blur' }],
    trainTimed: [{ required: true, message: '培训时间不能为空', trigger: 'blur' }],
    trainScore: [{ required: true, message: '培训成绩不能为空', trigger: 'blur' }],
    whetherValid: [{ required: true, message: '是否合格不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询第三方单位安全教育培训记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listUnitsSafetyTraining(queryParams.value);
  unitsSafetyTrainingList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询单位选项 */
const getUnitOptions = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 查询人员选项 */
const getPersonOptions = async (unitId?: string | number) => {
  const res = await listAllUnitsPerson({ thirdUnitsId: unitId } as any);
  return res.data || [];
};
/** 表单内单位变动 */
const handleFormUnitChange = async (val: any, clear = true) => {
  if (clear) {
    form.value.thirdPersonId = undefined;
  }
  if (val) {
    formPersonOptions.value = await getPersonOptions(val);
  } else {
    formPersonOptions.value = [];
  }
};
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  unitsSafetyTrainingFormRef.value?.resetFields();
  formPersonOptions.value = [];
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
const handleSelectionChange = (selection: UnitsSafetyTrainingVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加第三方单位安全教育培训记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: UnitsSafetyTrainingVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getUnitsSafetyTraining(_id);
  Object.assign(form.value, res.data);
  if (form.value.thirdUnitId) {
    await handleFormUnitChange(form.value.thirdUnitId, false);
  }
  dialog.visible = true;
  dialog.title = '修改第三方单位安全教育培训记录';
};
/** 提交按钮 */
const submitForm = () => {
  unitsSafetyTrainingFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateUnitsSafetyTraining(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addUnitsSafetyTraining(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: UnitsSafetyTrainingVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除第三方单位安全教育培训记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delUnitsSafetyTraining(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'third/unitsSafetyTraining/export',
    {
      ...queryParams.value
    },
    `第三方单位安全教育培训记录信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getUnitOptions();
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