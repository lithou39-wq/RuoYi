<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="instrumentFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仪表编号" prop="instrumentCode">
              <el-input v-model="form.instrumentCode" placeholder="请输入仪表编号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仪表名称" prop="instrumentName">
              <el-input v-model="form.instrumentName" placeholder="请输入仪表名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仪表品牌" prop="instrumentBrand">
              <el-input v-model="form.instrumentBrand" placeholder="请输入仪表品牌" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仪表型号" prop="instrumentModel">
              <el-input v-model="form.instrumentModel" placeholder="请输入仪表型号" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仪表状态" prop="instrumentStatus">
              <el-radio-group v-model="form.instrumentStatus" :disabled="!isEdit">
                <el-radio v-for="dict in sys_pipe_state" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">安装信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联设备" prop="equipmentCode">
              <el-select v-model="form.equipmentCode" placeholder="请选择设备" clearable filterable class="w-full" :disabled="!isEdit">
                <el-option v-for="item in equipmentList" :key="item.id" :label="item.equipmentName" :value="item.equipmentCode" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安装时间" prop="instrumentDate">
              <el-date-picker
                clearable
                v-model="form.instrumentDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择安装时间"
                class="w-full"
                :disabled="!isEdit"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="仪表位置" prop="instrumentLocation">
              <el-input
                v-model="form.instrumentLocation"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入内容"
                :disabled="!isEdit"
              />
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
<script setup name="InstrumentDetail" lang="ts">
import { getInstrument, addInstrument, updateInstrument } from '@/api/utilities/instrument';
import { listAllEquipment } from '@/api/utilities/equipment';
import { InstrumentForm } from '@/api/utilities/instrument/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_pipe_state } = toRefs<any>(proxy?.useDict('sys_pipe_state'));
const title = ref('仪表详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const instrumentFormRef = ref<ElFormInstance>();
const equipmentList = ref<any[]>([]);
const initFormData: InstrumentForm = {
  id: undefined,
  equipmentCode: undefined,
  instrumentName: undefined,
  instrumentCode: undefined,
  instrumentLocation: undefined,
  instrumentDate: undefined,
  instrumentStatus: undefined,
  instrumentBrand: undefined,
  instrumentModel: undefined,
  geo: undefined
};
const form = ref<InstrumentForm>({ ...initFormData });
const rules = reactive({
  equipmentCode: [{ required: true, message: '设备编号不能为空', trigger: 'blur' }],
  instrumentName: [{ required: true, message: '仪表名称不能为空', trigger: 'blur' }],
  instrumentCode: [{ required: true, message: '仪表编号不能为空', trigger: 'blur' }],
  instrumentLocation: [{ required: true, message: '仪表位置不能为空', trigger: 'blur' }],
  instrumentDate: [{ required: true, message: '安装时间不能为空', trigger: 'blur' }],
  instrumentStatus: [{ required: true, message: '仪表状态不能为空', trigger: 'change' }],
  instrumentBrand: [{ required: true, message: '仪表品牌不能为空', trigger: 'blur' }],
  instrumentModel: [{ required: true, message: '仪表型号不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getInstrument(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  instrumentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateInstrument(form.value);
        } else {
          await addInstrument(form.value);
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
  const obj = { path: '/utilities/instrument' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 查询全部设备 */
const getEquipmentList = async () => {
  const res = await listAllEquipment();
  equipmentList.value = res.data || [];
};
onMounted(() => {
  getEquipmentList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改仪表信息' : '查看仪表详情';
    isEdit.value = editParam;
    getDetail(routeId);
  } else {
    title.value = '添加仪表信息';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
</style>