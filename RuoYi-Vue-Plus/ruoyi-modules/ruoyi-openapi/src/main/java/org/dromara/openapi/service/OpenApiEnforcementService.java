package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.EnforcementCase;
import org.dromara.mapper.EnforcementCaseMapper;
import org.dromara.openapi.convert.EnforcementCaseSyncMapper;
import org.dromara.openapi.domain.dto.EnforcementCaseSyncDto;

import org.dromara.domain.EnforcementPersonnel;
import org.dromara.mapper.EnforcementPersonnelMapper;
import org.dromara.openapi.convert.EnforcementPersonnelSyncMapper;
import org.dromara.openapi.domain.dto.EnforcementPersonnelSyncDto;

import org.dromara.domain.EnforcementPlan;
import org.dromara.mapper.EnforcementPlanMapper;
import org.dromara.openapi.convert.EnforcementPlanSyncMapper;
import org.dromara.openapi.domain.dto.EnforcementPlanSyncDto;

import org.dromara.domain.EnforcementRecord;
import org.dromara.mapper.EnforcementRecordMapper;
import org.dromara.openapi.convert.EnforcementRecordSyncMapper;
import org.dromara.openapi.domain.dto.EnforcementRecordSyncDto;

import org.dromara.domain.EnforcementTrouble;
import org.dromara.mapper.EnforcementTroubleMapper;
import org.dromara.openapi.convert.EnforcementTroubleSyncMapper;
import org.dromara.openapi.domain.dto.EnforcementTroubleSyncDto;

