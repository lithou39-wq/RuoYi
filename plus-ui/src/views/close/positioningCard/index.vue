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
              <el-form ref="queryFormRef" :model="queryParams" :inline="true" :label-width="100">
                <el-form-item label="定位卡名称" prop="cardName">
                  <el-input v-model="queryParams.cardName" placeholder="请输入定位卡名称" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="定位卡编码" prop="cardCode" :label-width="100">
                  <el-input v-model="queryParams.cardCode" placeholder="请输入定位卡编码" clearable @keyup.enter="handleQuery" />
                </el-form-item>
                <el-form-item label="在线状态" prop="onlineStatus" :label-width="100">
                  <el-select v-model="queryParams.onlineStatus" placeholder="请选择在线状态" clearable>
                    <el-option
                      v-for="dict in close_positioning_card_online_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    />
                  </el-select>
                </el-form-item>
                <el-form-item label="定位卡状态" prop="bindStatus">
                  <el-select v-model="queryParams.bindStatus" placeholder="请选择定位卡状态" clearable>
                    <el-option
                      v-for="dict in close_positioning_card_bind_status"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    />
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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['close:positioningCard:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="View" :disabled="single" @click="handleUpdate()" v-hasPermi="['close:positioningCard:query']"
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
                  v-hasPermi="['close:positioningCard:edit']"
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
                  v-hasPermi="['close:positioningCard:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['close:positioningCard:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>

          <el-table v-loading="loading" border :data="positioningCardList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="定位卡名称" align="center" prop="cardName" />
            <el-table-column label="定位卡编码" align="center" prop="cardCode" />
            <el-table-column label="定位卡电量" align="center" prop="power" />
            <el-table-column label="在线状态" align="center" prop="onlineStatus">
              <template #default="scope">
                <dict-tag :options="close_positioning_card_online_status" :value="scope.row.onlineStatus" />
              </template>
            </el-table-column>
            <el-table-column label="定位卡状态" align="center" prop="bindStatus">
              <template #default="scope">
                <dict-tag :options="close_positioning_card_bind_status" :value="scope.row.bindStatus" />
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="View"
                    @click="handleUpdate(scope.row, false)"
                    v-hasPermi="['close:positioningCard:query']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row, true)"
                    v-hasPermi="['close:positioningCard:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['close:positioningCard:remove']"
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

<script setup name="PositioningCard" lang="ts">
import { ref, reactive, onMounted, getCurrentInstance, ComponentInternalInstance, toRefs, computed } from 'vue';
import type { ElFormInstance } from 'element-plus';
import { listPositioningCard, delPositioningCard } from '@/api/close/positioningCard';
import { PositioningCardVO, PositioningCardQuery } from '@/api/close/positioningCard/types';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { close_positioning_card_online_status, close_positioning_card_bind_status } = toRefs<any>(
  proxy?.useDict('close_positioning_card_online_status', 'close_positioning_card_bind_status')
);

const positioningCardList = ref<PositioningCardVO[]>([]);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();

const queryParams = reactive<PositioningCardQuery>({
  pageNum: 1,
  pageSize: 10,
  cardName: undefined,
  cardCode: undefined,
  power: undefined,
  onlineStatus: undefined,
  bindStatus: undefined,
  geo: undefined,
  deptId: undefined,
  tenantId: undefined,
  params: {}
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

/** 查询定位卡管理列表 */
const getList = async () => {
  loading.value = true;
  try {
    const res = await listPositioningCard(queryParams);
    positioningCardList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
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
const handleSelectionChange = (selection: PositioningCardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  proxy?.$router.push('/close/cardOrAccess/positioningCard/add');
};

/** 修改按钮操作 */
const handleUpdate = (row?: PositioningCardVO, isEditMode = false) => {
  const _id = row?.id || ids.value[0];
  proxy?.$router.push(`/close/cardOrAccess/positioningCard/${_id}?edit=${isEditMode}`);
};

/** 删除按钮操作 */
const handleDelete = async (row?: PositioningCardVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除定位卡管理编号为"' + _ids + '"的数据项？');
  await delPositioningCard(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'close/positioningCard/export',
    {
      ...queryParams
    },
    `定位卡${new Date().getTime()}.xlsx`
  );
};

onMounted(() => {
  getList();
});
</script>
