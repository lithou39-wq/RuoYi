<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="基本信息" name="basic">
          <el-form ref="emeAccidentFormRef" :model="form" :rules="rules" label-width="180px">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="事故名称" prop="accidentName">
                  <el-input
                    v-model="form.accidentName"
                    type="textarea"
                    placeholder="请输入事故名称"
                    :disabled="!isEdit"
                    maxlength="500"
                    :rows="3"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="事故发生时间" prop="accidentTime">
                  <el-date-picker
                    clearable
                    v-model="form.accidentTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择事故发生时间"
                    class="w-full"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="事故等级" prop="accidentLevel">
                  <el-select v-model="form.accidentLevel" placeholder="请选择事故等级" class="w-full" :disabled="!isEdit">
                    <el-option
                      v-for="dict in eme_eme_accident_accident_level"
                      :key="dict.value"
                      :label="dict.label"
                      :value="parseInt(dict.value)"
                    ></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="匹配相同事故类型的预案" prop="planId">
                  <el-select v-model="form.planId" placeholder="请选择关联预案" clearable filterable class="w-full" :disabled="!isEdit">
                    <el-option v-for="item in planList" :key="item.id" :label="item.planName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="涉及危险化学品" prop="sdsId">
                  <el-select
                    v-model="form.sdsId"
                    placeholder="请选择涉及危险化学品"
                    multiple
                    collapse-tags
                    collapse-tags-tooltip
                    clearable
                    filterable
                    class="w-full"
                    :disabled="!isEdit"
                  >
                    <el-option v-for="item in sdsList" :key="item.id" :label="item.sdsName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="事故装置" prop="accidentDevice">
                  <el-input v-model="form.accidentDevice" placeholder="请输入事故装置" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="事故类型" prop="accidentType">
                  <el-select
                    v-model="form.accidentType"
                    placeholder="请选择事故类型"
                    multiple
                    collapse-tags
                    collapse-tags-tooltip
                    clearable
                    filterable
                    class="w-full"
                    :disabled="!isEdit"
                  >
                    <el-option v-for="dict in eme_eme_plan_info_accident_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="事故地点" prop="accidentLocation">
                  <el-input
                    v-model="form.accidentLocation"
                    type="textarea"
                    :rows="2"
                    placeholder="请输入地点"
                    :disabled="!isEdit"
                    maxlength="500"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="事故描述" prop="accidentContent">
                  <el-input
                    v-model="form.accidentContent"
                    type="textarea"
                    :rows="3"
                    placeholder="请输入事故描述"
                    :disabled="!isEdit"
                    maxlength="2000"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="接警人" prop="dispatcher">
                  <el-input v-model="form.dispatcher" placeholder="请输入接警人" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报警人" prop="caller">
                  <el-input v-model="form.caller" placeholder="请输入报警人" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报警电话" prop="policeCall">
                  <el-input v-model="form.policeCall" placeholder="请输入报警电话" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="接警时间" prop="policeTime">
                  <el-date-picker
                    v-model="form.policeTime"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择接警时间"
                    class="w-full"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <div class="form-section-title">伤亡与受困情况</div>
              </el-col>
              <el-col :span="8">
                <el-form-item label="死亡人数" prop="deathToll">
                  <el-input-number
                    v-model="form.deathToll"
                    :precision="0"
                    align="left"
                    :controls="false"
                    class="w-full"
                    placeholder="请输入死亡人数"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="重伤人数" prop="seriouslyInjuredNumber">
                  <el-input-number
                    v-model="form.seriouslyInjuredNumber"
                    :precision="0"
                    align="left"
                    :controls="false"
                    class="w-full"
                    placeholder="请输入重伤人数"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="轻伤人数" prop="minorInjuriesNumber">
                  <el-input-number
                    v-model="form.minorInjuriesNumber"
                    :precision="0"
                    align="left"
                    :controls="false"
                    class="w-full"
                    placeholder="请输入轻伤人数"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="失踪人数" prop="missingNumber">
                  <el-input-number
                    v-model="form.missingNumber"
                    :precision="0"
                    align="left"
                    :controls="false"
                    class="w-full"
                    placeholder="请输入失踪人数"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="受困人数" prop="trappedNumber">
                  <el-input-number
                    v-model="form.trappedNumber"
                    :precision="0"
                    align="left"
                    :controls="false"
                    class="w-full"
                    placeholder="请输入受困人数"
                    :disabled="!isEdit"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <div class="form-section-title">处置详情</div>
              </el-col>
              <el-col :span="24">
                <el-form-item label="已采取措施" prop="accidentOverview">
                  <el-input
                    v-model="form.accidentOverview"
                    type="textarea"
                    :rows="3"
                    placeholder="请输入已采取措施"
                    :disabled="!isEdit"
                    maxlength="500"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="处置状态" prop="dispositionStatus">
                  <el-radio-group v-model="form.dispositionStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in eme_eme_accident_disposition_status" :key="dict.value" :value="parseInt(dict.value)">{{
                      dict.label
                    }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="事故状态" prop="accidentStatus">
                  <el-radio-group v-model="form.accidentStatus" :disabled="true">
                    <el-radio v-for="dict in eme_eme_accident_accident_status" :key="dict.value" :value="parseInt(dict.value)">{{
                      dict.label
                    }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="事故现场图片" prop="accidentPic">
                  <image-upload v-model="form.accidentPic" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="坐标点" prop="geo">
                  <div class="h-[400px] w-full border border-gray-200">
                    <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="续报记录" name="resubmit" v-if="form.id">
          <el-table v-loading="resubmitLoading" :data="resubmitList" border stripe>
            <el-table-column type="expand" width="60" align="center">
              <template #default="props">
                <el-card>
                  <template #header>事故现场图片</template>
                  <image-upload v-model="props.row.accidentPic" :disabled="true" :isShowTip="false" />
                </el-card>
              </template>
            </el-table-column>
            <el-table-column type="index" label="序号" width="60" align="center" />
            <el-table-column label="事故最新情况" align="center" prop="accidentLastSituation" show-overflow-tooltip />
            <el-table-column label="死亡人数" align="center" prop="deathToll" />
            <el-table-column label="重伤人数" align="center" prop="seriouslyInjuredNumber" />
            <el-table-column label="轻伤人数" align="center" prop="minorInjuriesNumber" />
            <el-table-column label="失踪人数" align="center" prop="missingNumber" />
            <el-table-column label="受困人数" align="center" prop="trappedNumber" />
            <el-table-column label="影响半径(米)" align="center" prop="radiusInfluence" />
            <el-table-column label="经济损失(万元)" align="center" prop="lossEconomic" />
            <el-table-column label="损失程度描述" align="center" prop="lossDegreeDesc" show-overflow-tooltip />
          </el-table>
          <pagination
            v-show="resubmitTotal > 0"
            :total="resubmitTotal"
            v-model:page="resubmitQueryParams.pageNum"
            v-model:limit="resubmitQueryParams.pageSize"
            @pagination="getResubmitList"
          />
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>
<script setup name="EmeAccidentDetail" lang="ts">
import { getEmeAccident, addEmeAccident, updateEmeAccident } from '@/api/eme/emeAccident';
import { listEmeAccidenttResubmit } from '@/api/eme/emeAccidenttResubmit';
import { listAllEmeSds } from '@/api/eme/emeSds';
import { listAllEmePlanInfo } from '@/api/eme/emePlanInfo';
import { checkPermi } from '@/utils/permission';
import CesiumMap from '@/components/CesiumMap/index.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { eme_eme_accident_accident_level, eme_eme_accident_accident_status, eme_eme_accident_disposition_status, eme_eme_plan_info_accident_type } =
  toRefs<any>(
    proxy?.useDict(
      'eme_eme_accident_accident_level',
      'eme_eme_accident_accident_status',
      'eme_eme_accident_disposition_status',
      'eme_eme_plan_info_accident_type'
    )
  );
const buttonLoading = ref(false);
const resubmitLoading = ref(false);
const title = ref('');
const activeTab = ref('basic');
const isEdit = ref(true);
const emeAccidentFormRef = ref<ElFormInstance>();
const resubmitList = ref<any[]>([]);
const resubmitTotal = ref(0);
const resubmitQueryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  accidentId: undefined as string | number | undefined
});
const form = ref<any>({
  id: undefined,
  accidentName: undefined,
  accidentTime: undefined,
  accidentLevel: undefined,
  planId: undefined,
  sdsId: undefined,
  accidentDevice: undefined,
  accidentType: undefined,
  accidentLocation: undefined,
  accidentContent: undefined,
  dispatcher: undefined,
  caller: undefined,
  policeCall: undefined,
  policeTime: undefined,
  deathToll: undefined,
  seriouslyInjuredNumber: undefined,
  minorInjuriesNumber: undefined,
  missingNumber: undefined,
  trappedNumber: undefined,
  accidentOverview: undefined,
  dispositionStatus: undefined,
  accidentPic: undefined,
  accidentStatus: 1,
  geo: undefined
});
const rules = reactive({
  accidentName: [{ required: true, message: '事故名称不能为空', trigger: 'blur' }],
  accidentTime: [{ required: true, message: '事故发生时间不能为空', trigger: 'blur' }],
  accidentLevel: [{ required: true, message: '事故等级不能为空', trigger: 'change' }],
  planId: [{ required: true, message: '匹配相同事故类型的预案不能为空', trigger: 'change' }],
  sdsId: [{ required: true, message: '涉及危险化学品不能为空', trigger: 'change' }],
  accidentDevice: [{ required: true, message: '事故装置不能为空', trigger: 'blur' }],
  accidentType: [{ required: true, message: '事故类型不能为空', trigger: 'change' }],
  accidentLocation: [{ required: true, message: '事故地点不能为空', trigger: 'blur' }],
  accidentContent: [{ required: true, message: '事故描述不能为空', trigger: 'blur' }],
  dispatcher: [{ required: true, message: '接警人不能为空', trigger: 'blur' }],
  caller: [{ required: true, message: '报警人不能为空', trigger: 'blur' }],
  policeCall: [
    { required: true, message: '报警电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  policeTime: [{ required: true, message: '接警时间不能为空', trigger: 'blur' }],
  accidentOverview: [{ required: true, message: '已采取措施不能为空', trigger: 'blur' }],
  dispositionStatus: [{ required: true, message: '处置状态不能为空', trigger: 'change' }],
  accidentPic: [{ required: true, message: '事故现场图片不能为空', trigger: 'blur' }],
  accidentStatus: [{ required: true, message: '事故状态不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }]
});
/** 查询详细 */
const getDetail = async (id: string | number) => {
  const res = await getEmeAccident(id);
  const data = res.data as any;
  // 处理多选 [危化品]
  if (data.sdsId) {
    data.sdsId = data.sdsId.split(',').map((id: string) => (isNaN(Number(id)) ? id : Number(id)));
  } else {
    data.sdsId = [];
  }
  // 处理多选 [事故类型]
  if (data.accidentType) {
    data.accidentType = data.accidentType.split(',');
  } else {
    data.accidentType = [];
  }
  Object.assign(form.value, data);
  // 获取续报记录
  resubmitQueryParams.accidentId = id;
  getResubmitList();
};
/** 获取续报记录 */
const getResubmitList = async () => {
  if (!resubmitQueryParams.accidentId) return;
  resubmitLoading.value = true;
  try {
    const res = (await listEmeAccidenttResubmit(resubmitQueryParams)) as any;
    resubmitList.value = res.rows;
    resubmitTotal.value = res.total;
  } finally {
    resubmitLoading.value = false;
  }
};
/** 查看续报详情 (可选实现) */
const viewResubmit = (row: any) => {
  // 这里可以根据需求弹窗展示，或者跳转
  proxy?.$modal.alert('最新情况：' + row.accidentLastSituation);
};
/** 取消按钮 */
const handleCancel = () => {
  const obj = { path: '/eme/emePlan/emeAccident' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 提交按钮 */
const submitForm = () => {
  emeAccidentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const postData = { ...form.value };
        // 转换回字符串
        postData.sdsId = postData.sdsId ? postData.sdsId.join(',') : undefined;
        postData.accidentType = postData.accidentType ? postData.accidentType.join(',') : undefined;
        if (postData.id) {
          await updateEmeAccident(postData);
        } else {
          await addEmeAccident(postData);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
const sdsList = ref<any[]>([]);
const planList = ref<any[]>([]);
/** 加载基础数据 */
const loadBaseData = async () => {
  const [sdsRes, planRes] = await Promise.all([listAllEmeSds(), listAllEmePlanInfo()]);
  sdsList.value = sdsRes.data || [];
  planList.value = planRes.data || [];
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit;
  await loadBaseData();
  if (id && id !== 'add') {
    const hasEditPermi = checkPermi(['eme:emeAccident:edit']);
    isEdit.value = editParam === 'true' && hasEditPermi;
    title.value = isEdit.value ? '修改事故事件信息' : '查看事故事件信息';
    await getDetail(id);
  } else {
    title.value = '添加事故事件信息';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 1.5rem;
}
</style>