import org.dromara.openapi.utils.OpenApiOssUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class OpenApiEnforcementService {

    private final EnforcementCaseMapper enforcementCaseMapper;
    private final EnforcementCaseSyncMapper enforcementCaseSyncMapper;

    private final EnforcementPersonnelMapper enforcementPersonnelMapper;
    private final EnforcementPersonnelSyncMapper enforcementPersonnelSyncMapper;

    private final EnforcementPlanMapper enforcementPlanMapper;
    private final EnforcementPlanSyncMapper enforcementPlanSyncMapper;

    private final EnforcementRecordMapper enforcementRecordMapper;
    private final EnforcementRecordSyncMapper enforcementRecordSyncMapper;

    private final EnforcementTroubleMapper enforcementTroubleMapper;
    private final EnforcementTroubleSyncMapper enforcementTroubleSyncMapper;

    /**
     * 执法案件同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEnforcementCaseBatch(String tenantId, List<EnforcementCaseSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[执法案件管理]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EnforcementCaseSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EnforcementCase> existingList = enforcementCaseMapper.selectList(
                Wrappers.<EnforcementCase>lambdaQuery()
                    .select(EnforcementCase::getId, EnforcementCase::getExternalId, EnforcementCase::getEnforceDoc)
                    .in(EnforcementCase::getExternalId, externalIds)
            );
            Map<String, EnforcementCase> existingMap = existingList.stream()
                .collect(Collectors.toMap(EnforcementCase::getExternalId, e -> e));

            org.dromara.mapper.EnforcementPlanMapper planMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EnforcementPlanMapper.class);
            List<String> extPlanIds = syncList.stream().map(dto -> dto.getEnforcementId() != null ? String.valueOf(dto.getEnforcementId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPlanIdMap = new java.util.HashMap<>();
            if (!extPlanIds.isEmpty()) {
                List<org.dromara.domain.EnforcementPlan> localPlans = planMapper.selectList(Wrappers.<org.dromara.domain.EnforcementPlan>lambdaQuery().select(org.dromara.domain.EnforcementPlan::getId, org.dromara.domain.EnforcementPlan::getExternalId).in(org.dromara.domain.EnforcementPlan::getExternalId, extPlanIds));
                localPlanIdMap = localPlans.stream().collect(Collectors.toMap(org.dromara.domain.EnforcementPlan::getExternalId, org.dromara.domain.EnforcementPlan::getId));
            }

            org.dromara.mapper.EnforcementPersonnelMapper personnelMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EnforcementPersonnelMapper.class);
            List<String> extPersonnelIds = syncList.stream().map(dto -> dto.getInspectionPersonId() != null ? String.valueOf(dto.getInspectionPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPersonnelIdMap = new java.util.HashMap<>();
            if (!extPersonnelIds.isEmpty()) {
                List<org.dromara.domain.EnforcementPersonnel> localPersonnels = personnelMapper.selectList(Wrappers.<org.dromara.domain.EnforcementPersonnel>lambdaQuery().select(org.dromara.domain.EnforcementPersonnel::getId, org.dromara.domain.EnforcementPersonnel::getExternalId).in(org.dromara.domain.EnforcementPersonnel::getExternalId, extPersonnelIds));
                localPersonnelIdMap = localPersonnels.stream().collect(Collectors.toMap(org.dromara.domain.EnforcementPersonnel::getExternalId, org.dromara.domain.EnforcementPersonnel::getId));
            }

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EnforcementCase> insertList = new ArrayList<>();
            List<EnforcementCase> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EnforcementCaseSyncDto dto : syncList) {
                EnforcementCase oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getEnforceDoc(),
                    oldData != null ? oldData.getEnforceDoc() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EnforcementCase entity = enforcementCaseSyncMapper.toEntity(dto);
                if (dto.getEnforcementId() != null) {
                    Long localPlanId = localPlanIdMap.get(String.valueOf(dto.getEnforcementId()));
                    if (localPlanId != null) entity.setEnforcementId(localPlanId);
                }
                if (dto.getInspectionPersonId() != null) {
                    Long localPersonnelId = localPersonnelIdMap.get(String.valueOf(dto.getInspectionPersonId()));
                    if (localPersonnelId != null) entity.setInspectionPersonId(localPersonnelId);
                }
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                enforcementCaseMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[执法案件管理]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[执法案件管理]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 执法人员同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEnforcementPersonnelBatch(String tenantId, List<EnforcementPersonnelSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[执法人员]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EnforcementPersonnelSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EnforcementPersonnel> existingList = enforcementPersonnelMapper.selectList(
                Wrappers.<EnforcementPersonnel>lambdaQuery()
                    .select(EnforcementPersonnel::getId, EnforcementPersonnel::getExternalId, EnforcementPersonnel::getAttachment)
                    .in(EnforcementPersonnel::getExternalId, externalIds)
            );
            Map<String, EnforcementPersonnel> existingMap = existingList.stream()
                .collect(Collectors.toMap(EnforcementPersonnel::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EnforcementPersonnel> insertList = new ArrayList<>();
            List<EnforcementPersonnel> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EnforcementPersonnelSyncDto dto : syncList) {
                EnforcementPersonnel oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getAttachment(),
                    oldData != null ? oldData.getAttachment() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EnforcementPersonnel entity = enforcementPersonnelSyncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                enforcementPersonnelMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[执法人员]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[执法人员]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 执法检查计划同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEnforcementPlanBatch(String tenantId, List<EnforcementPlanSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[执法检查计划]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EnforcementPlanSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EnforcementPlan> existingList = enforcementPlanMapper.selectList(
                Wrappers.<EnforcementPlan>lambdaQuery()
                    .select(EnforcementPlan::getId, EnforcementPlan::getExternalId, EnforcementPlan::getLawEnTaskMission)
                    .in(EnforcementPlan::getExternalId, externalIds)
            );
            Map<String, EnforcementPlan> existingMap = existingList.stream()
                .collect(Collectors.toMap(EnforcementPlan::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EnforcementPlan> insertList = new ArrayList<>();
            List<EnforcementPlan> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EnforcementPlanSyncDto dto : syncList) {
                EnforcementPlan oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getLawEnTaskMission(),
                    oldData != null ? oldData.getLawEnTaskMission() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EnforcementPlan entity = enforcementPlanSyncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                enforcementPlanMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[执法检查计划]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[执法检查计划]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 执法检查记录内容同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEnforcementRecordBatch(String tenantId, List<EnforcementRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[执法检查记录内容]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EnforcementRecordSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EnforcementRecord> existingList = enforcementRecordMapper.selectList(
                Wrappers.<EnforcementRecord>lambdaQuery()
                    .select(EnforcementRecord::getId, EnforcementRecord::getExternalId, EnforcementRecord::getSealConfiscationDecision, EnforcementRecord::getInquiryRecord, EnforcementRecord::getAdministrativeOnsitePenaltyDecision, EnforcementRecord::getEnforcePic)
                    .in(EnforcementRecord::getExternalId, externalIds)
            );
            Map<String, EnforcementRecord> existingMap = existingList.stream()
                .collect(Collectors.toMap(EnforcementRecord::getExternalId, e -> e));

            org.dromara.mapper.EnforcementPlanMapper planMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EnforcementPlanMapper.class);
            List<String> extPlanIds = syncList.stream().map(dto -> dto.getEnforcementId() != null ? String.valueOf(dto.getEnforcementId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPlanIdMap = new java.util.HashMap<>();
            if (!extPlanIds.isEmpty()) {
                List<org.dromara.domain.EnforcementPlan> localPlans = planMapper.selectList(Wrappers.<org.dromara.domain.EnforcementPlan>lambdaQuery().select(org.dromara.domain.EnforcementPlan::getId, org.dromara.domain.EnforcementPlan::getExternalId).in(org.dromara.domain.EnforcementPlan::getExternalId, extPlanIds));
                localPlanIdMap = localPlans.stream().collect(Collectors.toMap(org.dromara.domain.EnforcementPlan::getExternalId, org.dromara.domain.EnforcementPlan::getId));
            }

            org.dromara.mapper.EnforcementPersonnelMapper personnelMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EnforcementPersonnelMapper.class);
            List<String> extPersonnelIds = syncList.stream().map(dto -> dto.getLawEnforcementOfficalsId() != null ? String.valueOf(dto.getLawEnforcementOfficalsId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPersonnelIdMap = new java.util.HashMap<>();
            if (!extPersonnelIds.isEmpty()) {
                List<org.dromara.domain.EnforcementPersonnel> localPersonnels = personnelMapper.selectList(Wrappers.<org.dromara.domain.EnforcementPersonnel>lambdaQuery().select(org.dromara.domain.EnforcementPersonnel::getId, org.dromara.domain.EnforcementPersonnel::getExternalId).in(org.dromara.domain.EnforcementPersonnel::getExternalId, extPersonnelIds));
                localPersonnelIdMap = localPersonnels.stream().collect(Collectors.toMap(org.dromara.domain.EnforcementPersonnel::getExternalId, org.dromara.domain.EnforcementPersonnel::getId));
            }

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EnforcementRecord> insertList = new ArrayList<>();
            List<EnforcementRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EnforcementRecordSyncDto dto : syncList) {
                EnforcementRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getSealConfiscationDecision(),
                    oldData != null ? oldData.getSealConfiscationDecision() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getInquiryRecord(),
                    oldData != null ? oldData.getInquiryRecord() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getAdministrativeOnsitePenaltyDecision(),
                    oldData != null ? oldData.getAdministrativeOnsitePenaltyDecision() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getEnforcePic(),
                    oldData != null ? oldData.getEnforcePic() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EnforcementRecord entity = enforcementRecordSyncMapper.toEntity(dto);
                if (dto.getEnforcementId() != null) {
                    Long localPlanId = localPlanIdMap.get(String.valueOf(dto.getEnforcementId()));
                    if (localPlanId != null) entity.setEnforcementId(localPlanId);
                }
                if (dto.getLawEnforcementOfficalsId() != null) {
                    Long localPersonnelId = localPersonnelIdMap.get(String.valueOf(dto.getLawEnforcementOfficalsId()));
                    if (localPersonnelId != null) entity.setLawEnforcementOfficalsId(localPersonnelId);
                }
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                enforcementRecordMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[执法检查记录内容]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[执法检查记录内容]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 执法检查隐患同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEnforcementTroubleBatch(String tenantId, List<EnforcementTroubleSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[执法检查隐患]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EnforcementTroubleSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EnforcementTrouble> existingList = enforcementTroubleMapper.selectList(
                Wrappers.<EnforcementTrouble>lambdaQuery()
                    .select(EnforcementTrouble::getId, EnforcementTrouble::getExternalId)
                    .in(EnforcementTrouble::getExternalId, externalIds)
            );
            Map<String, EnforcementTrouble> existingMap = existingList.stream()
                .collect(Collectors.toMap(EnforcementTrouble::getExternalId, e -> e));

            org.dromara.mapper.EnforcementPlanMapper planMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EnforcementPlanMapper.class);
            List<String> extPlanIds = syncList.stream().map(dto -> dto.getEnforcementId() != null ? String.valueOf(dto.getEnforcementId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPlanIdMap = new java.util.HashMap<>();
            if (!extPlanIds.isEmpty()) {
                List<org.dromara.domain.EnforcementPlan> localPlans = planMapper.selectList(Wrappers.<org.dromara.domain.EnforcementPlan>lambdaQuery().select(org.dromara.domain.EnforcementPlan::getId, org.dromara.domain.EnforcementPlan::getExternalId).in(org.dromara.domain.EnforcementPlan::getExternalId, extPlanIds));
                localPlanIdMap = localPlans.stream().collect(Collectors.toMap(org.dromara.domain.EnforcementPlan::getExternalId, org.dromara.domain.EnforcementPlan::getId));
            }

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EnforcementTrouble> insertList = new ArrayList<>();
            List<EnforcementTrouble> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EnforcementTroubleSyncDto dto : syncList) {
                EnforcementTrouble oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EnforcementTrouble entity = enforcementTroubleSyncMapper.toEntity(dto);
                if (dto.getEnforcementId() != null) {
                    Long localPlanId = localPlanIdMap.get(String.valueOf(dto.getEnforcementId()));
                    if (localPlanId != null) entity.setEnforcementId(localPlanId);
                }
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                enforcementTroubleMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[执法检查隐患]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[执法检查隐患]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
