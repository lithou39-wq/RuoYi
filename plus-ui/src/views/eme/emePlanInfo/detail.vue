<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb-2">
      <div class="flex items-center h-full">
        <el-steps :active="active" process-status="finish" finish-status="process" class="eme-plan-info flex-1">
          <el-step>
            <template #icon>
              <div class="step-num">1</div>
              <div>预案基本信息</div>
            </template>
          </el-step>
          <el-step>
            <template #icon>
              <div class="step-num">2</div>
              <div>组织机构</div>
            </template>
          </el-step>
        </el-steps>
        <div class="ml-4 flex shrink-0 items-center justify-center">
          <el-button v-if="form.id && active > 0" icon="ArrowLeft" @click="active--">上一步</el-button>
          <el-button v-if="form.id && active < 1" type="primary" @click="active++"
            >下一步<el-icon class="el-icon--right"><ArrowRight /></el-icon
          ></el-button>
          <el-button @click="handleCancel" class="ml-2">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card v-show="active === 0" shadow="hover">
      <template #header>
        <div class="flex items-center justify-between">
          <span class="text-lg font-bold">{{ title }}</span>
        </div>
      </template>
      <el-form ref="emePlanInfoFormRef" :model="form" :rules="rules" label-width="140px" v-loading="loading">
        <div class="form-section-title">基本信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="预案编码" prop="planCode">
              <el-input v-model="form.planCode" :disabled="!isEdit" placeholder="请输入预案编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案名称" prop="planName">
              <el-input v-model="form.planName" :disabled="!isEdit" placeholder="请输入预案名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="行政区划" prop="areaCode">
              <el-input v-model="form.areaCode" :disabled="!isEdit" placeholder="请输入行政区划" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="编制单位" prop="preparationOrg">
              <el-input v-model="form.preparationOrg" :disabled="!isEdit" placeholder="请输入编制单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择部门"
                :disabled="!isEdit"
                check-strictly
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案类别" prop="planType">
              <el-select v-model="form.planType" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in eme_eme_plan_info_plan_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案等级" prop="planLevel">
              <el-select v-model="form.planLevel" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in eme_eme_plan_info_plan_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="响应等级" prop="responseLevel">
              <el-select v-model="form.responseLevel" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option v-for="dict in eme_eme_plan_info_response_level" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事故类型" prop="accidentType">
              <el-select
                v-model="form.accidentType"
                :disabled="!isEdit"
                multiple
                collapse-tags
                collapse-tags-tooltip
                placeholder="请选择"
                class="w-full"
              >
                <el-option v-for="dict in eme_eme_plan_info_accident_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">风险告知</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="风险是否告知周边" prop="riskHasToldYesOrNo">
              <el-radio-group v-model="form.riskHasToldYesOrNo" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="风险告知周边的其他单位资料附件" prop="riskHasToldMaterial">
              <file-upload v-model="form.riskHasToldMaterial" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">预案评审</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="预案评审人签字" prop="planReviewerSign">
              <Signature
                v-model="form.planReviewerSign"
                title="评审人电子签名"
                :disabled="!isEdit"
                @change="emePlanInfoFormRef?.validateField('planReviewerSign')"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案评审日期" prop="planReviewDate">
              <el-date-picker
                v-model="form.planReviewDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预案评审意见" prop="planReviewComments">
              <el-input
                v-model="form.planReviewComments"
                :disabled="!isEdit"
                type="textarea"
                :rows="2"
                maxlength="500"
                show-word-limit
                placeholder="请输入评审意见"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">发布与备案</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="初次发布日期" prop="publishedFirstTimeDate">
              <el-date-picker
                v-model="form.publishedFirstTimeDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最近发布日期" prop="publishedRecentlyDate">
              <el-date-picker
                v-model="form.publishedRecentlyDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="初次备案日期" prop="recordFirstTimeDate">
              <el-date-picker
                v-model="form.recordFirstTimeDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最近备案日期" prop="recordedRecentlyDate">
              <el-date-picker
                v-model="form.recordedRecentlyDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案部门" prop="recordDepart">
              <el-input v-model="form.recordDepart" :disabled="!isEdit" placeholder="请输入备案部门" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备案部门性质" prop="recordDepartNature">
              <el-select v-model="form.recordDepartNature" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in eme_eme_plan_info_record_depart_nature"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="预案备案登记资料附件" prop="planToRecordMaterial">
              <file-upload v-model="form.planToRecordMaterial" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">评估信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="最近定期评估日期" prop="reviewedRecentlyDate">
              <el-date-picker
                v-model="form.reviewedRecentlyDate"
                type="date"
                value-format="YYYY-MM-DD"
                :disabled="!isEdit"
                placeholder="选择日期"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="定期评估周期(月)" prop="reviewedRecentlyCycle">
              <el-input-number
                v-model="form.reviewedRecentlyCycle"
                placeholder="请输入定期评估周期"
                :controls="false"
                align="left"
                :precision="0"
                :disabled="!isEdit"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预案评估状态" prop="planReviewedState">
              <el-select v-model="form.planReviewedState" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in eme_eme_plan_info_plan_reviewed_state"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="评估意见" prop="planReviewedComments">
              <el-select v-model="form.planReviewedComments" :disabled="!isEdit" placeholder="请选择" class="w-full">
                <el-option
                  v-for="dict in eme_eme_plan_info_plan_reviewed_comments"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <div class="form-section-title">其他</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                maxlength="2000"
                show-word-limit
                placeholder="请输入内容"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div v-if="isEdit" class="flex justify-center mt-6">
        <el-button type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
        <el-button @click="handleCancel">取 消</el-button>
      </div>
    </el-card>
    <EmeSelectorDialog v-model="selectorVisible" :type="selectorType" @confirm="onSelectorConfirm" />
    <el-card v-show="active === 1" shadow="hover" v-loading="tabLoading">
      <el-tabs v-model="activeOrgTab">
        <el-tab-pane label="危化品信息" name="emeSds">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加危化品</el-button>
          </div>
          <el-table :data="emeSdsList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="化学品名称" prop="sdsName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.sdsVo.sdsName }}
              </template>
            </el-table-column>
            <el-table-column label="CAS号" prop="casNo" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.sdsVo.casNo }}
              </template>
            </el-table-column>
            <el-table-column label="别名" prop="aliasName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.sdsVo.aliasName }}
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeSdsList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="应急物资" name="emeMaterial">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加应急物资</el-button>
          </div>
          <el-table :data="emeMaterialList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="物资名称" prop="materialName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.emeEmeMaterialVo.materialName }}
              </template>
            </el-table-column>
            <el-table-column label="任务类型" align="center" width="100">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_task_type" :value="scope.row.taskType" />
              </template>
            </el-table-column>
            <el-table-column label="任务名称" prop="taskName" align="center" />
            <el-table-column label="任务接收人" align="center" width="120">
              <template #default="scope">
                {{ personMap[scope.row.issueId] || scope.row.issueId }}
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeMaterialList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="应急专家" name="emeExpert">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加应急专家</el-button>
          </div>
          <el-table :data="emeExpertList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="专家姓名" prop="expertName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.emeEmeExpert.expertName }}
              </template>
            </el-table-column>
            <el-table-column label="专家类型" align="center" prop="expertType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_expert_type" :value="scope.row.emeEmeExpert.expertType" />
              </template>
            </el-table-column>
            <el-table-column label="专家级别" align="center" prop="exportLevel">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_export_level" :value="scope.row.emeEmeExpert.exportLevel" />
              </template>
            </el-table-column>
            <el-table-column label="擅长事故类型" align="center" prop="goodAccidentType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_good_accident_type" :value="scope.row.emeEmeExpert.goodAccidentType" />
              </template>
            </el-table-column>
            <el-table-column label="擅长工作类型" align="center" prop="goodWorkType">
              <template #default="scope">
                <dict-tag :options="eme_eme_expert_good_work_type" :value="scope.row.emeEmeExpert.goodWorkType" />
              </template>
            </el-table-column>
            <el-table-column label="任务类型" align="center" width="100">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_task_type" :value="scope.row.taskType" />
              </template>
            </el-table-column>
            <el-table-column label="任务名称" prop="taskName" align="center" />
            <el-table-column label="任务接收人" align="center" width="120">
              <template #default="scope">
                {{ personMap[scope.row.issueId] || scope.row.issueId }}
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeExpertList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="救援队伍" name="emeTeam">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加救援队伍</el-button>
          </div>
          <el-table :data="emeTeamList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="队伍名称" prop="unitName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.emeEmeTeamVo.unitName }}
              </template>
            </el-table-column>
            <el-table-column label="负责人" prop="leader" align="center">
              <template #default="scope">
                {{ scope.row.emeEmeTeamVo.leader }}
              </template>
            </el-table-column>
            <el-table-column label="负责人手机号" prop="leaderTel" align="center">
              <template #default="scope">
                {{ scope.row.emeEmeTeamVo.leaderTel }}
              </template>
            </el-table-column>
            <el-table-column label="任务名称" prop="taskName" align="center" />
            <el-table-column label="任务类型" align="center" width="100">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_task_type" :value="scope.row.taskType" />
              </template>
            </el-table-column>
            <el-table-column label="任务接收人" align="center" width="120">
              <template #default="scope">
                {{ personMap[scope.row.issueId] || scope.row.issueId }}
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeTeamList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="应急组织" name="emeInstitution">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加应急组织</el-button>
          </div>
          <el-table :data="emeInstitutionList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="组织名称" prop="institutionName" align="center" show-overflow-tooltip>
              <template #default="scope">
                {{ scope.row.emeEmeInstitution.institutionName }}
              </template>
            </el-table-column>
            <el-table-column label="负责人" prop="leader" align="center">
              <template #default="scope">
                {{ scope.row.emeEmeInstitution.leader }}
              </template>
            </el-table-column>
            <el-table-column label="负责人手机号" prop="leaderTel" align="center">
              <template #default="scope">
                {{ scope.row.emeEmeInstitution.leaderTel }}
              </template>
            </el-table-column>
            <el-table-column label="任务类型" align="center" width="100">
              <template #default="scope">
                <dict-tag :options="eme_eme_plan_task_task_type" :value="scope.row.taskType" />
              </template>
            </el-table-column>
            <el-table-column label="任务名称" prop="taskName" align="center" />
            <el-table-column label="任务接收人" align="center" width="120">
              <template #default="scope">
                {{ personMap[scope.row.issueId] || scope.row.issueId }}
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeInstitutionList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="救援路径" name="emeRescuePath">
          <div class="mb-2">
            <el-button type="primary" plain icon="Plus" @click="handleOpenSelector">添加救援路径</el-button>
          </div>
          <el-table :data="emeRescuePathList" border stripe size="small">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="路径名称" prop="name" align="center">
              <template #default="scope">
                {{ scope.row.emeEmeRescuePathVo.name }}
              </template>
            </el-table-column>
            <el-table-column label="绘制类型" prop="plotType" align="center">
              <template #default="scope">
                <dict-tag :options="eme_eme_rescue_path_plot_type" :value="scope.row.emeEmeRescuePathVo.plotType" />
              </template>
            </el-table-column>
            <el-table-column label="疏散类型" prop="passType" align="center">
              <template #default="scope">
                <dict-tag :options="eme_eme_rescue_path_pass_type" :value="scope.row.emeEmeRescuePathVo.passType" />
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="goodsNum" align="center" width="80" />
            <el-table-column label="主要责任" prop="duty" align="center" show-overflow-tooltip />
            <el-table-column label="备注" prop="remark" align="center" show-overflow-tooltip />
            <el-table-column label="操作" align="center" width="100">
              <template #default="scope">
                <el-button link type="danger" @click="handleDeleteRelation(scope.row, 'emeRescuePathList')">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>
