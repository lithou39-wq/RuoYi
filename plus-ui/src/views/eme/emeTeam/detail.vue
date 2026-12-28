<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="emeTeamFormRef" :model="form" :rules="rules" label-width="140px">
        <div class="form-section-title">队伍基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="队伍编码" prop="unitCode">
              <el-input v-model="form.unitCode" :disabled="!isEdit" placeholder="请输入队伍编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="队伍名称" prop="unitName">
              <el-input v-model="form.unitName" :disabled="!isEdit" placeholder="请输入队伍名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="成立日期" prop="establishDate">
              <el-date-picker
                v-model="form.establishDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择成立日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">规模与等级</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="队伍分类" prop="unitType">
              <el-select v-model="form.unitType" :disabled="!isEdit" placeholder="请选择队伍分类" class="w-full">
                <el-option v-for="dict in eme_eme_team_unit_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="队伍建制" prop="unitSize">
              <el-select v-model="form.unitSize" :disabled="!isEdit" placeholder="请选择队伍建制" class="w-full">
                <el-option v-for="dict in eme_eme_team_unit_size" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="擅长事故" prop="goodAccidentType">
              <el-select v-model="form.goodAccidentType" :disabled="!isEdit" placeholder="请选择擅长事故" class="w-full">
                <el-option v-for="dict in eme_eme_team_good_accident_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准化等级" prop="standardLevel">
              <el-select v-model="form.standardLevel" :disabled="!isEdit" placeholder="请选择标准化等级" class="w-full">
                <el-option v-for="dict in eme_eme_team_standard_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="总人数" prop="total">
              <el-input-number
                v-model="form.total"
                :disabled="!isEdit"
                placeholder="请输入总人数"
                :controls="false"
                align="left"
                :precision="0"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="值班室电话" prop="dutyTel">
              <el-input v-model="form.dutyTel" :disabled="!isEdit" placeholder="请输入值班室电话" />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">联络与描述</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人手机号" prop="leaderTel">
              <el-input v-model="form.leaderTel" :disabled="!isEdit" placeholder="请输入负责人手机号" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" :disabled="!isEdit" placeholder="请输入地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="主要装备描述" prop="mainEquipment">
              <el-input
                v-model="form.mainEquipment"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入主要装备描述"
                maxlength="2000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="专长描述" prop="specialtyDescription">
              <el-input
                v-model="form.specialtyDescription"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入专长描述"
                maxlength="2000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="救援经历" prop="rescueExperience">
              <el-input
                v-model="form.rescueExperience"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                placeholder="请输入救援经历"
                maxlength="2000"
                show-word-limit
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标" prop="geo">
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
<script setup name="EmeTeamDetail" lang="ts">
import { getEmeTeam, addEmeTeam, updateEmeTeam } from '@/api/eme/emeTeam';
import { EmeTeamForm } from '@/api/eme/emeTeam/types';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_team_good_accident_type, eme_eme_team_unit_size, eme_eme_team_unit_type, eme_eme_team_standard_level } = toRefs<any>(
  proxy?.useDict('eme_eme_team_good_accident_type', 'eme_eme_team_unit_size', 'eme_eme_team_unit_type', 'eme_eme_team_standard_level')
);
const title = ref('');
const isEdit = ref(false);
const buttonLoading = ref(false);
const loading = ref(false);
const emeTeamFormRef = ref<ElFormInstance>();
const initFormData: EmeTeamForm = {
  id: undefined,
  areaCode: undefined,
  unitCode: undefined,
  unitName: undefined,
  unitType: undefined,
  unitSize: undefined,
  goodAccidentType: undefined,
  standardLevel: undefined,
  establishDate: undefined,
  dutyTel: undefined,
  total: undefined,
  leader: undefined,
  leaderTel: undefined,
  address: undefined,
  mainEquipment: undefined,
  specialtyDescription: undefined,
  rescueExperience: undefined,
  geo: undefined
};
const data = reactive({
  form: { ...initFormData },
  rules: {
    areaCode: [{ required: true, message: '行政区划不能为空', trigger: 'blur' }],
    unitCode: [{ required: true, message: '队伍编码不能为空', trigger: 'blur' }],
    unitName: [{ required: true, message: '队伍名称不能为空', trigger: 'blur' }],
    unitType: [{ required: true, message: '队伍分类不能为空', trigger: 'change' }],
    unitSize: [{ required: true, message: '队伍建制不能为空', trigger: 'change' }],
    goodAccidentType: [{ required: true, message: '擅长事故不能为空', trigger: 'change' }],
    standardLevel: [{ required: true, message: '标准化等级不能为空', trigger: 'change' }],
    establishDate: [{ required: true, message: '成立日期不能为空', trigger: 'blur' }],
    dutyTel: [
      { required: true, message: '值班室电话不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    total: [{ required: true, message: '总人数不能为空', trigger: 'blur' }],
    leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
    leaderTel: [
      { required: true, message: '负责人手机号不能为空', trigger: 'blur' },
      { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
    ],
    address: [{ required: true, message: '地址不能为空', trigger: 'blur' }],
    geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
  }
});
const { form, rules } = toRefs(data);
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmeTeam(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/resource/emeTeam' });
};
/** 提交按钮 */
const submitForm = () => {
  emeTeamFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateEmeTeam(form.value);
        } else {
          await addEmeTeam(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeTeam:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急救援队伍' : '查看应急救援队伍详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急救援队伍';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>