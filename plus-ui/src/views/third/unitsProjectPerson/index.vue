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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="120">
                <el-form-item label="第三方单位" prop="thirdUnitId">
                  <el-select v-model="queryParams.thirdUnitId" placeholder="请选择单位" clearable filterable>
                    <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="第三方单位项目" prop="thirdUnitProjectId">
                  <el-select v-model="queryParams.thirdUnitProjectId" placeholder="请选择项目" clearable filterable>
                    <el-option v-for="item in queryProjectOptions" :key="item.id" :label="item.projectName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="第三方单位人员" prop="thirdUnitPersonId">
                  <el-select v-model="queryParams.thirdUnitPersonId" placeholder="请选择人员" clearable filterable>
                    <el-option v-for="item in queryPersonOptions" :key="item.id" :label="item.personName" :value="item.id" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['third:unitsProjectPerson:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['third:unitsProjectPerson:edit']"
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
                  v-hasPermi="['third:unitsProjectPerson:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['third:unitsProjectPerson:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="unitsProjectPersonList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="第三方单位" align="center" prop="thirdUnitName" show-overflow-tooltip />
            <el-table-column label="第三方单位项目" align="center" prop="thirdUnitProjectName" show-overflow-tooltip />
            <el-table-column label="第三方单位人员" align="center" prop="thirdUnitPersonName" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['third:unitsProjectPerson:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['third:unitsProjectPerson:remove']"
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
        <!-- 添加或修改第三方单位项目人员对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="unitsProjectPersonFormRef" :model="form" :rules="rules" label-width="140px">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" placeholder="请选择单位" class="w-full" filterable @change="handleFormUnitChange">
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="第三方单位项目" prop="thirdUnitProjectId">
              <el-select v-model="form.thirdUnitProjectId" placeholder="请选择项目" class="w-full" filterable>
                <el-option v-for="item in formProjectOptions" :key="item.id" :label="item.projectName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="第三方单位人员" prop="thirdUnitPersonId">
              <el-select v-model="form.thirdUnitPersonId" placeholder="请选择人员" class="w-full" filterable>
                <el-option v-for="item in formPersonOptions" :key="item.id" :label="item.personName" :value="item.id" />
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
<script setup name="UnitsProjectPerson" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listUnitsProjectPerson,
  getUnitsProjectPerson,
  delUnitsProjectPerson,
  addUnitsProjectPerson,
  updateUnitsProjectPerson
} from '@/api/third/unitsProjectPerson';
import { UnitsProjectPersonVO, UnitsProjectPersonQuery, UnitsProjectPersonForm } from '@/api/third/unitsProjectPerson/types';
import { listAllUnits } from '@/api/third/units';
import { listAllUnitsProjectInfo } from '@/api/third/unitsProjectInfo';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const unitsProjectPersonList = ref<UnitsProjectPersonVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const unitOptions = ref<any[]>([]);
const queryProjectOptions = ref<any[]>([]);
const queryPersonOptions = ref<any[]>([]);
const formProjectOptions = ref<any[]>([]);
const formPersonOptions = ref<any[]>([]);
const queryFormRef = ref<ElFormInstance>();
const unitsProjectPersonFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: UnitsProjectPersonForm = {
  id: undefined,
  thirdUnitId: undefined,
  thirdUnitProjectId: undefined,
  thirdUnitPersonId: undefined
};
const data = reactive<PageData<UnitsProjectPersonForm, UnitsProjectPersonQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    thirdUnitId: undefined,
    thirdUnitProjectId: undefined,
    thirdUnitPersonId: undefined,
    params: {}
  },
  rules: {
    thirdUnitId: [{ required: true, message: '第三方单位不能为空', trigger: 'change' }],
    thirdUnitProjectId: [{ required: true, message: '第三方单位项目不能为空', trigger: 'change' }],
    thirdUnitPersonId: [{ required: true, message: '第三方单位人员不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询第三方单位项目人员列表 */
const getList = async () => {
  loading.value = true;
  const res = await listUnitsProjectPerson(queryParams.value);
  unitsProjectPersonList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询单位选项 */
const getUnitOptions = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 查询项目选项 */
const getProjectOptions = async (unitId?: string | number) => {
  const res = await listAllUnitsProjectInfo({ thirdUnitId: unitId } as any);
  return res.data || [];
};
/** 查询人员选项 */
const getPersonOptions = async (unitId?: string | number) => {
  const res = await listAllUnitsPerson({ thirdUnitsId: unitId } as any);
  return res.data || [];
};
/** 表单内单位变动 */
const handleFormUnitChange = async (val: any, clear = true) => {
  if (clear) {
    form.value.thirdUnitProjectId = undefined;
    form.value.thirdUnitPersonId = undefined;
  }
  if (val) {
    formProjectOptions.value = await getProjectOptions(val);
    formPersonOptions.value = await getPersonOptions(val);
  } else {
    formProjectOptions.value = [];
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
  unitsProjectPersonFormRef.value?.resetFields();
  formProjectOptions.value = [];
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
const handleSelectionChange = (selection: UnitsProjectPersonVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加第三方单位项目人员';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: UnitsProjectPersonVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getUnitsProjectPerson(_id);
  Object.assign(form.value, res.data);
  if (form.value.thirdUnitId) {
    await handleFormUnitChange(form.value.thirdUnitId, false);
  }
  dialog.visible = true;
  dialog.title = '修改第三方单位项目人员';
};
/** 提交按钮 */
const submitForm = () => {
  unitsProjectPersonFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateUnitsProjectPerson(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addUnitsProjectPerson(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: UnitsProjectPersonVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除第三方单位项目人员编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delUnitsProjectPerson(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'third/unitsProjectPerson/export',
    {
      ...queryParams.value
    },
    `第三方单位项目人员信息${new Date().getTime()}.xlsx`
  );
};
onMounted(async () => {
  getList();
  getUnitOptions();
  queryProjectOptions.value = await getProjectOptions();
  queryPersonOptions.value = await getPersonOptions();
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