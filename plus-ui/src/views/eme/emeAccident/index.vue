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
                <el-form-item label="事故名称" prop="accidentName">
                  <el-input v-model="queryParams.accidentName" placeholder="请输入事故名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="事故等级" prop="accidentLevel">
                  <el-select v-model="queryParams.accidentLevel" placeholder="请选择事故等级" clearable>
                    <el-option v-for="dict in eme_eme_accident_accident_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="事故类型" prop="accidentType">
                  <el-select v-model="queryParams.accidentType" placeholder="请选择事故类型" clearable>
                    <el-option v-for="dict in base_company_accident_type_of_accident" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="处置状态" prop="dispositionStatus">
                  <el-select v-model="queryParams.dispositionStatus" placeholder="请选择处置状态" clearable>
                    <el-option v-for="dict in eme_eme_accident_disposition_status" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="事故状态" prop="accidentStatus">
                  <el-select v-model="queryParams.accidentStatus" placeholder="请选择事故状态" clearable>
                    <el-option v-for="dict in eme_eme_accident_accident_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeAccident:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['eme:emeAccident:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="success"
                  plain
                  icon="Edit"
                  :disabled="single"
                  @click="handleUpdate(undefined, true)"
                  v-hasPermi="['eme:emeAccident:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['eme:emeAccident:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeAccident:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeAccidentList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="事故名称" align="center" prop="accidentName" />
            <el-table-column label="事故发生时间" align="center" prop="accidentTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.accidentTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="事故等级" align="center" prop="accidentLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_accident_accident_level" :value="scope.row.accidentLevel" />
              </template>
            </el-table-column>
            <el-table-column label="事故装置" align="center" prop="accidentDevice" show-overflow-tooltip />
            <el-table-column label="事故类型" align="center" prop="accidentType" show-overflow-tooltip>
              <template #default="scope">
                <dict-tag :options="base_company_accident_type_of_accident" :value="scope.row.accidentType" />
              </template>
            </el-table-column>
            <el-table-column label="事故发生地点" align="center" prop="accidentLocation" show-overflow-tooltip />
            <el-table-column label="处置状态" align="center" prop="dispositionStatus">
              <template #default="scope">
                <dict-tag :options="eme_eme_accident_disposition_status" :value="scope.row.dispositionStatus" />
              </template>
            </el-table-column>
            <el-table-column label="事故状态" align="center" prop="accidentStatus">
              <template #default="scope">
                <dict-tag :options="eme_eme_accident_accident_status" :value="scope.row.accidentStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="180" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['eme:emeAccident:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip v-if="scope.row.accidentStatus === 1" content="启动救援" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="VideoPlay"
                    @click="handleAccidentStatus(scope.row, true)"
                    v-hasPermi="['eme:emeAccident:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip v-if="scope.row.accidentStatus === 2" content="续报" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="VideoPlay"
                    @click="handleAccidentStatusAgain(scope.row)"
                    v-hasPermi="['eme:emeAccident:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip v-if="scope.row.accidentStatus === 2" content="救援结束" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="VideoPause"
                    @click="handleAccidentStatus(scope.row, false)"
                    v-hasPermi="['eme:emeAccident:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['eme:emeAccident:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['eme:emeAccident:remove']"></el-button>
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
        <!-- 事故续报弹窗 -->
        <el-dialog :title="resubmitDialog.title" v-model="resubmitDialog.visible" width="800px" append-to-body>
          <el-form ref="resubmitFormRef" :model="resubmitForm" :rules="resubmitRules" label-width="120px">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="事故现场图片" prop="accidentPic">
                  <image-upload v-model="resubmitForm.accidentPic" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="事故最新情况" prop="accidentLastSituation">
                  <el-input
                    v-model="resubmitForm.accidentLastSituation"
                    type="textarea"
                    maxlength="500"
                    show-word-limit
                    :rows="3"
                    placeholder="请输入内容"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="死亡人数" prop="deathToll">
                  <el-input-number
                    v-model="resubmitForm.deathToll"
                    class="w-full"
                    :controls="false"
                    :precision="0"
                    align="left"
                    placeholder="请输入死亡人数"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="重伤人数" prop="seriouslyInjuredNumber">
                  <el-input-number
                    v-model="resubmitForm.seriouslyInjuredNumber"
                    class="w-full"
                    :controls="false"
                    :precision="0"
                    align="left"
                    placeholder="请输入重伤人数"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="轻伤人数" prop="minorInjuriesNumber">
                  <el-input-number
                    v-model="resubmitForm.minorInjuriesNumber"
                    class="w-full"
                    :controls="false"
                    :precision="0"
                    align="left"
                    placeholder="请输入轻伤人数"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="失踪人数" prop="missingNumber">
                  <el-input-number
                    v-model="resubmitForm.missingNumber"
                    class="w-full"
                    :controls="false"
                    :precision="0"
                    align="left"
                    placeholder="请输入失踪人数"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="受困人数" prop="trappedNumber">
                  <el-input-number
                    v-model="resubmitForm.trappedNumber"
                    class="w-full"
                    :controls="false"
                    :precision="0"
                    align="left"
                    placeholder="请输入受困人数"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="影响半径(米)" prop="radiusInfluence">
                  <el-input-number
                    v-model="resubmitForm.radiusInfluence"
                    class="w-full"
                    :controls="false"
                    :precision="2"
                    align="left"
                    placeholder="请输入影响半径(米)"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="经济损失(万元)" prop="lossEconomic">
                  <el-input-number
                    v-model="resubmitForm.lossEconomic"
                    class="w-full"
                    :controls="false"
                    :precision="2"
                    align="left"
                    placeholder="请输入经济损失(万元)"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="损失程度描述" prop="lossDegreeDesc">
                  <el-input
                    v-model="resubmitForm.lossDegreeDesc"
                    type="textarea"
                    :rows="3"
                    maxlength="2000"
                    show-word-limit
                    placeholder="请输入内容"
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button :loading="resubmitButtonLoading" type="primary" @click="submitResubmitForm">确 定</el-button>
              <el-button @click="resubmitDialog.visible = false">取 消</el-button>
            </div>
          </template>
        </el-dialog>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="EmeAccident" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listEmeAccident, delEmeAccident, updateStatus } from '@/api/eme/emeAccident';
