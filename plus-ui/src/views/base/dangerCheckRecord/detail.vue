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
      <el-form ref="dangerCheckRecordFormRef" :model="form" :rules="rules" label-width="180px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="企业名称" prop="enterpriseName">
              <el-input v-model="form.enterpriseName" :disabled="!isEdit" placeholder="请输入企业名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="抽查日期" prop="spotCheckDate">
              <el-date-picker
                v-model="form.spotCheckDate"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择抽查日期"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检查人" prop="inspector">
              <el-input v-model="form.inspector" :disabled="!isEdit" placeholder="请输入检查人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否发现隐患" prop="hasHazards">
              <el-radio-group v-model="form.hasHazards" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="隐患排查" prop="dangerInvestigationIds">
              <el-select
                v-model="form.dangerInvestigationIds"
                :disabled="!isEdit"
                placeholder="请选择隐患排查"
                multiple
                filterable
                clearable
                collapse-tags
                collapse-tags-tooltip
                class="w-full"
              >
                <el-option v-for="item in dangerInvestigationOptions" :key="item.id" :label="item.dangerName" :value="String(item.id)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="监测指标是否全部在线" prop="metricsOnline">
              <el-radio-group v-model="form.metricsOnline" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="视频监控是否全部在线" prop="videoOnline">
              <el-radio-group v-model="form.videoOnline" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="值班值守人员是否在岗" prop="dutyPersonnel">
              <el-radio-group v-model="form.dutyPersonnel" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="安全承诺是否按时提交" prop="safetyCommitment">
              <el-radio-group v-model="form.safetyCommitment" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="包保责任是否全部落实" prop="contractedResponsibility">
              <el-radio-group v-model="form.contractedResponsibility" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="!isEdit" type="textarea" maxlength="500" show-word-limit placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附件" prop="attachment">
              <file-upload v-model="form.attachment" :disabled="!isEdit" :limit="5" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DangerCheckRecordDetail" lang="ts">
import { getDangerCheckRecord, addDangerCheckRecord, updateDangerCheckRecord } from '@/api/base/dangerCheckRecord';
import { DangerCheckRecordForm } from '@/api/base/dangerCheckRecord/types';
import { listAllDangerInvestigation } from '@/api/prev/dangerInvestigation';
import { DangerInvestigationVO } from '@/api/prev/dangerInvestigation/types';
import { checkPermi } from '@/utils/permission';
import { useRoute } from 'vue-router';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
/** 页面标题 */
const title = ref('重大危险源抽查记录详情');
/** 加载状态 */
const loading = ref(false);
/** 是否编辑模式 */
const isEdit = ref(false);
/** 提交按钮加载状态 */
const buttonLoading = ref(false);
/** 当前记录 ID */
const id = ref<string | number>('');
/** 表单引用 */
const dangerCheckRecordFormRef = ref<ElFormInstance>();
/** 隐患排查选项列表 */
const dangerInvestigationOptions = ref<DangerInvestigationVO[]>([]);
/** 表单初始值 */
const initFormData: DangerCheckRecordForm = {
  id: undefined,
  enterpriseName: undefined,
  spotCheckDate: undefined,
  inspector: undefined,
  hasHazards: undefined,
  dangerInvestigationIds: undefined,
  metricsOnline: undefined,
  videoOnline: undefined,
  dutyPersonnel: undefined,
  safetyCommitment: undefined,
  contractedResponsibility: undefined,
  remark: undefined,
  attachment: undefined
};
/** 表单数据 */
const form = ref<DangerCheckRecordForm>({ ...initFormData });
/** 表单校验规则 */
const rules = reactive({
  enterpriseName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
  spotCheckDate: [{ required: true, message: '抽查日期不能为空', trigger: 'blur' }],
  inspector: [{ required: true, message: '检查人不能为空', trigger: 'blur' }],
  hasHazards: [{ required: true, message: '是否发现隐患不能为空', trigger: 'change' }],
  metricsOnline: [{ required: true, message: '监测指标是否全部在线不能为空', trigger: 'change' }],
  videoOnline: [{ required: true, message: '视频监控是否全部在线不能为空', trigger: 'change' }],
  dutyPersonnel: [{ required: true, message: '值班值守人员是否在岗不能为空', trigger: 'change' }],
  safetyCommitment: [{ required: true, message: '安全承诺是否按时提交不能为空', trigger: 'change' }],
  contractedResponsibility: [{ required: true, message: '包保责任是否全部落实不能为空', trigger: 'change' }]
});
/** 查询隐患排查选项列表 */
const getDangerInvestigationOptions = async () => {
  const res = await listAllDangerInvestigation();
  dangerInvestigationOptions.value = res.data || [];
};
/** 查询详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getDangerCheckRecord(idValue);
    const data: any = { ...initFormData, ...(res.data as any) };
    // 处理 dangerInvestigationIds 回显：确保与 el-option value (String) 一致
    if (data.dangerInvestigationIds !== undefined && data.dangerInvestigationIds !== null) {
      let val = data.dangerInvestigationIds;
      if (typeof val === 'string') {
        val = val
          .split(',')
          .map((s: string) => s.trim())
          .filter(Boolean);
      }
      if (Array.isArray(val)) {
        data.dangerInvestigationIds = val.map((v: any) => String(v));
      } else {
        data.dangerInvestigationIds = [String(val)];
      }
    }
    form.value = data;
    await nextTick();
  } finally {
    loading.value = false;
  }
};
/** 提交表单 */
const submitForm = () => {
  dangerCheckRecordFormRef.value?.validate(async (valid: boolean) => {
    if (!valid) return;
    buttonLoading.value = true;
    try {
      const submitData = { ...form.value };
      if (submitData.dangerInvestigationIds !== undefined && submitData.dangerInvestigationIds !== null) {
        // 多选数组转为逗号分隔字符串
        if (Array.isArray(submitData.dangerInvestigationIds)) {
          submitData.dangerInvestigationIds = submitData.dangerInvestigationIds.join(',');
        } else {
          submitData.dangerInvestigationIds = String(submitData.dangerInvestigationIds);
        }
      }
      if (submitData.id) {
        await updateDangerCheckRecord(submitData);
      } else {
        await addDangerCheckRecord(submitData);
      }
      proxy?.$modal.msgSuccess('保存成功');
      handleCancel();
    } catch (e) {
      console.error('[dangerCheckRecord] 保存失败:', e);
    } finally {
      buttonLoading.value = false;
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/danger/dangerCheckRecord' });
};
onMounted(async () => {
  await getDangerInvestigationOptions();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:dangerCheckRecord:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改重大危险源抽查记录' : '查看重大危险源抽查记录';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增重大危险源抽查记录';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>