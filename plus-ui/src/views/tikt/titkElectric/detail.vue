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
          <el-form ref="titkElectricFormRef" :model="form" :rules="rules" label-width="230px" v-loading="loading">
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
                    :rows="3"
                    maxlength="500"
                    show-word-limit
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
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="3"
                    maxlength="500"
                    show-word-limit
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
              <!-- 临时用电信息（临时用电特有字段） -->
              <el-col :span="24">
                <div class="form-section-title">临时用电信息</div>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电源接入点" prop="powerAccessPoint">
                  <el-input v-model="form.powerAccessPoint" :disabled="!isEdit" placeholder="请输入电源接入点" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="许可用电功率" prop="permissiblePower">
                  <el-input v-model="form.permissiblePower" :disabled="!isEdit" placeholder="请输入许可用电功率" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="工作电压" prop="operatingVoltage">
                  <el-input v-model="form.operatingVoltage" :disabled="!isEdit" placeholder="请输入工作电压" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="用电设备名称" prop="deviceName">
                  <el-input v-model="form.deviceName" :disabled="!isEdit" placeholder="请输入用电设备名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="用电设备额定功率" prop="devicePower">
                  <el-input v-model="form.devicePower" :disabled="!isEdit" placeholder="请输入用电设备额定功率" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="用电人" prop="electricUser">
                  <el-input v-model="form.electricUser" :disabled="!isEdit" placeholder="请输入用电人" />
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
      </el-tabs>
    </el-card>
  </div>
</template>
<script setup name="TitkElectricDetail" lang="ts">
/** ====== API 导入 ====== */
import { getTitkElectric, addTitkElectric, updateTitkElectric } from '@/api/tikt/titkElectric';
import { TitkElectricForm } from '@/api/tikt/titkElectric/types';
/** ====== 公共 API 导入 ====== */
import { batchAddTiktGasAnalysis, listTiktGasAnalysis } from '@/api/tikt/tiktGasAnalysis';
import { batchAddTiktSafeMeasure, listTiktSafeMeasure } from '@//api/tikt/tiktSafeMeasure';
import { listTiktApprovalRecord, batchAddTiktApprovalRecord } from '@/api/tikt/tiktApprovalRecord';
/** ====== 系统/基础 API 导入 ====== */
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
/** 当前组件代理对象（用于字典调用和消息提示） */
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
/**
 * 字典数据解构
 * - tikt_tike_job_fhyp: 防护用品
 * - tikt_tike_job_risk_result: 风险辨识结果
 * - bus_yes_no: 是否（通用）
 * - tikt_titk_temp_electricity_safety_measures: 临时用电安全措施
 * - tikt_tikt_gas_analysis_*: 气体分析相关字典
 * - tikt_titk_temp_electricity_node_name: 临时用电审批节点名
 */
