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
      <!-- Tab 切换 -->
      <el-tabs v-model="activeTab" type="border-card">
        <!-- Tab1: 作业票信息 -->
        <el-tab-pane label="作业票信息" name="ticketInfo">
          <el-form ref="titkSpaceFormRef" :model="form" :rules="rules" label-width="230px" v-loading="loading">
            <el-row :gutter="20">
              <!-- 基础信息 -->
              <el-col :span="24">
                <div class="form-section-title">基础信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="作业票编号" prop="ticketNo">
                  <el-input v-model="form.ticketNo" :disabled="true" placeholder="自动生成" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="作业活动" prop="jobId">
                  <el-select v-model="form.jobId" :disabled="!isEdit" placeholder="请选择作业活动" filterable clearable class="w-full">
                    <el-option v-for="item in jobOptions" :key="item.id" :label="item.ticketContent" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="申请部门" prop="applicantDeptId">
                  <el-tree-select
                    v-model="form.applicantDeptId"
                    :disabled="!isEdit"
                    :data="enabledDeptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' } as any"
                    value-key="id"
                    placeholder="请选择申请部门"
                    check-strictly
                    clearable
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="申请人" prop="applicantPersonId">
                  <el-select v-model="form.applicantPersonId" :disabled="!isEdit" placeholder="请选择申请人" filterable clearable class="w-full">
                    <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="申请日期" prop="applicantDate">
                  <el-date-picker
                    v-model="form.applicantDate"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择申请日期"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <!-- 作业内容 -->
              <el-col :span="24">
                <div class="form-section-title">作业内容</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="签发时间" prop="issueTime">
                  <el-date-picker
                    v-model="form.issueTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择签发时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="作业开始时间" prop="startTime">
                  <el-date-picker
                    v-model="form.startTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择作业开始时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="作业结束时间" prop="endTime">
                  <el-date-picker
                    v-model="form.endTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择作业结束时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="作业地点" prop="workLocation">
                  <el-input
                    v-model="form.workLocation"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入内容"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="作业内容" prop="workContent">
                  <el-input
                    v-model="form.workContent"
                    :disabled="!isEdit"
                    type="textarea"
                    maxlength="500"
                    show-word-limit
                    :rows="3"
                    placeholder="请输入内容"
                  />
                </el-form-item>
              </el-col>
              <!-- 风险防护 -->
              <el-col :span="24">
                <div class="form-section-title">风险防护</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="风险辨识结果" prop="riskResult">
                  <el-select
                    v-model="form.riskResult"
                    :disabled="!isEdit"
                    multiple
                    collapse-tags
                    collapse-tags-tooltip
                    placeholder="请选择"
                    class="w-full"
                  >
                    <el-option v-for="dict in tikt_tike_job_risk_result" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="防护用品" prop="fhyp">
                  <el-select v-model="form.fhyp" :disabled="!isEdit" multiple collapse-tags collapse-tags-tooltip placeholder="请选择" class="w-full">
                    <el-option v-for="dict in tikt_tike_job_fhyp" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="坐标点" prop="geo">
                  <div class="h-[600px] w-full border border-gray-200">
                    <CesiumMap :drawMode="isEdit ? 'draw' : 'view'" v-model:geo="form.geo" limitType="point" />
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="视频编码" prop="videoCode">
                  <el-input
                    v-model="form.videoCode"
                    type="textarea"
                    maxlength="500"
                    show-word-limit
                    :rows="3"
                    :disabled="!isEdit"
                    placeholder="请输入视频编码"
                  />
                </el-form-item>
              </el-col>
              <!-- 人员信息 -->
              <el-col :span="24">
                <div class="form-section-title">人员信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="监护人" prop="supervisorId">
                  <el-select v-model="form.supervisorId" :disabled="!isEdit" placeholder="请选择监护人" filterable clearable class="w-full">
                    <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="监护人证书编号" prop="supervisorCertificate">
                  <el-input v-model="form.supervisorCertificate" :disabled="!isEdit" placeholder="请输入监护人证书编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="作业负责人" prop="workCharge">
                  <el-input v-model="form.workCharge" :disabled="!isEdit" placeholder="请输入作业负责人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="负责人证书编号" prop="workChargeCertificate">
                  <el-input v-model="form.workChargeCertificate" :disabled="!isEdit" placeholder="请输入作业负责人证书编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="负责人联系方式" prop="workChargeTel">
                  <el-input v-model="form.workChargeTel" :disabled="!isEdit" placeholder="请输入负责人联系方式" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否承包商作业" prop="isContractorWork">
                  <el-radio-group v-model="form.isContractorWork" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="施工单位" prop="workDepartmentId">
                  <template v-if="form.isContractorWork === 1">
                    <el-select
                      v-model="form.workDepartmentId"
                      :disabled="!isEdit"
                      placeholder="请选择承包商"
                      filterable
                      clearable
                      class="w-full"
                      @change="handleContractorChange"
                    >
                      <el-option v-for="item in contractorOptions" :key="item.id" :label="item.unitName" :value="item.id" />
                    </el-select>
                  </template>
                  <template v-else>
                    <el-tree-select
                      v-model="form.workDepartmentId"
                      :disabled="!isEdit"
                      :data="enabledDeptOptions"
                      :props="{ value: 'id', label: 'label', children: 'children' } as any"
                      value-key="id"
                      placeholder="请选择所属部门"
                      check-strictly
                      clearable
                      class="w-full"
                    />
                  </template>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="施工单位名称" prop="workDepartment">
                  <el-input v-model="form.workDepartment" :disabled="!isEdit" placeholder="请输入施工单位名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="施工人员" prop="workerIds">
                  <template v-if="form.isContractorWork === 1">
                    <el-select
                      v-model="(form as any).workerIds"
                      :disabled="!isEdit"
                      placeholder="请选择承包商人员"
                      filterable
                      clearable
                      multiple
                      collapse-tags
                      collapse-tags-tooltip
                      class="w-full"
                      @change="handleContractorWorkerChange"
                    >
                      <el-option v-for="item in contractorPersonOptions" :key="item.id" :label="item.personName" :value="String(item.id)" />
                    </el-select>
                  </template>
                  <template v-else>
                    <el-select
                      v-model="(form as any).workerIds"
                      :disabled="!isEdit"
                      placeholder="请选择施工人员"
                      filterable
                      clearable
                      multiple
                      collapse-tags
                      collapse-tags-tooltip
                      class="w-full"
                      @change="handleWorkerChange"
                    >
                      <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="String(item.id)" />
                    </el-select>
                  </template>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="统一社会信用代码" prop="workCreditCode">
                  <el-input v-model="form.workCreditCode" :disabled="!isEdit" placeholder="请输入统一社会信用代码" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="施工人员信息">
                  <el-table :data="workerTableData" border stripe size="small" empty-text="请先选择施工人员">
                    <el-table-column label="人员名称" prop="name" min-width="120">
                      <template #default="{ row }">
                        <el-input v-model="row.name" :disabled="!isEdit" placeholder="请输入" />
                      </template>
                    </el-table-column>
                    <el-table-column label="身份证" prop="idCard" min-width="180">
                      <template #default="{ row }">
                        <el-input v-model="row.idCard" :disabled="!isEdit" placeholder="请输入" />
                      </template>
                    </el-table-column>
                    <el-table-column label="证件名称" prop="certiName" min-width="150">
                      <template #default="{ row }">
                        <el-input v-model="row.certiName" :disabled="!isEdit" placeholder="请输入" />
                      </template>
                    </el-table-column>
                    <el-table-column label="证件号" prop="certiNum" min-width="180">
                      <template #default="{ row }">
                        <el-input v-model="row.certiNum" :disabled="!isEdit" placeholder="请输入" />
                      </template>
                    </el-table-column>
                  </el-table>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="其它特殊作业证编号" prop="otherTicketNos">
                  <el-input
                    v-model="form.otherTicketNos"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="200"
                    show-word-limit
                    placeholder="请输入其它特殊作业作业证编号"
                  />
                </el-form-item>
              </el-col>
              <!-- 受限空间信息（特有字段） -->
              <el-col :span="24">
                <div class="form-section-title">受限空间信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="受限空间名称" prop="spaceName">
                  <el-input
                    v-model="form.spaceName"
                    :disabled="!isEdit"
                    placeholder="请输入受限空间名称"
                    type="textarea"
                    maxlength="200"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="原有介质名称" prop="mediumName">
                  <el-input
                    v-model="form.mediumName"
                    :disabled="!isEdit"
                    placeholder="请输入受限空间内原有介质名称"
                    type="textarea"
                    maxlength="200"
                    show-word-limit
                  />
                </el-form-item>
              </el-col>
              <!-- 安全交底 -->
              <el-col :span="24">
                <div class="form-section-title">安全交底</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="安全交底人" prop="safeDisclosure">
                  <el-input v-model="form.safeDisclosure" :disabled="!isEdit" placeholder="请输入安全交底人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="接收交底人" prop="receivePerson">
                  <el-input v-model="form.receivePerson" :disabled="!isEdit" placeholder="请输入接收交底人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="安全措施编制人" prop="measureEditor">
                  <el-input v-model="form.measureEditor" :disabled="!isEdit" placeholder="请输入安全措施编制人" />
                </el-form-item>
              </el-col>
              <!-- 状态信息 -->
              <el-col :span="24">
                <div class="form-section-title">状态信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否变更过" prop="isChanged">
                  <el-radio-group v-model="form.isChanged" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="变更原因" prop="changedCause">
                  <el-input v-model="form.changedCause" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入内容" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否取消" prop="isCancelled">
                  <el-radio-group v-model="form.isCancelled" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="作废原因" prop="cancelledCause">
                  <el-input v-model="form.cancelledCause" :disabled="!isEdit" type="textarea" :rows="2" placeholder="请输入内容" />
                </el-form-item>
              </el-col>
              <!-- 验收信息 -->
              <el-col :span="24">
                <div class="form-section-title">验收信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="验收人" prop="acceptPerson">
                  <el-input v-model="form.acceptPerson" :disabled="!isEdit" placeholder="请输入验收人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="验收时间" prop="acceptTime">
                  <el-date-picker
                    v-model="form.acceptTime"
                    :disabled="!isEdit"
                    type="datetime"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    placeholder="请选择验收时间"
                    class="w-full"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="验收签字" prop="acceptPersonSign">
                  <Signature v-model="form.acceptPersonSign" title="验收人电子签名" :disabled="!isEdit" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="验收意见" prop="acceptOpinion">
                  <el-input
                    v-model="form.acceptOpinion"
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
        </el-tab-pane>
        <!-- Tab2: 节点信息 审批 -->
        <el-tab-pane label="节点信息" v-if="[1, 3, 4, 5].includes(form.ticketStatus)" name="nodeInfo">
          <div v-if="[1].includes(form.ticketStatus)" class="flex justify-right mb-6">
            <el-button :loading="buttonLoading" type="primary" @click="submitFormNodeInfo">确 定</el-button>
          </div>
          <el-table :data="nodeInfoTable" border stripe size="small" :header-cell-style="{ background: '#f5f7fa' }">
            <el-table-column label="节点编码" prop="nodeNo" align="center" width="55" />
            <el-table-column label="审核节点名称" prop="nodeName" min-width="140" align="center">
              <template #default="{ row }">
                <span>{{ row.nodeName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="确认人" prop="reviewer" min-width="160" align="center">
              <template #default="{ row, $index }">
                <el-select
                  v-if="[1].includes(form.ticketStatus)"
                  v-model="row.reviewer"
                  placeholder="请选择确认人"
                  multiple
                  filterable
                  collapse-tags
                  collapse-tags-tooltip
                  size="small"
                  class="w-full"
                  @change="handleNodeInfoReviewerChange(row)"
                >
                  <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.name" />
                </el-select>
                <div v-else class="flex flex-wrap gap-1 justify-center">{{ formatConfirmersNames(row.reviewer) }}</div>
              </template>
            </el-table-column>
            <el-table-column label="签名图片" min-width="200" align="center">
              <template #default="{ row }">
                <div v-if="[1].includes(form.ticketStatus)" class="flex flex-wrap gap-2 justify-center">
                  <Signature
                    v-for="(sign, idx) in row.reviewSign || []"
                    :key="idx"
                    v-model="row.reviewSign[idx]"
                    title="确认人签字"
                    box-width="135px"
                    box-height="55px"
                  />
                </div>
                <div v-else class="flex flex-wrap gap-2 justify-center">
                  <el-image
                    v-for="(sign, idx) in row.reviewSign || []"
                    :key="idx"
                    :src="sign"
                    fit="contain"
                    style="width: 36px; height: 20px; border: 1px solid var(--el-border-color-lighter)"
                    :preview-src-list="[sign]"
                    preview-teleported
                  />
                </div>
              </template>
            </el-table-column>
            <el-table-column label="处理意见" prop="opinion" min-width="200" align="center">
              <template #default="{ row }">
                <el-input
                  v-if="[1].includes(form.ticketStatus)"
                  v-model="row.opinion"
                  placeholder="请输入处理意见"
                  type="textarea"
                  :rows="2"
                  maxlength="1000"
                  show-word-limit
                  size="small"
                />
                <span v-else>{{ row.opinion }}</span>
              </template>
            </el-table-column>
            <el-table-column label="签字时间" prop="reviewSignTime" min-width="200" align="center">
              <template #default="{ row }">
                <el-date-picker
                  v-if="[1].includes(form.ticketStatus)"
                  v-model="row.reviewSignTime"
                  type="datetime"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  placeholder="请选择签字时间"
                  size="small"
                />
                <span v-else>{{ row.reviewSignTime }}</span>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <!-- Tab3: 检查记录 安全措施 -->
        <el-tab-pane label="检查记录" v-if="[0, 1, 3, 4, 5].includes(form.ticketStatus)" name="checkRecord">
          <div v-if="[0].includes(form.ticketStatus)" class="flex justify-right mb-6">
            <el-button :loading="buttonLoading" type="primary" @click="submitFormCheckRecord">确 定</el-button>
          </div>
          <el-table :data="safetyMeasuresTable" border stripe size="small" :header-cell-style="{ background: '#f5f7fa' }">
            <el-table-column label="序号" type="index" width="60" align="center" />
            <el-table-column v-if="false" label="安全措施编码" prop="safeMeasureCode" align="center" />
            <el-table-column label="安全措施内容" prop="safeMeasureContent" min-width="400" show-overflow-tooltip>
              <template #default="{ row }">
                <el-input
                  v-if="[0].includes(form.ticketStatus)"
                  v-model="row.safeMeasureContent"
                  type="textarea"
                  :rows="2"
                  maxlength="255"
                  show-word-limit
                  size="small"
                />
                <span v-else>{{ row.safeMeasureContent }}</span>
              </template>
            </el-table-column>
            <el-table-column label="是否涉及" prop="isInvolve" width="120" align="center">
              <template #default="{ row }">
                <el-radio-group v-if="[0].includes(form.ticketStatus)" v-model="row.isInvolve">
                  <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                </el-radio-group>
                <dict-tag v-else :options="bus_yes_no" :value="row.isInvolve" />
              </template>
            </el-table-column>
            <el-table-column label="确认人" prop="confirmer" min-width="160" align="center">
              <template #default="{ row, $index }">
                <el-select
                  v-if="[0].includes(form.ticketStatus)"
                  v-model="row.confirmer"
                  placeholder="请选择确认人"
                  multiple
                  filterable
                  collapse-tags
                  collapse-tags-tooltip
                  size="small"
                  class="w-full"
                  @change="handleSafetyMeasureConfirmersChange(row, $index)"
                >
                  <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.name" />
                </el-select>
                <div v-else class="flex flex-wrap gap-1 justify-center">{{ formatConfirmersNames(row.confirmer) }}</div>
              </template>
            </el-table-column>
            <el-table-column label="签名图片" min-width="200" align="center">
              <template #default="{ row }">
                <div v-if="[0].includes(form.ticketStatus)" class="flex flex-wrap gap-2 justify-center">
                  <Signature
                    v-for="(sign, idx) in row.confirmerSign || []"
                    :key="idx"
                    v-model="row.confirmerSign[idx]"
                    title="确认人签字"
                    box-width="135px"
                    box-height="55px"
                  />
                </div>
                <div v-else class="flex flex-wrap gap-2 justify-center">
                  <el-image
                    v-for="(sign, idx) in row.confirmerSign || []"
                    :key="idx"
                    :src="sign"
                    fit="contain"
                    style="width: 36px; height: 20px; border: 1px solid var(--el-border-color-lighter)"
                    :preview-src-list="[sign]"
                    preview-teleported
                  />
                </div>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <!-- Tab4: 取样记录 气体分析 -->
        <el-tab-pane label="取样记录" v-if="[0, 1, 3, 4, 5].includes(form.ticketStatus)" name="sampleRecord">
          <div v-if="[0].includes(form.ticketStatus)" class="flex justify-right mb-6">
            <el-button :loading="buttonLoading" type="primary" @click="submitFormSampleRecord">确 定</el-button>
            <el-button type="primary" plain icon="Plus" @click="handleSampleRecordAdd">添加行</el-button>
          </div>
          <el-table :data="sampleRecordTable" border stripe size="small" :header-cell-style="{ background: '#f5f7fa' }">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="采样分析部位" prop="analysisSite" width="150" align="center">
              <template #default="{ row }">
                <el-select v-if="[0].includes(form.ticketStatus)" v-model="row.analysisSite" placeholder="请选择" size="small">
                  <el-option
                    v-for="dict in tikt_tikt_gas_analysis_analysis_site"
                    :key="dict.value"
                    :label="dict.label"
                    :value="parseInt(dict.value)"
                  />
                </el-select>
                <dict-tag v-else :options="tikt_tikt_gas_analysis_analysis_site" :value="row.analysisSite" />
              </template>
            </el-table-column>
            <el-table-column label="采样地点" prop="sampPosition" min-width="150" align="center">
              <template #default="{ row }">
                <el-input v-if="[0].includes(form.ticketStatus)" v-model="row.sampPosition" placeholder="采样地点" size="small" />
                <span v-else>{{ row.sampPosition }}</span>
              </template>
            </el-table-column>
            <el-table-column label="气体名称" prop="gasName" width="150" align="center">
              <template #default="{ row }">
                <el-input v-if="[0].includes(form.ticketStatus)" v-model="row.gasName" placeholder="气体名称" size="small" />
                <span v-else>{{ row.gasName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="合理标准" prop="eligibility" min-width="200" align="center">
              <template #default="{ row }">
                <el-input v-if="[0].includes(form.ticketStatus)" v-model="row.eligibility" placeholder="气体上限-下限" size="small" />
                <span v-else>{{ row.eligibility }}</span>
              </template>
            </el-table-column>
            <el-table-column label="气体CAS号" prop="gasCash" width="150" align="center">
              <template #default="{ row }">
                <el-input v-if="[0].includes(form.ticketStatus)" v-model="row.gasCash" placeholder="CAS号" size="small" />
                <span v-else>{{ row.gasCash }}</span>
              </template>
            </el-table-column>
            <el-table-column label="气体类型" prop="gasType" width="90" align="center">
              <template #default="{ row }">
                <el-select v-if="[0].includes(form.ticketStatus)" v-model="row.gasType" placeholder="类型" size="small">
                  <el-option v-for="dict in tikt_tikt_gas_analysis_gas_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
                </el-select>
                <dict-tag v-else :options="tikt_tikt_gas_analysis_gas_type" :value="row.gasType" />
              </template>
            </el-table-column>
            <el-table-column label="采样时间" prop="sampTime" min-width="200" align="center">
              <template #default="{ row }">
                <el-date-picker
                  v-if="[0].includes(form.ticketStatus)"
                  v-model="row.sampTime"
                  type="datetime"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  placeholder="选择时间"
                  size="small"
                  style="width: 100%"
                />
                <span v-else>{{ row.sampTime }}</span>
              </template>
            </el-table-column>
            <el-table-column label="采集数值" prop="value" width="150" align="center">
              <template #default="{ row }">
                <el-input v-if="[0].includes(form.ticketStatus)" v-model="row.value" placeholder="数值" size="small" style="width: 100%" />
                <span v-else>{{ row.value }}</span>
              </template>
            </el-table-column>
            <el-table-column label="单位" prop="unit" width="120" align="center">
              <template #default="{ row }">
                <el-select v-if="[0].includes(form.ticketStatus)" v-model="row.unit" placeholder="单位" size="small">
                  <el-option v-for="dict in tikt_tikt_gas_analysis_unit" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)" />
                </el-select>
                <dict-tag v-else :options="tikt_tikt_gas_analysis_unit" :value="row.unit" />
              </template>
            </el-table-column>
            <el-table-column label="分析结果" prop="analyticResult" width="100" align="center">
              <template #default="{ row }">
                <el-select v-if="[0].includes(form.ticketStatus)" v-model="row.analyticResult" placeholder="结果" size="small">
                  <el-option
                    v-for="dict in tikt_tikt_gas_analysis_analytic_result"
                    :key="dict.value"
                    :label="dict.label"
                    :value="parseInt(dict.value)"
                  />
                </el-select>
                <dict-tag v-else :options="tikt_tikt_gas_analysis_analytic_result" :value="row.analyticResult" />
              </template>
            </el-table-column>
            <el-table-column label="分析人" prop="assayer" min-width="200" align="center">
              <template #default="{ row, $index }">
                <el-select
                  v-if="[0].includes(form.ticketStatus)"
                  v-model="row.assayer"
                  placeholder="选择分析人"
                  filterable
                  size="small"
                  class="w-full"
                  @change="handleSampleRecordAssayerChange(row)"
                >
                  <el-option v-for="item in personOptions" :key="item.id" :label="item.name" :value="item.name" />
                </el-select>
                <span v-else>{{ row.assayer || '-' }}</span>
              </template>
            </el-table-column>
            <el-table-column label="签名图片" min-width="200" align="center">
              <template #default="{ row }">
                <Signature v-if="[0].includes(form.ticketStatus)" v-model="row.sign" title="分析人签名" box-width="135px" box-height="55px" />
                <el-image
                  v-else-if="row.sign"
                  :src="row.sign"
                  fit="contain"
                  style="width: 36px; height: 20px; border: 1px solid var(--el-border-color-lighter)"
                  :preview-src-list="[row.sign]"
                  preview-teleported
                />
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column v-if="[0].includes(form.ticketStatus)" label="操作" width="60" fixed="right" align="center">
              <template #default="{ $index }">
                <el-popconfirm title="确定删除该行？" @confirm="handleSampleRecordDelete($index)">
                  <template #reference>
                    <el-button type="danger" link size="small">删除</el-button>
                  </template>
                </el-popconfirm>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <!-- Tab5: 受限空间器具记录 -->
        <el-tab-pane label="受限空间器具记录" v-if="[0, 1, 3, 4, 5].includes(form.ticketStatus)" name="equipmentRecord">
          <div class="flex justify-right mb-6">
            <el-button :loading="buttonLoading" type="primary" @click="submitFormEquipmentRecord">确 定</el-button>
            <el-button type="primary" plain icon="Plus" @click="handleEquipmentRecordAdd">添加行</el-button>
          </div>
          <el-table :data="equipmentRecordTable" border stripe size="small" :header-cell-style="{ background: '#f5f7fa' }">
            <el-table-column label="序号" type="index" width="55" align="center" />
            <el-table-column label="工器具进入时间" prop="enterTime" min-width="200" align="center">
              <template #default="{ row }">
                <el-date-picker
                  v-model="row.enterTime"
                  type="datetime"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  placeholder="请选择进入时间"
                  size="small"
                />
              </template>
            </el-table-column>
            <el-table-column label="工器具出来时间" prop="outTime" min-width="200" align="center">
              <template #default="{ row }">
                <el-date-picker v-model="row.outTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择出来时间" size="small" />
              </template>
            </el-table-column>
            <el-table-column label="工器具名称" prop="toolsName" min-width="150" align="center">
              <template #default="{ row }">
                <el-input v-model="row.toolsName" placeholder="请输入名称" size="small" />
              </template>
            </el-table-column>
            <el-table-column label="工器具数量" prop="number" width="120" align="center">
              <template #default="{ row }">
                <el-input-number
                  v-model="row.number"
                  style="width: 100%"
                  placeholder="数量"
                  size="small"
                  align="left"
                  :controls="false"
                  :precision="0"
                />
              </template>
            </el-table-column>
            <el-table-column label="确认人签字" prop="confirmerSign" min-width="200" align="center">
              <template #default="{ row }">
                <Signature v-model="row.confirmerSign" title="确认人签字" box-width="135px" box-height="55px" />
              </template>
            </el-table-column>
            <el-table-column label="操作" width="60" fixed="right" align="center">
              <template #default="{ $index }">
                <el-popconfirm title="确定删除该行？" @confirm="handleEquipmentRecordDelete($index)">
                  <template #reference>
                    <el-button type="danger" link size="small">删除</el-button>
                  </template>
                </el-popconfirm>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>
<script setup name="TitkSpaceDetail" lang="ts">
import { getTitkSpace, addTitkSpace, updateTitkSpace } from '@/api/tikt/titkSpace';
import { TitkSpaceForm } from '@/api/tikt/titkSpace/types';
import { batchAddTiktGasAnalysis, listTiktGasAnalysis } from '@/api/tikt/tiktGasAnalysis';
import { batchAddTiktSafeMeasure, listTiktSafeMeasure } from '@/api/tikt/tiktSafeMeasure';
import { listTiktApprovalRecord, batchAddTiktApprovalRecord } from '@/api/tikt/tiktApprovalRecord';
import { listTiktSpaceEquipmentRecord, batchAddTiktSpaceEquipmentRecord } from '@/api/tikt/tiktSpaceEquipmentRecord';
import { useRoute } from 'vue-router';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { listAllPerson } from '@/api/base/person';
import Signature from '@/components/Signature/index.vue';
import { PersonVO } from '@/api/base/person/types';
import { listAllUnits } from '@/api/third/units';
import { UnitsVO } from '@/api/third/units/types';
import { listAllUnitsPerson } from '@/api/third/unitsPerson';
import { UnitsPersonVO } from '@/api/third/unitsPerson/types';
import { listAllTiktJob } from '@/api/tikt/tiktJob';
import { TiktJobVO } from '@/api/tikt/tiktJob/types';
/** 路由实例 */
const route = useRoute();
/** 当前组件实例代理（用于调用全局方法） */
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
/** 字典数据 */
const {
  tikt_tike_job_fhyp,
  tikt_tike_job_risk_result,
  bus_yes_no,
  tikt_titk_confined_space_safety_measures,
  tikt_tikt_gas_analysis_analysis_site,
  tikt_tikt_gas_analysis_gas_type,
  tikt_tikt_gas_analysis_analytic_result,
  tikt_tikt_gas_analysis_unit,
  tikt_titk_confined_space_node_name
} = toRefs<any>(
  proxy?.useDict(
    'tikt_tike_job_fhyp',
    'tikt_tike_job_risk_result',
    'bus_yes_no',
    'tikt_titk_confined_space_safety_measures',
    'tikt_tikt_gas_analysis_analysis_site',
    'tikt_tikt_gas_analysis_gas_type',
    'tikt_tikt_gas_analysis_analytic_result',
    'tikt_tikt_gas_analysis_unit',
    'tikt_titk_confined_space_node_name'
  )
);
/** 页面标题 */
const title = ref('受限空间安全作业票详情');
/** 当前激活的 Tab */
const activeTab = ref('ticketInfo');
/** 加载状态 */
const loading = ref(false);
/** 是否编辑模式 */
const isEdit = ref(false);
/** 提交按钮加载状态 */
const buttonLoading = ref(false);
/** 当前记录 ID */
const id = ref<string | number>('');
/** 表单引用 */
const titkSpaceFormRef = ref<ElFormInstance>();
/**
 * 安全措施表格行接口
 * - safeMeasureCode: 安全措施编码
 * - safeMeasureContent: 安全措施内容
 * - isInvolve: 是否涉及
 * - confirmer: 确认人数组
 * - confirmerSign: 签名图片数组
 */
interface SafetyMeasureRow {
  safeMeasureCode: string;
  safeMeasureContent: string;
  isInvolve: number | undefined;
  confirmer: string[];
  confirmerSign: string[];
}
/** 安全措施表格数据 */
const safetyMeasuresTable = ref<SafetyMeasureRow[]>([]);
/**
 * 取样记录（气体分析）表格行接口
 * - id: 记录ID
 * - ticketType: 票据类型
 * - ticketId: 票据ID
 * - analysisSite: 采样分析部位
 * - sampPosition: 采样地点
 * - gasName: 气体名称
 * - eligibility: 合理标准
 * - gasCash: 气体CAS号
 * - gasType: 气体类型
 * - sampTime: 采样时间
 * - analyticResult: 分析结果
 * - assayer: 分析人
 * - sign: 签名图片
 * - value: 采集数值
 * - unit: 单位
 */
interface SampleRecordRow {
  id?: number;
  ticketType: number | undefined;
  ticketId: number | undefined;
  analysisSite: number | undefined;
  sampPosition: string;
  gasName: string;
  eligibility: string;
  gasCash: string;
  gasType: number | undefined;
  sampTime: string;
  analyticResult: number | undefined;
  assayer: string | undefined;
  sign: string;
  value: string | number;
  unit: number | undefined;
}
/** 取样记录（气体分析）表格数据 */
const sampleRecordTable = ref<SampleRecordRow[]>([]);
/**
 * 受限空间器具记录表格行接口
 * - id: 记录ID
 * - ticketid: 关联票据ID
 * - enterTime: 工器具进入时间
 * - outTime: 工器具出来时间
 * - toolsName: 工器具名称
 * - number: 工器具数量
 * - confirmerSign: 确认人签字
 */
interface EquipmentRecordRow {
  id?: number;
  ticketid?: number | string;
  enterTime: string;
  outTime: string;
  toolsName: string;
  number: string | number;
  confirmerSign: string;
}
/** 受限空间器具记录表格数据 */
const equipmentRecordTable = ref<EquipmentRecordRow[]>([]);
/**
 * 节点信息（审批）表格行接口
 * - nodeNo: 节点编码
 * - nodeName: 审核节点名称
 * - reviewer: 确认人数组
 * - reviewSign: 签名图片数组
 * - opinion: 处理意见
 * - reviewSignTime: 签字时间
 */
interface NodeInfoRow {
  nodeNo?: string;
  nodeName: string;
  reviewer: string[];
  reviewSign: string[];
  opinion: string;
  reviewSignTime: string;
}
/** 节点信息（审批）表格数据 */
const nodeInfoTable = ref<NodeInfoRow[]>([]);
/** 部门树选项（全部） */
const deptOptions = ref<DeptTreeVO[]>([]);
/** 部门树选项（仅启用） */
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
/** 人员选项 */
const personOptions = ref<PersonVO[]>([]);
/** 承包商选项 */
const contractorOptions = ref<UnitsVO[]>([]);
/** 承包商人员选项 */
const contractorPersonOptions = ref<UnitsPersonVO[]>([]);
/** 作业活动选项 */
const jobOptions = ref<TiktJobVO[]>([]);
/** 是否正在加载详情（防止 watch 误清空回显数据） */
const isDetailLoading = ref(false);
/**
 * 施工人员信息表格数据
 * 列：name(人员名称)、idCard(身份证)、certiName(证件名称)、certiNum(证件号)
 */
interface WorkerTableRow {
  name: string;
  idCard: string;
  certiName: string;
  certiNum: string;
}
const workerTableData = ref<WorkerTableRow[]>([]);
/** 表单初始值 */
const initFormData: TitkSpaceForm = {
  id: undefined,
  jobId: undefined,
  ticketNo: undefined,
  applicantDeptId: undefined,
  applicantPersonId: undefined,
  applicantDate: undefined,
  workLocation: undefined,
  workContent: undefined,
  issueTime: undefined,
  startTime: undefined,
  endTime: undefined,
  riskResult: undefined,
  fhyp: undefined,
  videoCode: undefined,
  geo: undefined,
  supervisorId: undefined,
  supervisorCertificate: undefined,
  workCharge: undefined,
  workChargeCertificate: undefined,
  workChargeTel: undefined,
  isContractorWork: undefined,
  workDepartmentId: undefined,
  workDepartment: undefined,
  workCreditCode: undefined,
  workerIds: undefined,
  workerName: undefined,
  otherTicketNos: undefined,
  ticketStatus: undefined,
  isChanged: undefined,
  changedCause: undefined,
  isCancelled: undefined,
  cancelledCause: undefined,
  spaceName: undefined,
  mediumName: undefined,
  safeDisclosure: undefined,
  receivePerson: undefined,
  measureEditor: undefined,
  acceptPerson: undefined,
  acceptPersonSign: undefined,
  acceptOpinion: undefined,
  acceptTime: undefined
};
const form = ref<TitkSpaceForm>({ ...initFormData });
const rules = reactive({
  applicantDeptId: [{ required: true, message: '申请部门不能为空', trigger: 'change' }],
  applicantPersonId: [{ required: true, message: '申请人不能为空', trigger: 'change' }],
  applicantDate: [{ required: true, message: '申请日期不能为空', trigger: 'blur' }],
  workLocation: [{ required: true, message: '作业地点不能为空', trigger: 'blur' }],
  workContent: [{ required: true, message: '作业内容不能为空', trigger: 'blur' }],
  issueTime: [{ required: true, message: '签发时间不能为空', trigger: 'blur' }],
  startTime: [{ required: true, message: '作业开始时间不能为空', trigger: 'blur' }],
  endTime: [{ required: true, message: '作业结束时间不能为空', trigger: 'blur' }],
  riskResult: [{ required: true, message: '风险辨识结果不能为空', trigger: 'change' }],
  fhyp: [{ required: true, message: '防护用品不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'blur' }],
  supervisorId: [{ required: true, message: '监护人不能为空', trigger: 'change' }],
  supervisorCertificate: [{ required: true, message: '监护人证书编号不能为空', trigger: 'blur' }],
  workCharge: [{ required: true, message: '作业负责人不能为空', trigger: 'blur' }],
  workChargeCertificate: [{ required: true, message: '作业负责人证书编号不能为空', trigger: 'blur' }],
  workChargeTel: [
    { required: true, message: '负责人联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  isContractorWork: [{ required: true, message: '是否承包商作业不能为空', trigger: 'change' }],
  workDepartmentId: [{ required: true, message: '施工单位不能为空', trigger: 'change' }],
  workDepartment: [{ required: true, message: '施工单位名称不能为空', trigger: 'blur' }],
  workerIds: [{ required: true, message: '施工人员不能为空', trigger: 'change' }],
  isChanged: [{ required: true, message: '是否变更过不能为空', trigger: 'change' }],
  isCancelled: [{ required: true, message: '是否取消不能为空', trigger: 'change' }],
  spaceName: [{ required: true, message: '受限空间名称不能为空', trigger: 'blur' }],
  mediumName: [{ required: true, message: '受限空间内原有介质名称不能为空', trigger: 'blur' }]
});
/**
 * 根据字典初始化安全措施表格
 * 每行：value(字典值), label(措施内容), involved(是否涉及), confirmers(确认人数组), confirmerSign(签名图片数组)
 */
const initSafetyMeasuresTable = () => {
  const dict = tikt_titk_confined_space_safety_measures.value;
  if (!dict || !dict.length) {
    safetyMeasuresTable.value = [];
    return;
  }
  safetyMeasuresTable.value = dict.map((item: any) => ({
    safeMeasureCode: item.value,
    safeMeasureContent: item.label,
    isInvolve: undefined,
    confirmer: [],
    confirmerSign: []
  }));
};
/**
 * 根据字典初始化节点信息（审批）表格
 * 每行：nodeName(节点名称), reviewer, reviewSign, opinion, reviewSignTime
 */
const initNodeInfoTable = () => {
  const dict = tikt_titk_confined_space_node_name.value;
  if (!dict || !dict.length) {
    nodeInfoTable.value = [];
    return;
  }
  nodeInfoTable.value = dict.map((item: any) => ({
    nodeNo: item.value,
    nodeName: item.label,
    reviewer: [],
    reviewSign: [],
    opinion: '',
    reviewSignTime: ''
  }));
};
/** 节点信息：确认人切换，同步签名数量 */
const handleNodeInfoReviewerChange = (row: NodeInfoRow) => {
  if (Array.isArray(row.reviewer)) {
    while (row.reviewSign.length < row.reviewer.length) {
      row.reviewSign.push('');
    }
    row.reviewSign.length = row.reviewer.length;
  } else {
    row.reviewSign = [];
  }
};
/** 安全措施确认人切换：签名数量与确认人数量一致；第一行选人时同步填充后续行 */
const handleSafetyMeasureConfirmersChange = (row: SafetyMeasureRow, rowIndex: number) => {
  if (Array.isArray(row.confirmer)) {
    while (row.confirmerSign.length < row.confirmer.length) {
      row.confirmerSign.push('');
    }
    row.confirmerSign.length = row.confirmer.length;
  } else {
    row.confirmerSign = [];
  }
  // 第一行选人时，把后面所有行默认填充上第一行的确认人
  if (rowIndex === 0 && Array.isArray(row.confirmer) && row.confirmer.length > 0) {
    safetyMeasuresTable.value.forEach((r, i) => {
      if (i > 0) {
        r.confirmer = [...row.confirmer];
        r.confirmerSign = new Array(row.confirmer.length).fill('');
      }
    });
  }
};
/** 格式化确认人名称（只读态显示） */
const formatConfirmersNames = (confirmer?: string[]) => {
  if (!confirmer || !confirmer.length) return '-';
  return confirmer
    .map((name) => personOptions.value.find((p) => String(p.name) === name)?.name)
    .filter(Boolean)
    .join('、');
};
/** 查询部门下拉树结构 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/** 查询人员选项列表 */
const getPersonOptions = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
};
/** 查询承包商选项列表 */
const getContractorOptions = async () => {
  const res = await listAllUnits();
  contractorOptions.value = res.data || [];
};
/** 查询作业活动选项列表 */
const getJobOptions = async () => {
  const res = await listAllTiktJob();
  jobOptions.value = res.data || [];
};
/** 查询承包商人员选项列表 */
const getContractorPersonOptions = async (unitsId?: string | number) => {
  if (unitsId) {
    const res = await listAllUnitsPerson({ thirdUnitsId: unitsId } as any);
    contractorPersonOptions.value = res.data || [];
  } else {
    contractorPersonOptions.value = [];
  }
};
/** 承包商切换时，清空关联字段并重新加载人员 */
const handleContractorChange = (val: string | number) => {
  form.value.workerIds = undefined;
  form.value.workerName = undefined;
  form.value.workCreditCode = undefined;
  form.value.workDepartment = undefined;
  // 自动填充施工单位名称和信用代码
  if (val) {
    const selected = contractorOptions.value.find((c) => c.id === val);
    if (selected) {
      form.value.workDepartment = selected.unitName;
      if ('reportUnitCreditIdentifier' in selected) {
        form.value.workCreditCode = (selected as any).reportUnitCreditIdentifier;
      }
    }
  }
  getContractorPersonOptions(val);
};
/** 承包商施工人员切换时，生成施工人员信息表格 */
const handleContractorWorkerChange = (val: (string | number)[]) => {
  if (!val || !val.length) {
    workerTableData.value = [];
    form.value.workerName = undefined;
    return;
  }
  const rows: WorkerTableRow[] = val
    .map((id) => contractorPersonOptions.value.find((p) => String(p.id) === String(id)))
    .filter(Boolean)
    .map((p: any) => ({
      name: p.personName || '',
      idCard: String(p.idCode || ''),
      certiName: '',
      certiNum: ''
    }));
  workerTableData.value = rows;
};
/** 企业施工人员切换时，生成施工人员信息表格 */
const handleWorkerChange = (val: (string | number)[]) => {
  if (!val || !val.length) {
    workerTableData.value = [];
    form.value.workerName = undefined;
    return;
  }
  const rows: WorkerTableRow[] = val
    .map((id) => personOptions.value.find((p) => String(p.id) === String(id)))
    .filter(Boolean)
    .map((p: any) => ({
      name: p.name || '',
      idCard: String(p.idCard || ''),
      certiName: p.securityCertiName || '',
      certiNum: p.securityCertiNum || ''
    }));
  workerTableData.value = rows;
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
/** 递归在部门树中按 id 查找节点（兼容 string/number 类型） */
const findDeptById = (deptList: DeptTreeVO[], targetId: any): DeptTreeVO | null => {
  for (const dept of deptList) {
    if (String(dept.id) === String(targetId) || Number(dept.id) === Number(targetId)) {
      return dept;
    }
    if (dept.children?.length) {
      const found = findDeptById(dept.children, targetId);
      if (found) return found;
    }
  }
  return null;
};
/** 查询详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  isDetailLoading.value = true;
  try {
    const res = await getTitkSpace(idValue);
    const data: any = { ...res.data };
    // ====== 字典多选字段：保持字符串数组 ======
    const dictFields = ['riskResult', 'fhyp'];
    dictFields.forEach((key) => {
      if (typeof data[key] === 'string' && data[key]) {
        data[key] = data[key].split(',');
      }
    });
    // ====== 施工人员：逗号分隔 → string 数组 ======
    if (typeof data.workerIds === 'string' && data.workerIds) {
      data.workerIds = data.workerIds
        .split(',')
        .map((id: string) => id.trim())
        .filter(Boolean);
    }
    // ====== 根据 isContractorWork 分模式处理回显 ======
    if (data.isContractorWork === 1) {
      // --- 承包商模式 ---
      if (data.workDepartmentId !== undefined && data.workDepartmentId !== null && contractorOptions.value.length > 0) {
        const matched = contractorOptions.value.find((c) => String(c.id) === String(data.workDepartmentId));
        if (matched) {
          data.workDepartmentId = matched.id;
        }
      }
      // 先加载承包商人员列表
      if (data.workDepartmentId) {
        await getContractorPersonOptions(data.workDepartmentId);
      }
      // 确保 workerIds 全部为 string 类型，与 option value 一致
      if (Array.isArray(data.workerIds)) {
        data.workerIds = data.workerIds.map(String);
      }
    } else {
      // --- 非承包商（企业内部）模式 ---
      if (data.workDepartmentId !== undefined && data.workDepartmentId !== null && enabledDeptOptions.value.length > 0) {
        const matched = findDeptById(enabledDeptOptions.value, data.workDepartmentId);
        if (matched) {
          data.workDepartmentId = matched.id;
        }
      }
      // 确保 workerIds 全部为 string 类型
      if (Array.isArray(data.workerIds)) {
        data.workerIds = data.workerIds.map(String);
      }
    }
    // ====== 回显：将 workerName 反序列化为施工人员信息表格 ======
    if (typeof data.workerName === 'string' && data.workerName) {
      workerTableData.value = data.workerName
        .split(',')
        .filter(Boolean)
        .map((line: string) => {
          const cols = line.split('、');
          return {
            name: cols[0] || '',
            idCard: cols[1] || '',
            certiName: cols[2] || '',
            certiNum: cols[3] || ''
          };
        });
    } else {
      workerTableData.value = [];
    }
    Object.assign(form.value, data);
    await nextTick();
    // 非新增模式：加载检查记录（安全措施）和取样记录（气体分析）
    await loadSafetyMeasuresData(form.value.id as string | number);
    await loadSampleRecordData(form.value.id as string | number);
    await loadNodeInfoData(form.value.id as string | number);
    await loadEquipmentRecordData(form.value.id as string | number);
  } finally {
    loading.value = false;
    isDetailLoading.value = false;
  }
};
/** 加载安全措施表格数据 */
const loadSafetyMeasuresData = async (ticketId: string | number) => {
  try {
    const res = await listTiktSafeMeasure({ ticketId } as any);
    if (res.rows?.length) {
      safetyMeasuresTable.value = res.rows.map((item: any) => ({
        safeMeasureCode: item.safeMeasureCode,
        safeMeasureContent: item.safeMeasureContent || '',
        isInvolve: item.isInvolve,
        confirmer: typeof item.confirmer === 'string' ? item.confirmer.split(',').filter(Boolean) : [],
        confirmerSign: typeof item.confirmerSign === 'string' ? item.confirmerSign.split('&&').filter(Boolean) : []
      }));
    }
  } catch (e) {
    console.error('加载安全措施数据失败', e);
  }
};
/** 加载取样记录（气体分析）表格数据 */
const loadSampleRecordData = async (ticketId: string | number) => {
  try {
    const res = await listTiktGasAnalysis({ ticketId } as any);
    if (res.rows?.length) {
      sampleRecordTable.value = res.rows.map((item: any) => ({
        id: item.id,
        ticketType: item.ticketType,
        ticketId: item.ticketId,
        analysisSite: item.analysisSite,
        sampPosition: item.sampPosition || '',
        gasName: item.gasName || '',
        eligibility: item.eligibility || '',
        gasCash: item.gasCash || '',
        gasType: item.gasType,
        sampTime: item.sampTime || '',
        analyticResult: item.analyticResult,
        assayer: item.assayer,
        sign: item.sign || '',
        value: item.value ?? undefined,
        unit: item.unit
      }));
    }
  } catch (e) {
    console.error('加载取样记录数据失败', e);
  }
};
/** 加载节点信息（审批）表格数据 */
const loadNodeInfoData = async (ticketId: string | number) => {
  try {
    const res = await listTiktApprovalRecord({ ticketId } as any);
    if (res.rows?.length) {
      nodeInfoTable.value = res.rows.map((item: any) => ({
        nodeNo: item.nodeNo,
        nodeName: item.nodeName || '',
        reviewer: typeof item.reviewer === 'string' ? item.reviewer.split(',').filter(Boolean) : [],
        reviewSign: typeof item.reviewSign === 'string' ? item.reviewSign.split('&&').filter(Boolean) : [],
        opinion: item.opinion || '',
        reviewSignTime: item.reviewSignTime || ''
      }));
    }
  } catch (e) {
    console.error('加载节点信息数据失败', e);
  }
};
/** 取样记录：添加一行 */
const handleSampleRecordAdd = () => {
  sampleRecordTable.value.push({
    ticketType: undefined,
    ticketId: undefined,
    analysisSite: undefined,
    sampPosition: '',
    gasName: '',
    eligibility: '',
    gasCash: '',
    gasType: undefined,
    sampTime: '',
    analyticResult: undefined,
    assayer: undefined,
    sign: '',
    value: '',
    unit: undefined
  });
};
/** 取样记录：删除一行 */
const handleSampleRecordDelete = (index: number) => {
  sampleRecordTable.value.splice(index, 1);
};
/** 取样记录：分析人切换，签名同步 */
const handleSampleRecordAssayerChange = (row: SampleRecordRow) => {
  if (!row.assayer) {
    row.sign = '';
  }
};
/** 受限空间器具记录：添加一行 */
const handleEquipmentRecordAdd = () => {
  equipmentRecordTable.value.push({
    enterTime: '',
    outTime: '',
    toolsName: '',
    number: '',
    confirmerSign: ''
  });
};
/** 受限空间器具记录：删除一行 */
const handleEquipmentRecordDelete = (index: number) => {
  equipmentRecordTable.value.splice(index, 1);
};
/** 加载受限空间器具记录表格数据 */
const loadEquipmentRecordData = async (ticketId: string | number) => {
  try {
    const res = await listTiktSpaceEquipmentRecord({ ticketid: ticketId } as any);
    if (res.rows?.length) {
      equipmentRecordTable.value = res.rows.map((item: any) => ({
        id: item.id,
        ticketid: item.ticketid,
        enterTime: item.enterTime || '',
        outTime: item.outTime || '',
        toolsName: item.toolsName || '',
        number: item.number ?? '',
        confirmerSign: item.confirmerSign || ''
      }));
    }
  } catch (e) {
    console.error('加载受限空间器具记录数据失败', e);
  }
};
/** 提交受限空间器具记录 */
const submitFormEquipmentRecord = async () => {
  // 校验
  for (let i = 0; i < equipmentRecordTable.value.length; i++) {
    const row = equipmentRecordTable.value[i];
    if (!row.enterTime) {
      proxy?.$modal.msgWarning(`受限空间器具记录第 ${i + 1} 行请选择工器具进入时间`);
      return;
    }
    if (!row.outTime) {
      proxy?.$modal.msgWarning(`受限空间器具记录第 ${i + 1} 行请选择工器具出来时间`);
      return;
    }
    if (!row.toolsName) {
      proxy?.$modal.msgWarning(`受限空间器具记录第 ${i + 1} 行请输入工器具名称`);
      return;
    }
    if (row.number === '' || row.number === undefined || row.number === null) {
      proxy?.$modal.msgWarning(`受限空间器具记录第 ${i + 1} 行请输入工器具数量`);
      return;
    }
    if (!row.confirmerSign) {
      proxy?.$modal.msgWarning(`受限空间器具记录第 ${i + 1} 行请完成确认人签字`);
      return;
    }
  }
  buttonLoading.value = true;
  try {
    const data = equipmentRecordTable.value.map((row) => ({
      ...row,
      ticketid: form.value.id
    }));
    await batchAddTiktSpaceEquipmentRecord(data);
    proxy?.$modal.msgSuccess('保存成功');
    proxy?.$tab.refreshPage();
  } finally {
    buttonLoading.value = false;
  }
};
/** 检查记录：监控第一行签名，后续行相同确认人同步签名 */
watch(
  () => safetyMeasuresTable.value[0]?.confirmerSign,
  (newSigns) => {
    if (!newSigns || !newSigns.length) return;
    const firstRow = safetyMeasuresTable.value[0];
    if (!firstRow || !Array.isArray(firstRow.confirmer)) return;
    for (let i = 1; i < safetyMeasuresTable.value.length; i++) {
      const row = safetyMeasuresTable.value[i];
      if (!Array.isArray(row.confirmer)) continue;
      for (let j = 0; j < row.confirmer.length; j++) {
        const name = row.confirmer[j];
        const firstIdx = firstRow.confirmer.indexOf(name);
        if (firstIdx !== -1 && newSigns[firstIdx]) {
          row.confirmerSign[j] = newSigns[firstIdx];
        }
      }
    }
  },
  { deep: true }
);
/** 校验检查记录表格必填项 */
const validateCheckRecord = (): boolean => {
  for (let i = 0; i < safetyMeasuresTable.value.length; i++) {
    const row = safetyMeasuresTable.value[i];
    if (row.isInvolve === undefined || row.isInvolve === null) {
      proxy?.$modal.msgWarning(`检查记录第 ${i + 1} 行「${row.safeMeasureContent}」请选择是否涉及`);
      return false;
    }
    if (!Array.isArray(row.confirmer) || row.confirmer.length === 0) {
      proxy?.$modal.msgWarning(`检查记录第 ${i + 1} 行「${row.safeMeasureContent}」请选择确认人`);
      return false;
    }
    if (!Array.isArray(row.confirmerSign) || row.confirmerSign.some((s: string) => !s)) {
      proxy?.$modal.msgWarning(`检查记录第 ${i + 1} 行「${row.safeMeasureContent}」请完成所有签名`);
      return false;
    }
  }
  return true;
};
/** 校验取样记录表格必填项 */
const validateSampleRecord = (): boolean => {
  for (let i = 0; i < sampleRecordTable.value.length; i++) {
    const row = sampleRecordTable.value[i];
    if (!row.analysisSite && row.analysisSite !== 0) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择采样分析部位`);
      return false;
    }
    if (!row.sampPosition) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请输入采样地点`);
      return false;
    }
    if (!row.gasName) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请输入气体名称`);
      return false;
    }
    if (!row.eligibility) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请输入合理标准`);
      return false;
    }
    if (!row.gasCash) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请输入气体CAS号`);
      return false;
    }
    if (!row.gasType && row.gasType !== 0) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择气体类型`);
      return false;
    }
    if (!row.sampTime) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择采样时间`);
      return false;
    }
    if (row.value === '' || row.value === undefined || row.value === null) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请输入采集数值`);
      return false;
    }
    if (!row.unit && row.unit !== 0) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择单位`);
      return false;
    }
    if (!row.analyticResult && row.analyticResult !== 0) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择分析结果`);
      return false;
    }
    if (!row.assayer) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请选择分析人`);
      return false;
    }
    if (!row.sign) {
      proxy?.$modal.msgWarning(`取样记录第 ${i + 1} 行请完成分析人签名`);
      return false;
    }
  }
  return true;
};
/** 提交节点信息（审批）表格 */
const submitFormNodeInfo = async () => {
  for (let i = 0; i < nodeInfoTable.value.length; i++) {
    const row = nodeInfoTable.value[i];
    if (!Array.isArray(row.reviewer) || row.reviewer.length === 0) {
      proxy?.$modal.msgWarning(`第 ${i + 1} 行「${row.nodeName}」请选择确认人`);
      return;
    }
    if (!Array.isArray(row.reviewSign) || row.reviewSign.some((s: string) => !s)) {
      proxy?.$modal.msgWarning(`第 ${i + 1} 行「${row.nodeName}」请完成所有签字`);
      return;
    }
    if (!row.opinion) {
      proxy?.$modal.msgWarning(`第 ${i + 1} 行「${row.nodeName}」请输入处理意见`);
      return;
    }
    if (!row.reviewSignTime) {
      proxy?.$modal.msgWarning(`第 ${i + 1} 行「${row.nodeName}」请输入签字时间`);
      return;
    }
  }
  buttonLoading.value = true;
  try {
    const nodeList: any[] = nodeInfoTable.value.map((row) => ({
      nodeNo: row.nodeNo,
      nodeName: row.nodeName,
      reviewer: Array.isArray(row.reviewer) ? row.reviewer.join(',') : '',
      reviewSign: Array.isArray(row.reviewSign) ? row.reviewSign.join('&&') : '',
      opinion: row.opinion,
      reviewSignTime: row.reviewSignTime,
      ticketId: form.value.id,
      ticketType: 2
    }));
    await batchAddTiktApprovalRecord(nodeList);
    proxy?.$modal.msgSuccess('保存成功');
    proxy?.$tab.refreshPage();
  } finally {
    buttonLoading.value = false;
  }
};
/** 统一提交：检查记录 + 取样记录同时提交 */
const submitFormCheckAndSample = async () => {
  if (!validateCheckRecord()) return;
  if (!validateSampleRecord()) return;
  buttonLoading.value = true;
  try {
    const checkRecordList: any[] = [];
    for (const row of safetyMeasuresTable.value) {
      checkRecordList.push({
        safeMeasureCode: parseInt(row.safeMeasureCode),
        safeMeasureContent: row.safeMeasureContent,
        isInvolve: row.isInvolve,
        confirmer: Array.isArray(row.confirmer) ? row.confirmer.join(',') : '',
        confirmerSign: Array.isArray(row.confirmerSign) ? row.confirmerSign.join('&&') : '',
        ticketId: form.value.id,
        ticketType: 2
      });
    }
    const sampleData = sampleRecordTable.value.map((row) => ({
      ...row,
      ticketId: form.value.id,
      ticketType: 2
    }));
    await batchAddTiktSafeMeasure(checkRecordList);
    if (sampleData.length) {
      await batchAddTiktGasAnalysis(sampleData);
    }
    proxy?.$modal.msgSuccess('保存成功');
    proxy?.$tab.refreshPage();
  } finally {
    buttonLoading.value = false;
  }
};
/** 提交取样记录 - 别名 */
const submitFormSampleRecord = submitFormCheckAndSample;
/** 提交检查记录 - 别名 */
const submitFormCheckRecord = submitFormCheckAndSample;
/** 提交按钮 */
const submitForm = () => {
  titkSpaceFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const submitData = { ...form.value };
        submitData.ticketStatus = 0;
        const arrayFields = ['riskResult', 'fhyp', 'workerIds'];
        arrayFields.forEach((key) => {
          if (Array.isArray((submitData as any)[key])) {
            (submitData as any)[key] = ((submitData as any)[key] as any[]).join(',');
          }
        });
        if (workerTableData.value.length) {
          submitData.workerName = workerTableData.value
            .map((row) => [row.name, row.idCard, row.certiName, row.certiNum].filter(Boolean).join('、'))
            .filter(Boolean)
            .join(',');
        } else {
          submitData.workerName = undefined;
        }
        if (form.value.id) {
          await updateTitkSpace(submitData);
        } else {
          await addTitkSpace(submitData);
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
  const obj = { path: '/tikt/titkSpace' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 是否承包商作业切换时，清空关联字段（详情加载期间不触发） */
watch(
  () => form.value.isContractorWork,
  () => {
    if (isDetailLoading.value) return;
    form.value.workDepartmentId = undefined;
    form.value.workerIds = undefined;
    form.value.workerName = undefined;
    form.value.workCreditCode = undefined;
    form.value.workDepartment = undefined;
    contractorPersonOptions.value = [];
  }
);
onMounted(async () => {
  await Promise.all([getDeptTree(), getPersonOptions(), getContractorOptions(), getJobOptions()]);
  initSafetyMeasuresTable();
  initNodeInfoTable();
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '查看受限空间安全作业票详情';
    isEdit.value = false;
    getDetail(routeId);
  } else {
    title.value = '添加受限空间安全作业票';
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
.tab-placeholder {
  padding: 40px 0;
}
</style>