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
                <el-form-item label="所属部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="deptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择所属部门"
                    check-strictly
                    filterable
                    clearable
                  />
                </el-form-item>
                <el-form-item label="重大危险源" prop="dangerId">
                  <el-select v-model="queryParams.dangerId" placeholder="请选择重大危险源" clearable filterable>
                    <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="风险分析单元" prop="riskUnitId">
                  <el-select v-model="queryParams.riskUnitId" placeholder="请选择风险分析单元" clearable filterable>
                    <el-option v-for="item in searchRiskUnitOptions" :key="item.id" :label="item.riskUnitName" :value="item.id" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:riskUnitStop:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['prev:riskUnitStop:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['prev:riskUnitStop:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:riskUnitStop:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="riskUnitStopList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="所属部门" align="center" prop="deptName" width="150" show-overflow-tooltip />
            <el-table-column label="重大危险源" align="center" prop="hazardName" width="150" />
            <el-table-column label="风险分析单元" align="center" prop="riskUnitName" width="150" />
            <el-table-column label="停用/检维修开始时间" align="center" prop="stopStartTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.stopStartTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="停用/检维修结束时间" align="center" prop="stopEndTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.stopEndTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="停用/检维修原因" align="center" prop="stopReason" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="120" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['prev:riskUnitStop:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['prev:riskUnitStop:remove']"></el-button>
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
        <!-- 添加或修改停用/检修记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="riskUnitStopFormRef" :model="form" :rules="rules" label-width="160px">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择部门"
                check-strictly
                filterable
                clearable
                class="w-full"
              />
            </el-form-item>
            <el-form-item label="重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" placeholder="请选择重大危险源" clearable filterable class="w-full" @change="handleHazardChange">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="风险分析单元" prop="riskUnitId">
              <el-select v-model="form.riskUnitId" placeholder="请选择风险分析单元" clearable filterable class="w-full">
                <el-option v-for="item in riskUnitOptions" :key="item.id" :label="item.riskUnitName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-row>
              <el-col :span="12">
                <el-form-item label="停用/检维修开始时间" prop="stopStartTime">
                  <el-date-picker
                    v-model="form.stopStartTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择停用/检维修开始时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="停用/检维修结束时间" prop="stopEndTime">
                  <el-date-picker
                    v-model="form.stopEndTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择停用/检维修结束时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            <el-form-item label="停用/检维修原因" prop="stopReason">
              <el-input v-model="form.stopReason" type="textarea" :rows="5" placeholder="请输入内容" />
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
<script setup name="RiskUnitStop" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listRiskUnitStop, getRiskUnitStop, delRiskUnitStop, addRiskUnitStop, updateRiskUnitStop } from '@/api/prev/riskUnitStop';
import { RiskUnitStopVO, RiskUnitStopQuery, RiskUnitStopForm } from '@/api/prev/riskUnitStop/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { listAllRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitVO } from '@/api/prev/riskUnit/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import deptApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const riskUnitStopList = ref<RiskUnitStopVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const riskUnitStopFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const riskUnitOptions = ref<RiskUnitVO[]>([]); // 弹窗用的级联选项
const searchRiskUnitOptions = ref<RiskUnitVO[]>([]); // 搜索栏用的全量选项
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: RiskUnitStopForm = {
  id: undefined,
  dangerId: undefined,
  riskUnitId: undefined,
  stopStartTime: undefined,
  stopEndTime: undefined,
  stopReason: undefined,
  deptId: undefined
};
const data = reactive<PageData<RiskUnitStopForm, RiskUnitStopQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    dangerId: undefined,
    riskUnitId: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {
    dangerId: [{ required: true, message: '重大危险源不能为空', trigger: 'change' }],
    riskUnitId: [{ required: true, message: '风险分析单元不能为空', trigger: 'change' }],
    stopStartTime: [{ required: true, message: '停用/检维修开始时间不能为空', trigger: 'blur' }],
    stopEndTime: [{ required: true, message: '停用/检维修结束时间不能为空', trigger: 'blur' }],
    stopReason: [{ required: true, message: '停用/检维修原因不能为空', trigger: 'blur' }],
    deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询停用/检修记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRiskUnitStop(queryParams.value);
  riskUnitStopList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询部门树结构 */
const getDeptTree = async () => {
  const res = await deptApi.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data;
};
/** 重大危险源变更逻辑 (仅用于弹窗联动) */
const handleHazardChange = async (val: string, clearValue = true) => {
  if (clearValue) {
    form.value.riskUnitId = undefined;
  }
  riskUnitOptions.value = [];
  if (val) {
    const resObj = await listAllRiskObject();
    const targetObjectIds = resObj.data.filter((o) => o.dangerId === val).map((o) => o.id);
    if (targetObjectIds.length > 0) {
      const resUnit = await listAllRiskUnit();
      riskUnitOptions.value = resUnit.data.filter((u) => targetObjectIds.includes(u.riskObjectId));
    }
  }
};
/** 查询全量风险单元列表 (用于搜索栏) */
const getSearchRiskUnitList = async () => {
  const res = await listAllRiskUnit();
  searchRiskUnitOptions.value = res.data;
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) return false;
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  riskUnitStopFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: RiskUnitStopVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加停用/检维修记录';
  riskUnitOptions.value = []; // 级联逻辑起始位
};
/** 修改按钮操作 */
const handleUpdate = async (row?: RiskUnitStopVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getRiskUnitStop(_id);
  Object.assign(form.value, res.data);
  if (form.value.dangerId) {
    handleHazardChange(form.value.dangerId as any, false);
  }
  dialog.visible = true;
  dialog.title = '修改停用/检维修记录';
};
/** 提交按钮 */
const submitForm = () => {
  riskUnitStopFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateRiskUnitStop(form.value);
        } else {
          await addRiskUnitStop(form.value);
        }
        proxy?.$modal.msgSuccess('操作成功');
        dialog.visible = false;
        await getList();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: RiskUnitStopVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delRiskUnitStop(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/riskUnitStop/export',
    {
      ...queryParams.value
    },
    `停用/检维修记录信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getDeptTree();
  getDangerList();
  getSearchRiskUnitList();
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