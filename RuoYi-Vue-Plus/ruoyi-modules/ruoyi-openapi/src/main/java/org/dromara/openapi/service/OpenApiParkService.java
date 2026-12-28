package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.ParkBan;
import org.dromara.mapper.ParkBanMapper;
import org.dromara.openapi.convert.ParkBanSyncMapper;
import org.dromara.openapi.domain.dto.ParkBanSyncDto;

import org.dromara.domain.ParkBasicInfo;
import org.dromara.mapper.ParkBasicInfoMapper;
import org.dromara.openapi.convert.ParkBasicInfoSyncMapper;
import org.dromara.openapi.domain.dto.ParkBasicInfoSyncDto;

import org.dromara.domain.ParkSafetySystem;
import org.dromara.mapper.ParkSafetySystemMapper;
import org.dromara.openapi.convert.ParkSafetySystemSyncMapper;
import org.dromara.openapi.domain.dto.ParkSafetySystemSyncDto;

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
public class OpenApiParkService {

    private final ParkBanMapper parkBanMapper;
    private final ParkBanSyncMapper parkBanSyncMapper;

    private final ParkBasicInfoMapper parkBasicInfoMapper;
    private final ParkBasicInfoSyncMapper parkBasicInfoSyncMapper;

    private final ParkSafetySystemMapper parkSafetySystemMapper;
    private final ParkSafetySystemSyncMapper parkSafetySystemSyncMapper;

    /**
     * 禁限控目录同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncParkBanBatch(String tenantId, List<ParkBanSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到园区[TenantId={}]的[禁限控目录]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ParkBanSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ParkBan> existingList = parkBanMapper.selectList(
                Wrappers.<ParkBan>lambdaQuery()
                    .select(ParkBan::getId, ParkBan::getExternalId, ParkBan::getAttachment)
                    .in(ParkBan::getExternalId, externalIds)
            );
            Map<String, ParkBan> existingMap = existingList.stream()
                .collect(Collectors.toMap(ParkBan::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ParkBan> insertList = new ArrayList<>();
            List<ParkBan> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (ParkBanSyncDto dto : syncList) {
                ParkBan oldData = existingMap.get(dto.getExternalId());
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

                ParkBan entity = parkBanSyncMapper.toEntity(dto);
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
                parkBanMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】园区[TenantId={}]的[禁限控目录]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】园区[TenantId={}]同步[禁限控目录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 园区基础信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncParkBasicInfoBatch(String tenantId, List<ParkBasicInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到园区[TenantId={}]的[园区基础信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ParkBasicInfoSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ParkBasicInfo> existingList = parkBasicInfoMapper.selectList(
                Wrappers.<ParkBasicInfo>lambdaQuery()
                    .select(ParkBasicInfo::getId, ParkBasicInfo::getExternalId, ParkBasicInfo::getBasicDataAttachment, ParkBasicInfo::getParkPlanningAttachment, ParkBasicInfo::getAttachment)
                    .in(ParkBasicInfo::getExternalId, externalIds)
            );
            Map<String, ParkBasicInfo> existingMap = existingList.stream()
                .collect(Collectors.toMap(ParkBasicInfo::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ParkBasicInfo> insertList = new ArrayList<>();
            List<ParkBasicInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (ParkBasicInfoSyncDto dto : syncList) {
                ParkBasicInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getBasicDataAttachment(),
                    oldData != null ? oldData.getBasicDataAttachment() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                OpenApiOssUtils.processAttachment(
                    dto.getParkPlanningAttachment(),
                    oldData != null ? oldData.getParkPlanningAttachment() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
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

                ParkBasicInfo entity = parkBasicInfoSyncMapper.toEntity(dto);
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
                parkBasicInfoMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】园区[TenantId={}]的[园区基础信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】园区[TenantId={}]同步[园区基础信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 园区安全管理体系同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncParkSafetySystemBatch(String tenantId, List<ParkSafetySystemSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到园区[TenantId={}]的[园区安全管理体系]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ParkSafetySystemSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ParkSafetySystem> existingList = parkSafetySystemMapper.selectList(
                Wrappers.<ParkSafetySystem>lambdaQuery()
                    .select(ParkSafetySystem::getId, ParkSafetySystem::getExternalId, ParkSafetySystem::getAttachment)
                    .in(ParkSafetySystem::getExternalId, externalIds)
            );
            Map<String, ParkSafetySystem> existingMap = existingList.stream()
                .collect(Collectors.toMap(ParkSafetySystem::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ParkSafetySystem> insertList = new ArrayList<>();
            List<ParkSafetySystem> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (ParkSafetySystemSyncDto dto : syncList) {
                ParkSafetySystem oldData = existingMap.get(dto.getExternalId());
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

                ParkSafetySystem entity = parkSafetySystemSyncMapper.toEntity(dto);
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
                parkSafetySystemMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】园区[TenantId={}]的[园区安全管理体系]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】园区[TenantId={}]同步[园区安全管理体系]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
