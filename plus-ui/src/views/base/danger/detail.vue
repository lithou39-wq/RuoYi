<template>
  <div class="p-2">
    <el-card>
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="dangerFormRef" :model="form" :rules="rules" label-width="230px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基本信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源名称" prop="hazardName">
              <el-input v-model="form.hazardName" :disabled="!isEdit" placeholder="请输入重大危险源名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源简称" prop="hazardShortName">
              <el-input v-model="form.hazardShortName" :disabled="!isEdit" placeholder="请输入重大危险源简称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源编码" prop="hazardCode">
              <el-input v-model="form.hazardCode" :disabled="!isEdit" placeholder="请输入重大危险源编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="级别编码" prop="levelCode">
              <el-select v-model="form.levelCode" :disabled="!isEdit" placeholder="请选择级别编码" class="w-full">
                <el-option v-for="dict in base_danger_level_code" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重大危险源分类" prop="hazardFacility">
              <el-select v-model="form.hazardFacility" :disabled="!isEdit" placeholder="请选择重大危险源分类" class="w-full">
                <el-option v-for="dict in base_danger_hazard_facility" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所在位置" prop="location">
              <el-input v-model="form.location" :disabled="!isEdit" placeholder="请输入所在位置" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运行状态" prop="runningStatus">
              <el-select v-model="form.runningStatus" :disabled="!isEdit" placeholder="请选择运行状态" class="w-full">
                <el-option v-for="dict in base_tank_equip_status" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">备案与日期</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投产日期" prop="productionDate">
              <el-date-picker
                v-model="form.productionDate"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投产日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="危险源备案有效期始" prop="validityPeriodStart">
              <el-date-picker
                v-model="form.validityPeriodStart"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="危险源备案有效期止" prop="validityPeriodEnd">
              <el-date-picker
                v-model="form.validityPeriodEnd"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="防雷防静电设施是否定期接受检测" prop="lightningCheckFlag">
              <el-radio-group v-model="form.lightningCheckFlag" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="防雷防静电设施检测到期时间" prop="lightningCheckOverdue">
              <el-date-picker
                v-model="form.lightningCheckOverdue"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="电设施最近一次检测时间" prop="lightningCheckTime">
              <el-date-picker
                v-model="form.lightningCheckTime"
                :disabled="!isEdit"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">技术参数</div>
          </el-col>
          <el-col :span="8">
            <el-form-item label="R值" prop="rValue">
              <el-input-number
                v-model="form.rValue"
                :disabled="!isEdit"
                :precision="2"
                :controls="false"
                placeholder="请输入R值"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="R值α校正系数" prop="rvalueAlpha">
              <el-input-number
                v-model="form.rvalueAlpha"
                :disabled="!isEdit"
                :precision="2"
                :controls="false"
                placeholder="请输入校正系数"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="评级方式" prop="gradeMethod">
              <el-select v-model="form.gradeMethod" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in base_danger_grade_method" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="行政区域编码" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入行政区域编码" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="生产能力" prop="produceAbility">
              <el-input v-model="form.produceAbility" :disabled="!isEdit" placeholder="请输入生产能力" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="重大危险源职工人数" prop="staffNum">
              <el-input-number
                v-model="form.staffNum"
                :disabled="!isEdit"
                :precision="0"
                :controls="false"
                placeholder="请输入职工人数"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">安全设施与风险</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否涉及重点监管工艺" prop="isHazardCrafts">
              <el-radio-group v-model="form.isHazardCrafts" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="装置区危险源关联的重点监管工艺" prop="hazardCrafts">
              <el-input v-model="form.hazardCrafts" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否涉及毒性气体、液化气体、剧毒液体" prop="toxicStatus">
              <el-radio-group v-model="form.toxicStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否装备自动化控制系统" prop="autoStatus">
              <el-radio-group v-model="form.autoStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否装备紧急停车系统" prop="parkStatus">
              <el-radio-group v-model="form.parkStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否在人口密集区" prop="populationStatus">
              <el-radio-group v-model="form.populationStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否配备SIS系统" prop="sisStatus">
              <el-radio-group v-model="form.sisStatus" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否在化工园区内" prop="inIndustrialPark">
              <el-select v-model="form.inIndustrialPark" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属化工园区名称" prop="parkName">
              <el-input v-model="form.parkName" :disabled="!isEdit" placeholder="请输入所属化工园区名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="周边防护目标最近距离" prop="nearestDistance">
              <el-input-number
                v-model="form.nearestDistance"
                :disabled="!isEdit"
                :precision="2"
                :controls="false"
                placeholder="请输入"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="外边界500米范围人数估算" prop="externalBoundaryPersonNum">
              <el-input-number
                v-model="form.externalBoundaryPersonNum"
                :disabled="!isEdit"
                :precision="0"
                :controls="false"
                placeholder="请输入"
                class="w-full"
                align="left"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="3 年内安全事故情况" prop="accident">
              <el-input v-model="form.accident" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">负责人信息</div>
          </el-col>
          <!-- 主要负责人 (responsible) -->
          <el-col :span="12">
            <el-form-item label="主要负责人" prop="responsible">
              <el-input v-model="form.responsible" :disabled="!isEdit" placeholder="请输入姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主要负责人联系方式" prop="responsibleTel">
              <el-input v-model="form.responsibleTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="主要负责人职责" prop="responsiblePost">
              <el-input v-model="form.responsiblePost" :disabled="!isEdit" type="textarea" :rows="1" placeholder="请输入主要负责人职责" />
            </el-form-item>
          </el-col>
          <!-- 技术负责人 (technical) -->
          <el-col :span="12">
            <el-form-item label="技术负责人" prop="technical">
              <el-input v-model="form.technical" :disabled="!isEdit" placeholder="请输入姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="技术负责人联系方式" prop="technicalTel">
              <el-input v-model="form.technicalTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="技术负责人职责" prop="technicalPost">
              <el-input v-model="form.technicalPost" :disabled="!isEdit" type="textarea" :rows="1" placeholder="请输入技术负责人职责" />
            </el-form-item>
          </el-col>
          <!-- 操作负责人 (operation) -->
          <el-col :span="12">
            <el-form-item label="操作负责人" prop="operation">
              <el-input v-model="form.operation" :disabled="!isEdit" placeholder="请输入姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作负责人联系方式" prop="operationTel">
              <el-input v-model="form.operationTel" :disabled="!isEdit" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="操作负责人职责" prop="operationPost">
              <el-input v-model="form.operationPost" :disabled="!isEdit" type="textarea" :rows="1" placeholder="请输入操作负责人职责" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件与位置</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="附件" prop="attachmentPath">
              <file-upload v-model="form.attachmentPath" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标面" prop="geo">
              <div class="h-[600px] w-full border border-gray-200">
                <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="polygon" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="DangerDetail" lang="ts">