import { EmeAccidentVO, EmeAccidentQuery } from '@/api/eme/emeAccident/types';
import { addEmeAccidenttResubmit } from '@/api/eme/emeAccidenttResubmit';
import { EmeAccidenttResubmitForm } from '@/api/eme/emeAccidenttResubmit/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  eme_eme_accident_accident_level,
  eme_eme_accident_accident_status,
  eme_eme_accident_disposition_status,
  base_company_accident_type_of_accident
} = toRefs<any>(
  proxy?.useDict(
    'eme_eme_accident_accident_level',
    'eme_eme_accident_accident_status',
    'eme_eme_accident_disposition_status',
    'base_company_accident_type_of_accident'
  )
);
const router = useRouter();
const emeAccidentList = ref<EmeAccidentVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<EmeAccidentQuery>({
  pageNum: 1,
  pageSize: 10,
  accidentName: undefined,
  accidentLevel: undefined,
  accidentType: undefined,
  dispositionStatus: undefined,
  accidentStatus: undefined
});
// 事故续报相关变量
const resubmitFormRef = ref<ElFormInstance>();
const resubmitButtonLoading = ref(false);
const resubmitDialog = reactive<DialogOption>({
  visible: false,
  title: '添加事故续报记录'
});
const initResubmitFormData: EmeAccidenttResubmitForm = {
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
const resubmitForm = ref<any>({ ...initResubmitFormData });
const resubmitRules = reactive({
  accidentPic: [{ required: true, message: '事故现场图片不能为空', trigger: 'blur' }],
  accidentLastSituation: [{ required: true, message: '事故最新情况不能为空', trigger: 'blur' }]
});
/** 查询事故事件信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeAccident(queryParams);
  emeAccidentList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj) {
    const hasValue = 'value' in queryParamsObj;
    const currentTenantId = hasValue ? queryParamsObj.value.tenantId : queryParamsObj.tenantId;
    if (!showCompanyTree.value || !currentTenantId) {
      if (hasValue) {
        queryParamsObj.value.tenantId = undefined;
      } else {
        queryParamsObj.tenantId = undefined;
      }
    }
  }
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: EmeAccidentVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/eme/emePlan/emeAccident/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: EmeAccidentVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/eme/emePlan/emeAccident/${_id}?edit=${isEditMode}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeAccidentVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除事故事件信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeAccident(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeAccident/export',
    {
      ...queryParams
    },
    `事故事件信息${new Date().getTime()}.xlsx`
  );
};
const handleAccidentStatus = async (row?: EmeAccidentVO, isStart?: boolean) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm(`是否确认${isStart ? '启动救援' : '救援结束'}`).finally(() => (loading.value = false));
  await updateStatus({ id: _ids, accidentStatus: isStart ? 2 : 3 } as any);
  proxy?.$modal.msgSuccess(`${isStart ? '启动救援' : '救援结束'}成功`);
  await getList();
};
const handleAccidentStatusAgain = (row: EmeAccidentVO) => {
  resubmitForm.value = { ...initResubmitFormData };
  resubmitForm.value.accidentId = row.id;
  resubmitDialog.visible = true;
};
/** 提交续报表单 */
const submitResubmitForm = () => {
  resubmitFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      resubmitButtonLoading.value = true;
      try {
        await addEmeAccidenttResubmit(resubmitForm.value);
        proxy?.$modal.msgSuccess('续报成功');
        resubmitDialog.visible = false;
        await getList();
      } finally {
        resubmitButtonLoading.value = false;
      }
    }
  });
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
  if (queryParamsObj) {
    if ('value' in queryParamsObj) {
      queryParamsObj.value.tenantId = tenantId;
    } else {
      queryParamsObj.tenantId = tenantId;
    }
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
.mt-6 {
  margin-top: 1.5rem;
}
</style>