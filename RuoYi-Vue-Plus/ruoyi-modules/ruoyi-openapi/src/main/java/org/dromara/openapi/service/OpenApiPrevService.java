package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.PrevDangerInvestigation;
import org.dromara.mapper.PrevDangerInvestigationMapper;
import org.dromara.openapi.convert.PrevDangerInvestigationSyncMapper;
import org.dromara.openapi.domain.dto.PrevDangerInvestigationSyncDto;

import org.dromara.domain.PrevEmergencyCard;
import org.dromara.mapper.PrevEmergencyCardMapper;
import org.dromara.openapi.convert.PrevEmergencyCardSyncMapper;
import org.dromara.openapi.domain.dto.PrevEmergencyCardSyncDto;

import org.dromara.domain.PrevGovCheckRecord;
import org.dromara.mapper.PrevGovCheckRecordMapper;
import org.dromara.openapi.convert.PrevGovCheckRecordSyncMapper;
import org.dromara.openapi.domain.dto.PrevGovCheckRecordSyncDto;

import org.dromara.domain.PrevGovDangerTrouble;
import org.dromara.mapper.PrevGovDangerTroubleMapper;
import org.dromara.openapi.convert.PrevGovDangerTroubleSyncMapper;
import org.dromara.openapi.domain.dto.PrevGovDangerTroubleSyncDto;

import org.dromara.domain.PrevKnowCard;
import org.dromara.mapper.PrevKnowCardMapper;
import org.dromara.openapi.convert.PrevKnowCardSyncMapper;
import org.dromara.openapi.domain.dto.PrevKnowCardSyncDto;

import org.dromara.domain.PrevOperationEffect;
import org.dromara.mapper.PrevOperationEffectMapper;
import org.dromara.openapi.convert.PrevOperationEffectSyncMapper;
import org.dromara.openapi.domain.dto.PrevOperationEffectSyncDto;

import org.dromara.domain.PrevPromiseCard;
import org.dromara.mapper.PrevPromiseCardMapper;
import org.dromara.openapi.convert.PrevPromiseCardSyncMapper;
import org.dromara.openapi.domain.dto.PrevPromiseCardSyncDto;

import org.dromara.domain.PrevRiskDistributionMap;
import org.dromara.mapper.PrevRiskDistributionMapMapper;
import org.dromara.openapi.convert.PrevRiskDistributionMapSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskDistributionMapSyncDto;

import org.dromara.domain.PrevRiskEvent;
import org.dromara.mapper.PrevRiskEventMapper;
import org.dromara.openapi.convert.PrevRiskEventSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskEventSyncDto;

import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.mapper.PrevRiskEventMeasuresMapper;
import org.dromara.openapi.convert.PrevRiskEventMeasuresSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskEventMeasuresSyncDto;

import org.dromara.domain.PrevRiskObject;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.openapi.convert.PrevRiskObjectSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskObjectSyncDto;

import org.dromara.domain.PrevRiskTask;
import org.dromara.mapper.PrevRiskTaskMapper;
import org.dromara.openapi.convert.PrevRiskTaskSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskTaskSyncDto;

import org.dromara.domain.PrevRiskTaskRecord;
import org.dromara.mapper.PrevRiskTaskRecordMapper;
import org.dromara.openapi.convert.PrevRiskTaskRecordSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskTaskRecordSyncDto;

import org.dromara.domain.PrevRiskUnit;
import org.dromara.mapper.PrevRiskUnitMapper;
import org.dromara.openapi.convert.PrevRiskUnitSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskUnitSyncDto;

import org.dromara.domain.PrevRiskUnitStop;
import org.dromara.mapper.PrevRiskUnitStopMapper;
import org.dromara.openapi.convert.PrevRiskUnitStopSyncMapper;
import org.dromara.openapi.domain.dto.PrevRiskUnitStopSyncDto;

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
public class OpenApiPrevService {

    private final PrevDangerInvestigationMapper prevDangerInvestigationMapper;
    private final PrevDangerInvestigationSyncMapper prevDangerInvestigationSyncMapper;

    private final PrevEmergencyCardMapper prevEmergencyCardMapper;
    private final PrevEmergencyCardSyncMapper prevEmergencyCardSyncMapper;

