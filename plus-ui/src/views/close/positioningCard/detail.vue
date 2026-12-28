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
      <el-form ref="positioningCardFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="定位卡名称" prop="cardName">
              <el-input v-model="form.cardName" placeholder="请输入定位卡名称" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="定位卡编码" prop="cardCode">
              <el-input v-model="form.cardCode" placeholder="请输入定位卡编码" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="定位卡电量" prop="power">
              <el-input-number
                v-model="form.power"
                placeholder="请输入定位卡电量"
                :disabled="!isEdit"
                :min="0"
                :max="100"
                :controls="false"
                align="left"
                :precision="0"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="在线状态" prop="onlineStatus">
              <el-radio-group v-model="form.onlineStatus" :disabled="!isEdit">
                <el-radio v-for="dict in close_positioning_card_online_status" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="定位卡状态" prop="bindStatus">
              <el-radio-group v-model="form.bindStatus" :disabled="!isEdit">
                <el-radio v-for="dict in close_positioning_card_bind_status" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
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
<script setup name="PositioningCardDetail" lang="ts">
import { ref, reactive, onMounted, getCurrentInstance, ComponentInternalInstance, toRefs } from 'vue';
import { checkPermi } from '@/utils/permission';
import { getPositioningCard, addPositioningCard, updatePositioningCard } from '@/api/close/positioningCard';
import { PositioningCardForm } from '@/api/close/positioningCard/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';

const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { close_positioning_card_online_status, close_positioning_card_bind_status } = toRefs<any>(
  proxy?.useDict('close_positioning_card_online_status', 'close_positioning_card_bind_status')
);

const title = ref('定位卡详情');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const positioningCardFormRef = ref<ElFormInstance>();

const initFormData: PositioningCardForm = {
  id: undefined,
  cardName: undefined,
  cardCode: undefined,
  power: undefined,
  onlineStatus: undefined,
  bindStatus: undefined,
  geo: undefined,
  deptId: undefined
};

const form = ref<PositioningCardForm>({ ...initFormData });

const rules = reactive({
  cardName: [{ required: true, message: '定位卡名称不能为空', trigger: 'blur' }],
  cardCode: [{ required: true, message: '定位卡编码不能为空', trigger: 'blur' }],
  onlineStatus: [{ required: true, message: '在线状态不能为空', trigger: 'change' }],
  bindStatus: [{ required: true, message: '定位卡状态不能为空', trigger: 'change' }]
});

/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getPositioningCard(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};

/** 提交按钮 */
const submitForm = () => {
  positioningCardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePositioningCard(form.value);
        } else {
          await addPositioningCard(form.value);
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
  const obj = { path: '/close/cardOrAccess/positioningCard' };
  proxy?.$tab.closeOpenPage(obj);
};

onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['close:positioningCard:edit']);
  if (routeId && routeId !== 'add') {
    title.value = editParam ? '修改定位卡信息' : '查看定位卡详情';
    isEdit.value = editParam && hasEditPermi;
    getDetail(routeId);
  } else {
    title.value = '添加定位卡信息';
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
.w-full {
  width: 100%;
}
</style>
