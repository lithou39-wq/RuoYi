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
                <el-form-item label="值班班次" prop="dutyNum">
                  <el-select v-model="queryParams.dutyNum" placeholder="请选择值班班次" clearable>
                    <el-option v-for="dict in base_duty_manage_duty_num" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="星期" prop="week">
                  <el-select v-model="queryParams.week" placeholder="请选择星期" clearable>
                    <el-option v-for="dict in base_duty_manage_week" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="值班时间" style="width: 308px">
                  <el-date-picker
                    v-model="dateRangeDutyDate"
                    value-format="YYYY-MM-DD"
                    type="daterange"
                    range-separator="-"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                  ></el-date-picker>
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
                    style="width: 240px"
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['base:dutyManage:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['base:dutyManage:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['base:dutyManage:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['base:dutyManage:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="dutyManageList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="部门" align="center" prop="deptName" />
            <el-table-column label="值班时间" align="center" prop="dutyDate" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.dutyDate, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="值班班次" align="center" prop="dutyNum">
              <template #default="scope">
                <dict-tag :options="base_duty_manage_duty_num" :value="scope.row.dutyNum" />
              </template>
            </el-table-column>
            <el-table-column label="带班领导" align="center" prop="personList" show-overflow-tooltip>
              <template #default="scope">
                <span>{{
                  scope.row.personList
                    ?.filter((p: any) => p.personType === 1)
                    .map((p: any) => p.personName)
                    .join(',')
                }}</span>
              </template>
            </el-table-column>
            <el-table-column label="值班领导" align="center" prop="personList" show-overflow-tooltip>
              <template #default="scope">
                <span>{{
                  scope.row.personList
                    ?.filter((p: any) => p.personType === 2)
                    .map((p: any) => p.personName)
                    .join(',')
                }}</span>
              </template>
            </el-table-column>
            <el-table-column label="值班员" align="center" prop="personList" show-overflow-tooltip>
              <template #default="scope">
                <span>{{
                  scope.row.personList
                    ?.filter((p: any) => p.personType === 3)
                    .map((p: any) => p.personName)
                    .join(',')
                }}</span>
              </template>
            </el-table-column>
            <el-table-column label="上岗时间" align="center" prop="startTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.startTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="离岗时间" align="center" prop="endTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.endTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="星期" align="center" prop="week">
              <template #default="scope">
                <dict-tag :options="base_duty_manage_week" :value="scope.row.week" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['base:dutyManage:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['base:dutyManage:remove']"></el-button>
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
        <!-- 添加或修改值班管理对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="800px" append-to-body>
          <el-form ref="dutyManageFormRef" :model="form" :rules="rules" label-width="80px">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="值班时间" prop="dutyDate">
                  <el-date-picker
                    clearable
                    v-model="form.dutyDate"
                    type="date"
                    value-format="YYYY-MM-DD"
                    placeholder="请选择值班时间"
                    style="width: 100%"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="值班班次" prop="dutyNum">
                  <el-select v-model="form.dutyNum" placeholder="请选择值班班次" style="width: 100%">
                    <el-option
                      v-for="dict in base_duty_manage_duty_num"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="上岗时间" prop="startTime">
                  <el-date-picker
                    clearable
                    v-model="form.startTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择上岗时间"
                    style="width: 100%"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="离岗时间" prop="endTime">
                  <el-date-picker
                    clearable
                    v-model="form.endTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择离岗时间"
                    style="width: 100%"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="星期" prop="week">
                  <el-select v-model="form.week" placeholder="请选择星期" style="width: 100%">
                    <el-option v-for="dict in base_duty_manage_week" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
                  </el-select>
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
                    style="width: 100%"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            <!-- 带班领导段落 -->
            <div class="section-container">
              <div class="section-header">
                <span>带班领导</span>
                <el-button type="primary" size="small" icon="Plus" @click="openPersonSelect(1)">添加</el-button>
              </div>
              <el-table :data="shiftLeaders" border stripe size="small">
                <el-table-column label="序号" type="index" width="50" align="center" />
                <el-table-column label="姓名" prop="personName" align="center" />
                <el-table-column label="岗位" prop="personPost" align="center" />
                <el-table-column label="联系电话" prop="personTel" align="center" />
                <el-table-column label="操作" align="center" width="100">
                  <template #default="scope">
                    <el-button link type="primary" icon="Delete" @click="removePerson(1, scope.$index)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <!-- 值班领导段落 -->
            <div class="section-container mt-4">
              <div class="section-header">
                <span>值班领导</span>
                <el-button type="primary" size="small" icon="Plus" @click="openPersonSelect(2)">添加</el-button>
              </div>
              <el-table :data="dutyLeaders" border stripe size="small">
                <el-table-column label="序号" type="index" width="50" align="center" />
                <el-table-column label="姓名" prop="personName" align="center" />
                <el-table-column label="岗位" prop="personPost" align="center" />
                <el-table-column label="联系电话" prop="personTel" align="center" />
                <el-table-column label="操作" align="center" width="100">
                  <template #default="scope">
                    <el-button link type="primary" icon="Delete" @click="removePerson(2, scope.$index)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <!-- 值班员段落 -->
            <el-form-item prop="personBoList" label-width="0px">
              <div class="section-container mt-4 w-full">
                <div class="section-header">
                  <span class="required-label">值班员</span>
                  <el-button type="primary" size="small" icon="Plus" @click="openPersonSelect(3)">添加</el-button>
                </div>
                <el-table :data="dutyStaffs" border stripe size="small">
                  <el-table-column label="序号" type="index" width="50" align="center" />
                  <el-table-column label="姓名" prop="personName" align="center" />
                  <el-table-column label="岗位" prop="personPost" align="center" />
                  <el-table-column label="联系电话" prop="personTel" align="center" />
                  <el-table-column label="操作" align="center" width="100">
                    <template #default="scope">
                      <el-button link type="primary" icon="Delete" @click="removePerson(3, scope.$index)">删除</el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </el-form-item>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
              <el-button @click="cancel">取 消</el-button>
            </div>
          </template>
        </el-dialog>
        <!-- 人员选择弹窗 -->
        <el-dialog title="选择人员" v-model="personSelectOpen" width="1000px" append-to-body>
          <el-form :model="personQueryParams" ref="personQueryFormRef" :inline="true" size="small">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="personQueryParams.name" placeholder="请输入姓名" clearable @keyup.enter="handlePersonQuery" />
            </el-form-item>
            <el-form-item label="部门" prop="deptId">
              <el-tree-select
                v-model="personQueryParams.deptId"
                :data="enabledDeptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择部门"
                check-strictly
                filterable
                clearable
                style="width: 200px"
              />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handlePersonQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetPersonQuery">重置</el-button>
            </el-form-item>
          </el-form>
          <el-table v-loading="personLoading" :data="personList" @selection-change="handlePersonSelectionChange" border stripe>
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="姓名" prop="name" align="center" />
            <el-table-column label="部门" prop="deptName" align="center" />
            <el-table-column label="岗位" prop="positionName" align="center" />
            <el-table-column label="手机号" prop="mobile" align="center" />
          </el-table>
          <pagination
            v-show="personTotal > 0"
            :total="personTotal"
            v-model:page="personQueryParams.pageNum"
            v-model:limit="personQueryParams.pageSize"
            @pagination="getPersonList"
          />
          <template #footer>
            <div class="dialog-footer">
              <el-button type="primary" @click="handlePersonSelectConfirm">确 定</el-button>
              <el-button @click="personSelectOpen = false">取 消</el-button>
            </div>
          </template>
        </el-dialog>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="DutyManage" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listDutyManage, getDutyManage, delDutyManage, addDutyManage, updateDutyManage } from '@/api/base/dutyManage';
import { DutyManageVO, DutyManageQuery, DutyManageForm } from '@/api/base/dutyManage/types';
import { listPerson } from '@/api/base/person';
import { PersonVO, PersonQuery } from '@/api/base/person/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_duty_manage_week, base_duty_manage_duty_num } = toRefs<any>(proxy?.useDict('base_duty_manage_week', 'base_duty_manage_duty_num'));
const dutyManageList = ref<DutyManageVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dateRangeDutyDate = ref<any>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const dutyManageFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: DutyManageForm = {
  id: undefined,
  dutyDate: undefined,
  dutyNum: undefined,
  startTime: undefined,
  endTime: undefined,
  week: undefined,
  deptId: undefined,
  personBoList: []
};
const data = reactive<any>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    dutyNum: undefined,
    week: undefined,
    deptId: undefined,
    params: {}
  },
  rules: {
    dutyDate: [{ required: true, message: '值班时间不能为空', trigger: 'blur' }],
    dutyNum: [{ required: true, message: '值班班次不能为空', trigger: 'change' }],
    startTime: [{ required: true, message: '上岗时间不能为空', trigger: 'blur' }],
    endTime: [{ required: true, message: '离岗时间不能为空', trigger: 'blur' }],
    week: [{ required: true, message: '星期不能为空', trigger: 'change' }],
    deptId: [{ required: true, message: '部门不能为空', trigger: 'change' }],
    personBoList: [
      {
        validator: (rule: any, value: any, callback: any) => {
          if (!form.value.personBoList || form.value.personBoList.filter((p: any) => p.personType === 3).length === 0) {
            callback(new Error('值班员不能为空'));
          } else {
            callback();
          }
        },
        trigger: 'change'
      }
    ]
  }
});
const { queryParams, form, rules } = toRefs<any>(data);
// 数据分类计算
const shiftLeaders = computed(() => form.value.personBoList?.filter((p: any) => p.personType === 1) || []);
const dutyLeaders = computed(() => form.value.personBoList?.filter((p: any) => p.personType === 2) || []);
const dutyStaffs = computed(() => form.value.personBoList?.filter((p: any) => p.personType === 3) || []);
// 人员选择相关状态
const personSelectOpen = ref(false);
const personLoading = ref(false);
const personList = ref<PersonVO[]>([]);
const personTotal = ref(0);
const personSelection = ref<PersonVO[]>([]);
const currentType = ref<number>(1);
const personQueryParams = reactive<PersonQuery>({
  pageNum: 1,
  pageSize: 10,
  name: undefined,
  deptId: undefined
});
const personQueryFormRef = ref<ElFormInstance>();
/** 监听值班时间自动计算星期 */
watch(
  () => form.value.dutyDate,
  (val) => {
    if (val) {
      const date = new Date(val.replace(/-/g, '/'));
      const day = date.getDay(); // 0-6, 0是周日
      form.value.week = day === 0 ? 7 : day;
    } else {
      form.value.week = undefined;
    }
  }
);
/** 查询值班管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDutyManage(proxy?.addDateRange(queryParams.value, dateRangeDutyDate.value));
  dutyManageList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 查询人员列表 */
