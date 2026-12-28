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
                <el-form-item label="人员名称" prop="personnelName">
                  <el-input v-model="queryParams.personnelName" placeholder="请输入人员名称" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['enforcement:personnel:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['enforcement:personnel:edit']"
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
                  v-hasPermi="['enforcement:personnel:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['enforcement:personnel:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="personnelList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="人员名称" align="center" prop="personnelName" />
            <el-table-column label="性别" align="center" prop="gender">
              <template #default="scope">
                <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
              </template>
            </el-table-column>
            <el-table-column label="执法期限" align="center" prop="enforcementYears" show-overflow-tooltip>
              <template #default="scope">
                <span>{{ parseTime(scope.row.enforcementYears, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="所属单位" align="center" prop="affiliatedUnit" show-overflow-tooltip />
            <el-table-column label="上级机关" align="center" prop="superiorAuthority" show-overflow-tooltip />
            <el-table-column label="执法检查部门" align="center" prop="enforcementInspectionDept" show-overflow-tooltip />
            <el-table-column label="办公室电话" align="center" prop="officePhone" show-overflow-tooltip />
            <el-table-column label="联系方式" align="center" prop="contactInfo" show-overflow-tooltip />
            <el-table-column label="所辖案件名称" align="center" prop="jurisdictionCaseName" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['enforcement:personnel:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['enforcement:personnel:remove']"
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
        <!-- 添加或修改执法人员对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="600px" append-to-body>
          <el-form ref="personnelFormRef" :model="form" :rules="rules" label-width="120px">
            <el-form-item label="人员名称" prop="personnelName">
              <el-input v-model="form.personnelName" placeholder="请输入人员名称" />
            </el-form-item>
            <el-form-item label="性别" prop="gender">
              <el-radio-group v-model="form.gender">
                <el-radio v-for="dict in sys_user_sex" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="执法期限" prop="enforcementYears">
              <el-date-picker clearable v-model="form.enforcementYears" type="date" value-format="YYYY-MM-DD" placeholder="请选择执法期限">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="所属单位" prop="affiliatedUnit">
              <el-input v-model="form.affiliatedUnit" placeholder="请输入所属单位" />
            </el-form-item>
            <el-form-item label="上级机关" prop="superiorAuthority">
              <el-input v-model="form.superiorAuthority" placeholder="请输入上级机关" />
            </el-form-item>
            <el-form-item label="执法检查部门" prop="enforcementInspectionDept">
              <el-input v-model="form.enforcementInspectionDept" placeholder="请输入执法检查部门" />
            </el-form-item>
            <el-form-item label="办公室电话" prop="officePhone">
              <el-input v-model="form.officePhone" placeholder="请输入办公室电话" />
            </el-form-item>
            <el-form-item label="联系方式" prop="contactInfo">
              <el-input v-model="form.contactInfo" placeholder="请输入联系方式" />
            </el-form-item>
            <el-form-item label="所辖案件名称" prop="jurisdictionCaseName">
              <el-input v-model="form.jurisdictionCaseName" placeholder="请输入所辖案件名称" />
            </el-form-item>
            <el-form-item label="执法证件/附件" prop="attachment">
              <file-upload v-model="form.attachment" />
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
<script setup name="Personnel" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPersonnel, getPersonnel, delPersonnel, addPersonnel, updatePersonnel } from '@/api/enforcement/personnel';
import { PersonnelVO, PersonnelQuery, PersonnelForm } from '@/api/enforcement/personnel/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex'));
const personnelList = ref<PersonnelVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const personnelFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: PersonnelForm = {
  id: undefined,
  personnelName: undefined,
  gender: undefined,
  enforcementYears: undefined,
  affiliatedUnit: undefined,
  superiorAuthority: undefined,
  enforcementInspectionDept: undefined,
  officePhone: undefined,
  contactInfo: undefined,
  jurisdictionCaseName: undefined,
  attachment: undefined
};
const data = reactive<PageData<PersonnelForm, PersonnelQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    personnelName: undefined,
    params: {}
  },
  rules: {
    personnelName: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
    gender: [{ required: true, message: '性别不能为空', trigger: 'change' }],
    enforcementYears: [{ required: true, message: '执法期限不能为空', trigger: 'blur' }],
    affiliatedUnit: [{ required: true, message: '所属单位不能为空', trigger: 'blur' }],
    superiorAuthority: [{ required: true, message: '上级机关不能为空', trigger: 'blur' }],
    enforcementInspectionDept: [{ required: true, message: '执法检查部门不能为空', trigger: 'blur' }],
    officePhone: [
      { required: true, message: '办公室电话不能为空', trigger: 'blur' },
      { pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }
    ],
    contactInfo: [
      { required: true, message: '联系方式不能为空', trigger: 'blur' },
      { pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }
    ],
    jurisdictionCaseName: [{ required: true, message: '所辖案件名称不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询执法人员列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPersonnel(queryParams.value);
  personnelList.value = res.rows;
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
  personnelFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: PersonnelVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加执法人员';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: PersonnelVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getPersonnel(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改执法人员';
};
/** 提交按钮 */
const submitForm = () => {
  personnelFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updatePersonnel(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addPersonnel(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: PersonnelVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除执法人员编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPersonnel(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'enforcement/personnel/export',
    {
      ...queryParams.value
    },
    `执法人员${new Date().getTime()}.xlsx`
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