<script setup name="EmePlanInfoDetail" lang="ts">
import { getEmePlanInfo, addEmePlanInfo, updateEmePlanInfo } from '@/api/eme/emePlanInfo';
import { listAllEmePlanTask, addEmePlanTask, updateEmePlanTask, delEmePlanTask } from '@/api/eme/emePlanTask';
import { listAllPerson } from '@/api/base/person';
import api from '@/api/system/user';
import { EmePlanInfoForm } from '@/api/eme/emePlanInfo/types';
import { checkPermi } from '@/utils/permission';
import Signature from '@/components/Signature/index.vue';
import EmeSelectorDialog from './components/EmeSelectorDialog.vue';
const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const {
  eme_eme_plan_info_plan_type,
  eme_eme_plan_info_plan_level,
  eme_eme_plan_info_response_level,
  eme_eme_plan_info_accident_type,
  bus_yes_no,
  eme_eme_plan_info_record_depart_nature,
  eme_eme_plan_info_plan_reviewed_state,
  eme_eme_plan_info_plan_reviewed_comments,
  eme_eme_plan_task_task_type,
  eme_eme_expert_expert_type,
  eme_eme_expert_export_level,
  eme_eme_expert_good_accident_type,
  eme_eme_expert_good_work_type,
  eme_eme_rescue_path_plot_type,
  eme_eme_rescue_path_pass_type
} = toRefs<any>(
  proxy?.useDict(
    'eme_eme_plan_info_plan_type',
    'eme_eme_plan_info_plan_level',
    'eme_eme_plan_info_response_level',
    'eme_eme_plan_info_accident_type',
    'bus_yes_no',
    'eme_eme_plan_info_record_depart_nature',
    'eme_eme_plan_info_plan_reviewed_state',
    'eme_eme_plan_info_plan_reviewed_comments',
    'eme_eme_plan_task_task_type',
    'eme_eme_expert_expert_type',
    'eme_eme_expert_export_level',
    'eme_eme_expert_good_accident_type',
    'eme_eme_expert_good_work_type',
    'eme_eme_rescue_path_plot_type',
    'eme_eme_rescue_path_pass_type'
  )
);
const loading = ref(false);
const buttonLoading = ref(false);
const tabLoading = ref(false);
const isEdit = ref(false);
const title = ref('');
const active = ref(0);
const activeOrgTab = ref('emeSds');
const deptOptions = ref<any[]>([]);
const emePlanInfoFormRef = ref<ElFormInstance>();
// Each tab's selected data lists
const emeSdsList = ref<any[]>([]);
const emeMaterialList = ref<any[]>([]);
const emeExpertList = ref<any[]>([]);
const emeTeamList = ref<any[]>([]);
const emeInstitutionList = ref<any[]>([]);
const emeRescuePathList = ref<any[]>([]);
const selectorVisible = ref(false);
const selectorType = ref(1);
const personMap = ref<Record<string | number, string>>({});
const tabToTypeMap: Record<string, number> = {
  'emeSds': 1,
  'emeMaterial': 2,
  'emeExpert': 3,
  'emeTeam': 4,
  'emeInstitution': 5,
  'emeRescuePath': 6
};
/** 查询所有人员建立映射 */
const getPersonMap = async () => {
  const res = await listAllPerson();
  const map: Record<string | number, string> = {};
  res.data.forEach((p) => {
    map[p.id] = p.name;
  });
  personMap.value = map;
};
/** 查询关联任务列表 */
const getListPlanTask = async () => {
  if (!form.value.id) return;
  tabLoading.value = true;
  try {
    const res = await listAllEmePlanTask({
      planId: form.value.id
    });
    const tasks = res.data || [];
    emeSdsList.value = tasks.filter((t) => t.type === 1);
    emeMaterialList.value = tasks.filter((t) => t.type === 2);
    emeExpertList.value = tasks.filter((t) => t.type === 3);
    emeTeamList.value = tasks.filter((t) => t.type === 4);
    emeInstitutionList.value = tasks.filter((t) => t.type === 5);
    emeRescuePathList.value = tasks.filter((t) => t.type === 6);
  } finally {
    tabLoading.value = false;
  }
};
/** 打开选择弹窗 */
const handleOpenSelector = () => {
  if (!form.value.id) {
    proxy?.$modal.msgWarning('请先保存预案基本信息');
    return;
  }
  selectorType.value = tabToTypeMap[activeOrgTab.value];
  selectorVisible.value = true;
};
/** 选择确认回调 */
const onSelectorConfirm = async (selection: any[]) => {
  buttonLoading.value = true;
  try {
    const type = selectorType.value;
    const planId = form.value.id as any;
    // 获取当当前类型的列表，用于判断是否已存在
    let existingList = [];
    if (type === 1) existingList = emeSdsList.value;
    else if (type === 2) existingList = emeMaterialList.value;
    else if (type === 3) existingList = emeExpertList.value;
    else if (type === 4) existingList = emeTeamList.value;
    else if (type === 5) existingList = emeInstitutionList.value;
    else if (type === 6) existingList = emeRescuePathList.value;
    for (const item of selection) {
      const data: any = {
        planId,
        type,
        relationId: item.id,
        taskType: item.taskType,
        taskName: item.taskName,
        issueId: item.issueId,
        goodsNum: item.goodsNum,
        duty: item.duty,
        remark: item.remark
      };
      const existing = existingList.find((t) => t.relationId === item.id);
      if (existing) {
        await updateEmePlanTask({
          ...data,
          id: existing.id
        });
      } else {
        await addEmePlanTask(data);
      }
    }
    proxy?.$modal.msgSuccess('关联完成');
    getListPlanTask();
  } finally {
    buttonLoading.value = false;
  }
};
/** 移除关联 */
const handleDeleteRelation = async (row: any, listName: string) => {
  await proxy?.$modal.confirm('是否确认移除该关联项？');
  loading.value = true;
  try {
    await delEmePlanTask(row.id);
    proxy?.$modal.msgSuccess('移除成功');
    getListPlanTask();
  } finally {
    loading.value = false;
  }
};
const initFormData: EmePlanInfoForm = {
  id: undefined,
  planCode: undefined,
  planName: undefined,
  areaCode: undefined,
  preparationOrg: undefined,
  planType: undefined,
  planLevel: undefined,
  responseLevel: undefined,
  accidentType: undefined,
  riskHasToldYesOrNo: undefined,
  riskHasToldMaterial: undefined,
  remark: undefined,
  planReviewerSign: undefined,
  planReviewDate: undefined,
  planReviewComments: undefined,
  publishedFirstTimeDate: undefined,
  recordFirstTimeDate: undefined,
  recordDepart: undefined,
  recordDepartNature: undefined,
  planToRecordMaterial: undefined,
  publishedRecentlyDate: undefined,
  reviewedRecentlyDate: undefined,
  recordedRecentlyDate: undefined,
  reviewedRecentlyCycle: undefined,
  planReviewedState: undefined,
  planReviewedComments: undefined,
  deptId: undefined
};
const form = ref<EmePlanInfoForm>({ ...initFormData });
const rules = reactive({
  planCode: [{ required: true, message: '预案编码不能为空', trigger: 'blur' }],
  planName: [{ required: true, message: '预案名称不能为空', trigger: 'blur' }],
  areaCode: [{ required: true, message: '行政区划不能为空', trigger: 'blur' }],
  preparationOrg: [{ required: true, message: '编制单位不能为空', trigger: 'blur' }],
  planType: [{ required: true, message: '请选择预案类别', trigger: 'change' }],
  planLevel: [{ required: true, message: '请选择预案等级', trigger: 'change' }],
  responseLevel: [{ required: true, message: '请选择响应等级', trigger: 'change' }],
  accidentType: [{ required: true, message: '请选择事故类型', trigger: 'change' }],
  riskHasToldYesOrNo: [{ required: true, message: '请选择风险是否告知', trigger: 'change' }],
  planReviewerSign: [{ required: true, message: '预案评审人签字不能为空', trigger: 'change' }],
  planReviewDate: [{ required: true, message: '请选择预案评审日期', trigger: 'change' }],
  planReviewComments: [{ required: true, message: '评审意见不能为空', trigger: 'blur' }],
  publishedRecentlyDate: [{ required: true, message: '请选择最近发布日期', trigger: 'change' }],
  recordedRecentlyDate: [{ required: true, message: '请选择最近备案日期', trigger: 'change' }],
  recordDepart: [{ required: true, message: '备案部门不能为空', trigger: 'blur' }],
  recordDepartNature: [{ required: true, message: '请选择备案部门性质', trigger: 'change' }],
  planToRecordMaterial: [{ required: true, message: '请上传预案备案登记资料', trigger: 'change' }],
  reviewedRecentlyDate: [{ required: true, message: '请选择最近定期评估日期', trigger: 'change' }],
  reviewedRecentlyCycle: [{ required: true, message: '定期评估周期不能为空', trigger: 'blur' }],
  planReviewedState: [{ required: true, message: '请选择预案评估状态', trigger: 'change' }],
  planReviewedComments: [{ required: true, message: '请选择评估意见', trigger: 'change' }],
  deptId: [{ required: true, message: '部门不能为空', trigger: 'change' }]
});
/** 查询部门树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 过滤禁用的部门 */
const filterDisabledDept = (deptList: any[]) => {
  return deptList.filter((dept: any) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 详情查询 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getEmePlanInfo(id);
    form.value = res.data;
    // 处理多选字段回显
    if (typeof form.value.accidentType === 'string' && form.value.accidentType) {
      form.value.accidentType = (form.value.accidentType as string).split(',').map(Number);
    }
    await getListPlanTask();
  } finally {
    loading.value = false;
  }
};
/** 取消操作 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/emePlan/emePlanInfo' });
};
/** 提交按钮 */
const submitForm = () => {
  emePlanInfoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const postData = { ...form.value };
        if (Array.isArray(postData.accidentType)) {
          postData.accidentType = postData.accidentType.join(',');
        }
        if (form.value.id) {
          await updateEmePlanInfo(postData);
        } else {
          await addEmePlanInfo(postData);
        }
        proxy?.$modal.msgSuccess('操作成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
onMounted(async () => {
  await getDeptTree();
  await getPersonMap();
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emePlanInfo:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急预案' : '应急预案详情';
    isEdit.value = isEditMode;
    active.value = isEditMode ? 0 : 1;
    await getDetail(id);
  } else {
    title.value = '新增应急预案';
    isEdit.value = true;
    active.value = 0;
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
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-4 {
  margin-top: 1rem;
}
.mt-6 {
  margin-top: 1.5rem;
}
.w-full {
  width: 100%;
}
.flex-1 {
  flex: 1;
}
.ml-4 {
  margin-left: 1rem;
}
.shrink-0 {
  flex-shrink: 0;
}
.h-full {
  height: 100%;
}
:deep(.eme-plan-info) {
  margin-bottom: 0 !important;
  .el-step__icon.is-icon {
    width: auto;
  }
  .step-num {
    border-width: 2px;
    border-style: solid;
    border-radius: 50%;
    width: 24px;
    text-align: center;
    margin-right: 5px;
  }
}
</style>