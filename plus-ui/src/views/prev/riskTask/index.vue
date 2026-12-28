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
                <el-form-item label="管控措施" prop="riskMeasureId">
                  <el-tree-select
                    ref="measureTreeSelectRef"
                    v-model="queryParams.riskMeasureId"
                    :data="riskMeasureOptions"
                    :props="{ value: 'id', label: 'name', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择管控措施"
                    filterable
                    class="w-full"
                  />
                </el-form-item>
                <el-form-item label="部门" prop="deptId">
                  <el-tree-select
                    v-model="queryParams.deptId"
                    :data="enabledDeptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择部门"
                    check-strictly
                    filterable
                    clearable
                  />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['prev:riskTask:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['prev:riskTask:query']"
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
                  v-hasPermi="['prev:riskTask:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['prev:riskTask:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['prev:riskTask:export']">导出</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-divider direction="vertical" class="h-8" />
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="primary"
                  plain
                  icon="VideoPlay"
                  :disabled="multiple"
                  @click="handleBatchStatus(1)"
                  v-hasPermi="['prev:riskTask:edit']"
                  >批量启用</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="danger"
                  plain
                  icon="VideoPause"
                  :disabled="multiple"
                  @click="handleBatchStatus(0)"
                  v-hasPermi="['prev:riskTask:edit']"
                  >批量停用</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="riskTaskList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="风险分析对象" align="center" prop="riskObjectName" show-overflow-tooltip />
            <el-table-column label="风险分析单元" align="center" prop="riskUnitName" show-overflow-tooltip />
            <el-table-column label="风险事件" align="center" prop="riskEventName" show-overflow-tooltip />
            <el-table-column label="管控措施" align="center" prop="riskMeasureDesc" show-overflow-tooltip />
            <el-table-column label="隐患排查内容" align="center" prop="troubleshootContent" show-overflow-tooltip />
            <el-table-column label="部门" align="center" prop="deptName" />
            <el-table-column label="排查人" align="center" prop="checkPersonNames" show-overflow-tooltip />
            <el-table-column label="启用状态" align="center" prop="taskStatus" width="100">
              <template #default="scope">
                <dict-tag :options="task_status" :value="scope.row.taskStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" width="220" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button link type="primary" icon="View" @click="handleUpdate(scope.row, false)" v-hasPermi="['prev:riskTask:query']"></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row, true)" v-hasPermi="['prev:riskTask:edit']"></el-button>
                </el-tooltip>
                <el-tooltip :content="scope.row.taskStatus === 1 ? '停用' : '启用'" placement="top">
                  <el-button
                    link
                    :type="scope.row.taskStatus === 1 ? 'danger' : 'primary'"
                    :icon="scope.row.taskStatus === 1 ? 'VideoPause' : 'VideoPlay'"
                    @click="handleToggleStatus(scope.row)"
                    v-hasPermi="['prev:riskTask:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['prev:riskTask:remove']"></el-button>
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
<script setup name="RiskTask" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listRiskTask, delRiskTask, changeTaskStatus } from '@/api/prev/riskTask';
import { RiskTaskVO, RiskTaskQuery } from '@/api/prev/riskTask/types';
import { listAllRiskEventMeasures } from '@/api/prev/riskEventMeasures';
import { RiskEventMeasuresVO } from '@/api/prev/riskEventMeasures/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import { listAllRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitVO } from '@/api/prev/riskUnit/types';
import { listAllRiskEvent } from '@/api/prev/riskEvent';
import { RiskEventVO } from '@/api/prev/riskEvent/types';
import deptApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { task_status } = toRefs<any>(proxy?.useDict('task_status'));
const riskTaskList = ref<RiskTaskVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const measureTreeSelectRef = ref<any>();
const riskMeasureOptions = ref<any[]>([]);
/** 叶子节点 ID → 树节点(含pathLabel)的映射表 */
const measureMap = new Map<number | string, any>();
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const data = reactive<PageData<any, RiskTaskQuery>>({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    riskMeasureId: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {}
});
const { queryParams } = toRefs(data);
/** 查询隐患排查任务数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRiskTask(queryParams.value);
  riskTaskList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 将四层数据构建为树形结构: 风险对象 → 单元 → 事件 → 措施(叶子节点) */
