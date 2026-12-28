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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="80px">
                <el-form-item label="区域" prop="zoneId">
                  <el-select v-model="queryParams.zoneId" placeholder="请选择区域" clearable>
                    <el-option v-for="item in zoneList" :key="item.id" :label="item.zoneName" :value="item.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="报警类型" prop="alarmType">
                  <el-select v-model="queryParams.alarmType" placeholder="请选择报警类型" clearable>
                    <el-option v-for="dict in pls_person_alarm_alarm_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="人员类型" prop="personType">
                  <el-select v-model="queryParams.personType" placeholder="请选择人员类型" clearable>
                    <el-option v-for="dict in pls_gather_alarm_person_person_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="人员名称" prop="personName">
                  <el-input v-model="queryParams.personName" placeholder="请输入人员名称" clearable @keyup.enter="handleQuery" />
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
                <el-button
                  type="info"
                  plain
                  icon="View"
                  :disabled="single"
                  @click="handleUpdate(undefined, false)"
                  v-hasPermi="['pls:personAlarm:query']"
                  >查看</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['pls:personAlarm:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="personAlarmList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="人员名称" align="center" prop="personName" />
            <el-table-column label="报警类型" align="center" prop="alarmType">
              <template #default="scope">
                <dict-tag :options="pls_person_alarm_alarm_type" :value="scope.row.alarmType" />
              </template>
            </el-table-column>
            <el-table-column label="人员类型" align="center" prop="personType">
              <template #default="scope">
                <dict-tag :options="pls_gather_alarm_person_person_type" :value="scope.row.personType" />
              </template>
            </el-table-column>
            <el-table-column label="区域名称" align="center" prop="zoneName" />
            <el-table-column label="报警时间" align="center" prop="alarmTime" width="180">
              <template #default="scope">
                <span>{{ parseTime(scope.row.alarmTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="报警描述" align="center" prop="describe" show-overflow-tooltip />
            <el-table-column label="操作" align="center" fixed="right" width="150" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['pls:personAlarm:query']"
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
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="PersonAlarm" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import { listPersonAlarm, delPersonAlarm } from '@/api/pls/personAlarm';
import { PersonAlarmVO, PersonAlarmQuery } from '@/api/pls/personAlarm/types';
import { listAllZoneInfo } from '@/api/pls/zoneInfo';
import { ZoneInfoVO } from '@/api/pls/zoneInfo/types';
import { useRouter } from 'vue-router';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_person_alarm_alarm_type, pls_gather_alarm_person_person_type } = toRefs<any>(
  proxy?.useDict('pls_person_alarm_alarm_type', 'pls_gather_alarm_person_person_type')
);
const personAlarmList = ref<PersonAlarmVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const zoneList = ref<ZoneInfoVO[]>([]);
const queryFormRef = ref<ElFormInstance>();
const queryParams = reactive<PersonAlarmQuery>({
  pageNum: 1,
  pageSize: 10,
  zoneId: undefined,
  alarmType: undefined,
  personType: undefined,
  personName: undefined
});
/** 查询人员报警数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPersonAlarm(queryParams);
  personAlarmList.value = res.rows;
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
const handleSelectionChange = (selection: PersonAlarmVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  router.push('/pls/personAlarm/add');
};
/** 修改/查看按钮操作 */
const handleUpdate = (row?: PersonAlarmVO, isEditMode = true) => {
  const _id = row?.id || ids.value[0];
  router.push(`/pls/personAlarm/${_id}`);
};
/** 删除按钮操作 */
const handleDelete = async (row?: PersonAlarmVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除人员报警数据编号为"' + _ids + '"的数据项？');
  loading.value = true;
  await delPersonAlarm(_ids).finally(() => (loading.value = false));
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'pls/personAlarm/export',
    {
      ...queryParams
    },
    `人员报警数据${new Date().getTime()}.xlsx`
  );
};
/** 查询区域列表 */
const getZoneList = async () => {
  const res = await listAllZoneInfo();
  zoneList.value = res.data || [];
};
onMounted(() => {
  getList();
  getZoneList();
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