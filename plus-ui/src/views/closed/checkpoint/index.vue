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
              <el-form ref="queryFormRef" :model="queryParams" label-width="100px">
                <el-row :gutter="20">
                  <el-col :span="6">
                    <el-form-item label="卡口名称" prop="name">
                      <el-input v-model="queryParams.name" placeholder="请输入卡口名称" clearable @keyup.enter="handleQuery" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="6">
                    <el-form-item label="卡口编码" prop="code">
                      <el-input v-model="queryParams.code" placeholder="请输入卡口编码" clearable @keyup.enter="handleQuery" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="6">
                    <el-form-item label="设备类型" prop="type">
                      <el-select v-model="queryParams.type" placeholder="请选择设备类型" clearable>
                        <el-option v-for="dict in base_sensor_poi_type" :key="dict.value" :label="dict.label" :value="dict.value"/>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="6">
                    <el-form-item label="进出类型" prop="inOut">
                      <el-select v-model="queryParams.inOut" placeholder="请选择进出类型" clearable>
                        <el-option v-for="dict in close_car_access_record_in_or_out" :key="dict.value" :label="dict.label" :value="dict.value"/>
                      </el-select>
                    </el-form-item>
                  </el-col>
                </el-row>
                <el-row :gutter="20" style="margin-top: 10px;">
                  <el-col :span="6">
                    <el-form-item label="区域负责人" prop="leader">
                      <el-input v-model="queryParams.leader" placeholder="请输入区域负责人" clearable @keyup.enter="handleQuery" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="6">
                    <el-form-item label="负责人电话" prop="leaderTel">
                      <el-input v-model="queryParams.leaderTel" placeholder="请输入负责人电话" clearable @keyup.enter="handleQuery" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="6">
                    <el-form-item label="设备状态" prop="status">
                      <el-select v-model="queryParams.status" placeholder="请选择设备状态" clearable>
                        <el-option v-for="dict in base_equipment_record_equipment_status" :key="dict.value" :label="dict.label" :value="dict.value"/>
                      </el-select>
                    </el-form-item>
                  </el-col>
                  <el-col :span="6" class="flex items-center">
                    <el-button type="primary" :icon="Search" @click="handleQuery" class="mr-2">搜索</el-button>
                    <el-button :icon="Refresh" @click="resetQuery">重置</el-button>
                  </el-col>
                </el-row>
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
                <el-button type="primary" plain :icon="Plus" @click="handleAdd" v-hasPermi="['closed:checkpoint:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain :icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['closed:checkpoint:edit']">修改</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" plain :icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['closed:checkpoint:remove']">删除</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain :icon="Download" @click="handleExport" v-hasPermi="['closed:checkpoint:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>

          <el-table v-loading="loading" border :data="checkpointList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="卡口名称" align="center" prop="name" />
            <el-table-column label="卡口编码" align="center" prop="code" />
            <el-table-column label="设备类型" align="center" prop="type">
              <template #default="scope">
                <dict-tag :options="base_sensor_poi_type" :value="scope.row.type"/>
              </template>
            </el-table-column>
            <el-table-column label="进出类型" align="center" prop="inOut">
              <template #default="scope">
                <dict-tag :options="close_car_access_record_in_or_out" :value="scope.row.inOut"/>
              </template>
            </el-table-column>
            <el-table-column label="区域负责人" align="center" prop="leader" />
            <el-table-column label="手机号" align="center" prop="leaderTel">
              <template #default="scope">
                <span>{{ scope.row.leaderTel ? (scope.row.leaderTel as string).replace(/(\d{3})\d{4}(\d{4})/, '$1****$2') : '' }}</span>
              </template>
            </el-table-column>
            <el-table-column label="设备状态" align="center" prop="status">
              <template #default="scope">
                <dict-tag :options="base_equipment_record_equipment_status" :value="scope.row.status"/>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" :icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['closed:checkpoint:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button link type="primary" :icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['closed:checkpoint:remove']"></el-button>
                </el-tooltip>
              </template>
            </el-table-column>
          </el-table>

          <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Checkpoint" lang="ts">
import { ref, toRefs, getCurrentInstance, onMounted, onActivated, type ComponentInternalInstance, reactive } from 'vue';
import { listCheckpoint, delCheckpoint } from '@/api/closed/checkpoint';
import { CheckpointVO, CheckpointQuery } from '@/api/closed/checkpoint/types';
import { Plus, Edit, Delete, Download, Search, Refresh, Expand, Fold } from '@element-plus/icons-vue';
import { useRouter } from 'vue-router';
import { useUserStore } from '@/store/modules/user';
import CompanyTree from '@/components/CompanyTree/index.vue';
import type { ElFormInstance } from 'element-plus';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const { base_sensor_poi_type, base_equipment_record_equipment_status, close_car_access_record_in_or_out } = toRefs<any>(proxy?.useDict('base_sensor_poi_type', 'base_equipment_record_equipment_status', 'close_car_access_record_in_or_out'));

const checkpointList = ref<CheckpointVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();

const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    code: undefined,
    type: undefined,
    inOut: undefined,
    leader: undefined,
    leaderTel: undefined,
    geo: undefined,
    status: undefined,
    params: {}
  }
});

const { queryParams } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res = await listCheckpoint(queryParams.value);
  checkpointList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

const handleSelectionChange = (selection: CheckpointVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

const handleAdd = () => {
  router.push('/close/card/cardOrAccess/checkpoint/add');
}

const handleUpdate = (row?: CheckpointVO) => {
  const _id = row?.id || ids.value[0];
  router.push(`/close/card/cardOrAccess/checkpoint/${_id}?edit=true`);
}

const handleDelete = async (row?: CheckpointVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除卡口管理编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delCheckpoint(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
}

const handleExport = () => {
  proxy?.download('closed/checkpoint/export', {
    ...queryParams.value
  }, `checkpoint_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});

onActivated(() => {
  getList();
});

const userStore = useUserStore();
const isSuperTenant = ref(userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  queryParams.value.tenantId = tenantId;
  getList();
}
</script>