const {
  tikt_tike_job_fhyp,
  tikt_tike_job_risk_result,
  bus_yes_no,
  tikt_titk_temp_electricity_safety_measures,
  tikt_tikt_gas_analysis_analysis_site,
  tikt_tikt_gas_analysis_gas_type,
  tikt_tikt_gas_analysis_analytic_result,
  tikt_tikt_gas_analysis_unit,
  tikt_titk_temp_electricity_node_name
} = toRefs<any>(
  proxy?.useDict(
    'tikt_tike_job_fhyp',
    'tikt_tike_job_risk_result',
    'bus_yes_no',
    'tikt_titk_temp_electricity_safety_measures',
    'tikt_tikt_gas_analysis_analysis_site',
    'tikt_tikt_gas_analysis_gas_type',
    'tikt_tikt_gas_analysis_analytic_result',
    'tikt_tikt_gas_analysis_unit',
    'tikt_titk_temp_electricity_node_name'
  )
);
/** 页面标题 */
const title = ref('临时用电安全作业票详情');
/** 当前激活的 Tab */
const activeTab = ref('ticketInfo');
/** 页面加载状态 */
const loading = ref(false);
/** 是否编辑模式 */
const isEdit = ref(false);
/** 提交按钮加载状态 */
const buttonLoading = ref(false);
/** 当前记录 ID */
const id = ref<string | number>('');
/** 表单引用 */
const titkElectricFormRef = ref<ElFormInstance>();
/**
 * 安全措施表格数据行接口定义
 * @property safeMeasureCode - 措施编码（字典值）
 * @property safeMeasureContent - 措施内容（字典标签）
 * @property isInvolve - 是否涉及
 * @property confirmer - 确认人数组
 * @property confirmerSign - 签名图片数组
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
 * 取样记录（气体分析）表格数据行接口定义
 * @property id - 记录 ID（编辑时存在）
 * @property ticketType - 票据类型（固定为 6，代表临时用电）
 * @property ticketId - 关联的票据 ID
 * @property analysisSite - 采样分析部位（字典值）
 * @property sampPosition - 采样地点
 * @property gasName - 气体名称
 * @property eligibility - 合理标准（气体上下限）
 * @property gasCash - 气体 CAS 号
 * @property gasType - 气体类型（字典值）
 * @property sampTime - 采样时间
 * @property analyticResult - 分析结果（字典值）
 * @property assayer - 分析人姓名
 * @property sign - 分析人签名图片 URL
 * @property value - 采集数值
 * @property unit - 单位（字典值）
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
 * 节点信息（审批）表格数据行接口定义
 * @property nodeNo - 节点编码（字典值）
 * @property nodeName - 审核节点名称
 * @property reviewer - 确认人姓名数组
 * @property reviewSign - 签名图片 URL 数组
 * @property opinion - 处理意见
 * @property reviewSignTime - 签字时间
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
/** 部门树选项（仅启用状态，用于表单回显） */
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
/** 人员选项列表 */
const personOptions = ref<PersonVO[]>([]);
/** 承包商选项列表 */
const contractorOptions = ref<UnitsVO[]>([]);
/** 承包商人员选项列表 */
const contractorPersonOptions = ref<UnitsPersonVO[]>([]);
/** 作业活动选项列表 */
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
/** 施工人员信息表格数据 */
const workerTableData = ref<WorkerTableRow[]>([]);
/**
 * 表单初始值对象
 * 包含临时用电作业票的所有字段，新增模式时使用此对象重置表单
 */
const initFormData: TitkElectricForm = {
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
  /** ===== 临时用电特有字段 ===== */
  powerAccessPoint: undefined,
  permissiblePower: undefined,
  operatingVoltage: undefined,
  deviceName: undefined,
  devicePower: undefined,
  electricUser: undefined,
  /** ===== 安全交底字段 ===== */
  safeDisclosure: undefined,
  receivePerson: undefined,
  measureEditor: undefined,
  /** ===== 验收信息字段 ===== */
  acceptPerson: undefined,
  acceptPersonSign: undefined,
  acceptOpinion: undefined,
  acceptTime: undefined
};
/** 表单响应式对象 */
const form = ref<TitkElectricForm>({ ...initFormData });
/** 表单校验规则 */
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
  // 临时用电特有字段必填
  powerAccessPoint: [{ required: true, message: '电源接入点不能为空', trigger: 'blur' }],
  permissiblePower: [{ required: true, message: '许可用电功率不能为空', trigger: 'blur' }],
  operatingVoltage: [{ required: true, message: '工作电压不能为空', trigger: 'blur' }],
  deviceName: [{ required: true, message: '用电设备名称不能为空', trigger: 'blur' }],
  devicePower: [{ required: true, message: '用电设备额定功率不能为空', trigger: 'blur' }],
  electricUser: [{ required: true, message: '用电人不能为空', trigger: 'blur' }]
});
/**
 * 根据字典初始化安全措施表格
 *
 * 使用 `tikt_titk_temp_electricity_safety_measures` 字典数据生成初始行，
 * 每行包含：措施编码、措施内容、是否涉及（待选）、确认人（待选）、签名（待填）
 */
