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
      <el-form ref="unitsBlacklistPersonFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">人员拉黑信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方单位" prop="thirdUnitId">
              <el-select v-model="form.thirdUnitId" :disabled="!isEdit" placeholder="请选择单位" class="w-full" filterable @change="handleUnitChange">
                <el-option v-for="item in unitOptions" :key="item.id" :label="item.unitName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第三方人员" prop="thirdUnitPersonId">
              <el-select v-model="form.thirdUnitPersonId" :disabled="!isEdit" placeholder="请选择人员" class="w-full" filterable>
                <el-option v-for="item in personOptions" :key="item.id" :label="item.personName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位编码" prop="thirdUnitCode">
              <el-input v-model="form.thirdUnitCode" :disabled="!isEdit" placeholder="请输入编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="黑名单开始日期" prop="blackListStart">
              <el-date-picker
                clearable
                v-model="form.blackListStart"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择开始日期"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="黑名单结束日期" prop="blackListEnd">
              <el-date-picker
                clearable
                v-model="form.blackListEnd"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择结束日期"
                class="w-full"
              >
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="黑名单状态" prop="blackStatus">
              <el-radio-group v-model="form.blackStatus" :disabled="!isEdit">
                <el-radio v-for="dict in third_units_blacklist_black_status" :key="dict.value" :value="parseInt(dict.value)">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="到期恢复" prop="expirationRecovery">
              <el-input v-model="form.expirationRecovery" :disabled="!isEdit" placeholder="请输入到期恢复" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="拉黑原因" prop="blackCause">
              <el-input v-model="form.blackCause" type="textarea" :disabled="!isEdit" placeholder="请输入拉黑原因" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="UnitsBlacklistPersonDetail" lang="ts">
import { getUnitsBlacklistPerson, addUnitsBlacklistPerson, updateUnitsBlacklistPerson } from '@/api/third/unitsBlacklistPerson';
import { UnitsBlacklistPersonForm } from '@/api/third/unitsBlacklistPerson/types';
import { listAllUnits } from '@/api/third/units';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { third_units_blacklist_black_status } = toRefs<any>(proxy?.useDict('third_units_blacklist_black_status'));
const title = ref('人员黑名单详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const unitsBlacklistPersonFormRef = ref<ElFormInstance>();
const unitOptions = ref<any[]>([]);
const personOptions = ref<any[]>([]);
const initFormData: UnitsBlacklistPersonForm = {
  id: undefined,
  blackCause: undefined,
  thirdUnitId: undefined,
  thirdUnitCode: undefined,
  thirdUnitPersonId: undefined,
  blackListStart: undefined,
  blackListEnd: undefined,
  blackStatus: undefined,
  expirationRecovery: undefined
};
const form = ref<UnitsBlacklistPersonForm>({ ...initFormData });
const rules = reactive({
  blackCause: [{ required: true, message: '拉黑原因不能为空', trigger: 'blur' }],
  thirdUnitId: [{ required: true, message: '单位不能为空', trigger: 'change' }],
  thirdUnitCode: [{ required: true, message: '单位编码不能为空', trigger: 'blur' }],
  thirdUnitPersonId: [{ required: true, message: '人员不能为空', trigger: 'change' }],
  blackListStart: [{ required: true, message: '开始日期不能为空', trigger: 'blur' }],
  blackListEnd: [{ required: true, message: '结束日期不能为空', trigger: 'blur' }]
});
/** 查询单位列表 */
const getUnitsList = async () => {
  const res = await listAllUnits();
  unitOptions.value = res.data || [];
};
/** 查询人员列表 */
const getPersonList = async (unitId?: string | number) => {
  const query: any = {};
  if (unitId) {
    query.thirdUnitsId = unitId;
  }
  const res = await listAllUnitsPerson(query);
  personOptions.value = res.data || [];
};
/** 单位切换处理 */
const handleUnitChange = (val: string | number) => {
  const unit = unitOptions.value.find((item) => item.id === val);
  if (unit) {
    form.value.thirdUnitCode = unit.unitCode;
  }
  form.value.thirdUnitPersonId = undefined;
  getPersonList(val);
};
/** 提交按钮 */
const submitForm = () => {
  unitsBlacklistPersonFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateUnitsBlacklistPerson(form.value);
        } else {
          await addUnitsBlacklistPerson(form.value);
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
  const obj = { path: '/third/unitsBlacklistPerson' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getUnitsBlacklistPerson(idValue);
    Object.assign(form.value, res.data);
    if (form.value.thirdUnitId) {
      getPersonList(form.value.thirdUnitId);
    }
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getUnitsList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['third:unitsBlacklistPerson:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改人员黑名单信息' : '查看人员黑名单详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加人员黑名单';
    isEdit.value = true;
    form.value = { ...initFormData };
    getPersonList();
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
</style>