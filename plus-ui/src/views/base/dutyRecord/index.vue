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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="120px">
                <el-form-item label="值班记录" prop="dutyId">
                  <el-select v-model="queryParams.dutyId" placeholder="请选择值班记录" clearable>
                    <el-option
                      v-for="item in dutyOptions"
                      :key="item.id"
                      :label="`${parseTime(item.dutyDate, '{y}-{m}-{d}')} (${item.dutyNumName})`"
                      :value="item.id"
                    />
                  </el-select>
                </el-form-item>
                <el-form-item label="部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="enabledDeptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择部门"
                    check-strictly
                    clearable
                  />
                </el-form-item>
                <el-form-item label="在岗状态" prop="workerStatus">
                  <el-select v-model="queryParams.workerStatus" placeholder="请选择状态" clearable>
                    <el-option v-for="dict in base_duty_park_worker_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:dutyRecord:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['base:dutyRecord:query']"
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
                  v-hasPermi="['base:dutyRecord:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:dutyRecord:remove']"
                  >删除</el-button
                >
              </el-col>
              <!-- <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:dutyRecord:export']">导出</el-button>
              </el-col> -->
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dutyRecordList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="主键" align="center" prop="id" v-if="false" />
            <el-table-column label="值班 ID" align="center" prop="dutyId" v-if="false" />
            <el-table-column label="部门 ID" align="center" prop="deptId" v-if="false" />
            <el-table-column label="部门" align="center" prop="deptName" width="120" />
            <el-table-column label="值班时间" align="center" prop="dutyDate" width="120">
              <template #default="scope">
                <span>{{ parseTime(scope.row.dutyDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="值班班次" align="center" prop="dutyNum" width="100">
              <template #default="scope">
                <dict-tag :options="base_duty_manage_duty_num" :value="scope.row.dutyNum" />
              </template>
            </el-table-column>
            <el-table-column label="星期" align="center" prop="week" width="100">
              <template #default="scope">
                <dict-tag :options="base_duty_manage_week" :value="scope.row.week" />
              </template>
            </el-table-column>
            <el-table-column label="带班领导" align="center" prop="shiftLeaderName" show-overflow-tooltip />
            <el-table-column label="值班领导" align="center" prop="dutyLeaderName" show-overflow-tooltip />
            <el-table-column label="值班员" align="center" prop="dutyStaffName" show-overflow-tooltip />
            <el-table-column label="上岗时间" align="center" prop="startTime" width="100" />
            <el-table-column label="离岗时间" align="center" prop="endTime" width="100" />
            <el-table-column label="在岗状态" align="center" prop="workerStatus" width="100">
              <template #default="scope">
                <dict-tag :options="base_duty_park_worker_status" :value="scope.row.workerStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['base:dutyRecord:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['base:dutyRecord:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:dutyRecord:remove']"></el-button>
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
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="DutyRecord" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDutyRecord, delDutyRecord } from '@/api/base/dutyRecord';
import { DutyRecordVO, DutyRecordQuery } from '@/api/base/dutyRecord/types';
import { listAllDutyManage } from '@/api/base/dutyManage';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_duty_park_worker_status, base_duty_manage_duty_num, base_duty_manage_week } = toRefs<any>(
  proxy?.useDict('base_duty_park_worker_status', 'base_duty_manage_duty_num', 'base_duty_manage_week')
);
const dutyRecordList = ref<DutyRecordVO[]>([]);
const dutyOptions = ref<any[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const data = reactive<PageData<any, DutyRecordQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    dutyId: undefined,
    workerStatus: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 提取人员名称 */
const getPersonNames = (personList: any[], type: number) => {
  if (!personList) return '';
  return personList
    .filter((p: any) => p.personType === type)
    .map((p: any) => p.personName)
    .join(', ');
};
/** 递归查找部门名称 */
const findDeptName = (deptId: string | number, nodes: any[]): string => {
  if (!nodes || nodes.length === 0) return '';
  for (const node of nodes) {
    if (node.id === deptId) return node.label;
    if (node.children) {
      const name = findDeptName(deptId, node.children);
      if (name) return name;
    }
  }
  return '';
};
/** 查询值班记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDutyRecord(queryParams.value);
  dutyRecordList.value = res.rows.map((row) => {
    const manage = dutyOptions.value.find((m) => m.id === row.dutyId);
    if (manage) {
      return {
        ...row,
        deptId: manage.deptId,
        deptName: manage.deptName || findDeptName(manage.deptId, deptOptions.value),
        dutyDate: manage.dutyDate,
        dutyNum: manage.dutyNum,
        startTime: manage.startTime,
        endTime: manage.endTime,
        week: manage.week, // 暂保留原始值，由后续逻辑或字典处理
        shiftLeaderName: getPersonNames(manage.personList, 1),
        dutyLeaderName: getPersonNames(manage.personList, 2),
        dutyStaffName: getPersonNames(manage.personList, 3)
      };
    }
    return row;
  });
  total.value = res.total;
  loading.value = false;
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
const handleSelectionChange = (selection: DutyRecordVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/base/duty/dutyRecord/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: DutyRecordVO, isEdit = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/base/duty/dutyRecord/${_id}?edit=${isEdit}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: DutyRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除值班记录编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDutyRecord(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/dutyRecord/export',
    {
      ...queryParams.value
    },
    `值班记录信息${new Date().getTime()}.xlsx`
  );
};
/** 查询值班列表 */
const getDutyOptions = async () => {
  const res = await listAllDutyManage();
  dutyOptions.value = (res.data || []).map((item) => {
    // 从字典中获取班次描述文本
    const dict = base_duty_manage_duty_num.value.find((d: any) => d.value == item.dutyNum);
    return {
      ...item,
      dutyNumName: dict ? dict.label : item.dutyNum
    };
  });
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
onMounted(async () => {
  // 调整顺序，先拉取树和选项，方便 getList 内部映射
  await getDeptTree();
  await getDutyOptions();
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