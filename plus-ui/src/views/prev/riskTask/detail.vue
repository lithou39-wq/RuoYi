<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="riskTaskFormRef" :model="form" :rules="rules" label-width="150px" :disabled="!isEdit">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="管控措施" prop="riskMeasureId">
              <el-tree-select
                ref="measureTreeSelectRef"
                v-model="form.riskMeasureId"
                :data="riskMeasureOptions"
                :props="{ value: 'id', label: 'name', children: 'children' } as any"
                value-key="id"
                placeholder="请选择管控措施"
                filterable
                class="w-full"
                @change="handleMeasureChange"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择部门"
                check-strictly
                filterable
                clearable
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="隐患排查内容" prop="troubleshootContent">
              <el-input v-model="form.troubleshootContent" type="textarea" disabled :rows="3" placeholder="请输入隐患排查内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检周期" prop="checkCycle">
              <el-input-number v-model="form.checkCycle" :min="1" class="w-full" controls-position="right" align="left" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="巡检周期单位" prop="checkCycleUnit">
              <el-select v-model="form.checkCycleUnit" placeholder="请选择单位" class="w-full">
                <el-option v-for="dict in prev_risk_task_check_cycle_unit" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工作日类型" prop="workDayType">
              <el-select v-model="form.workDayType" placeholder="请选择工作日类型" class="w-full">
                <el-option v-for="dict in prev_risk_task_work_day_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="任务开始时间" prop="taskStartTime">
              <el-date-picker
                v-model="form.taskStartTime"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="选择开始时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工作开始时间" prop="workStartTime" :required="form.checkCycleUnit === 1">
              <el-date-picker v-model="form.workStartTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工作结束时间" prop="workEndTime" :required="form.checkCycleUnit === 1">
              <el-date-picker v-model="form.workEndTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="任务类型" prop="workType">
              <el-select v-model="form.workType" placeholder="请选择任务类型" class="w-full" @change="form.taskNum = undefined">
                <el-option v-for="dict in prev_risk_task_work_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="包保任务对应项" prop="taskNum" :required="[1, 2, 3].includes(form.workType)">
              <el-select v-model="form.taskNum" placeholder="请选择" class="w-full">
                <el-option v-for="dict in currentTaskNumDict" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排查人" prop="checkPersonIds">
              <el-select v-model="form.checkPersonIds" multiple placeholder="请选择排查人" class="w-full" filterable>
                <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id.toString()" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否启动" prop="taskStatus">
              <el-radio-group v-model="form.taskStatus">
                <el-radio v-for="dict in task_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24"> </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="RiskTaskDetail" lang="ts">