    private final PrevGovCheckRecordMapper prevGovCheckRecordMapper;
    private final PrevGovCheckRecordSyncMapper prevGovCheckRecordSyncMapper;

    private final PrevGovDangerTroubleMapper prevGovDangerTroubleMapper;
    private final PrevGovDangerTroubleSyncMapper prevGovDangerTroubleSyncMapper;

    private final PrevKnowCardMapper prevKnowCardMapper;
    private final PrevKnowCardSyncMapper prevKnowCardSyncMapper;

    private final PrevOperationEffectMapper prevOperationEffectMapper;
    private final PrevOperationEffectSyncMapper prevOperationEffectSyncMapper;

    private final PrevPromiseCardMapper prevPromiseCardMapper;
    private final PrevPromiseCardSyncMapper prevPromiseCardSyncMapper;

    private final PrevRiskDistributionMapMapper prevRiskDistributionMapMapper;
    private final PrevRiskDistributionMapSyncMapper prevRiskDistributionMapSyncMapper;

    private final PrevRiskEventMapper prevRiskEventMapper;
    private final PrevRiskEventSyncMapper prevRiskEventSyncMapper;

    private final PrevRiskEventMeasuresMapper prevRiskEventMeasuresMapper;
    private final PrevRiskEventMeasuresSyncMapper prevRiskEventMeasuresSyncMapper;

    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final PrevRiskObjectSyncMapper prevRiskObjectSyncMapper;

    private final PrevRiskTaskMapper prevRiskTaskMapper;
    private final PrevRiskTaskSyncMapper prevRiskTaskSyncMapper;

    private final PrevRiskTaskRecordMapper prevRiskTaskRecordMapper;
    private final PrevRiskTaskRecordSyncMapper prevRiskTaskRecordSyncMapper;

    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final PrevRiskUnitSyncMapper prevRiskUnitSyncMapper;

    private final PrevRiskUnitStopMapper prevRiskUnitStopMapper;
    private final PrevRiskUnitStopSyncMapper prevRiskUnitStopSyncMapper;

