package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.EmeEmeAccident;
import org.dromara.mapper.EmeEmeAccidentMapper;
import org.dromara.openapi.convert.EmeEmeAccidentSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeAccidentSyncDto;

import org.dromara.domain.EmeEmeMaterial;
import org.dromara.mapper.EmeEmeMaterialMapper;
import org.dromara.openapi.convert.EmeEmeMaterialSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeMaterialSyncDto;

import org.dromara.domain.EmeEmeDrillPlan;
import org.dromara.mapper.EmeEmeDrillPlanMapper;
import org.dromara.openapi.convert.EmeEmeDrillPlanSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeDrillPlanSyncDto;

import org.dromara.domain.EmeEmeExpert;
import org.dromara.mapper.EmeEmeExpertMapper;
import org.dromara.openapi.convert.EmeEmeExpertSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeExpertSyncDto;

import org.dromara.domain.EmeEmePlanInfo;
import org.dromara.mapper.EmeEmePlanInfoMapper;
import org.dromara.openapi.convert.EmeEmePlanInfoSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmePlanInfoSyncDto;

import org.dromara.domain.EmeEmeInstitution;
import org.dromara.mapper.EmeEmeInstitutionMapper;
import org.dromara.openapi.convert.EmeEmeInstitutionSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeInstitutionSyncDto;

import org.dromara.domain.EmeEmeMedicalOrg;
import org.dromara.mapper.EmeEmeMedicalOrgMapper;
import org.dromara.openapi.convert.EmeEmeMedicalOrgSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeMedicalOrgSyncDto;

import org.dromara.domain.EmeEmeShelter;
import org.dromara.mapper.EmeEmeShelterMapper;
import org.dromara.openapi.convert.EmeEmeShelterSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeShelterSyncDto;

import org.dromara.domain.EmeEmeTeam;
import org.dromara.mapper.EmeEmeTeamMapper;
import org.dromara.openapi.convert.EmeEmeTeamSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeTeamSyncDto;

import org.dromara.domain.EmeEmeWarehouse;
import org.dromara.mapper.EmeEmeWarehouseMapper;
import org.dromara.openapi.convert.EmeEmeWarehouseSyncMapper;
import org.dromara.openapi.domain.dto.EmeEmeWarehouseSyncDto;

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
public class OpenApiEmeService {

    private final EmeEmeAccidentMapper emeEmeAccidentMapper;
    private final EmeEmeAccidentSyncMapper emeEmeAccidentSyncMapper;

    private final EmeEmeMaterialMapper emeEmeMaterialMapper;
    private final EmeEmeMaterialSyncMapper emeEmeMaterialSyncMapper;

    private final EmeEmeDrillPlanMapper emeEmeDrillPlanMapper;
    private final EmeEmeDrillPlanSyncMapper emeEmeDrillPlanSyncMapper;

    private final EmeEmeExpertMapper emeEmeExpertMapper;
    private final EmeEmeExpertSyncMapper emeEmeExpertSyncMapper;

    private final EmeEmePlanInfoMapper emeEmePlanInfoMapper;
    private final EmeEmePlanInfoSyncMapper emeEmePlanInfoSyncMapper;

    private final EmeEmeInstitutionMapper emeEmeInstitutionMapper;
    private final EmeEmeInstitutionSyncMapper emeEmeInstitutionSyncMapper;

    private final EmeEmeMedicalOrgMapper emeEmeMedicalOrgMapper;
    private final EmeEmeMedicalOrgSyncMapper emeEmeMedicalOrgSyncMapper;

    private final EmeEmeShelterMapper emeEmeShelterMapper;
    private final EmeEmeShelterSyncMapper emeEmeShelterSyncMapper;

    private final EmeEmeTeamMapper emeEmeTeamMapper;
    private final EmeEmeTeamSyncMapper emeEmeTeamSyncMapper;

    private final EmeEmeWarehouseMapper emeEmeWarehouseMapper;
    private final EmeEmeWarehouseSyncMapper emeEmeWarehouseSyncMapper;