const initSafetyMeasuresTable = () => {
  const dict = tikt_titk_temp_electricity_safety_measures.value;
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
 *
 * 使用 `tikt_titk_temp_electricity_node_name` 字典数据生成初始行，
 * 每行包含：节点编码、节点名称、火种残留情况（待选）、确认人（待选）、签名（待填）、意见、时间
 */
const initNodeInfoTable = () => {
  const dict = tikt_titk_temp_electricity_node_name.value;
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
/**
 * 节点信息：确认人切换时同步签名数量
 *
 * 当确认人列表变化时，自动调整签名数组长度与确认人数量一致。
 * 新增的签名位初始化为空字符串；减少的签名位直接截断。
 *
 * @param row - 当前操作的节点信息行
 * @param rowIndex - 当前行索引（暂未使用，保留扩展）
 */
const handleNodeInfoReviewerChange = (row: NodeInfoRow) => {
  if (Array.isArray(row.reviewer)) {
    // 确保签名数组长度与确认人数量一致
    while (row.reviewSign.length < row.reviewer.length) {
      row.reviewSign.push('');
    }
    row.reviewSign.length = row.reviewer.length;
  } else {
    // 非数组则清空签名
    row.reviewSign = [];
  }
};
/**
 * 安全措施确认人切换时的处理逻辑
 *
 * 功能一：签名数量与确认人数量保持一致（增减同步）；
 * 功能二：当第一行选择确认人时，自动将后续行的确认人列表填充为与第一行相同（便于批量操作）。
 *
 * @param row - 当前操作的安全措施行
 * @param rowIndex - 当前行索引，用于判断是否为首行
 */
const handleSafetyMeasureConfirmersChange = (row: SafetyMeasureRow, rowIndex: number) => {
  if (Array.isArray(row.confirmer)) {
    // 同步签名数量与确认人数量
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
/**
 * 格式化确认人名称（只读态显示用）
 *
 * 将确认人姓名数组转换为可读的中文字符串（顿号分隔），
 * 同时通过 personOptions 匹配确保名称正确展示。无确认人时返回 `-`。
 *
 * @param confirmer - 确认人姓名字符串数组
 * @returns 格式化后的确认人名称字符串
 */
const formatConfirmersNames = (confirmer?: string[]) => {
  if (!confirmer || !confirmer.length) {
    return '-';
  }
  return confirmer
    .map((name) => personOptions.value.find((p) => String(p.name) === name)?.name)
    .filter(Boolean)
    .join('、');
};
/**
 * 查询部门下拉树结构
 *
 * 异步获取全部部门树数据并存储到 deptOptions，
 * 同时过滤出仅启用状态的部门用于表单选择器回显。
 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
/**
 * 查询人员选项列表
 *
 * 异步获取全部人员数据并赋值给 personOptions，供监护人/施工人员等下拉使用。
 */
const getPersonOptions = async () => {
  const res = await listAllPerson();
  personOptions.value = res.data || [];
};
/**
 * 查询承包商选项列表
 *
 * 异步获取全部承包商（第三方单位）数据并赋值给 contractorOptions。
 */
const getContractorOptions = async () => {
  const res = await listAllUnits();
  contractorOptions.value = res.data || [];
};
/**
 * 查询作业活动选项列表
 *
 * 异步获取全部作业活动数据并赋值给 jobOptions。
 */
const getJobOptions = async () => {
  const res = await listAllTiktJob();
  jobOptions.value = res.data || [];
};
/**
 * 根据承包商 ID 查询其下属人员列表
 *
 * @param unitsId - 承包商单位 ID，不传或 falsy 时清空人员列表
 */
const getContractorPersonOptions = async (unitsId?: string | number) => {
  if (unitsId) {
    const res = await listAllUnitsPerson({ thirdUnitsId: unitsId } as any);
    contractorPersonOptions.value = res.data || [];
  } else {
    contractorPersonOptions.value = [];
  }
};
/**
 * 承包商（施工单位）切换时的联动处理
 *
 * 执行以下操作：
 * 1. 清空关联字段：施工人员ID、施工人员名称、信用代码、施工单位名称
 * 2. 若选择了承包商，自动填充施工单位名称（unitName）和统一社会信用代码（reportUnitCreditIdentifier）
 * 3. 重新加载该承包商的人员列表
 *
 * @param val - 选中的承包商 ID
 */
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
/**
 * 承包商施工人员切换时，生成施工人员信息表格
 *
 * 根据 选中的承包商人员 ID 列表，从 contractorPersonOptions 中匹配详情，
 * 填充到 workerTableData 表格中（含姓名、身份证，证件信息留空待手动填写）。
 *
 * @param val - 选中的承包商人员 ID 字符串/数字数组
 */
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
      certiName: '', // 承包商人员暂无证件名称字段
      certiNum: '' // 承包商人员暂无证件号字段
    }));
  workerTableData.value = rows;
};
/**
 * 企业内部施工人员切换时，生成施工人员信息表格
 *
 * 根据 选中的企业人员 ID 列表，从 personOptions 中匹配详情，
 * 填充到 workerTableData 表格中（含姓名、身份证、安全证件名称/号码）。
 *
 * @param val - 选中的企业人员 ID 字符串/数字数组
 */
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
/**
 * 过滤部门树中已禁用的节点
 *
 * 递归遍历部门树，移除 disabled=true 的节点及其子树，
 * 返回仅包含启用状态的部门列表。用于表单中部门选择器的回显数据源。
 *
 * @param deptList - 待过滤的部门树数组
 * @returns 过滤后仅包含启用状态的部门数组
 */
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) {
      return false;
    }
    if (dept.children?.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/**
 * 递归在部门树中按 ID 查找节点
 *
 * 支持字符串和数字类型的 ID 比较（兼容后端返回类型不一致的情况），
 * 用于在编辑回显时将后端返回的 workDepartmentId 与前端 options 中的 ID 正确匹配。
 *
 * @param deptList - 要搜索的部门树数组
 * @param targetId - 目标部门 ID
 * @returns 匹配到的部门节点，未找到返回 null
 */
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
/**
 * 查询临时用电作业票详情并回填表单
 *
 * 主要流程：
 * 1. 设置 loading 状态防止重复请求
 * 2. 调用 getTitkElectric 获取详情数据
 * 3. 字典多选字段（riskResult/fhyp）拆分为数组
 * 4. 施工人员 ID 拆分为数组
 * 5. 根据 isContractorWork 分模式处理施工单位回显（承包商/企业内部）
 * 6. 反序列化 workerName 为施工人员信息表格
 * 7. 加载关联子表数据（安全措施/取样记录/节点信息）
 *
 * @param idValue - 要查询的记录 ID
 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  isDetailLoading.value = true;
  try {
    const res = await getTitkElectric(idValue);
    const data: any = { ...res.data };
    // ====== 字典多选字段：逗号分隔字符串 → string 数组 ======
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
    // ====== 根据 isContractorWork 分模式处理施工单位回显 ======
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
    // 加载关联子表数据
    await loadSafetyMeasuresData(form.value.id as string | number);
    await loadSampleRecordData(form.value.id as string | number);
    await loadNodeInfoData(form.value.id as string | number);
  } finally {
    loading.value = false;
    isDetailLoading.value = false;
  }
};
/**
 * 加载安全措施（检查记录）表格数据
 *
 * 根据票据 ID 查询已保存的安全措施数据，并将后端返回的数据格式
 * （confirmer/confirmerSign 为分隔符拼接的字符串）转为数组形式回显到表格。
 *
 * @param ticketId - 关联的票据 ID
 */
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
/**
 * 加载取样记录（气体分析）表格数据
 *
 * 根据票据 ID 查询已保存的气体分析数据并映射到 sampleRecordTable。
 * value 字段使用 `?? undefined` 避免 0 被错误地转成 undefined。
 *
 * @param ticketId - 关联的票据 ID
 */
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
/**
 * 加载节点信息（审批）表格数据
 *
 * 根据票据 ID 查询已保存的审批记录，将 reviewer/reviewSign 从
 * 分隔符拼接字符串转为数组形式回显。
 *
 * @param ticketId - 关联的票据 ID
 */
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
/**
 * 取样记录：添加一行空白记录
 *
 * 在 sampleRecordTable 末尾追加一个全字段为默认值的空白行，
 * 供用户手动填写新的气体分析记录。
 */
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
/**
 * 取样记录：删除指定索引行
 *
 * @param index - 要删除的行索引
 */
const handleSampleRecordDelete = (index: number) => {
  sampleRecordTable.value.splice(index, 1);
};
/**
 * 取样记录：分析人切换时的签名联动
 *
 * 当分析人被清空时，同步清除已上传的签名图片（避免签名与分析人不匹配）。
 *
 * @param row - 当前操作的取样记录行
 */
const handleSampleRecordAssayerChange = (row: SampleRecordRow) => {
  if (!row.assayer) {
    row.sign = '';
  }
};
/** ===== 签名同步逻辑：监控第一行签名，后续行相同人员自动同步 ===== */
/**
 * 检查记录：监控第一行签名，后续行相同确认人自动同步签名
 *
 * 通过 watch 监听 safetyMeasuresTable 第一行的 confirmerSign 变化，
 * 遍历后续行，按确认人姓名匹配位置后将对应签名同步过去。
 */
watch(
  () => safetyMeasuresTable.value[0]?.confirmerSign,
  (newSigns) => {
    if (!newSigns || !newSigns.length) return;
    const firstRow = safetyMeasuresTable.value[0];
    if (!firstRow || !Array.isArray(firstRow.confirmer)) return;
    // 遍历后续行
    for (let i = 1; i < safetyMeasuresTable.value.length; i++) {
      const row = safetyMeasuresTable.value[i];
      if (!Array.isArray(row.confirmer)) continue;
      // 逐个匹配确认人姓名，同步对应位置的签名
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
/**
 * 校验检查记录（安全措施）表格数据的完整性
 *
 * 逐行校验每条安全措施的「是否涉及」「确认人」「签名」三个关键字段，
 * 任一项缺失即弹出警告提示并返回 false。
 *
 * @returns 校验通过返回 true，否则返回 false
 */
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
/**
 * 校验取样记录（气体分析）表格数据的完整性
 *
 * 逐行校验每个必填字段（采样分析部位、采样地点、气体名称、合理标准、
 * CAS号、气体类型、采样时间、采集数值、单位、分析结果、分析人、签名），
 * 任一缺失即弹出警告提示并返回 false。
 *
 * @returns 校验通过返回 true，否则返回 false
 */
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
/**
 * 提交节点信息（审批）表格
 *
 * 先逐行校验必填项（火种残留情况、确认人、签名、意见、签字时间），
 * 全部通过后将表格数据组装为数组，调用批量保存接口提交，
 * 成功后提示用户并刷新页面。
 */
const submitFormNodeInfo = async () => {
  // 逐行校验节点信息必填项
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
      ticketType: 6 // 临时用电类型编码
    }));
    await batchAddTiktApprovalRecord(nodeList);
    proxy?.$modal.msgSuccess('保存成功');
    proxy?.$tab.refreshPage();
  } finally {
    buttonLoading.value = false;
  }
};
/**
 * 统一提交：检查记录 + 取样记录同时提交
 *
 * 流程：先分别校验两张表格 → 组装检查记录数据 → 组装取样记录数据 →
 * 依次调用批量保存接口 → 成功提示并刷新页面。
 */