    /**
     * 隐患信息数据同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevDangerInvestigationBatch(String tenantId, List<PrevDangerInvestigationSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[隐患信息数据]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PrevDangerInvestigationSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PrevDangerInvestigation> existingList = prevDangerInvestigationMapper.selectList(
                Wrappers.<PrevDangerInvestigation>lambdaQuery()
                    .select(PrevDangerInvestigation::getId, PrevDangerInvestigation::getExternalId, PrevDangerInvestigation::getDangerPic, PrevDangerInvestigation::getDangerRectPic)
                    .in(PrevDangerInvestigation::getExternalId, externalIds)
            );
            Map<String, PrevDangerInvestigation> existingMap = existingList.stream()
                .collect(Collectors.toMap(PrevDangerInvestigation::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevDangerInvestigation> insertList = new ArrayList<>();
            List<PrevDangerInvestigation> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (PrevDangerInvestigationSyncDto dto : syncList) {
                PrevDangerInvestigation oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getDangerPic(),
                    oldData != null ? oldData.getDangerPic() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getDangerRectPic(),
                    oldData != null ? oldData.getDangerRectPic() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PrevDangerInvestigation entity = prevDangerInvestigationSyncMapper.toEntity(dto);
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) entity.setDangerId(localDangerId);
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
                prevDangerInvestigationMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[隐患信息数据]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[隐患信息数据]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 应急卡同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevEmergencyCardBatch(String tenantId, List<PrevEmergencyCardSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急卡]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PrevEmergencyCardSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PrevEmergencyCard> existingList = prevEmergencyCardMapper.selectList(
                Wrappers.<PrevEmergencyCard>lambdaQuery()
                    .select(PrevEmergencyCard::getId, PrevEmergencyCard::getExternalId, PrevEmergencyCard::getFile)
                    .in(PrevEmergencyCard::getExternalId, externalIds)
            );
            Map<String, PrevEmergencyCard> existingMap = existingList.stream()
                .collect(Collectors.toMap(PrevEmergencyCard::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskObjectMapper riskObjectMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskObjectMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskObjectIds = syncList.stream().map(dto -> dto.getRiskObjectId() != null ? String.valueOf(dto.getRiskObjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskObjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskObjectIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskObject> localRiskObjects = riskObjectMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskObject>lambdaQuery().select(org.dromara.domain.PrevRiskObject::getId, org.dromara.domain.PrevRiskObject::getExternalId).in(org.dromara.domain.PrevRiskObject::getExternalId, extRiskObjectIds));
                localRiskObjectIdMap = localRiskObjects.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskObject::getExternalId, org.dromara.domain.PrevRiskObject::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevEmergencyCard> insertList = new ArrayList<>();
            List<PrevEmergencyCard> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (PrevEmergencyCardSyncDto dto : syncList) {
                PrevEmergencyCard oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getFile(),
                    oldData != null ? oldData.getFile() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PrevEmergencyCard entity = prevEmergencyCardSyncMapper.toEntity(dto);
                if (dto.getRiskObjectId() != null) {
                    Long localRiskObjectId = localRiskObjectIdMap.get(String.valueOf(dto.getRiskObjectId()));
                    if (localRiskObjectId != null) entity.setRiskObjectId(localRiskObjectId);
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
                prevEmergencyCardMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[应急卡]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急卡]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 专项检查记录同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevGovCheckRecordBatch(String tenantId, List<PrevGovCheckRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[专项检查记录]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PrevGovCheckRecordSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PrevGovCheckRecord> existingList = prevGovCheckRecordMapper.selectList(
                Wrappers.<PrevGovCheckRecord>lambdaQuery()
                    .select(PrevGovCheckRecord::getId, PrevGovCheckRecord::getExternalId)
                    .in(PrevGovCheckRecord::getExternalId, externalIds)
            );
            Map<String, PrevGovCheckRecord> existingMap = existingList.stream()
                .collect(Collectors.toMap(PrevGovCheckRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevGovCheckRecord> insertList = new ArrayList<>();
            List<PrevGovCheckRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (PrevGovCheckRecordSyncDto dto : syncList) {
                PrevGovCheckRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PrevGovCheckRecord entity = prevGovCheckRecordSyncMapper.toEntity(dto);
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
                prevGovCheckRecordMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[专项检查记录]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[专项检查记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 专项检查隐患信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevGovDangerTroubleBatch(String tenantId, List<PrevGovDangerTroubleSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[专项检查隐患信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PrevGovDangerTroubleSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PrevGovDangerTrouble> existingList = prevGovDangerTroubleMapper.selectList(
                Wrappers.<PrevGovDangerTrouble>lambdaQuery()
                    .select(PrevGovDangerTrouble::getId, PrevGovDangerTrouble::getExternalId)
                    .in(PrevGovDangerTrouble::getExternalId, externalIds)
            );
            Map<String, PrevGovDangerTrouble> existingMap = existingList.stream()
                .collect(Collectors.toMap(PrevGovDangerTrouble::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevGovDangerTrouble> insertList = new ArrayList<>();
            List<PrevGovDangerTrouble> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (PrevGovDangerTroubleSyncDto dto : syncList) {
                PrevGovDangerTrouble oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PrevGovDangerTrouble entity = prevGovDangerTroubleSyncMapper.toEntity(dto);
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
                prevGovDangerTroubleMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[专项检查隐患信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[专项检查隐患信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 应知卡同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevKnowCardBatch(String tenantId, List<PrevKnowCardSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应知卡]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PrevKnowCardSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PrevKnowCard> existingList = prevKnowCardMapper.selectList(
                Wrappers.<PrevKnowCard>lambdaQuery()
                    .select(PrevKnowCard::getId, PrevKnowCard::getExternalId, PrevKnowCard::getFile)
                    .in(PrevKnowCard::getExternalId, externalIds)
            );
            Map<String, PrevKnowCard> existingMap = existingList.stream()
                .collect(Collectors.toMap(PrevKnowCard::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskObjectMapper riskObjectMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskObjectMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskObjectIds = syncList.stream().map(dto -> dto.getRiskObjectId() != null ? String.valueOf(dto.getRiskObjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskObjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskObjectIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskObject> localRiskObjects = riskObjectMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskObject>lambdaQuery().select(org.dromara.domain.PrevRiskObject::getId, org.dromara.domain.PrevRiskObject::getExternalId).in(org.dromara.domain.PrevRiskObject::getExternalId, extRiskObjectIds));
                localRiskObjectIdMap = localRiskObjects.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskObject::getExternalId, org.dromara.domain.PrevRiskObject::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevKnowCard> insertList = new ArrayList<>();
            List<PrevKnowCard> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (PrevKnowCardSyncDto dto : syncList) {
                PrevKnowCard oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getFile(),
                    oldData != null ? oldData.getFile() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PrevKnowCard entity = prevKnowCardSyncMapper.toEntity(dto);
                if (dto.getRiskObjectId() != null) {
                    Long localRiskObjectId = localRiskObjectIdMap.get(String.valueOf(dto.getRiskObjectId()));
                    if (localRiskObjectId != null) entity.setRiskObjectId(localRiskObjectId);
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
                prevKnowCardMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[应知卡]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应知卡]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 双重预防机制运行效果得分同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevOperationEffectBatch(String tenantId, List<PrevOperationEffectSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[运行效果得分]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevOperationEffectSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevOperationEffect> existingList = prevOperationEffectMapper.selectList(Wrappers.<PrevOperationEffect>lambdaQuery().select(PrevOperationEffect::getId, PrevOperationEffect::getExternalId).in(PrevOperationEffect::getExternalId, externalIds));
            Map<String, PrevOperationEffect> existingMap = existingList.stream().collect(Collectors.toMap(PrevOperationEffect::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevOperationEffect> insertList = new ArrayList<>();
            List<PrevOperationEffect> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevOperationEffectSyncDto dto : syncList) {
                PrevOperationEffect oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevOperationEffect entity = prevOperationEffectSyncMapper.toEntity(dto);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevOperationEffectMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[运行效果得分]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 三卡信息-承诺卡同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevPromiseCardBatch(String tenantId, List<PrevPromiseCardSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[承诺卡]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevPromiseCardSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevPromiseCard> existingList = prevPromiseCardMapper.selectList(Wrappers.<PrevPromiseCard>lambdaQuery().select(PrevPromiseCard::getId, PrevPromiseCard::getExternalId, PrevPromiseCard::getFile).in(PrevPromiseCard::getExternalId, externalIds));
            Map<String, PrevPromiseCard> existingMap = existingList.stream().collect(Collectors.toMap(PrevPromiseCard::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskObjectMapper riskObjectMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskObjectMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskObjectIds = syncList.stream().map(dto -> dto.getRiskObjectId() != null ? String.valueOf(dto.getRiskObjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskObjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskObjectIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskObject> localRiskObjects = riskObjectMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskObject>lambdaQuery().select(org.dromara.domain.PrevRiskObject::getId, org.dromara.domain.PrevRiskObject::getExternalId).in(org.dromara.domain.PrevRiskObject::getExternalId, extRiskObjectIds));
                localRiskObjectIdMap = localRiskObjects.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskObject::getExternalId, org.dromara.domain.PrevRiskObject::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevPromiseCard> insertList = new ArrayList<>();
            List<PrevPromiseCard> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (PrevPromiseCardSyncDto dto : syncList) {
                PrevPromiseCard oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                OpenApiOssUtils.processAttachment(dto.getFile(), oldData != null ? oldData.getFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevPromiseCard entity = prevPromiseCardSyncMapper.toEntity(dto);
                if (dto.getRiskObjectId() != null) {
                    Long localRiskObjectId = localRiskObjectIdMap.get(String.valueOf(dto.getRiskObjectId()));
                    if (localRiskObjectId != null) entity.setRiskObjectId(localRiskObjectId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevPromiseCardMapper.deleteBatchIds(deleteIdList);
            if (!obsoleteOssIds.isEmpty()) org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class).deleteWithValidByIds(obsoleteOssIds, false);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[承诺卡]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 风险分布图同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskDistributionMapBatch(String tenantId, List<PrevRiskDistributionMapSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[风险分布图]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskDistributionMapSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskDistributionMap> existingList = prevRiskDistributionMapMapper.selectList(Wrappers.<PrevRiskDistributionMap>lambdaQuery().select(PrevRiskDistributionMap::getId, PrevRiskDistributionMap::getExternalId, PrevRiskDistributionMap::getDistributionMapPic).in(PrevRiskDistributionMap::getExternalId, externalIds));
            Map<String, PrevRiskDistributionMap> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskDistributionMap::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskDistributionMap> insertList = new ArrayList<>();
            List<PrevRiskDistributionMap> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (PrevRiskDistributionMapSyncDto dto : syncList) {
                PrevRiskDistributionMap oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                OpenApiOssUtils.processAttachment(dto.getDistributionMapPic(), oldData != null ? oldData.getDistributionMapPic() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskDistributionMap entity = prevRiskDistributionMapSyncMapper.toEntity(dto);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskDistributionMapMapper.deleteBatchIds(deleteIdList);
            if (!obsoleteOssIds.isEmpty()) org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class).deleteWithValidByIds(obsoleteOssIds, false);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[风险分布图]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 风险事件信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskEventBatch(String tenantId, List<PrevRiskEventSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[风险事件信息]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskEventSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskEvent> existingList = prevRiskEventMapper.selectList(Wrappers.<PrevRiskEvent>lambdaQuery().select(PrevRiskEvent::getId, PrevRiskEvent::getExternalId).in(PrevRiskEvent::getExternalId, externalIds));
            Map<String, PrevRiskEvent> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskEvent::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskUnitMapper riskUnitMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskUnitMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskUnitIds = syncList.stream().map(dto -> dto.getRiskUnitId() != null ? String.valueOf(dto.getRiskUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskUnitIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskUnit> localRiskUnits = riskUnitMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskUnit>lambdaQuery().select(org.dromara.domain.PrevRiskUnit::getId, org.dromara.domain.PrevRiskUnit::getExternalId).in(org.dromara.domain.PrevRiskUnit::getExternalId, extRiskUnitIds));
                localRiskUnitIdMap = localRiskUnits.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskUnit::getExternalId, org.dromara.domain.PrevRiskUnit::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskEvent> insertList = new ArrayList<>();
            List<PrevRiskEvent> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskEventSyncDto dto : syncList) {
                PrevRiskEvent oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskEvent entity = prevRiskEventSyncMapper.toEntity(dto);
                if (dto.getRiskUnitId() != null) {
                    Long localRiskUnitId = localRiskUnitIdMap.get(String.valueOf(dto.getRiskUnitId()));
                    if (localRiskUnitId != null) entity.setRiskUnitId(localRiskUnitId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskEventMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[风险事件信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 风险管控措施数据同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskEventMeasuresBatch(String tenantId, List<PrevRiskEventMeasuresSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[风险管控措施]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskEventMeasuresSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskEventMeasures> existingList = prevRiskEventMeasuresMapper.selectList(Wrappers.<PrevRiskEventMeasures>lambdaQuery().select(PrevRiskEventMeasures::getId, PrevRiskEventMeasures::getExternalId).in(PrevRiskEventMeasures::getExternalId, externalIds));
            Map<String, PrevRiskEventMeasures> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskEventMeasures::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskEventMapper riskEventMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskEventMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskEventIds = syncList.stream().map(dto -> dto.getRiskEventId() != null ? String.valueOf(dto.getRiskEventId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskEventIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskEventIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskEvent> localRiskEvents = riskEventMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskEvent>lambdaQuery().select(org.dromara.domain.PrevRiskEvent::getId, org.dromara.domain.PrevRiskEvent::getExternalId).in(org.dromara.domain.PrevRiskEvent::getExternalId, extRiskEventIds));
                localRiskEventIdMap = localRiskEvents.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskEvent::getExternalId, org.dromara.domain.PrevRiskEvent::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskEventMeasures> insertList = new ArrayList<>();
            List<PrevRiskEventMeasures> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskEventMeasuresSyncDto dto : syncList) {
                PrevRiskEventMeasures oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskEventMeasures entity = prevRiskEventMeasuresSyncMapper.toEntity(dto);
                if (dto.getRiskEventId() != null) {
                    Long localRiskEventId = localRiskEventIdMap.get(String.valueOf(dto.getRiskEventId()));
                    if (localRiskEventId != null) entity.setRiskEventId(localRiskEventId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskEventMeasuresMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[风险管控措施]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 风险分析对象同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskObjectBatch(String tenantId, List<PrevRiskObjectSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[风险分析对象]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskObjectSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskObject> existingList = prevRiskObjectMapper.selectList(Wrappers.<PrevRiskObject>lambdaQuery().select(PrevRiskObject::getId, PrevRiskObject::getExternalId).in(PrevRiskObject::getExternalId, externalIds));
            Map<String, PrevRiskObject> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskObject::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskObject> insertList = new ArrayList<>();
            List<PrevRiskObject> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskObjectSyncDto dto : syncList) {
                PrevRiskObject oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskObject entity = prevRiskObjectSyncMapper.toEntity(dto);
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) entity.setDangerId(localDangerId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskObjectMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[风险分析对象]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 隐患排查任务数据同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskTaskBatch(String tenantId, List<PrevRiskTaskSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[隐患排查任务]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskTaskSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskTask> existingList = prevRiskTaskMapper.selectList(Wrappers.<PrevRiskTask>lambdaQuery().select(PrevRiskTask::getId, PrevRiskTask::getExternalId).in(PrevRiskTask::getExternalId, externalIds));
            Map<String, PrevRiskTask> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskTask::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskEventMeasuresMapper measuresMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskEventMeasuresMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extMeasureIds = syncList.stream().map(dto -> dto.getRiskMeasureId() != null ? String.valueOf(dto.getRiskMeasureId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localMeasureIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extMeasureIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskEventMeasures> localMeasures = measuresMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskEventMeasures>lambdaQuery().select(org.dromara.domain.PrevRiskEventMeasures::getId, org.dromara.domain.PrevRiskEventMeasures::getExternalId).in(org.dromara.domain.PrevRiskEventMeasures::getExternalId, extMeasureIds));
                localMeasureIdMap = localMeasures.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskEventMeasures::getExternalId, org.dromara.domain.PrevRiskEventMeasures::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskTask> insertList = new ArrayList<>();
            List<PrevRiskTask> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskTaskSyncDto dto : syncList) {
                PrevRiskTask oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskTask entity = prevRiskTaskSyncMapper.toEntity(dto);
                if (dto.getRiskMeasureId() != null) {
                    Long localMeasureId = localMeasureIdMap.get(String.valueOf(dto.getRiskMeasureId()));
                    if (localMeasureId != null) entity.setRiskMeasureId(localMeasureId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskTaskMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[隐患排查任务]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 隐患排查记录同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskTaskRecordBatch(String tenantId, List<PrevRiskTaskRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[隐患排查记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskTaskRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskTaskRecord> existingList = prevRiskTaskRecordMapper.selectList(Wrappers.<PrevRiskTaskRecord>lambdaQuery().select(PrevRiskTaskRecord::getId, PrevRiskTaskRecord::getExternalId).in(PrevRiskTaskRecord::getExternalId, externalIds));
            Map<String, PrevRiskTaskRecord> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskTaskRecord::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskTaskMapper taskMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskTaskMapper.class);
            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extTaskIds = syncList.stream().map(dto -> dto.getCheckTaskId() != null ? String.valueOf(dto.getCheckTaskId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getCheckPersonId() != null ? String.valueOf(dto.getCheckPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localTaskIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extTaskIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskTask> localTasks = taskMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskTask>lambdaQuery().select(org.dromara.domain.PrevRiskTask::getId, org.dromara.domain.PrevRiskTask::getExternalId).in(org.dromara.domain.PrevRiskTask::getExternalId, extTaskIds));
                localTaskIdMap = localTasks.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskTask::getExternalId, org.dromara.domain.PrevRiskTask::getId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskTaskRecord> insertList = new ArrayList<>();
            List<PrevRiskTaskRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskTaskRecordSyncDto dto : syncList) {
                PrevRiskTaskRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskTaskRecord entity = prevRiskTaskRecordSyncMapper.toEntity(dto);
                if (dto.getCheckTaskId() != null) {
                    Long localTaskId = localTaskIdMap.get(String.valueOf(dto.getCheckTaskId()));
                    if (localTaskId != null) entity.setCheckTaskId(localTaskId);
                }
                if (dto.getCheckPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getCheckPersonId()));
                    if (localPersonId != null) entity.setCheckPersonId(localPersonId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskTaskRecordMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[隐患排查记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 风险分析单元同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskUnitBatch(String tenantId, List<PrevRiskUnitSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[风险分析单元]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskUnitSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskUnit> existingList = prevRiskUnitMapper.selectList(Wrappers.<PrevRiskUnit>lambdaQuery().select(PrevRiskUnit::getId, PrevRiskUnit::getExternalId).in(PrevRiskUnit::getExternalId, externalIds));
            Map<String, PrevRiskUnit> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskUnit::getExternalId, e -> e));

            org.dromara.mapper.PrevRiskObjectMapper riskObjectMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskObjectMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extRiskObjectIds = syncList.stream().map(dto -> dto.getRiskObjectId() != null ? String.valueOf(dto.getRiskObjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localRiskObjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extRiskObjectIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskObject> localRiskObjects = riskObjectMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskObject>lambdaQuery().select(org.dromara.domain.PrevRiskObject::getId, org.dromara.domain.PrevRiskObject::getExternalId).in(org.dromara.domain.PrevRiskObject::getExternalId, extRiskObjectIds));
                localRiskObjectIdMap = localRiskObjects.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskObject::getExternalId, org.dromara.domain.PrevRiskObject::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskUnit> insertList = new ArrayList<>();
            List<PrevRiskUnit> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskUnitSyncDto dto : syncList) {
                PrevRiskUnit oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskUnit entity = prevRiskUnitSyncMapper.toEntity(dto);
                if (dto.getRiskObjectId() != null) {
                    Long localRiskObjectId = localRiskObjectIdMap.get(String.valueOf(dto.getRiskObjectId()));
                    if (localRiskObjectId != null) entity.setRiskObjectId(localRiskObjectId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskUnitMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[风险分析单元]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 停用/检修记录同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPrevRiskUnitStopBatch(String tenantId, List<PrevRiskUnitStopSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[停用/检修记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(PrevRiskUnitStopSyncDto::getExternalId).collect(Collectors.toList());
            List<PrevRiskUnitStop> existingList = prevRiskUnitStopMapper.selectList(Wrappers.<PrevRiskUnitStop>lambdaQuery().select(PrevRiskUnitStop::getId, PrevRiskUnitStop::getExternalId).in(PrevRiskUnitStop::getExternalId, externalIds));
            Map<String, PrevRiskUnitStop> existingMap = existingList.stream().collect(Collectors.toMap(PrevRiskUnitStop::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.mapper.PrevRiskUnitMapper riskUnitMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PrevRiskUnitMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extRiskUnitIds = syncList.stream().map(dto -> dto.getRiskUnitId() != null ? String.valueOf(dto.getRiskUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localRiskUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extRiskUnitIds.isEmpty()) {
                List<org.dromara.domain.PrevRiskUnit> localRiskUnits = riskUnitMapper.selectList(Wrappers.<org.dromara.domain.PrevRiskUnit>lambdaQuery().select(org.dromara.domain.PrevRiskUnit::getId, org.dromara.domain.PrevRiskUnit::getExternalId).in(org.dromara.domain.PrevRiskUnit::getExternalId, extRiskUnitIds));
                localRiskUnitIdMap = localRiskUnits.stream().collect(Collectors.toMap(org.dromara.domain.PrevRiskUnit::getExternalId, org.dromara.domain.PrevRiskUnit::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PrevRiskUnitStop> insertList = new ArrayList<>();
            List<PrevRiskUnitStop> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (PrevRiskUnitStopSyncDto dto : syncList) {
                PrevRiskUnitStop oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                PrevRiskUnitStop entity = prevRiskUnitStopSyncMapper.toEntity(dto);
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) entity.setDangerId(localDangerId);
                }
                if (dto.getRiskUnitId() != null) {
                    Long localRiskUnitId = localRiskUnitIdMap.get(String.valueOf(dto.getRiskUnitId()));
                    if (localRiskUnitId != null) entity.setRiskUnitId(localRiskUnitId);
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
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) prevRiskUnitStopMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[停用/检修记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