    /**
     * EmeEmeAccident 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeAccidentBatch(String tenantId, List<EmeEmeAccidentSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) {
            return;
        }

        log.info("【API对接】收到企业[TenantId={}]的[事故事件信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeAccidentSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeAccident> existingList = emeEmeAccidentMapper.selectList(
                Wrappers.<EmeEmeAccident>lambdaQuery()
                    .select(EmeEmeAccident::getId, EmeEmeAccident::getExternalId, EmeEmeAccident::getAccidentPic)
                    .in(EmeEmeAccident::getExternalId, externalIds)
            );
            Map<String, EmeEmeAccident> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeAccident::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            org.dromara.mapper.EmeEmePlanInfoMapper planMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EmeEmePlanInfoMapper.class);
            List<String> extPlanIds = syncList.stream().map(dto -> dto.getPlanId() != null ? String.valueOf(dto.getPlanId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPlanIdMap = new java.util.HashMap<>();
            if (!extPlanIds.isEmpty()) {
                List<org.dromara.domain.EmeEmePlanInfo> localPlans = planMapper.selectList(Wrappers.<org.dromara.domain.EmeEmePlanInfo>lambdaQuery().select(org.dromara.domain.EmeEmePlanInfo::getId, org.dromara.domain.EmeEmePlanInfo::getExternalId).in(org.dromara.domain.EmeEmePlanInfo::getExternalId, extPlanIds));
                localPlanIdMap = localPlans.stream().collect(Collectors.toMap(org.dromara.domain.EmeEmePlanInfo::getExternalId, org.dromara.domain.EmeEmePlanInfo::getId));
            }

            List<EmeEmeAccident> insertList = new ArrayList<>();
            List<EmeEmeAccident> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EmeEmeAccidentSyncDto dto : syncList) {
                EmeEmeAccident oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getAccidentPic(),
                    oldData != null ? oldData.getAccidentPic() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeAccident entity = emeEmeAccidentSyncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getPlanId() != null) {
                    Long localPlanId = localPlanIdMap.get(String.valueOf(dto.getPlanId()));
                    if (localPlanId != null) entity.setPlanId(localPlanId);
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
                emeEmeAccidentMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[事故事件信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[事故事件信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeMaterial 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeMaterialBatch(String tenantId, List<EmeEmeMaterialSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        
        log.info("【API对接】收到企业[TenantId={}]的[应急物资信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeMaterialSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeMaterial> existingList = emeEmeMaterialMapper.selectList(
                Wrappers.<EmeEmeMaterial>lambdaQuery()
                    .select(EmeEmeMaterial::getId, EmeEmeMaterial::getExternalId)
                    .in(EmeEmeMaterial::getExternalId, externalIds)
            );
            Map<String, EmeEmeMaterial> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeMaterial::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            org.dromara.mapper.EmeEmeWarehouseMapper warehouseMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EmeEmeWarehouseMapper.class);
            List<String> extWarehouseIds = syncList.stream().map(dto -> dto.getEmeWarehouseId() != null ? String.valueOf(dto.getEmeWarehouseId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localWarehouseIdMap = new java.util.HashMap<>();
            if (!extWarehouseIds.isEmpty()) {
                List<org.dromara.domain.EmeEmeWarehouse> localWarehouses = warehouseMapper.selectList(Wrappers.<org.dromara.domain.EmeEmeWarehouse>lambdaQuery().select(org.dromara.domain.EmeEmeWarehouse::getId, org.dromara.domain.EmeEmeWarehouse::getExternalId).in(org.dromara.domain.EmeEmeWarehouse::getExternalId, extWarehouseIds));
                localWarehouseIdMap = localWarehouses.stream().collect(Collectors.toMap(org.dromara.domain.EmeEmeWarehouse::getExternalId, org.dromara.domain.EmeEmeWarehouse::getId));
            }

            org.dromara.mapper.EmeEmeTeamMapper teamMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EmeEmeTeamMapper.class);
            List<String> extTeamIds = syncList.stream().map(dto -> dto.getEmeTeamId() != null ? String.valueOf(dto.getEmeTeamId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localTeamIdMap = new java.util.HashMap<>();
            if (!extTeamIds.isEmpty()) {
                List<org.dromara.domain.EmeEmeTeam> localTeams = teamMapper.selectList(Wrappers.<org.dromara.domain.EmeEmeTeam>lambdaQuery().select(org.dromara.domain.EmeEmeTeam::getId, org.dromara.domain.EmeEmeTeam::getExternalId).in(org.dromara.domain.EmeEmeTeam::getExternalId, extTeamIds));
                localTeamIdMap = localTeams.stream().collect(Collectors.toMap(org.dromara.domain.EmeEmeTeam::getExternalId, org.dromara.domain.EmeEmeTeam::getId));
            }

            List<EmeEmeMaterial> insertList = new ArrayList<>();
            List<EmeEmeMaterial> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeMaterialSyncDto dto : syncList) {
                EmeEmeMaterial oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeMaterial entity = emeEmeMaterialSyncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getEmeWarehouseId() != null) {
                    Long localWarehouseId = localWarehouseIdMap.get(String.valueOf(dto.getEmeWarehouseId()));
                    if (localWarehouseId != null) entity.setEmeWarehouseId(localWarehouseId);
                }
                if (dto.getEmeTeamId() != null) {
                    Long localTeamId = localTeamIdMap.get(String.valueOf(dto.getEmeTeamId()));
                    if (localTeamId != null) entity.setEmeTeamId(localTeamId);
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
                emeEmeMaterialMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急物资信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急物资信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeDrillPlan 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeDrillPlanBatch(String tenantId, List<EmeEmeDrillPlanSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急演练计划信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeDrillPlanSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeDrillPlan> existingList = emeEmeDrillPlanMapper.selectList(
                Wrappers.<EmeEmeDrillPlan>lambdaQuery()
                    .select(EmeEmeDrillPlan::getId, EmeEmeDrillPlan::getExternalId, EmeEmeDrillPlan::getAttach)
                    .in(EmeEmeDrillPlan::getExternalId, externalIds)
            );
            Map<String, EmeEmeDrillPlan> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeDrillPlan::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            org.dromara.mapper.EmeEmePlanInfoMapper planMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EmeEmePlanInfoMapper.class);
            List<String> extPlanIds = syncList.stream().map(dto -> dto.getPlanId() != null ? String.valueOf(dto.getPlanId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPlanIdMap = new java.util.HashMap<>();
            if (!extPlanIds.isEmpty()) {
                List<org.dromara.domain.EmeEmePlanInfo> localPlans = planMapper.selectList(Wrappers.<org.dromara.domain.EmeEmePlanInfo>lambdaQuery().select(org.dromara.domain.EmeEmePlanInfo::getId, org.dromara.domain.EmeEmePlanInfo::getExternalId).in(org.dromara.domain.EmeEmePlanInfo::getExternalId, extPlanIds));
                localPlanIdMap = localPlans.stream().collect(Collectors.toMap(org.dromara.domain.EmeEmePlanInfo::getExternalId, org.dromara.domain.EmeEmePlanInfo::getId));
            }

            List<EmeEmeDrillPlan> insertList = new ArrayList<>();
            List<EmeEmeDrillPlan> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EmeEmeDrillPlanSyncDto dto : syncList) {
                EmeEmeDrillPlan oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getAttach(),
                    oldData != null ? oldData.getAttach() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeDrillPlan entity = emeEmeDrillPlanSyncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getPlanId() != null) {
                    Long localPlanId = localPlanIdMap.get(String.valueOf(dto.getPlanId()));
                    if (localPlanId != null) entity.setPlanId(localPlanId);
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
                emeEmeDrillPlanMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[应急演练计划信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急演练计划信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeExpert 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeExpertBatch(String tenantId, List<EmeEmeExpertSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急专家]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeExpertSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeExpert> existingList = emeEmeExpertMapper.selectList(
                Wrappers.<EmeEmeExpert>lambdaQuery()
                    .select(EmeEmeExpert::getId, EmeEmeExpert::getExternalId)
                    .in(EmeEmeExpert::getExternalId, externalIds)
            );
            Map<String, EmeEmeExpert> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeExpert::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeExpert> insertList = new ArrayList<>();
            List<EmeEmeExpert> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeExpertSyncDto dto : syncList) {
                EmeEmeExpert oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeExpert entity = emeEmeExpertSyncMapper.toEntity(dto);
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
                emeEmeExpertMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急专家]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急专家]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeShelter 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeShelterBatch(String tenantId, List<EmeEmeShelterSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急避难场所]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeShelterSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeShelter> existingList = emeEmeShelterMapper.selectList(
                Wrappers.<EmeEmeShelter>lambdaQuery()
                    .select(EmeEmeShelter::getId, EmeEmeShelter::getExternalId)
                    .in(EmeEmeShelter::getExternalId, externalIds)
            );
            Map<String, EmeEmeShelter> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeShelter::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeShelter> insertList = new ArrayList<>();
            List<EmeEmeShelter> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeShelterSyncDto dto : syncList) {
                EmeEmeShelter oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeShelter entity = emeEmeShelterSyncMapper.toEntity(dto);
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
                emeEmeShelterMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急避难场所]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急避难场所]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeTeam 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeTeamBatch(String tenantId, List<EmeEmeTeamSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急救援队伍]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeTeamSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeTeam> existingList = emeEmeTeamMapper.selectList(
                Wrappers.<EmeEmeTeam>lambdaQuery()
                    .select(EmeEmeTeam::getId, EmeEmeTeam::getExternalId)
                    .in(EmeEmeTeam::getExternalId, externalIds)
            );
            Map<String, EmeEmeTeam> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeTeam::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeTeam> insertList = new ArrayList<>();
            List<EmeEmeTeam> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeTeamSyncDto dto : syncList) {
                EmeEmeTeam oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeTeam entity = emeEmeTeamSyncMapper.toEntity(dto);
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
                emeEmeTeamMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急救援队伍]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急救援队伍]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeWarehouse 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeWarehouseBatch(String tenantId, List<EmeEmeWarehouseSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急物资仓库]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeWarehouseSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeWarehouse> existingList = emeEmeWarehouseMapper.selectList(
                Wrappers.<EmeEmeWarehouse>lambdaQuery()
                    .select(EmeEmeWarehouse::getId, EmeEmeWarehouse::getExternalId)
                    .in(EmeEmeWarehouse::getExternalId, externalIds)
            );
            Map<String, EmeEmeWarehouse> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeWarehouse::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeWarehouse> insertList = new ArrayList<>();
            List<EmeEmeWarehouse> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeWarehouseSyncDto dto : syncList) {
                EmeEmeWarehouse oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeWarehouse entity = emeEmeWarehouseSyncMapper.toEntity(dto);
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
                emeEmeWarehouseMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急物资仓库]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急物资仓库]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmePlanInfo 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmePlanInfoBatch(String tenantId, List<EmeEmePlanInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急预案管理]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmePlanInfoSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmePlanInfo> existingList = emeEmePlanInfoMapper.selectList(
                Wrappers.<EmeEmePlanInfo>lambdaQuery()
                    .select(EmeEmePlanInfo::getId, EmeEmePlanInfo::getExternalId, EmeEmePlanInfo::getRiskHasToldMaterial, EmeEmePlanInfo::getPlanToRecordMaterial)
                    .in(EmeEmePlanInfo::getExternalId, externalIds)
            );
            Map<String, EmeEmePlanInfo> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmePlanInfo::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmePlanInfo> insertList = new ArrayList<>();
            List<EmeEmePlanInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EmeEmePlanInfoSyncDto dto : syncList) {
                EmeEmePlanInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getRiskHasToldMaterial(),
                    oldData != null ? oldData.getRiskHasToldMaterial() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getPlanToRecordMaterial(),
                    oldData != null ? oldData.getPlanToRecordMaterial() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmePlanInfo entity = emeEmePlanInfoSyncMapper.toEntity(dto);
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
                emeEmePlanInfoMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[应急预案管理]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急预案管理]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeInstitution 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeInstitutionBatch(String tenantId, List<EmeEmeInstitutionSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[应急机构]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeInstitutionSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeInstitution> existingList = emeEmeInstitutionMapper.selectList(
                Wrappers.<EmeEmeInstitution>lambdaQuery()
                    .select(EmeEmeInstitution::getId, EmeEmeInstitution::getExternalId)
                    .in(EmeEmeInstitution::getExternalId, externalIds)
            );
            Map<String, EmeEmeInstitution> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeInstitution::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeInstitution> insertList = new ArrayList<>();
            List<EmeEmeInstitution> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeInstitutionSyncDto dto : syncList) {
                EmeEmeInstitution oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeInstitution entity = emeEmeInstitutionSyncMapper.toEntity(dto);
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
                emeEmeInstitutionMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[应急机构]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[应急机构]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EmeEmeMedicalOrg 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEmeEmeMedicalOrgBatch(String tenantId, List<EmeEmeMedicalOrgSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[医疗机构资源]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EmeEmeMedicalOrgSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EmeEmeMedicalOrg> existingList = emeEmeMedicalOrgMapper.selectList(
                Wrappers.<EmeEmeMedicalOrg>lambdaQuery()
                    .select(EmeEmeMedicalOrg::getId, EmeEmeMedicalOrg::getExternalId)
                    .in(EmeEmeMedicalOrg::getExternalId, externalIds)
            );
            Map<String, EmeEmeMedicalOrg> existingMap = existingList.stream()
                .collect(Collectors.toMap(EmeEmeMedicalOrg::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<EmeEmeMedicalOrg> insertList = new ArrayList<>();
            List<EmeEmeMedicalOrg> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EmeEmeMedicalOrgSyncDto dto : syncList) {
                EmeEmeMedicalOrg oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EmeEmeMedicalOrg entity = emeEmeMedicalOrgSyncMapper.toEntity(dto);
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
                emeEmeMedicalOrgMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[医疗机构资源]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[医疗机构资源]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
