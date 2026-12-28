<template>
  <el-dialog :title="dialogTitle" v-model="visible" width="900px" append-to-body>
    <el-form :model="queryParams" ref="queryFormRef" :inline="true" label-width="80px">
      <el-form-item :label="searchLabel" prop="keyword">
        <el-input v-model="queryParams.keyword" :placeholder="'请输入' + searchLabel" clearable @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-table ref="tableRef" v-loading="loading" :data="dataList" @selection-change="handleSelectionChange" border height="400px" row-key="id">
      <el-table-column type="selection" width="55" align="center" reserve-selection />
      <el-table-column v-for="col in columns" :key="col.prop" :label="col.label" :prop="col.prop" align="center" show-overflow-tooltip>
        <template v-if="col.dict" #default="scope">
          <dict-tag :options="proxy.useDict(col.dict)[col.dict]" :value="scope.row[col.prop]" />
        </template>
      </el-table-column>
      <!-- Extra columns for types 2, 3, 4, 5 -->
      <template v-if="[2, 3, 4, 5].includes(type)">
        <el-table-column label="任务类型" align="center" width="180">
          <template #default="scope">
            <el-select v-model="scope.row.taskType" placeholder="请选择" size="small">
              <el-option v-for="dict in eme_eme_plan_task_task_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="任务名称" align="center" width="200">
          <template #default="scope">
            <el-input v-model="scope.row.taskName" placeholder="请输入任务名称" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="任务接收人" align="center" width="180">
          <template #default="scope">
            <el-select v-model="scope.row.issueId" placeholder="请选择" size="small" filterable>
              <el-option v-for="person in personList" :key="person.id" :label="person.name" :value="person.id" />
            </el-select>
          </template>
        </el-table-column>
      </template>
      <!-- Columns for all types 1-6 -->
      <el-table-column label="数量" align="center" width="150">
        <template #default="scope">
          <el-input-number v-model="scope.row.goodsNum" :controls="false" :precision="0" align="left" size="small" class="w-full" />
        </template>
      </el-table-column>
      <el-table-column label="主要责任" align="center" width="200">
        <template #default="scope">
          <el-input v-model="scope.row.duty" placeholder="请输入主要责任" size="small" type="textarea" maxlength="2000" show-word-limit />
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" width="200">
        <template #default="scope">
          <el-input v-model="scope.row.remark" placeholder="请输入备注" size="small" type="textarea" maxlength="1000" show-word-limit />
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="visible = false">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script setup name="EmeSelectorDialog">
import { listEmeSds } from '@/api/eme/emeSds';
import { listEmeMaterial } from '@/api/eme/emeMaterial';
import { listEmeExpert } from '@/api/eme/emeExpert';
import { listEmeTeam } from '@/api/eme/emeTeam';
import { listEmeOrg } from '@/api/eme/emeInstitution';
import { listEmeRescuePath } from '@/api/eme/emeRescuePath';
import { listAllPerson } from '@/api/base/person';
const { proxy } = getCurrentInstance();
const {
  eme_eme_plan_task_task_type,
  eme_eme_expert_expert_type,
  eme_eme_expert_export_level,
  eme_eme_expert_good_accident_type,
  eme_eme_expert_good_work_type,
  eme_eme_rescue_path_plot_type,
  eme_eme_rescue_path_pass_type
} = toRefs(
  proxy.useDict(
    'eme_eme_plan_task_task_type',
    'eme_eme_expert_expert_type',
    'eme_eme_expert_export_level',
    'eme_eme_expert_good_accident_type',
    'eme_eme_expert_good_work_type',
    'eme_eme_rescue_path_plot_type',
    'eme_eme_rescue_path_pass_type'
  )
);
const personList = ref([]);
const props = defineProps({
  modelValue: Boolean,
  type: Number // 1=危化品, 2=物资, 3=专家, 4=队伍, 5=组织, 6=路径
});
const emit = defineEmits(['update:modelValue', 'confirm']);
const visible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
});
const loading = ref(false);
const total = ref(0);
const dataList = ref([]);
const selection = ref([]);
const queryFormRef = ref();
const tableRef = ref();
const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  keyword: undefined
});
const typeConfig = {
  1: {
    title: '选择危化品',
    label: '名称',
    prop: 'sdsName',
    api: listEmeSds,
    searchKey: 'sdsName',
    columns: [
      { label: '化学品名称', prop: 'sdsName' },
      { label: 'CAS号', prop: 'casNo' },
      { label: '别名', prop: 'aliasName' }
    ]
  },
  2: {
    title: '选择应急物资',
    label: '名称',
    prop: 'materialName',
    api: listEmeMaterial,
    searchKey: 'materialName',
    columns: [{ label: '物资名称', prop: 'materialName' }]
  },
  3: {
    title: '选择应急专家',
    label: '名称',
    prop: 'expertName',
    api: listEmeExpert,
    searchKey: 'expertName',
    columns: [
      { label: '专家姓名', prop: 'expertName' },
      { label: '专家类型', prop: 'expertType', dict: 'eme_eme_expert_expert_type' },
      { label: '专家级别', prop: 'exportLevel', dict: 'eme_eme_expert_export_level' },
      { label: '擅长事故类型', prop: 'goodAccidentType', dict: 'eme_eme_expert_good_accident_type' },
      { label: '擅长工作类型', prop: 'goodWorkType', dict: 'eme_eme_expert_good_work_type' }
    ]
  },
  4: {
    title: '选择救援队伍',
    label: '名称',
    prop: 'teamName',
    api: listEmeTeam,
    searchKey: 'unitName',
    columns: [
      { label: '队伍名称', prop: 'unitName' },
      { label: '负责人', prop: 'leader' },
      { label: '负责人手机号', prop: 'leaderTel' }
    ]
  },
  5: {
    title: '选择应急组织',
    label: '名称',
    prop: 'institutionName',
    api: listEmeOrg,
    searchKey: 'institutionName',
    columns: [
      { label: '组织名称', prop: 'institutionName' },
      { label: '负责人', prop: 'leader' },
      { label: '负责人手机号', prop: 'leaderTel' }
    ]
  },
  6: {
    title: '选择救援路径',
    label: '名称',
    prop: 'pathName',
    api: listEmeRescuePath,
    searchKey: 'name',
    columns: [
      { label: '路径名称', prop: 'name' },
      { label: '绘制类型', prop: 'plotType', dict: 'eme_eme_rescue_path_plot_type' },
      { label: '疏散类型', prop: 'passType', dict: 'eme_eme_rescue_path_pass_type' }
    ]
  }
};
const config = computed(() => typeConfig[props.type] || {});
const dialogTitle = computed(() => config.value.title);
const searchLabel = computed(() => config.value.label);
const columns = computed(() => config.value.columns);
const getList = async () => {
  if (!props.type) return;
  loading.value = true;
  const params = {
    pageNum: queryParams.pageNum,
    pageSize: queryParams.pageSize
  };
  if (queryParams.keyword) {
    params[config.value.searchKey] = queryParams.keyword;
  }
  try {
    const res = await config.value.api(params);
    dataList.value = res.rows.map((item) => {
      // Preserve previous edits if item is already in selection
      const existing = selection.value.find((s) => s.id === item.id);
      if (existing) {
        return existing;
      }
      return {
        ...item,
        taskType: undefined,
        taskName: undefined,
        issueId: undefined,
        goodsNum: undefined,
        duty: undefined,
        remark: undefined
      };
    });
    total.value = res.total;
  } finally {
    loading.value = false;
  }
};
/** 查询所有人员 */
const getPersonList = async () => {
  const res = await listAllPerson();
  personList.value = res.data || [];
};
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};
const resetQuery = () => {
  queryParams.keyword = undefined;
  handleQuery();
};
const handleSelectionChange = (items) => {
  selection.value = items;
};
const submitForm = () => {
  if (selection.value.length === 0) {
    proxy.$modal.msgWarning('请至少选择一项');
    return;
  }
  emit('confirm', selection.value);
  visible.value = false;
};
watch(
  () => props.modelValue,
  (val) => {
    if (val) {
      queryParams.keyword = undefined;
      queryParams.pageNum = 1;
      selection.value = [];
      nextTick(() => {
        tableRef.value?.clearSelection();
      });
      getList();
      if (personList.value.length === 0) {
        getPersonList();
      }
    }
  }
);
</script>