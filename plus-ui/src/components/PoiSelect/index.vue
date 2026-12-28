<template>
  <div class="poi-select-container" @mouseenter="isHover = true" @mouseleave="isHover = false">
    <el-popover
      placement="bottom-start"
      :width="650"
      trigger="click"
      v-model:visible="visible"
      @show="handlePopoverShow"
      :disabled="disabled"
    >
      <template #reference>
        <el-input
          v-model="displayName"
          :placeholder="placeholder"
          readonly
          class="cursor-pointer"
          :disabled="disabled"
        >
          <template #suffix>
            <!-- 手动实现清空按钮：当有值、可清空、悬浮且非禁用时显示 CircleClose -->
            <el-icon 
              v-if="clearable && displayName && isHover && !disabled" 
              class="clear-icon" 
              @click.stop="handleClear"
            >
              <CircleClose />
            </el-icon>
            <el-icon v-else class="el-input__icon"><ArrowDown /></el-icon>
          </template>
        </el-input>
      </template>

      <div class="popover-content">
        <el-tabs v-model="activeTab" @tab-change="handleTabChange">
          <el-tab-pane
            v-for="dict in base_sensor_poi_type"
            :key="dict.value"
            :label="dict.label"
            :name="dict.value"
          >
            <div class="search-bar flex gap-2 mb-2">
              <el-input
                v-model="queryParams.searchKey"
                :placeholder="'请输入' + dict.label + '名称'"
                clearable
                size="small"
                @keyup.enter="handleQuery"
              />
              <el-button type="primary" size="small" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button size="small" icon="Refresh" @click="resetQuery">重置</el-button>
            </div>

            <el-table
              ref="poiTableRef"
              v-loading="loading"
              :data="listData"
              size="small"
              height="300"
              @row-click="handleRowClick"
              @selection-change="handleSelectionChange"
              :row-key="getRowKey"
              highlight-current-row
            >
              <el-table-column v-if="multiple" type="selection" width="50" align="center" :reserve-selection="true" />
              <el-table-column type="index" label="序号" width="60" align="center" />
              <el-table-column :label="dict.label + '名称'" align="left" prop="normalizedName" show-overflow-tooltip />
            </el-table>

            <div class="footer-container mt-2 flex justify-between items-center">
              <div class="selected-count text-xs text-blue-500 font-bold">
                <span v-if="multiple">当前分类已选 {{ currentTabSelectedCount }} 项</span>
              </div>
              <div class="pagination-and-buttons flex items-center gap-4">
                <el-pagination
                  v-model:current-page="queryParams.pageNum"
                  v-model:page-size="queryParams.pageSize"
                  :total="total"
                  layout="prev, pager, next"
                  small
                  @current-change="getList"
                />
                <div v-if="multiple" class="action-buttons flex gap-2 ml-4">
                  <el-button size="small" @click="visible = false">取消</el-button>
                  <el-button type="primary" size="small" @click="handleConfirm">确定</el-button>
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </el-popover>
  </div>
</template>

<script setup name="PoiSelect" lang="ts">
import { listTank } from '@/api/base/tank';
import { listTankArea } from '@/api/base/tankArea';
import { listWarehouse } from '@/api/base/warehouse';
import { listWarehouseArea } from '@/api/base/warehouseArea';
import { listProductionFacility } from '@/api/base/productionFacility';
import { listEquipmentRecord } from '@/api/base/equipmentRecord';
import { ComponentInternalInstance, nextTick } from 'vue';
import { ArrowDown, CircleClose } from '@element-plus/icons-vue';

const props = defineProps({
  modelValue: [String, Number, Array],
  poiName: [String, Array],
  poiType: [String, Number, Array],
  placeholder: {
    type: String,
    default: '请选择设备/点位'
  },
  disabled: {
    type: Boolean,
    default: false
  },
  multiple: {
    type: Boolean,
    default: false
  },
  clearable: {
    type: Boolean,
    default: false
  }
});

const emit = defineEmits(['update:modelValue', 'update:poiName', 'update:poiType', 'change']);

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_sensor_poi_type } = toRefs<any>(proxy?.useDict('base_sensor_poi_type'));

const visible = ref(false);
const activeTab = ref('');
const loading = ref(false);
const isHover = ref(false);
const listData = ref<any[]>([]);
const total = ref(0);
const displayName = ref('');
const selectedRows = ref<any[]>([]);
const poiTableRef = ref();

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  searchKey: ''
});

const currentTabSelectedCount = computed(() => selectedRows.value.length);
const getRowKey = (row: any) => row.id;

const syncSelectionFromModel = () => {
  if (!props.multiple || !props.modelValue || !Array.isArray(props.modelValue)) return;
  const ids = props.modelValue.map(id => String(id));
  nextTick(() => {
    listData.value.forEach(row => {
      if (ids.includes(String(row.id))) {
        poiTableRef.value?.toggleRowSelection(row, true);
      }
    });
  });
};

