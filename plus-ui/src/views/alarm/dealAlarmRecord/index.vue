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
                <el-form-item label="处理类型1:传感器报警2:视频报警" prop="alarmType">
                  <el-select v-model="queryParams.alarmType" placeholder="请选择处理类型1:传感器报警2:视频报警" clearable>
                    <el-option v-for="dict in alarm_deal_alarm_record_alarm_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="报警ID" prop="alarmId">
                  <el-input v-model="queryParams.alarmId" placeholder="请输入报警ID" clearable @keyup.enter="handleQuery" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['alarm:dealAlarmRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['alarm:dealAlarmRecord:edit']"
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
                  v-hasPermi="['alarm:dealAlarmRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['alarm:dealAlarmRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dealAlarmRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="" align="center" prop="id" v-if="true" />
            <el-table-column label="处理类型1:传感器报警2:视频报警" align="center" prop="alarmType">
              <template #default="scope">
                <dict-tag :options="alarm_deal_alarm_record_alarm_type" :value="scope.row.alarmType" />
              </template>
            </el-table-column>
            <el-table-column label="报警ID" align="center" prop="alarmId" />
            <el-table-column label="处理人" align="center" prop="dealPerson" />
            <el-table-column label="处理人电话" align="center" prop="dealTel" />
            <el-table-column label="处理意见" align="center" prop="dealOption" />
            <el-table-column label="处理时间" align="center" prop="dealTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.dealTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column
              label="处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警"
              align="center"
              prop="dealResult"
            >
              <template #default="scope">
                <dict-tag :options="alarm_deal_alarm_record_deal_result" :value="scope.row.dealResult" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['alarm:dealAlarmRecord:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['alarm:dealAlarmRecord:remove']"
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
        <!-- 添加或修改报警处理记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="dealAlarmRecordFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="处理类型1:传感器报警2:视频报警" prop="alarmType">
              <el-select v-model="form.alarmType" placeholder="请选择处理类型1:传感器报警2:视频报警">
                <el-option
                  v-for="dict in alarm_deal_alarm_record_alarm_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="报警ID" prop="alarmId">
              <el-input v-model="form.alarmId" placeholder="请输入报警ID" />
            </el-form-item>
            <el-form-item label="处理人" prop="dealPerson">
              <el-input v-model="form.dealPerson" placeholder="请输入处理人" />
            </el-form-item>
            <el-form-item label="处理人电话" prop="dealTel">
              <el-input v-model="form.dealTel" placeholder="请输入处理人电话" />
            </el-form-item>
            <el-form-item label="处理意见" prop="dealOption">
              <el-input v-model="form.dealOption" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="处理时间" prop="dealTime">
              <el-date-picker clearable v-model="form.dealTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择处理时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="现场图片" prop="dealSituation">
              <image-upload v-model="form.dealSituation" />
            </el-form-item>
            <el-form-item
              label="处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警"
              prop="dealResult"
            >
              <el-select
                v-model="form.dealResult"
                placeholder="请选择处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警"
              >
                <el-option
                  v-for="dict in alarm_deal_alarm_record_deal_result"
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
<script setup name="DealAlarmRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDealAlarmRecord, getDealAlarmRecord, delDealAlarmRecord, addDealAlarmRecord, updateDealAlarmRecord } from '@/api/alarm/dealAlarmRecord';
import { DealAlarmRecordVO, DealAlarmRecordQuery, DealAlarmRecordForm } from '@/api/alarm/dealAlarmRecord/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { alarm_deal_alarm_record_deal_result, alarm_deal_alarm_record_alarm_type } = toRefs<any>(
  proxy?.useDict('alarm_deal_alarm_record_deal_result', 'alarm_deal_alarm_record_alarm_type')
);
const dealAlarmRecordList = ref<DealAlarmRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const dealAlarmRecordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: DealAlarmRecordForm = {
  id: undefined,
  alarmType: undefined,
  alarmId: undefined,
  dealPerson: undefined,
  dealTel: undefined,
  dealOption: undefined,
  dealTime: undefined,
  dealSituation: undefined,
  dealResult: undefined
};
const data = reactive<PageData<DealAlarmRecordForm, DealAlarmRecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    alarmType: undefined,
    alarmId: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '不能为空', trigger: 'blur' }],
    alarmType: [{ required: true, message: '处理类型1:传感器报警2:视频报警不能为空', trigger: 'change' }],
    alarmId: [{ required: true, message: '报警ID不能为空', trigger: 'blur' }],
    dealPerson: [{ required: true, message: '处理人不能为空', trigger: 'blur' }],
    dealTel: [{ required: true, message: '处理人电话不能为空', trigger: 'blur' }],
    dealOption: [{ required: true, message: '处理意见不能为空', trigger: 'blur' }],
    dealTime: [{ required: true, message: '处理时间不能为空', trigger: 'blur' }],
    dealResult: [
      {
        required: true,
        message:
          '处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警不能为空',
        trigger: 'change'
      }
    ]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询报警处理记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDealAlarmRecord(queryParams.value);
  dealAlarmRecordList.value = res.rows;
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
  dealAlarmRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: DealAlarmRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加报警处理记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: DealAlarmRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getDealAlarmRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改报警处理记录';
};
/** 提交按钮 */
const submitForm = () => {
  dealAlarmRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateDealAlarmRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addDealAlarmRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: DealAlarmRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除报警处理记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDealAlarmRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'alarm/dealAlarmRecord/export',
    {
      ...queryParams.value
    },
    `dealAlarmRecord_${new Date().getTime()}.xlsx`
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