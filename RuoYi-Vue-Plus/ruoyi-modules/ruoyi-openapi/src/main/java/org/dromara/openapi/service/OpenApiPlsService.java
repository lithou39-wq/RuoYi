package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.PlsPersonLocation;
import org.dromara.mapper.PlsPersonLocationMapper;
import org.dromara.openapi.convert.PlsPersonLocationSyncMapper;
import org.dromara.openapi.domain.dto.PlsPersonLocationSyncDto;

import org.dromara.domain.PlsZoneInfo;
import org.dromara.mapper.PlsZoneInfoMapper;
import org.dromara.openapi.convert.PlsZoneInfoSyncMapper;
import org.dromara.openapi.domain.dto.PlsZoneInfoSyncDto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class OpenApiPlsService {

    private final PlsPersonLocationMapper plsPersonLocationMapper;
    private final PlsPersonLocationSyncMapper plsPersonLocationSyncMapper;

    private final PlsZoneInfoMapper plsZoneInfoMapper;
    private final PlsZoneInfoSyncMapper plsZoneInfoSyncMapper;

    /**
     * 人员实时定位数据同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsPersonLocationBatch(String tenantId, List<PlsPersonLocationSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到[TenantId={}]的[人员实时定位数据]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PlsPersonLocationSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PlsPersonLocation> existingList = plsPersonLocationMapper.selectList(
                Wrappers.<PlsPersonLocation>lambdaQuery()
                    .select(PlsPersonLocation::getId, PlsPersonLocation::getExternalId)
                    .in(PlsPersonLocation::getExternalId, externalIds)
            );
            Map<String, PlsPersonLocation> existingMap = existingList.stream()
                .collect(Collectors.toMap(PlsPersonLocation::getExternalId, e -> e));

            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getPersonId() != null ? String.valueOf(dto.getPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PlsPersonLocation> insertList = new ArrayList<>();
            List<PlsPersonLocation> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (PlsPersonLocationSyncDto dto : syncList) {
                PlsPersonLocation oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PlsPersonLocation entity = plsPersonLocationSyncMapper.toEntity(dto);
                if (dto.getPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getPersonId()));
                    if (localPersonId != null) entity.setPersonId(localPersonId);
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
                plsPersonLocationMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】[TenantId={}]的[人员实时定位数据]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】[TenantId={}]同步[人员实时定位数据]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 区域边界信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsZoneInfoBatch(String tenantId, List<PlsZoneInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到[TenantId={}]的[区域边界信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(PlsZoneInfoSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<PlsZoneInfo> existingList = plsZoneInfoMapper.selectList(
                Wrappers.<PlsZoneInfo>lambdaQuery()
                    .select(PlsZoneInfo::getId, PlsZoneInfo::getExternalId)
                    .in(PlsZoneInfo::getExternalId, externalIds)
            );
            Map<String, PlsZoneInfo> existingMap = existingList.stream()
                .collect(Collectors.toMap(PlsZoneInfo::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<PlsZoneInfo> insertList = new ArrayList<>();
            List<PlsZoneInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (PlsZoneInfoSyncDto dto : syncList) {
                PlsZoneInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                PlsZoneInfo entity = plsZoneInfoSyncMapper.toEntity(dto);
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
                plsZoneInfoMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】[TenantId={}]的[区域边界信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】[TenantId={}]同步[区域边界信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