watch(() => props.poiName, (val) => {
  if (Array.isArray(val)) {
    displayName.value = val.join(', ');
  } else {
    displayName.value = val || '';
  }
}, { immediate: true });

watch(base_sensor_poi_type, (val) => {
  if (val && val.length > 0 && !activeTab.value) {
    activeTab.value = props.poiType ? 
      (Array.isArray(props.poiType) ? String(props.poiType[0]) : String(props.poiType)) 
      : val[0].value;
  }
}, { immediate: true });

const handlePopoverShow = () => {
  if (props.poiType && !Array.isArray(props.poiType)) {
    activeTab.value = String(props.poiType);
  }
  selectedRows.value = [];
  getList();
};

const handleTabChange = () => { resetQuery(); };

const getList = async () => {
  if (!activeTab.value) return;
  loading.value = true;
  try {
    let res: any;
    const type = parseInt(activeTab.value);
    const query: any = { pageNum: queryParams.pageNum, pageSize: queryParams.pageSize };
    switch (type) {
      case 1: query.tankName = queryParams.searchKey; res = await listTank(query); break;
      case 2: query.warehouseName = queryParams.searchKey; res = await listWarehouse(query); break;
      case 3: query.productionFacilityName = queryParams.searchKey; res = await listProductionFacility(query); break;
      case 4: query.name = queryParams.searchKey; res = await listEquipmentRecord(query); break;
      case 5: query.tankAreaName = queryParams.searchKey; res = await listTankArea(query); break;
      case 6: query.warehouseAreaName = queryParams.searchKey; res = await listWarehouseArea(query); break;
      default: query.name = queryParams.searchKey; res = { rows: [], total: 0 };
    }
    if (res) {
      listData.value = res.rows.map((item: any) => ({
        ...item,
        normalizedName: item.tankName || item.warehouseName || item.productionFacilityName || item.tankAreaName || item.warehouseAreaName || item.name || item.equipmentName
      }));
      total.value = res.total;
      if (props.multiple) syncSelectionFromModel();
    }
  } catch (error) {
    console.error('Fetch POI list error:', error);
  } finally {
    loading.value = false;
  }
};

const handleQuery = () => { queryParams.pageNum = 1; getList(); };
const resetQuery = () => { queryParams.searchKey = ''; queryParams.pageNum = 1; getList(); };

const handleSelectionChange = (selection: any[]) => {
  if (props.multiple) selectedRows.value = selection;
};

const handleRowClick = (row: any) => {
  if (!props.multiple) {
    const finalName = row.normalizedName;
    displayName.value = finalName;
    emit('update:modelValue', row.id);
    emit('update:poiName', finalName);
    emit('update:poiType', parseInt(activeTab.value));
    emit('change', row);
    visible.value = false;
  } else {
    poiTableRef.value?.toggleRowSelection(row);
  }
};

const handleConfirm = () => {
  if (!selectedRows.value.length) {
    proxy?.$modal.msgWarning('请选择至少一项');
    return;
  }
  const ids = selectedRows.value.map(r => r.id);
  const names = selectedRows.value.map(r => r.normalizedName);
  emit('update:modelValue', ids);
  emit('update:poiName', names);
  emit('update:poiType', parseInt(activeTab.value));
  emit('change', selectedRows.value);
  visible.value = false;
};

const handleClear = () => {
  displayName.value = '';
  const emptyValue = props.multiple ? [] : undefined;
  emit('update:modelValue', emptyValue);
  emit('update:poiName', Array.isArray(emptyValue) ? [] : '');
  emit('update:poiType', undefined);
  emit('change', null);
  poiTableRef.value?.clearSelection();
  selectedRows.value = [];
  setTimeout(() => { visible.value = false; }, 50);
};
</script>

<style scoped lang="scss">
.poi-select-container { width: 100%; position: relative; }
.popover-content { padding: 10px; }
.search-bar { display: flex; align-items: center; }
.cursor-pointer { 
  :deep(.el-input__inner) { 
    cursor: pointer; 
  }
}

.clear-icon {
  cursor: pointer;
  color: #ccc;
  transition: color 0.3s;
  &:hover {
    color: #909399;
  }
}

.footer-container { border-top: 1px solid #f0f0f0; padding-top: 10px; }
.text-xs { font-size: 0.75rem; }
.text-blue-500 { color: #3b82f6; }
.font-bold { font-weight: 700; }
.mt-2 { margin-top: 0.5rem; }
.mb-2 { margin-bottom: 0.5rem; }
.flex { display: flex; }
.gap-2 { gap: 0.5rem; }
.gap-4 { gap: 1rem; }
.ml-4 { margin-left: 1rem; }
.items-center { align-items: center; }
.justify-between { justify-content: space-between; }
</style>