import { getRiskTask, addRiskTask, updateRiskTask } from '@/api/prev/riskTask';
import { listAllRiskEventMeasures } from '@/api/prev/riskEventMeasures';
import { RiskEventMeasuresVO } from '@/api/prev/riskEventMeasures/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import { listAllRiskUnit } from '@/api/prev/riskUnit';
import { RiskUnitVO } from '@/api/prev/riskUnit/types';
import { listAllRiskEvent } from '@/api/prev/riskEvent';
import { RiskEventVO } from '@/api/prev/riskEvent/types';
import { listAllPerson } from '@/api/base/person';
import { PersonVO } from '@/api/base/person/types';
import deptApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { prev_risk_task_work_type, prev_risk_task_check_cycle_unit, prev_risk_task_work_day_type, task_status, major_hazard_principal_responsibility, major_hazard_technical_responsibility, major_hazard_operation_responsibility } = toRefs<any>(
  proxy?.useDict('prev_risk_task_work_type', 'prev_risk_task_check_cycle_unit', 'prev_risk_task_work_day_type', 'task_status', 'major_hazard_principal_responsibility', 'major_hazard_technical_responsibility', 'major_hazard_operation_responsibility')
);
const title = ref('');
const isEdit = ref(false);
const loading = ref(false);
const buttonLoading = ref(false);
const riskTaskFormRef = ref<ElFormInstance>();
const measureTreeSelectRef = ref<any>();
/** 根据 workType 动态切换 taskNum 的字典数据 */
const currentTaskNumDict = computed(() => {
  switch (form.value.workType) {
    case 1:
      return major_hazard_principal_responsibility.value || [];
    case 2:
      return major_hazard_technical_responsibility.value || [];
    case 3:
      return major_hazard_operation_responsibility.value || [];
    default:
      return [];
  }
});
const riskMeasureOptions = ref<any[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const personOptions = ref<PersonVO[]>([]);
const initFormData: any = {
  id: undefined,
  riskMeasureId: undefined,
  troubleshootContent: undefined,
  checkCycle: undefined,
  checkCycleUnit: undefined,
  taskStartTime: undefined,
  workStartTime: undefined,
  workEndTime: undefined,
  workDayType: undefined,
  workType: undefined,
  taskNum: undefined,
  checkPersonIds: [], // 直接定义为数组以适配多选框
  deptId: undefined,
  taskStatus: 1
};
const form = ref<any>({ ...initFormData });
const rules = reactive({
  riskMeasureId: [{ required: true, message: '管控措施不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '部门不能为空', trigger: 'change' }],
  workType: [{ required: true, message: '任务类型不能为空', trigger: 'change' }],
  troubleshootContent: [{ required: true, message: '隐患排查内容不能为空', trigger: 'blur' }],
  checkCycle: [{ required: true, message: '巡检周期不能为空', trigger: 'blur' }],
  taskStartTime: [{ required: true, message: '任务开始时间不能为空', trigger: 'blur' }],
  checkPersonIds: [{ required: true, message: '排查人不能为空', trigger: 'change' }],
  workStartTime: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (form.value.checkCycleUnit === 1 && !value) {
          callback(new Error('周期为小时时，工作开始时间必填'));
        } else {
          callback();
        }
      },
      trigger: 'change'
    }
  ],
  workEndTime: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (form.value.checkCycleUnit === 1 && !value) {
          callback(new Error('周期为小时时，工作结束时间必填'));
        } else {
          callback();
        }
      },
      trigger: 'change'
    }
  ],
  taskNum: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if ([1, 2, 3].includes(form.value.workType) && (value === undefined || value === null)) {
          callback(new Error('特定任务类型下，包保任务对应项必填'));
        } else {
          callback();
        }
      },
      trigger: 'change'
    }
  ]
});
/** 叶子节点 ID → 树节点(含pathLabel)的映射表 */
const measureMap = new Map<number | string, any>();

/** 将四层数据构建为树形结构: 风险对象 → 单元 → 事件 → 措施(叶子节点) */
const buildMeasureTree = (
  objects: RiskObjectVO[],
  units: RiskUnitVO[],
  events: RiskEventVO[],
  measures: RiskEventMeasuresVO[]
): any[] => {
  // 按 parentId 建立索引，加速查找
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
  const [objectRes, unitRes, eventRes, measureRes, deptRes, personRes] = await Promise.all([
    listAllRiskObject(),
    listAllRiskUnit(),
    listAllRiskEvent(),
    listAllRiskEventMeasures(),
    deptApi.deptTreeSelect(),
    listAllPerson()
  ]);
  riskMeasureOptions.value = buildMeasureTree(
    objectRes.data || [],
    unitRes.data || [],
    eventRes.data || [],
    measureRes.data || []
  );
  enabledDeptOptions.value = filterDisabledDept(deptRes.data);
  personOptions.value = personRes.data || [];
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
/** 管控措施变动自动带出隐患排查内容 */
const handleMeasureChange = (val: string | number) => {
  if (!val) return;
  const selected = measureMap.get(val);
  if (selected) {
    form.value.troubleshootContent = selected.troubleshootContent;
  }
};
/** 获取详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getRiskTask(id);
    const data = res.data;
    // 在获取详情时，将逗号分隔的字符串转换为数组
    if (data.checkPersonIds) {
      data.checkPersonIds = data.checkPersonIds.toString().split(',');
    } else {
      data.checkPersonIds = [];
    }
    Object.assign(form.value, data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  riskTaskFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        // 深拷贝出一份数据进行提交前的转换，确保不影响当前表单在组件内的状态
        const submitData = { ...form.value };
        if (Array.isArray(submitData.checkPersonIds)) {
          submitData.checkPersonIds = submitData.checkPersonIds.join(',');
        }
        if (submitData.id) {
          await updateRiskTask(submitData);
        } else {
          await addRiskTask(submitData);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
const handleCancel = () => {
  const obj = { path: '/prev/riskTask' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(async () => {
  loading.value = true;
  await getOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:riskTask:edit']);
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    isEdit.value = isEditMode;
    title.value = isEditMode ? '修改隐患排查任务' : '查看隐患排查任务';
    await getDetail(routeId);
  } else {
    title.value = '新增隐患排查任务';
    isEdit.value = true;
    loading.value = false;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
</style>