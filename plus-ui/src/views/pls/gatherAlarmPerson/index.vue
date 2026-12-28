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
                <el-form-item label="聚集报警ID" prop="gatherAlarmId">
                  <el-input v-model="queryParams.gatherAlarmId" placeholder="请输入聚集报警ID" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="人员类型1=企业人员2=承包商3=访客" prop="personType">
                  <el-select v-model="queryParams.personType" placeholder="请选择人员类型1=企业人员2=承包商3=访客" clearable>
                    <el-option v-for="dict in pls_gather_alarm_person_person_type" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['pls:gatherAlarmPerson:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['pls:gatherAlarmPerson:edit']"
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
                  v-hasPermi="['pls:gatherAlarmPerson:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['pls:gatherAlarmPerson:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="gatherAlarmPersonList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="" align="center" prop="id" v-if="true" />
            <el-table-column label="人员ID" align="center" prop="personId" />
            <el-table-column label="聚集报警ID" align="center" prop="gatherAlarmId" />
            <el-table-column label="人员名称" align="center" prop="personName" />
            <el-table-column label="人员类型1=企业人员2=承包商3=访客" align="center" prop="personType">
              <template #default="scope">
                <dict-tag :options="pls_gather_alarm_person_person_type" :value="scope.row.personType" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['pls:gatherAlarmPerson:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['pls:gatherAlarmPerson:remove']"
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
        <!-- 添加或修改聚集报警人员对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="gatherAlarmPersonFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="人员ID" prop="personId">
              <el-input v-model="form.personId" placeholder="请输入人员ID" />
            </el-form-item>
            <el-form-item label="聚集报警ID" prop="gatherAlarmId">
              <el-input v-model="form.gatherAlarmId" placeholder="请输入聚集报警ID" />
            </el-form-item>
            <el-form-item label="人员名称" prop="personName">
              <el-input v-model="form.personName" placeholder="请输入人员名称" />
            </el-form-item>
            <el-form-item label="人员类型1=企业人员2=承包商3=访客" prop="personType">
              <el-select v-model="form.personType" placeholder="请选择人员类型1=企业人员2=承包商3=访客">
                <el-option
                  v-for="dict in pls_gather_alarm_person_person_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="坐标点" prop="geo">
              <el-input v-model="form.geo" type="textarea" placeholder="请输入内容" limitType="point" />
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
<script setup name="GatherAlarmPerson" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listGatherAlarmPerson,
  getGatherAlarmPerson,
  delGatherAlarmPerson,
  addGatherAlarmPerson,
  updateGatherAlarmPerson
} from '@/api/pls/gatherAlarmPerson';
import { GatherAlarmPersonVO, GatherAlarmPersonQuery, GatherAlarmPersonForm } from '@/api/pls/gatherAlarmPerson/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_gather_alarm_person_person_type } = toRefs<any>(proxy?.useDict('pls_gather_alarm_person_person_type'));
const gatherAlarmPersonList = ref<GatherAlarmPersonVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const gatherAlarmPersonFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: GatherAlarmPersonForm = {
  id: undefined,
  personId: undefined,
  gatherAlarmId: undefined,
  personName: undefined,
  personType: undefined,
  geo: undefined
};
const data = reactive<PageData<GatherAlarmPersonForm, GatherAlarmPersonQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    gatherAlarmId: undefined,
    personType: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '不能为空', trigger: 'blur' }],
    personId: [{ required: true, message: '人员ID不能为空', trigger: 'blur' }],
    gatherAlarmId: [{ required: true, message: '聚集报警ID不能为空', trigger: 'blur' }],
    personName: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
    personType: [{ required: true, message: '人员类型1=企业人员2=承包商3=访客不能为空', trigger: 'change' }],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询聚集报警人员列表 */
const getList = async () => {
  loading.value = true;
  const res = await listGatherAlarmPerson(queryParams.value);
  gatherAlarmPersonList.value = res.rows;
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
  gatherAlarmPersonFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: GatherAlarmPersonVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加聚集报警人员';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: GatherAlarmPersonVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getGatherAlarmPerson(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改聚集报警人员';
};
/** 提交按钮 */
const submitForm = () => {
  gatherAlarmPersonFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateGatherAlarmPerson(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addGatherAlarmPerson(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: GatherAlarmPersonVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除聚集报警人员编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delGatherAlarmPerson(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'pls/gatherAlarmPerson/export',
    {
      ...queryParams.value
    },
    `gatherAlarmPerson_${new Date().getTime()}.xlsx`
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