const getPersonList = async () => {
  personLoading.value = true;
  const res = await listPerson(personQueryParams);
  personList.value = res.rows;
  personTotal.value = res.total;
  personLoading.value = false;
};
/** 人员选择搜索 */
const handlePersonQuery = () => {
  personQueryParams.pageNum = 1;
  getPersonList();
};
/** 人员选择重置 */
const resetPersonQuery = () => {
  personQueryFormRef.value?.resetFields();
  handlePersonQuery();
};
/** 打开人员选择弹窗 */
const openPersonSelect = (type: number) => {
  currentType.value = type;
  personSelection.value = []; // 清空之前的选择
  personSelectOpen.value = true;
  handlePersonQuery();
};
/** 处理人员多选 */
const handlePersonSelectionChange = (selection: PersonVO[]) => {
  personSelection.value = selection;
};
/** 确认选择人员 */
const handlePersonSelectConfirm = () => {
  if (!form.value.personBoList) {
    form.value.personBoList = [];
  }
  personSelection.value.forEach((item) => {
    // 根据 personId 和 类型 去重
    if (!form.value.personBoList.some((p: any) => p.personId === item.id && p.personType === currentType.value)) {
      form.value.personBoList.push({
        dutyId: form.value?.id,
        personId: item.id,
        personName: item.name,
        personTel: item.mobile,
        personDept: item.deptName,
        personPost: item.positionName,
        deptId: item.deptId,
        personType: currentType.value
      });
    }
  });
  personSelectOpen.value = false;
  // 手动触发校验
  dutyManageFormRef.value?.validateField('personBoList');
};
/** 移除人员 */
const removePerson = (type: number, index: number) => {
  // 找到该类型下第 index 个人的原始索引
  let count = 0;
  const realIndex = form.value.personBoList.findIndex((p: any) => {
    if (p.personType === type) {
      if (count === index) return true;
      count++;
    }
    return false;
  });
  if (realIndex !== -1) {
    form.value.personBoList.splice(realIndex, 1);
    // 手动触发校验
    dutyManageFormRef.value?.validateField('personBoList');
  }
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
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData, personBoList: [] };
  dutyManageFormRef.value?.resetFields();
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
  dateRangeDutyDate.value = [];
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: DutyManageVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加值班管理';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: DutyManageVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getDutyManage(_id);
  Object.assign(form.value, res.data);
  // 处理人员明细映射
  if (res.data.personList) {
    form.value.personBoList = [...res.data.personList];
  }
  dialog.visible = true;
  dialog.title = '修改值班管理';
};
/** 提交按钮 */
const submitForm = () => {
  dutyManageFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateDutyManage(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addDutyManage(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: DutyManageVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除值班管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delDutyManage(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'base/dutyManage/export',
    {
      ...queryParams.value
    },
    `值班管理信息${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
  getDeptTree();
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
<style scoped>
.w-full {
  width: 100%;
}
.section-container {
  padding: 10px;
  background-color: #fcfcfc;
  border: 1px solid #f0f0f0;
  border-radius: 4px;
}
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  font-weight: bold;
  color: #333;
}
.required-label::before {
  content: '*';
  color: #ff4949;
  margin-right: 4px;
}
/* 确保弹窗内所有表单组件宽度一致 */
:deep(.el-dialog .el-form-item__content > *) {
  width: 100% !important;
}
</style>