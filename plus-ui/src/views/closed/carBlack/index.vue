<template>
  <div class="p-2">
    <el-row :gutter="20">
      <el-col v-if="showCompanyTree && isSuperTenant" :lg="4" :xs="24" class="mb-[10px]">
        <CompanyTree @tenant-change="handleTenantChange" />
      </el-col>
      <el-col :lg="showCompanyTree && isSuperTenant ? 20 : 24" :xs="24">
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="所属车辆" prop="carId">
              <el-input v-model="queryParams.carId" placeholder="请输入所属车辆" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="生效时间" prop="startDate">
              <el-date-picker clearable
                v-model="queryParams.startDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择生效时间"
              />
            </el-form-item>
            <el-form-item label="结束时间" prop="endDate">
              <el-date-picker clearable
                v-model="queryParams.endDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择结束时间"
              />
            </el-form-item>
            <el-form-item label="加入黑名单原因" prop="reason" label-width="110px">
              <el-input v-model="queryParams.reason" placeholder="请输入加入黑名单原因" clearable @keyup.enter="handleQuery" style="width: 240px;" />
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
          <el-col :span="1.5" v-if="isSuperTenant">
            <el-button type="info" plain :icon="showCompanyTree ? Fold : Expand" @click="showCompanyTree = !showCompanyTree">
              {{ showCompanyTree ? '隐藏企业' : '企业树' }}
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['closed:carBlack:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['closed:carBlack:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['closed:carBlack:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['closed:carBlack:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="carBlackList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="所属车辆" align="center" prop="carId" />
        <el-table-column label="生效时间" align="center" prop="startDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="结束时间" align="center" prop="endDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="加入黑名单原因" align="center" prop="reason" />
        
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['closed:carBlack:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['closed:carBlack:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改车辆黑名单信息对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="carBlackFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="所属车辆" prop="carId">
          <el-input v-model="form.carId" placeholder="请输入所属车辆" />
        </el-form-item>
        <el-form-item label="生效时间" prop="startDate">
          <el-date-picker clearable
            v-model="form.startDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择生效时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="endDate">
          <el-date-picker clearable
            v-model="form.endDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="加入黑名单原因" prop="reason">
            <el-input v-model="form.reason" type="textarea" placeholder="请输入内容" />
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

<script setup name="CarBlack" lang="ts">
import { listCarBlack, getCarBlack, delCarBlack, addCarBlack, updateCarBlack } from '@/api/closed/carBlack';
import { CarBlackVO, CarBlackQuery, CarBlackForm } from '@/api/closed/carBlack/types';
import { Expand, Fold } from '@element-plus/icons-vue';
import { useUserStore } from '@/store/modules/user';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { ref, computed, toRefs, reactive, onMounted, getCurrentInstance, type ComponentInternalInstance } from 'vue';
import type { ElFormInstance } from 'element-plus';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const carBlackList = ref<CarBlackVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const carBlackFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: CarBlackForm = {
  id: undefined,
  carId: undefined,
  startDate: undefined,
  endDate: undefined,
  reason: undefined
}
const data = reactive<PageData<CarBlackForm, CarBlackQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    carId: undefined,
    startDate: undefined,
    endDate: undefined,
    reason: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "不能为空", trigger: "blur" }
    ],
    carId: [
      { required: true, message: "所属车辆不能为空", trigger: "blur" }
    ],
    startDate: [
      { required: true, message: "生效时间不能为空", trigger: "blur" }
    ],
    endDate: [
      { required: true, message: "结束时间不能为空", trigger: "blur" }
    ],
    reason: [
      { required: true, message: "加入黑名单原因不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询车辆黑名单信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listCarBlack(queryParams.value);
  carBlackList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  carBlackFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: CarBlackVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加车辆黑名单信息";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: CarBlackVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getCarBlack(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改车辆黑名单信息";
}

/** 提交按钮 */
const submitForm = () => {
  carBlackFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateCarBlack(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addCarBlack(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: CarBlackVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除车辆黑名单信息编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delCarBlack(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('closed/carBlack/export', {
    ...queryParams.value
  }, `carBlack_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});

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