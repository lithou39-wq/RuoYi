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
      <el-form ref="zoneInfoFormRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">区域基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域名称" prop="zoneName">
              <el-input v-model="form.zoneName" placeholder="请输入区域名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域类型" prop="zoneType">
              <el-select v-model="form.zoneType" placeholder="请选择区域类型" class="w-full" :disabled="!isEdit">
                <el-option v-for="dict in pls_zone_info_zone_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="区域负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入区域负责人" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人电话" prop="leaderTel">
              <el-input v-model="form.leaderTel" placeholder="请输入联系电话" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">区域空间信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="区域边界" prop="geo">
              <div class="w-full h-[500px] relative border border-gray-200 rounded overflow-hidden">
                <CesiumMap v-model:geo="form.geo" :isEdit="isEdit" :drawMode="isEdit ? 'draw' : 'view'" limitType="polygon" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="ZoneInfoDetail" lang="ts">
import { getZoneInfo, addZoneInfo, updateZoneInfo } from '@/api/pls/zoneInfo';
import { ZoneInfoForm } from '@/api/pls/zoneInfo/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_zone_info_zone_type } = toRefs<any>(proxy?.useDict('pls_zone_info_zone_type'));
const title = ref('区域边界详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const zoneInfoFormRef = ref<ElFormInstance>();
const initFormData: ZoneInfoForm = {
  id: undefined,
  zoneName: undefined,
  zoneType: undefined,
  leader: undefined,
  leaderTel: undefined,
  geo: undefined
};
const form = ref<ZoneInfoForm>({ ...initFormData });
const rules = reactive({
  zoneName: [{ required: true, message: '区域名称不能为空', trigger: 'blur' }],
  zoneType: [{ required: true, message: '区域类型不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标面不能为空', trigger: 'blur' }],
  leaderTel: [{ pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }]
});
/** 查询详情 */
const getDetail = async (targetId: string | number) => {
  loading.value = true;
  try {
    const res = await getZoneInfo(targetId);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  zoneInfoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateZoneInfo(form.value);
        } else {
          await addZoneInfo(form.value);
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
  const obj = { path: '/pls/zoneInfo' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '区域边界详情';
    isEdit.value = false;
    getDetail(routeId);
  } else {
    handleCancel();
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