import api from '@/api/system/user';
import { getDanger, addDanger, updateDanger } from '@/api/base/danger';
import { DangerForm } from '@/api/base/danger/types';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_danger_grade_method, base_danger_level_code, base_danger_hazard_facility, base_tank_equip_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_danger_grade_method', 'base_danger_level_code', 'base_danger_hazard_facility', 'base_tank_equip_status', 'bus_yes_no')
);
const title = ref('重大危险源详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const dangerFormRef = ref<ElFormInstance>();
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const initFormData: DangerForm = {
  id: undefined,
  hazardName: undefined,
  hazardShortName: undefined,
  hazardCode: undefined,
  levelCode: undefined,
  rValue: undefined,
  areaCode: undefined,
  hazardFacility: undefined,
  location: undefined,
  productionDate: undefined,
  validityPeriodStart: undefined,
  validityPeriodEnd: undefined,
  attachmentPath: undefined,
  nearestDistance: undefined,
  externalBoundaryPersonNum: undefined,
  inIndustrialPark: undefined,
  parkName: undefined,
  produceAbility: undefined,
  isHazardCrafts: undefined,
  hazardCrafts: undefined,
  toxicStatus: undefined,
  autoStatus: undefined,
  parkStatus: undefined,
  populationStatus: undefined,
  runningStatus: undefined,
  gradeMethod: undefined,
  rvalueAlpha: undefined,
  staffNum: undefined,
  sisStatus: undefined,
  lightningCheckFlag: undefined,
  lightningCheckOverdue: undefined,
  lightningCheckTime: undefined,
  accident: undefined,
  responsible: undefined,
  responsibleTel: undefined,
  responsiblePost: undefined,
  technical: undefined,
  technicalTel: undefined,
  technicalPost: undefined,
  operation: undefined,
  operationTel: undefined,
  operationPost: undefined,
  geo: undefined
};
const form = ref<DangerForm>({ ...initFormData });
const rules = reactive({
  hazardName: [{ required: true, message: '重大危险源名称不能为空', trigger: 'blur' }],
  hazardCode: [{ required: true, message: '重大危险源编码不能为空', trigger: 'blur' }],
  levelCode: [{ required: true, message: '级别编码不能为空', trigger: 'change' }],
  rValue: [{ required: true, message: 'R值不能为空', trigger: 'blur' }],
  areaCode: [{ required: true, message: '行政区域编码不能为空', trigger: 'blur' }],
  hazardFacility: [{ required: true, message: '重大危险源分类不能为空', trigger: 'change' }],
  productionDate: [{ required: true, message: '投产日期不能为空', trigger: 'blur' }],
  validityPeriodStart: [{ required: true, message: '危险源备案有效期始不能为空', trigger: 'blur' }],
  validityPeriodEnd: [{ required: true, message: '危险源备案有效期止不能为空', trigger: 'blur' }],
  attachmentPath: [{ required: true, message: '附件不能为空', trigger: 'blur' }],
  inIndustrialPark: [{ required: true, message: '是否在化工园区内不能为空', trigger: 'change' }],
  produceAbility: [{ required: true, message: '生产能力不能为空', trigger: 'blur' }],
  isHazardCrafts: [{ required: true, message: '是否涉及重点监管工艺不能为空', trigger: 'change' }],
  toxicStatus: [{ required: true, message: '是否涉及毒性气体、液化气体、剧毒液体不能为空', trigger: 'change' }],
  autoStatus: [{ required: true, message: '是否装备自动化控制系统不能为空', trigger: 'change' }],
  parkStatus: [{ required: true, message: '是否装备紧急停车系统不能为空', trigger: 'change' }],
  populationStatus: [{ required: true, message: '是否在人口密集区不能为空', trigger: 'change' }],
  gradeMethod: [{ required: true, message: '评级方式不能为空', trigger: 'change' }],
  lightningCheckFlag: [{ required: true, message: '防雷防静电设施是否定期接受检测不能为空', trigger: 'change' }],
  responsible: [{ required: true, message: '主要负责人不能为空', trigger: 'blur' }],
  responsibleTel: [
    { required: true, message: '主要负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  responsiblePost: [{ required: true, message: '主要负责人职责不能为空', trigger: 'blur' }],
  technical: [{ required: true, message: '技术负责人不能为空', trigger: 'blur' }],
  technicalTel: [
    { required: true, message: '技术负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  technicalPost: [{ required: true, message: '技术负责人职责不能为空', trigger: 'blur' }],
  operation: [{ required: true, message: '操作负责人不能为空', trigger: 'blur' }],
  operationTel: [
    { required: true, message: '操作负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  operationPost: [{ required: true, message: '操作负责人职责不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '坐标面不能为空', trigger: 'blur' }]
});
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 提交按钮 */
const submitForm = () => {
  dangerFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateDanger(form.value);
        } else {
          await addDanger(form.value);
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
  const obj = { path: '/danger/danger' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getDanger(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:danger:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改重大危险源信息' : '查看重大危险源详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加重大危险源';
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