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
      <el-tabs v-model="activeTab">
        <!-- 基础信息 Tab -->
        <el-tab-pane label="基础信息" name="basic">
          <el-form ref="gatherAlarmFormRef" :model="form" :rules="rules" label-width="120px" class="mt-4">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="form-section-title">核心信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="聚集区域名称" prop="gatherAreaName">
                  <el-input v-model="form.gatherAreaName" placeholder="请输入聚集区域名称" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="聚集报警等级" prop="gatherLevel">
                  <el-select v-model="form.gatherLevel" placeholder="请选择" class="w-full" :disabled="!isEdit">
                    <el-option
                      v-for="dict in pls_gather_alarm_gather_level"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="聚集报警时间" prop="time">
                  <el-date-picker
                    clearable
                    v-model="form.time"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择聚集报警时间"
                    class="w-full"
                    :disabled="!isEdit"
                  >
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <div class="form-section-title">区域范围</div>
              </el-col>
              <el-col :span="24">
                <el-form-item label="聚集区域" prop="geo">
                  <div class="w-full h-[500px] relative border border-gray-200 rounded overflow-hidden">
                    <CesiumMap v-model:geo="form.geo" :isEdit="isEdit" :drawMode="isEdit ? 'draw' : 'view'" limitType="polygon" />
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <!-- 聚集人员 Tab -->
        <el-tab-pane label="聚集人员列表" name="person" :disabled="!form.id">
          <div class="mt-4">
            <el-table v-loading="personLoading" border :data="personList">
              <el-table-column label="人员类型" align="center" prop="personType">
                <template #default="scope">
                  <dict-tag :options="pls_gather_alarm_person_person_type" :value="scope.row.personType" />
                </template>
              </el-table-column>
              <el-table-column label="人员ID" align="center" prop="personId" />
              <el-table-column label="人员名称" align="center" prop="personName" />
              <el-table-column label="操作" align="center" width="150">
                <template #default="scope">
                  <el-button link type="primary" icon="View" @click="handleViewPerson(scope.row)" v-hasPermi="['pls:gatherAlarmPerson:query']"
                    >查看</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
    <!-- 聚集人员弹窗 -->
    <el-dialog :title="personDialog.title" v-model="personDialog.visible" width="800px" append-to-body>
      <el-form ref="personFormRef" :model="personForm" :rules="personRules" label-width="100px">
        <el-form-item label="人员类型" prop="personType">
          <el-select v-model="personForm.personType" placeholder="请选择人员类型" class="w-full" :disabled="true">
            <el-option
              v-for="dict in pls_gather_alarm_person_person_type"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人员ID" prop="personId">
          <el-input v-model="personForm.personId" placeholder="请输入人员ID" :disabled="true" />
        </el-form-item>
        <el-form-item label="人员名称" prop="personName">
          <el-input v-model="personForm.personName" placeholder="请输入人员名称" :disabled="true" />
        </el-form-item>
        <el-form-item label="地理位置" prop="geo">
          <div v-if="personDialog.visible" class="w-full h-[500px] relative border border-gray-200 rounded overflow-hidden">
            <CesiumMap v-model:geo="personForm.geo" drawMode="view" :disabled="true" limitType="point" />
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="personDialog.visible = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>
<script setup name="GatherAlarmDetail" lang="ts">
import { getGatherAlarm, addGatherAlarm, updateGatherAlarm } from '@/api/pls/gatherAlarm';
import { GatherAlarmForm } from '@/api/pls/gatherAlarm/types';
import {
  listAllGatherAlarmPerson,
  getGatherAlarmPerson,
  delGatherAlarmPerson,
  addGatherAlarmPerson,
  updateGatherAlarmPerson
} from '@/api/pls/gatherAlarmPerson';
import { GatherAlarmPersonVO, GatherAlarmPersonForm } from '@/api/pls/gatherAlarmPerson/types';
import { useRoute } from 'vue-router';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { pls_gather_alarm_gather_level, pls_gather_alarm_person_person_type } = toRefs<any>(
  proxy?.useDict('pls_gather_alarm_gather_level', 'pls_gather_alarm_person_person_type')
);
const title = ref('人员聚集详情');
const activeTab = ref('basic');
const loading = ref(false);
const isEdit = ref(false);
const buttonLoading = ref(false);
const id = ref<string | number>('');
const gatherAlarmFormRef = ref<ElFormInstance>();
// 聚集人员相关
const personList = ref<GatherAlarmPersonVO[]>([]);
const personLoading = ref(false);
const personDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: GatherAlarmForm = {
  id: undefined,
  gatherAreaName: undefined,
  gatherLevel: undefined,
  time: undefined,
  geo: undefined
};
const initPersonData: GatherAlarmPersonForm = {
  id: undefined,
  personId: undefined,
  gatherAlarmId: undefined,
  personName: undefined,
  personType: undefined,
  geo: undefined
};
const form = ref<GatherAlarmForm>({ ...initFormData });
const personForm = ref<GatherAlarmPersonForm>({ ...initPersonData });
const rules = reactive({
  gatherAreaName: [{ required: true, message: '聚集区域名称不能为空', trigger: 'blur' }],
  gatherLevel: [{ required: true, message: '聚集报警等级不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '聚集区域不能为空', trigger: 'blur' }]
});
const personRules = reactive({
  personName: [{ required: true, message: '人员名称不能为空', trigger: 'blur' }],
  personType: [{ required: true, message: '人员类型不能为空', trigger: 'change' }],
  personId: [{ required: true, message: '人员ID不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '地理位置不能为空', trigger: 'blur' }]
});
/** 查询主表详情 */
const getDetail = async (targetId: string | number) => {
  loading.value = true;
  try {
    const res = await getGatherAlarm(targetId);
    Object.assign(form.value, res.data);
    getPersonList();
  } finally {
    loading.value = false;
  }
};
/** 查询人员列表 */
const getPersonList = async () => {
  if (!form.value.id) return;
  personLoading.value = true;
  try {
    const res = await listAllGatherAlarmPerson({ gatherAlarmId: form.value.id } as any);
    personList.value = res.data || [];
  } finally {
    personLoading.value = false;
  }
};
/** 提交主表 */
const submitForm = () => {
  gatherAlarmFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateGatherAlarm(form.value);
        } else {
          await addGatherAlarm(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
const handleViewPerson = async (row: GatherAlarmPersonVO) => {
  const res = await getGatherAlarmPerson(row.id);
  personForm.value = res.data;
  personDialog.title = '查看聚集人员';
  personDialog.visible = true;
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/pls/gatherAlarm' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '人员聚集数据详情';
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
.mt-4 {
  margin-top: 1rem;
}
.mt-6 {
  margin-top: 1.5rem;
}
.mb8 {
  margin-bottom: 8px;
}
</style>