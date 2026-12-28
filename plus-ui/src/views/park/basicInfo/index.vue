<template>
  <div class="app-container">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex justify-between items-center w-full">
          <span style="font-weight: bold">基础配置信息</span>
          <div>
            <el-button v-hasPermi="['park:basicInfo:edit', 'park:basicInfo:add']" :type="isEdit ? 'info' : 'primary'" @click="toggleEdit">
              {{ isEdit ? '取消编辑' : '编 辑' }}
            </el-button>
            <el-button v-if="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">保 存 信 息</el-button>
          </div>
        </div>
      </template>
      <el-form ref="basicInfoFormRef" :model="form" :rules="rules" label-width="200px" :disabled="!isEdit">
        <el-tabs v-model="activeTab" class="basic-info-tabs">
          <!-- 第一个：基础资料 -->
          <el-tab-pane label="基础资料" name="basic">
            <el-row :gutter="20" class="mt-4">
              <el-col :span="24">
                <el-form-item label="标题名称" prop="basicDataTitleName">
                  <el-input
                    v-model="form.basicDataTitleName"
                    type="textarea"
                    :rows="3"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入标题名称"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="园区概况内容" prop="parkOverviewContent">
                  <editor v-model="form.parkOverviewContent" :height="500" :min-height="192" :read-only="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="园区坐标范围" prop="geo">
                  <div class="h-[400px] w-full border border-gray-200">
                    <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" :load-boundary="false" limitType="polygon" />
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="附件" prop="basicDataAttachment">
                  <file-upload v-model="form.basicDataAttachment" :limit="5" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <!-- 第二个：园区规划 -->
          <el-tab-pane label="园区规划" name="planning">
            <el-row :gutter="20" class="mt-4">
              <el-col :span="12">
                <el-form-item label="标题名称" prop="parkPlanningTitleName">
                  <el-input v-model="form.parkPlanningTitleName" placeholder="请输入标题名称" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="园区规划内容" prop="parkPlanningContent">
                  <editor v-model="form.parkPlanningContent" :height="500" :min-height="192" :read-only="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="附件" prop="parkPlanningAttachment">
                  <file-upload v-model="form.parkPlanningAttachment" :limit="5" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-tab-pane>
          <!-- 第三个：安全风险防控 -->
          <el-tab-pane label="安全风险防控" name="other">
            <div class="mt-4">
              <div class="form-section-title">安全风险防控</div>
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="园区名称" prop="parkName">
                    <el-input v-model="form.parkName" placeholder="请输入园区名称" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="所在地区" prop="location">
                    <el-input v-model="form.location" placeholder="请输入所在地区" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="认定公布时间" prop="recognitionAnnouncementTime">
                    <el-date-picker
                      clearable
                      v-model="form.recognitionAnnouncementTime"
                      type="date"
                      value-format="YYYY-MM-DD"
                      placeholder="请选择认定公布时间"
                      class="w-full"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="安全评估风险等级" prop="safetyAssessmentRiskLevel">
                    <el-select v-model="form.safetyAssessmentRiskLevel" placeholder="请选择安全评估风险等级" class="w-full">
                      <el-option
                        v-for="dict in park_basic_info_safety_assessment_risk_level"
                        :key="dict.value"
                        :label="dict.label"
                        :value="parseInt(dict.value)"
                      ></el-option>
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="聚集区安全管理机构" prop="clusterSafetyManagementAgency">
                    <el-input v-model="form.clusterSafetyManagementAgency" placeholder="请输入聚集区安全管理机构" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="园区联系人" prop="parkContactPerson">
                    <el-input v-model="form.parkContactPerson" placeholder="请输入园区联系人" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电话" prop="phoneNumber">
                    <el-input v-model="form.phoneNumber" placeholder="请输入电话" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="联系人手机号" prop="contactMobileNumber">
                    <el-input-number
                      v-model="form.contactMobileNumber"
                      :precision="0"
                      :controls="false"
                      placeholder="请输入联系人手机号"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="E-mail" prop="email">
                    <el-input v-model="form.email" placeholder="请输入E-mail" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="附件" prop="attachment">
                    <file-upload v-model="form.attachment" :limit="5" />
                  </el-form-item>
                </el-col>
              </el-row>
              <div class="form-section-title">产业产值信息</div>
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item label="产值规模(亿元)" prop="outputValueScale">
                    <el-input-number
                      v-model="form.outputValueScale"
                      :precision="2"
                      :controls="false"
                      placeholder="请输入产值规模(亿元)"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="化工企业数量" prop="chemicalEnterpriseCount">
                    <el-input-number
                      v-model="form.chemicalEnterpriseCount"
                      :precision="0"
                      :controls="false"
                      placeholder="请输入化工企业数量"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="拟建在建化工项目数量" prop="chemicalProjectCount">
                    <el-input-number
                      v-model="form.chemicalProjectCount"
                      :precision="0"
                      :controls="false"
                      placeholder="请输入拟建在建化工项目数量"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="重大危险源数量" prop="majorHazardCount">
                    <el-input-number
                      v-model="form.majorHazardCount"
                      :precision="0"
                      :controls="false"
                      placeholder="请输入重大危险源数量"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="近三年平均产值增速" prop="avgOutputGrowth">
                    <el-input-number
                      v-model="form.avgOutputGrowth"
                      :precision="2"
                      :controls="false"
                      placeholder="请输入近三年平均产值增速"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
              </el-row>
              <div class="form-section-title">规划及管理信息</div>
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item label="是否已制定总体规划" prop="hasMasterPlan">
                    <el-radio-group v-model="form.hasMasterPlan">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="是否已制定产业规划" prop="hasIndustryPlan">
                    <el-radio-group v-model="form.hasIndustryPlan">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="是否已制定项目安全准入条件" prop="safetyEntryCriteria">
                    <el-radio-group v-model="form.safetyEntryCriteria">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="'四至'范围是否清晰" prop="fourBoundaries">
                    <el-radio-group v-model="form.fourBoundaries">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="是否有明确的管理机构" prop="managementAgency">
                    <el-radio-group v-model="form.managementAgency">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="专业安全监管人员数量及是否符合要求" prop="safetySupervisorsCount">
                    <el-radio-group v-model="form.safetySupervisorsCount">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
              </el-row>
              <div class="form-section-title">数字化建设现状</div>
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item label="是否建有安全风险管控数字化平台" prop="digitalSafetyPlatform">
                    <el-radio-group v-model="form.digitalSafetyPlatform">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="企业与园区之间是否建有专线" prop="dedicatedLine">
                    <el-radio-group v-model="form.dedicatedLine">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="是否建有专用机房" prop="dedicatedServerRoom">
                    <el-radio-group v-model="form.dedicatedServerRoom">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="园区是否已实现封闭化" prop="closedManagement">
                    <el-radio-group v-model="form.closedManagement">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="园区是否建立管理系统" prop="managementSystem">
                    <el-radio-group v-model="form.managementSystem">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="园区是否实现物料、人员、车辆全过程监管" prop="fullProcessSupervision">
                    <el-radio-group v-model="form.fullProcessSupervision">
                      <el-radio v-for="dict in bus_yes_no" :key="dict.value" :label="parseInt(dict.value)">{{ dict.label }}</el-radio>
                    </el-radio-group>
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="园区内企业安全风险管控数字化智能化建设情况" prop="digitalSmartConstruction">
                    <el-input
                      v-model="form.digitalSmartConstruction"
                      type="textarea"
                      maxlength="2000"
                      show-word-limit
                      placeholder="请输入园区内企业安全风险管控数字化智能化建设情况"
                    />
                  </el-form-item>
                </el-col>
              </el-row>
              <div class="form-section-title">建设计划与意见对比</div>
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="拟投入资金(万元)" prop="plannedInvestment">
                    <el-input-number
                      v-model="form.plannedInvestment"
                      :precision="2"
                      :controls="false"
                      placeholder="请输入拟投入资金(万元)"
                      class="w-full"
                      align="left"
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="资金来源" prop="fundingSource">
                    <el-input v-model="form.fundingSource" placeholder="请输入资金来源" />
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="建设计划" prop="constructionPlan">
                    <el-input v-model="form.constructionPlan" type="textarea" maxlength="2000" show-word-limit placeholder="请输入建设计划" />
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="园区意见" prop="parkOpinion">
                    <el-input v-model="form.parkOpinion" placeholder="请输入园区意见" />
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="市级部门意见" prop="cityDepartmentOpinion">
                    <el-input v-model="form.cityDepartmentOpinion" placeholder="请输入市级部门意见" />
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="省级部门意见" prop="provincialDepartmentOpinion">
                    <el-input v-model="form.provincialDepartmentOpinion" placeholder="请输入省级部门意见" />
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </el-tab-pane>
          <!-- 第四个：组织架构 -->
          <el-tab-pane label="组织架构" name="org">
            <div class="org-container p-4 overflow-hidden flex flex-col bg-[#f0f2f5] mt-4 rounded-xl border border-gray-100 min-h-[600px]">
              <!-- <div class="org-header mb-4 flex justify-between items-center bg-white p-4 rounded-xl shadow-sm border border-gray-100">
                <div class="flex items-center gap-3">
                  <el-icon class="text-2xl text-primary"><OfficeBuilding /></el-icon>
                  <h2 class="text-xl font-bold bg-gradient-to-r from-primary to-blue-600 bg-clip-text text-transparent">组织架构图</h2>
                </div>
                <div class="flex gap-2">
                  <el-button type="primary" plain icon="Refresh" @click="getTreeData">刷新数据</el-button>
                  <el-button-group class="ml-2">
                    <el-button icon="Minus" @click="handleZoom(-0.1)" />
                    <el-button icon="Plus" @click="handleZoom(0.1)" />
                    <el-button icon="FullScreen" @click="resetView">原版大小</el-button>
                  </el-button-group>
                </div>
              </div> -->
              <div
                class="org-chart-viewport flex-1 rounded-2xl bg-white shadow-inner relative overflow-hidden cursor-grab active:cursor-grabbing border border-gray-100 min-h-[500px]"
                @mousedown="startDrag"
                @mousemove="onDrag"
                @mouseup="stopDrag"
                @mouseleave="stopDrag"
                @wheel.prevent="handleWheel"
              >
                <div
                  class="org-chart-wrapper absolute p-20"
                  ref="chartWrapper"
                  :style="{ transform: `scale(${zoomLevel}) translate(${offset.x}px, ${offset.y}px)`, transformOrigin: '0 0' }"
                >
                  <div class="org-tree-root">
                    <OrgChartNode v-for="node in treeData" :key="node.id" :node="node" />
                  </div>
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="BasicInfo" lang="ts">
import { getAllBasicInfo, addBasicInfo, updateBasicInfo } from '@/api/park/basicInfo';
import { BasicInfoVO, BasicInfoForm } from '@/api/park/basicInfo/types';
import { deptTreeSelect } from '@/api/system/post/index';
import { DeptTreeVO } from '@/api/system/dept/types';
import OrgChartNode from '../../base/organization/OrgChartNode.vue';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { OfficeBuilding, Refresh, Plus, Minus, FullScreen } from '@element-plus/icons-vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { park_basic_info_safety_assessment_risk_level, bus_yes_no } = toRefs<any>(
  proxy?.useDict('park_basic_info_safety_assessment_risk_level', 'bus_yes_no')
);
const loading = ref(true);
const buttonLoading = ref(false);
const basicInfoFormRef = ref<ElFormInstance>();
const activeTab = ref('basic');
const isEdit = ref(false);
// 组织架构相关的响应式数据
const treeData = ref<DeptTreeVO[]>([]);
const zoomLevel = ref(1);
const offset = reactive({ x: 0, y: 0 });
const isDragging = ref(false);
const lastMousePos = reactive({ x: 0, y: 0 });
const chartWrapper = ref<HTMLElement | null>(null);
const toggleEdit = () => {
  isEdit.value = !isEdit.value;
  if (!isEdit.value) {
    // 放弃编辑时重置表单为原本数据
    initData();
  }
};
const initFormData: BasicInfoForm = {
  id: undefined,
  basicDataTitleName: undefined,
  parkOverviewContent: undefined,
  basicDataAttachment: undefined,
  parkPlanningTitleName: undefined,
  parkPlanningContent: undefined,
  parkPlanningAttachment: undefined,
  parkName: undefined,
  location: undefined,
  recognitionAnnouncementTime: undefined,
  safetyAssessmentRiskLevel: undefined,
  clusterSafetyManagementAgency: undefined,
  parkContactPerson: undefined,
  phoneNumber: undefined,
  contactMobileNumber: undefined,
  email: undefined,
  attachment: undefined,
  outputValueScale: undefined,
  chemicalEnterpriseCount: undefined,
  chemicalProjectCount: undefined,
  majorHazardCount: undefined,
  avgOutputGrowth: undefined,
  hasMasterPlan: undefined,
  hasIndustryPlan: undefined,
  safetyEntryCriteria: undefined,
  fourBoundaries: undefined,
  managementAgency: undefined,
  safetySupervisorsCount: undefined,
  digitalSafetyPlatform: undefined,
  dedicatedLine: undefined,
  dedicatedServerRoom: undefined,
  closedManagement: undefined,
  managementSystem: undefined,
  fullProcessSupervision: undefined,
  digitalSmartConstruction: undefined,
  plannedInvestment: undefined,
  fundingSource: undefined,
  constructionPlan: undefined,
  parkOpinion: undefined,
  cityDepartmentOpinion: undefined,
  provincialDepartmentOpinion: undefined,
  geo: undefined
};
const form = ref<BasicInfoForm>({ ...initFormData });
const rules = reactive({
  basicDataTitleName: [{ required: true, message: '标题名称不能为空', trigger: 'blur' }],
  parkOverviewContent: [{ required: true, message: '园区概况内容不能为空', trigger: 'blur' }],
  basicDataAttachment: [{ required: true, message: '附件不能为空', trigger: 'blur' }],
  geo: [{ required: true, message: '园区坐标范围不能为空', trigger: 'blur' }],
  parkName: [{ required: true, message: '园区名称不能为空', trigger: 'blur' }],
  location: [{ required: true, message: '所在地区不能为空', trigger: 'blur' }],
  recognitionAnnouncementTime: [{ required: true, message: '认定公布时间不能为空', trigger: 'blur' }],
  safetyAssessmentRiskLevel: [{ required: true, message: '风险等级不能为空', trigger: 'blur' }],
  phoneNumber: [{ pattern: /^(?:(?:\d{3,4}-)?\d{7,8}|1[3-9]\d{9})$/, message: '请输入正确的联系电话', trigger: 'blur' }],
  contactMobileNumber: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }],
  email: [{ pattern: /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/, message: '请输入正确的邮箱地址', trigger: 'blur' }]
});
/** 初始化加载数据 */
const initData = async () => {
  loading.value = true;
  try {
    const res = await getAllBasicInfo();
    if (res.data) {
      Object.assign(form.value, res.data);
      nextTick(() => {
        basicInfoFormRef.value?.clearValidate();
      });
      // 备用兜底：防止字典异步加载延后导致的验证回刷
      setTimeout(() => {
        basicInfoFormRef.value?.clearValidate();
      }, 500);
    }
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  basicInfoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateBasicInfo(form.value);
        } else {
          await addBasicInfo(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        isEdit.value = false;
        await initData();
      } finally {
        buttonLoading.value = false;
      }
    } else {
      proxy?.$modal.msgError('表单校验未通过，请检查各 Tab 中的必填项');
    }
  });
};
/** 获取组织架构数据 */
const getTreeData = async () => {
  const res = await deptTreeSelect();
  treeData.value = res.data?.filter((item)=> item.id === 100);
  // 给一个初始位置
  nextTick(() => {
    centerChart();
  });
};
/** 缩放处理 */
const handleZoom = (delta: number) => {
  const newZoom = zoomLevel.value + delta;
  zoomLevel.value = Math.max(0.2, Math.min(2, newZoom));
};
/** 鼠标滚轮缩放 */
const handleWheel = (e: WheelEvent) => {
  const delta = e.deltaY > 0 ? -0.05 : 0.05;
  handleZoom(delta);
};
/** 拖拽处理 */
const startDrag = (e: MouseEvent) => {
  isDragging.value = true;
  lastMousePos.x = e.clientX;
  lastMousePos.y = e.clientY;
};
const onDrag = (e: MouseEvent) => {
  if (!isDragging.value) return;
  const dx = e.clientX - lastMousePos.x;
  const dy = e.clientY - lastMousePos.y;
  offset.x += dx / zoomLevel.value;
  offset.y += dy / zoomLevel.value;
  lastMousePos.x = e.clientX;
  lastMousePos.y = e.clientY;
};
const stopDrag = () => {
  isDragging.value = false;
};
/** 居中展示 */
const centerChart = () => {
  if (!chartWrapper.value) return;
  const viewport = chartWrapper.value.parentElement;
  if (!viewport) return;
  const vWidth = viewport.clientWidth;
  const vHeight = viewport.clientHeight;
  const cWidth = chartWrapper.value.scrollWidth;
  offset.x = (vWidth / 2 - cWidth / 2) / zoomLevel.value;
  offset.y = 50;
};
const resetView = () => {
  zoomLevel.value = 1;
  centerChart();
};
onMounted(() => {
  initData();
  getTreeData();
});
</script>
<style scoped lang="scss">
.justify-between {
  display: flex;
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.justify-center {
  display: flex;
  justify-content: center;
}
.w-full {
  width: 100%;
}
.mt-4 {
  margin-top: 1rem;
}
.basic-info-tabs {
  min-height: 400px;
}
/* 强行对齐富文本展示区宽度 */
:deep(.editor-view) {
  width: 100% !important;
  max-width: none !important;
  box-sizing: border-box !important;
}
.org-chart-viewport {
}
.org-chart-wrapper {
  display: inline-block;
  min-width: 100%;
  transition: transform 0.05s linear;
  will-change: transform;
}
.org-tree-root {
  display: flex;
  justify-content: center;
}
/* 按钮组美化 */
:deep(.el-button-group) {
  .el-button {
    border-radius: 8px !important;
    margin: 0 2px;
  }
}
</style>