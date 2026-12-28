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
                <el-form-item label="卡口名称" prop="barriergateName">
                  <el-input v-model="queryParams.barriergateName" placeholder="请输入卡口名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="车辆名称" prop="carNo">
                  <el-input v-model="queryParams.carNo" placeholder="请输入车辆名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="车辆类型" prop="carType">
                  <el-select v-model="queryParams.carType" placeholder="请选择车辆类型" clearable>
                    <el-option v-for="dict in close_car_access_record_car_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="进出类型" prop="inOrOut">
                  <el-select v-model="queryParams.inOrOut" placeholder="请选择进出类型" clearable>
                    <el-option v-for="dict in close_car_access_record_in_or_out" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['close:carAccessRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['close:carAccessRecord:edit']"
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
                  v-hasPermi="['close:carAccessRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['close:carAccessRecord:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="carAccessRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="卡口名称" align="center" prop="barriergateName" />
            <el-table-column label="车辆名称" align="center" prop="carNo" />
            <el-table-column label="车辆类型" align="center" prop="carType">
              <template #default="scope">
                <dict-tag :options="close_car_access_record_car_type" :value="scope.row.carType" />
              </template>
            </el-table-column>
            <el-table-column label="车辆颜色" align="center" prop="carColor" />
            <el-table-column label="进出类型" align="center" prop="inOrOut">
              <template #default="scope">
                <dict-tag :options="close_car_access_record_in_or_out" :value="scope.row.inOrOut" />
              </template>
            </el-table-column>
            <el-table-column label="进出时间" align="center" prop="time" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.time) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['close:carAccessRecord:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['close:carAccessRecord:remove']"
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
        <!-- 添加或修改车辆通行记录对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="carAccessRecordFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="卡口名称" prop="barriergateName">
              <el-input v-model="form.barriergateName" placeholder="请输入卡口名称" />
            </el-form-item>
            <el-form-item label="车辆名称" prop="carNo">
              <el-input v-model="form.carNo" placeholder="请输入车辆名称" />
            </el-form-item>
            <el-form-item label="车辆类型" prop="carType">
              <el-select v-model="form.carType" placeholder="请选择车辆类型">
                <el-option
                  v-for="dict in close_car_access_record_car_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="车辆颜色" prop="carColor">
              <el-input v-model="form.carColor" placeholder="请输入车辆颜色" />
            </el-form-item>
            <el-form-item label="进出类型" prop="inOrOut">
              <el-select v-model="form.inOrOut" placeholder="请选择进出类型">
                <el-option
                  v-for="dict in close_car_access_record_in_or_out"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                ></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="进出时间" prop="time">
              <el-date-picker clearable v-model="form.time" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择进出时间">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="进出图片" prop="pic">
              <image-upload v-model="form.pic" />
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
<script setup name="CarAccessRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listCarAccessRecord, getCarAccessRecord, delCarAccessRecord, addCarAccessRecord, updateCarAccessRecord } from '@/api/close/carAccessRecord';
import { CarAccessRecordVO, CarAccessRecordQuery, CarAccessRecordForm } from '@/api/close/carAccessRecord/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { close_car_access_record_car_type, close_car_access_record_in_or_out } = toRefs<any>(
  proxy?.useDict('close_car_access_record_car_type', 'close_car_access_record_in_or_out')
);
const carAccessRecordList = ref<CarAccessRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const carAccessRecordFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: CarAccessRecordForm = {
  id: undefined,
  barriergateName: undefined,
  carNo: undefined,
  carType: undefined,
  carColor: undefined,
  inOrOut: undefined,
  time: undefined,
  pic: undefined
};
const data = reactive<PageData<CarAccessRecordForm, CarAccessRecordQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    barriergateName: undefined,
    carNo: undefined,
    carType: undefined,
    inOrOut: undefined,
    params: {}
  },
  rules: {
    barriergateName: [{ required: true, message: '卡口名称不能为空', trigger: 'blur' }],
    carNo: [{ required: true, message: '车辆名称不能为空', trigger: 'blur' }],
    carType: [{ required: true, message: '车辆类型不能为空', trigger: 'change' }],
    carColor: [{ required: true, message: '车辆颜色不能为空', trigger: 'blur' }],
    inOrOut: [{ required: true, message: '进出类型不能为空', trigger: 'change' }],
    time: [{ required: true, message: '进出时间不能为空', trigger: 'blur' }],
    pic: [{ required: true, message: '进出图片不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询车辆通行记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listCarAccessRecord(queryParams.value);
  carAccessRecordList.value = res.rows;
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
  carAccessRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: CarAccessRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加车辆通行记录';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: CarAccessRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getCarAccessRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改车辆通行记录';
};
/** 提交按钮 */
const submitForm = () => {
  carAccessRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateCarAccessRecord(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addCarAccessRecord(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: CarAccessRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除车辆通行记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delCarAccessRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'close/carAccessRecord/export',
    {
      ...queryParams.value
    },
    `车辆通行记录${new Date().getTime()}.xlsx`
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