const submitFormCheckAndSample = async () => {
  // 先校验两个表格
  if (!validateCheckRecord()) return;
  if (!validateSampleRecord()) return;
  buttonLoading.value = true;
  try {
    // 提交检查记录（安全措施）
    const checkRecordList: any[] = [];
    for (const row of safetyMeasuresTable.value) {
      checkRecordList.push({
        safeMeasureCode: parseInt(row.safeMeasureCode),
        safeMeasureContent: row.safeMeasureContent,
        isInvolve: row.isInvolve,
        confirmer: Array.isArray(row.confirmer) ? row.confirmer.join(',') : '',
        confirmerSign: Array.isArray(row.confirmerSign) ? row.confirmerSign.join('&&') : '',
        ticketId: form.value.id,
        ticketType: 6 // 临时用电类型编码
      });
    }
    // 提交取样记录（气体分析）
    const sampleData = sampleRecordTable.value.map((row) => ({
      ...row,
      ticketId: form.value.id,
      ticketType: 6 // 临时用电类型编码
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
/** 提交取样记录（气体分析表格） - 别名，统一走 submitFormCheckAndSample */
const submitFormSampleRecord = submitFormCheckAndSample;
/** 提交检查记录（安全措施表格） - 别名，统一走 submitFormCheckAndSample */
const submitFormCheckRecord = submitFormCheckAndSample;
/**
 * 提交主表单（保存/更新作业票基本信息）
 *
 * 流程：触发表单校验 → 构造提交数据 → 数组字段转逗号分隔字符串 →
 * 施工人员信息表格序列化为 workerName → 根据是否有 ID 决定调用 add 或 update →
 * 成功提示并关闭页面。
 */
const submitForm = () => {
  titkElectricFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        const submitData = { ...form.value };
        submitData.ticketStatus = 0;
        // 将所有数组类型的字段转为逗号分隔字符串
        const arrayFields = ['riskResult', 'fhyp', 'workerIds'];
        arrayFields.forEach((key) => {
          if (Array.isArray((submitData as any)[key])) {
            (submitData as any)[key] = ((submitData as any)[key] as any[]).join(',');
          }
        });
        // 将施工人员信息表格序列化为 workerName：列用顿号连接，行用逗号连接
        if (workerTableData.value.length) {
          submitData.workerName = workerTableData.value
            .map((row) => [row.name, row.idCard, row.certiName, row.certiNum].filter(Boolean).join('、'))
            .filter(Boolean)
            .join(',');
        } else {
          submitData.workerName = undefined;
        }
        // 根据是否存在 ID 决定是新增还是更新
        if (form.value.id) {
          await updateTitkElectric(submitData);
        } else {
          await addTitkElectric(submitData);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/**
 * 取消/返回按钮处理
 *
 * 关闭当前标签页并跳转到临时用电作业票列表页。
 */
const handleCancel = () => {
  const obj = { path: '/tikt/titkElectric' };
  proxy?.$tab.closeOpenPage(obj);
};
/**
 * 是否承包商作业切换时的联动监听
 *
 * 当用户修改「是否承包商作业」字段时，自动清空以下关联字段以避免数据错乱：
 * - 施工单位 ID、施工人员 ID、施工人员名称、信用代码、施工单位名称、承包商人员列表。
 * 详情加载期间（isDetailLoading=true）不执行此清理逻辑，防止回显数据被误清。
 */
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
/**
 * 组件挂载时的初始化流程
 *
 * 1. 并行加载公共下拉数据（部门树、人员、承包商、作业活动）
 * 2. 根据字典初始化安全措施表格和节点信息表格
 * 3. 判断路由参数决定是「新增」还是「查看」模式：
 *    - 非 add 时进入查看模式，加载详情数据
 *    - add 时进入编辑模式，使用空表单
 */
onMounted(async () => {
  // 并行加载公共下拉数据
  await Promise.all([getDeptTree(), getPersonOptions(), getContractorOptions(), getJobOptions()]);
  // 根据字典初始化子表
  initSafetyMeasuresTable();
  initNodeInfoTable();
  // 判断路由模式
  const routeId = route.params.id as string;
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    title.value = '查看临时用电安全作业票详情';
    isEdit.value = false;
    getDetail(routeId);
  } else {
    title.value = '添加临时用电安全作业票';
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