const buildMeasureTree = (
  objects: RiskObjectVO[],
  units: RiskUnitVO[],
  events: RiskEventVO[],
  measures: RiskEventMeasuresVO[]
): any[] => {
  const unitByObjectId = groupBy(units, 'riskObjectId');
  const eventByUnitId = groupBy(events, 'riskUnitId');
  const measureByEventId = groupBy(measures, 'riskEventId');

  // 构建叶子节点映射（含 pathLabel）
  measureMap.clear();

  return objects
    .map((obj) => {
      const objNode: any = { id: `obj_${obj.id}`, name: obj.riskObjectName, pathLabel: obj.riskObjectName, children: [] };
      const childUnits = unitByObjectId[obj.id] || [];

      childUnits.forEach((unit) => {
        const unitPathLabel = `${objNode.pathLabel}/${unit.riskUnitName}`;
        const unitNode: any = { id: `unit_${unit.id}`, name: unit.riskUnitName, pathLabel: unitPathLabel, children: [] };
        const childEvents = eventByUnitId[unit.id] || [];

        childEvents.forEach((evt) => {
          const evtPathLabel = `${unitNode.pathLabel}/${evt.riskEventName}`;
          const evtNode: any = { id: `event_${evt.id}`, name: evt.riskEventName, pathLabel: evtPathLabel, children: [] };
          const childMeasures = measureByEventId[evt.id] || [];

          childMeasures.forEach((m) => {
            const leafNode = { id: m.id, name: m.riskMeasureDesc, pathLabel: `${evtNode.pathLabel}/${m.riskMeasureDesc}`, isLeaf: true, ...m };
            evtNode.children.push(leafNode);
            measureMap.set(m.id, leafNode);
          });

          if (evtNode.children.length > 0) unitNode.children.push(evtNode);
        });

        if (unitNode.children.length > 0) objNode.children.push(unitNode);
      });

      return objNode;
    })
    .filter((obj) => obj.children.length > 0);
};

/** 按 key 分组工具函数 */
const groupBy = <T extends Record<string, any>>(list: T[], key: string): Record<string, T[]> => {
  return list.reduce<Record<string, T[]>>((acc, item) => {
    const val = String(item[key]);
    (acc[val] ||= []).push(item);
    return acc;
  }, {});
};

/** 查询基础数据 */
const getOptions = async () => {
  const [objectRes, unitRes, eventRes, measureRes, deptRes] = await Promise.all([
    listAllRiskObject(),
    listAllRiskUnit(),
    listAllRiskEvent(),
    listAllRiskEventMeasures(),
    deptApi.deptTreeSelect()
  ]);
  riskMeasureOptions.value = buildMeasureTree(
    objectRes.data || [],
    unitRes.data || [],
    eventRes.data || [],
    measureRes.data || []
  );
  enabledDeptOptions.value = filterDisabledDept(deptRes.data);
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
const handleSelectionChange = (selection: RiskTaskVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/prev/riskTask/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: RiskTaskVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push({
    path: `/prev/riskTask/${_id}`,
    query: { edit: isEditMode.toString() }
  });
};
/** 行内切换状态 */
const handleToggleStatus = async (row: RiskTaskVO) => {
  const text = row.taskStatus === 1 ? '停用' : '启用';
  try {
    await proxy?.$modal.confirm(`确认要${text}此任务吗？`);
    loading.value = true;
    const status = row.taskStatus === 1 ? 0 : 1;
    await changeTaskStatus(row.id, status);
    proxy?.$modal.msgSuccess(`${text}成功`);
    await getList();
  } catch (e) {
    // 用户取消或报错
  } finally {
    loading.value = false;
  }
};
/** 批量修改状态 */
const handleBatchStatus = async (status: number) => {
  const text = status === 1 ? '启用' : '停用';
  const _ids = ids.value;
  try {
    await proxy?.$modal.confirm(`是否确认批量${text}选中的 ${_ids.length} 个任务？`);
    loading.value = true;
    await changeTaskStatus(_ids, status);
    proxy?.$modal.msgSuccess(`${text}成功`);
    await getList();
  } catch (e) {
    // 取消
  } finally {
    loading.value = false;
  }
};
/** 删除按钮操作 */
const handleDelete = async (row?: RiskTaskVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除隐患排查任务数据编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delRiskTask(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'prev/riskTask/export',
    {
      ...queryParams.value
    },
    `隐患排查任务信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getOptions();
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