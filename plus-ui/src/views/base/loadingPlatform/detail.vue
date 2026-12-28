<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="loadingPlatformFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装卸台名称" prop="loadingPlatformName">
              <el-input v-model="form.loadingPlatformName" :disabled="!isEdit" placeholder="请输入装卸台名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装卸台编码" prop="loadingPlatformCode">
              <el-input v-model="form.loadingPlatformCode" :disabled="!isEdit" placeholder="请输入装卸台编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装卸台类型" prop="storeType">
              <el-select v-model="form.storeType" :disabled="!isEdit" placeholder="请选择装卸台类型" class="w-full">
                <el-option v-for="dict in base_loading_platform_store_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="使用状态" prop="runningStatus">
              <el-select v-model="form.runningStatus" :disabled="!isEdit" placeholder="请选择使用状态" class="w-full">
                <el-option v-for="dict in base_tank_equip_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">关联与属性</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择所属重大危险源" filterable class="w-full">
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装卸物质名称" prop="casName">
              <el-input v-model="form.casName" :disabled="!isEdit" placeholder="请输入装卸物质名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="CAS 号" prop="casNo">
              <el-input v-model="form.casNo" :disabled="!isEdit" placeholder="请输入CAS 号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">日期管理</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投产日期" prop="startDate">
              <el-date-picker
                v-model="form.startDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投产日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="建设日期" prop="buildDate">
              <el-date-picker
                v-model="form.buildDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择建设日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">位置信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="所在位置" prop="address">
              <el-input v-model="form.address" :disabled="!isEdit" type="textarea" placeholder="请输入详细位置" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="LoadingPlatformDetail" lang="ts">
import { getLoadingPlatform, addLoadingPlatform, updateLoadingPlatform } from '@/api/base/loadingPlatform';
import { LoadingPlatformForm } from '@/api/base/loadingPlatform/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_loading_platform_store_type, base_tank_equip_status } = toRefs<any>(
  proxy?.useDict('base_loading_platform_store_type', 'base_tank_equip_status')
);
const title = ref('装卸台详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const loadingPlatformFormRef = ref<ElFormInstance>();
const dangerOptions = ref<DangerVO[]>([]);
const initFormData: LoadingPlatformForm = {
  id: undefined,
  loadingPlatformName: undefined,
  loadingPlatformCode: undefined,
  dangerId: undefined,
  storeType: undefined,
  startDate: undefined,
  buildDate: undefined,
  casName: undefined,
  casNo: undefined,
  address: undefined,
  geo: undefined,
  runningStatus: undefined
};
const form = ref<LoadingPlatformForm>({ ...initFormData });
const rules = reactive({
  loadingPlatformName: [{ required: true, message: '装卸台名称不能为空', trigger: 'blur' }],
  loadingPlatformCode: [{ required: true, message: '装卸台编码不能为空', trigger: 'blur' }],
  storeType: [{ required: true, message: '装卸台类型不能为空', trigger: 'change' }],
  address: [{ required: true, message: '所在位置不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'change' }],
  runningStatus: [{ required: true, message: '使用状态不能为空', trigger: 'change' }]
});
/** 查询重大危险源列表 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 提交按钮 */
const submitForm = () => {
  loadingPlatformFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateLoadingPlatform(form.value);
        } else {
          await addLoadingPlatform(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/base/importDevice/loadingPlatform' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getLoadingPlatform(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:loadingPlatform:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改装卸平台信息' : '查看装卸平台详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增装卸台';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped>
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.flex {
  display: flex;
}
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
.h-\[600px\] {
  height: 600px;
}
</style>