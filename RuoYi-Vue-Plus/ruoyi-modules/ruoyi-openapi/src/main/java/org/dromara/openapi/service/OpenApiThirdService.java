package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.ThirdUnits;
import org.dromara.mapper.ThirdUnitsMapper;
import org.dromara.openapi.convert.ThirdUnitsSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsSyncDto;

import org.dromara.domain.ThirdUnitsBlacklist;
import org.dromara.mapper.ThirdUnitsBlacklistMapper;
import org.dromara.openapi.convert.ThirdUnitsBlacklistSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistSyncDto;

import org.dromara.domain.ThirdUnitsBlacklistPerson;
import org.dromara.mapper.ThirdUnitsBlacklistPersonMapper;
import org.dromara.openapi.convert.ThirdUnitsBlacklistPersonSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistPersonSyncDto;

import org.dromara.domain.ThirdUnitsPerson;
import org.dromara.mapper.ThirdUnitsPersonMapper;
import org.dromara.openapi.convert.ThirdUnitsPersonSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonSyncDto;

import org.dromara.domain.ThirdUnitsPersonQualification;
import org.dromara.mapper.ThirdUnitsPersonQualificationMapper;
import org.dromara.openapi.convert.ThirdUnitsPersonQualificationSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonQualificationSyncDto;

import org.dromara.domain.ThirdUnitsProjectContract;
import org.dromara.mapper.ThirdUnitsProjectContractMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectContractSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectContractSyncDto;

import org.dromara.domain.ThirdUnitsProjectInfo;
import org.dromara.mapper.ThirdUnitsProjectInfoMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectInfoSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectInfoSyncDto;

import org.dromara.domain.ThirdUnitsProjectPerson;
import org.dromara.mapper.ThirdUnitsProjectPersonMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectPersonSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectPersonSyncDto;

import org.dromara.domain.ThirdUnitsProjectSchedule;
import org.dromara.mapper.ThirdUnitsProjectScheduleMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectScheduleSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectScheduleSyncDto;

import org.dromara.domain.ThirdUnitsQualification;
import org.dromara.mapper.ThirdUnitsQualificationMapper;
import org.dromara.openapi.convert.ThirdUnitsQualificationSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsQualificationSyncDto;

import org.dromara.domain.ThirdUnitsSafetyTraining;
import org.dromara.mapper.ThirdUnitsSafetyTrainingMapper;
import org.dromara.openapi.convert.ThirdUnitsSafetyTrainingSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsSafetyTrainingSyncDto;

import org.dromara.domain.ThirdUnitsServiceRecord;
import org.dromara.mapper.ThirdUnitsServiceRecordMapper;
import org.dromara.openapi.convert.ThirdUnitsServiceRecordSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsServiceRecordSyncDto;

import org.dromara.domain.ThirdUnitsViolationRecords;
import org.dromara.mapper.ThirdUnitsViolationRecordsMapper;
import org.dromara.openapi.convert.ThirdUnitsViolationRecordsSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsViolationRecordsSyncDto;

import org.dromara.domain.ThirdUnitsProjectInfo;
import org.dromara.mapper.ThirdUnitsProjectInfoMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectInfoSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectInfoSyncDto;

import org.dromara.domain.ThirdUnitsProjectPerson;
import org.dromara.mapper.ThirdUnitsProjectPersonMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectPersonSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectPersonSyncDto;

import org.dromara.domain.ThirdUnitsProjectSchedule;
import org.dromara.mapper.ThirdUnitsProjectScheduleMapper;
import org.dromara.openapi.convert.ThirdUnitsProjectScheduleSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectScheduleSyncDto;

import org.dromara.domain.ThirdUnitsQualification;
import org.dromara.mapper.ThirdUnitsQualificationMapper;
import org.dromara.openapi.convert.ThirdUnitsQualificationSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsQualificationSyncDto;

import org.dromara.domain.ThirdUnitsSafetyTraining;
import org.dromara.mapper.ThirdUnitsSafetyTrainingMapper;
import org.dromara.openapi.convert.ThirdUnitsSafetyTrainingSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsSafetyTrainingSyncDto;

import org.dromara.domain.ThirdUnitsServiceRecord;
import org.dromara.mapper.ThirdUnitsServiceRecordMapper;
import org.dromara.openapi.convert.ThirdUnitsServiceRecordSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsServiceRecordSyncDto;

import org.dromara.domain.ThirdUnitsViolationRecords;
import org.dromara.mapper.ThirdUnitsViolationRecordsMapper;
import org.dromara.openapi.convert.ThirdUnitsViolationRecordsSyncMapper;
import org.dromara.openapi.domain.dto.ThirdUnitsViolationRecordsSyncDto;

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
public class OpenApiThirdService {

    private final ThirdUnitsMapper thirdUnitsMapper;
    private final ThirdUnitsSyncMapper thirdUnitsSyncMapper;

    private final ThirdUnitsBlacklistMapper thirdUnitsBlacklistMapper;
    private final ThirdUnitsBlacklistSyncMapper thirdUnitsBlacklistSyncMapper;

    private final ThirdUnitsBlacklistPersonMapper thirdUnitsBlacklistPersonMapper;
    private final ThirdUnitsBlacklistPersonSyncMapper thirdUnitsBlacklistPersonSyncMapper;

    private final ThirdUnitsPersonMapper thirdUnitsPersonMapper;
    private final ThirdUnitsPersonSyncMapper thirdUnitsPersonSyncMapper;

    private final ThirdUnitsPersonQualificationMapper thirdUnitsPersonQualificationMapper;
    private final ThirdUnitsPersonQualificationSyncMapper thirdUnitsPersonQualificationSyncMapper;

    private final ThirdUnitsProjectContractMapper thirdUnitsProjectContractMapper;
    private final ThirdUnitsProjectContractSyncMapper thirdUnitsProjectContractSyncMapper;

    private final ThirdUnitsProjectInfoMapper thirdUnitsProjectInfoMapper;
    private final ThirdUnitsProjectInfoSyncMapper thirdUnitsProjectInfoSyncMapper;

    private final ThirdUnitsProjectPersonMapper thirdUnitsProjectPersonMapper;
    private final ThirdUnitsProjectPersonSyncMapper thirdUnitsProjectPersonSyncMapper;

    private final ThirdUnitsProjectScheduleMapper thirdUnitsProjectScheduleMapper;
    private final ThirdUnitsProjectScheduleSyncMapper thirdUnitsProjectScheduleSyncMapper;

    private final ThirdUnitsQualificationMapper thirdUnitsQualificationMapper;
    private final ThirdUnitsQualificationSyncMapper thirdUnitsQualificationSyncMapper;

    private final ThirdUnitsSafetyTrainingMapper thirdUnitsSafetyTrainingMapper;
    private final ThirdUnitsSafetyTrainingSyncMapper thirdUnitsSafetyTrainingSyncMapper;

    private final ThirdUnitsServiceRecordMapper thirdUnitsServiceRecordMapper;
    private final ThirdUnitsServiceRecordSyncMapper thirdUnitsServiceRecordSyncMapper;

    private final ThirdUnitsViolationRecordsMapper thirdUnitsViolationRecordsMapper;
    private final ThirdUnitsViolationRecordsSyncMapper thirdUnitsViolationRecordsSyncMapper;

    /**
     * 第三方单位同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsBatch(String tenantId, List<ThirdUnitsSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[第三方单位]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnits> existingList = thirdUnitsMapper.selectList(
                Wrappers.<ThirdUnits>lambdaQuery()
                    .select(ThirdUnits::getId, ThirdUnits::getExternalId)
                    .in(ThirdUnits::getExternalId, externalIds)
            );
            Map<String, ThirdUnits> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnits::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnits> insertList = new ArrayList<>();
            List<ThirdUnits> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThirdUnitsSyncDto dto : syncList) {
                ThirdUnits oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnits entity = thirdUnitsSyncMapper.toEntity(dto);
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
                thirdUnitsMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[第三方单位]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[第三方单位]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 黑名单管理同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsBlacklistBatch(String tenantId, List<ThirdUnitsBlacklistSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[黑名单管理]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsBlacklistSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnitsBlacklist> existingList = thirdUnitsBlacklistMapper.selectList(
                Wrappers.<ThirdUnitsBlacklist>lambdaQuery()
                    .select(ThirdUnitsBlacklist::getId, ThirdUnitsBlacklist::getExternalId)
                    .in(ThirdUnitsBlacklist::getExternalId, externalIds)
            );
            Map<String, ThirdUnitsBlacklist> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnitsBlacklist::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsBlacklist> insertList = new ArrayList<>();
            List<ThirdUnitsBlacklist> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThirdUnitsBlacklistSyncDto dto : syncList) {
                ThirdUnitsBlacklist oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnitsBlacklist entity = thirdUnitsBlacklistSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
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
                thirdUnitsBlacklistMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[黑名单管理]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[黑名单管理]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 黑名单管理-人员同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsBlacklistPersonBatch(String tenantId, List<ThirdUnitsBlacklistPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[黑名单管理-人员]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsBlacklistPersonSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnitsBlacklistPerson> existingList = thirdUnitsBlacklistPersonMapper.selectList(
                Wrappers.<ThirdUnitsBlacklistPerson>lambdaQuery()
                    .select(ThirdUnitsBlacklistPerson::getId, ThirdUnitsBlacklistPerson::getExternalId)
                    .in(ThirdUnitsBlacklistPerson::getExternalId, externalIds)
            );
            Map<String, ThirdUnitsBlacklistPerson> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnitsBlacklistPerson::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.mapper.ThirdUnitsPersonMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsPersonMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getThirdUnitPersonId() != null ? String.valueOf(dto.getThirdUnitPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsPerson> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsPerson>lambdaQuery().select(org.dromara.domain.ThirdUnitsPerson::getId, org.dromara.domain.ThirdUnitsPerson::getExternalId).in(org.dromara.domain.ThirdUnitsPerson::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsPerson::getExternalId, org.dromara.domain.ThirdUnitsPerson::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsBlacklistPerson> insertList = new ArrayList<>();
            List<ThirdUnitsBlacklistPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThirdUnitsBlacklistPersonSyncDto dto : syncList) {
                ThirdUnitsBlacklistPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnitsBlacklistPerson entity = thirdUnitsBlacklistPersonSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
                }
                if (dto.getThirdUnitPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getThirdUnitPersonId()));
                    if (localPersonId != null) entity.setThirdUnitPersonId(localPersonId);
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
                thirdUnitsBlacklistPersonMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[黑名单管理-人员]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[黑名单管理-人员]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位人员同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsPersonBatch(String tenantId, List<ThirdUnitsPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[第三方单位人员]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsPersonSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnitsPerson> existingList = thirdUnitsPersonMapper.selectList(
                Wrappers.<ThirdUnitsPerson>lambdaQuery()
                    .select(ThirdUnitsPerson::getId, ThirdUnitsPerson::getExternalId)
                    .in(ThirdUnitsPerson::getExternalId, externalIds)
            );
            Map<String, ThirdUnitsPerson> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnitsPerson::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitsId() != null ? String.valueOf(dto.getThirdUnitsId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsPerson> insertList = new ArrayList<>();
            List<ThirdUnitsPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThirdUnitsPersonSyncDto dto : syncList) {
                ThirdUnitsPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnitsPerson entity = thirdUnitsPersonSyncMapper.toEntity(dto);
                if (dto.getThirdUnitsId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitsId()));
                    if (localThirdUnitId != null) entity.setThirdUnitsId(localThirdUnitId);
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
                thirdUnitsPersonMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[第三方单位人员]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[第三方单位人员]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方人员资质同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsPersonQualificationBatch(String tenantId, List<ThirdUnitsPersonQualificationSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[第三方人员资质]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsPersonQualificationSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnitsPersonQualification> existingList = thirdUnitsPersonQualificationMapper.selectList(
                Wrappers.<ThirdUnitsPersonQualification>lambdaQuery()
                    .select(ThirdUnitsPersonQualification::getId, ThirdUnitsPersonQualification::getExternalId, ThirdUnitsPersonQualification::getCertFile)
                    .in(ThirdUnitsPersonQualification::getExternalId, externalIds)
            );
            Map<String, ThirdUnitsPersonQualification> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnitsPersonQualification::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsPersonMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsPersonMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extPersonIds = syncList.stream().map(dto -> dto.getThirdUnitsPersonId() != null ? String.valueOf(dto.getThirdUnitsPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsPerson> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsPerson>lambdaQuery().select(org.dromara.domain.ThirdUnitsPerson::getId, org.dromara.domain.ThirdUnitsPerson::getExternalId).in(org.dromara.domain.ThirdUnitsPerson::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsPerson::getExternalId, org.dromara.domain.ThirdUnitsPerson::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsPersonQualification> insertList = new ArrayList<>();
            List<ThirdUnitsPersonQualification> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (ThirdUnitsPersonQualificationSyncDto dto : syncList) {
                ThirdUnitsPersonQualification oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getCertFile(),
                    oldData != null ? oldData.getCertFile() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnitsPersonQualification entity = thirdUnitsPersonQualificationSyncMapper.toEntity(dto);
                if (dto.getThirdUnitsPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getThirdUnitsPersonId()));
                    if (localPersonId != null) entity.setThirdUnitsPersonId(localPersonId);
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
                thirdUnitsPersonQualificationMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[第三方人员资质]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[第三方人员资质]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位项目合同同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsProjectContractBatch(String tenantId, List<ThirdUnitsProjectContractSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[第三方单位项目合同]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThirdUnitsProjectContractSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThirdUnitsProjectContract> existingList = thirdUnitsProjectContractMapper.selectList(
                Wrappers.<ThirdUnitsProjectContract>lambdaQuery()
                    .select(ThirdUnitsProjectContract::getId, ThirdUnitsProjectContract::getExternalId, ThirdUnitsProjectContract::getContractFile)
                    .in(ThirdUnitsProjectContract::getExternalId, externalIds)
            );
            Map<String, ThirdUnitsProjectContract> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThirdUnitsProjectContract::getExternalId, e -> e));

            List<ThirdUnitsProjectContract> insertList = new ArrayList<>();
            List<ThirdUnitsProjectContract> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (ThirdUnitsProjectContractSyncDto dto : syncList) {
                ThirdUnitsProjectContract oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理
                OpenApiOssUtils.processAttachment(
                    dto.getContractFile(),
                    oldData != null ? oldData.getContractFile() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThirdUnitsProjectContract entity = thirdUnitsProjectContractSyncMapper.toEntity(dto);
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
                thirdUnitsProjectContractMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[第三方单位项目合同]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[第三方单位项目合同]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位项目基本信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsProjectInfoBatch(String tenantId, List<ThirdUnitsProjectInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[项目基本信息]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsProjectInfoSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsProjectInfo> existingList = thirdUnitsProjectInfoMapper.selectList(Wrappers.<ThirdUnitsProjectInfo>lambdaQuery().select(ThirdUnitsProjectInfo::getId, ThirdUnitsProjectInfo::getExternalId).in(ThirdUnitsProjectInfo::getExternalId, externalIds));
            Map<String, ThirdUnitsProjectInfo> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsProjectInfo::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsProjectInfo> insertList = new ArrayList<>();
            List<ThirdUnitsProjectInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (ThirdUnitsProjectInfoSyncDto dto : syncList) {
                ThirdUnitsProjectInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsProjectInfo entity = thirdUnitsProjectInfoSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsProjectInfoMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[项目基本信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位项目人员同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsProjectPersonBatch(String tenantId, List<ThirdUnitsProjectPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[项目人员]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsProjectPersonSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsProjectPerson> existingList = thirdUnitsProjectPersonMapper.selectList(Wrappers.<ThirdUnitsProjectPerson>lambdaQuery().select(ThirdUnitsProjectPerson::getId, ThirdUnitsProjectPerson::getExternalId).in(ThirdUnitsProjectPerson::getExternalId, externalIds));
            Map<String, ThirdUnitsProjectPerson> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsProjectPerson::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.mapper.ThirdUnitsProjectInfoMapper projectInfoMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsProjectInfoMapper.class);
            org.dromara.mapper.ThirdUnitsPersonMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsPersonMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extProjectIds = syncList.stream().map(dto -> dto.getThirdUnitProjectId() != null ? String.valueOf(dto.getThirdUnitProjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getThirdUnitPersonId() != null ? String.valueOf(dto.getThirdUnitPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localProjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extProjectIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsProjectInfo> localProjects = projectInfoMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsProjectInfo>lambdaQuery().select(org.dromara.domain.ThirdUnitsProjectInfo::getId, org.dromara.domain.ThirdUnitsProjectInfo::getExternalId).in(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, extProjectIds));
                localProjectIdMap = localProjects.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, org.dromara.domain.ThirdUnitsProjectInfo::getId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsPerson> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsPerson>lambdaQuery().select(org.dromara.domain.ThirdUnitsPerson::getId, org.dromara.domain.ThirdUnitsPerson::getExternalId).in(org.dromara.domain.ThirdUnitsPerson::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsPerson::getExternalId, org.dromara.domain.ThirdUnitsPerson::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsProjectPerson> insertList = new ArrayList<>();
            List<ThirdUnitsProjectPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (ThirdUnitsProjectPersonSyncDto dto : syncList) {
                ThirdUnitsProjectPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsProjectPerson entity = thirdUnitsProjectPersonSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
                }
                if (dto.getThirdUnitProjectId() != null) {
                    Long localProjectId = localProjectIdMap.get(String.valueOf(dto.getThirdUnitProjectId()));
                    if (localProjectId != null) entity.setThirdUnitProjectId(localProjectId);
                }
                if (dto.getThirdUnitPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getThirdUnitPersonId()));
                    if (localPersonId != null) entity.setThirdUnitPersonId(localPersonId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsProjectPersonMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[项目人员]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位项目进度同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsProjectScheduleBatch(String tenantId, List<ThirdUnitsProjectScheduleSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[项目进度]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsProjectScheduleSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsProjectSchedule> existingList = thirdUnitsProjectScheduleMapper.selectList(Wrappers.<ThirdUnitsProjectSchedule>lambdaQuery().select(ThirdUnitsProjectSchedule::getId, ThirdUnitsProjectSchedule::getExternalId).in(ThirdUnitsProjectSchedule::getExternalId, externalIds));
            Map<String, ThirdUnitsProjectSchedule> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsProjectSchedule::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsProjectInfoMapper projectInfoMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsProjectInfoMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extProjectIds = syncList.stream().map(dto -> dto.getThirdUnitProjectId() != null ? String.valueOf(dto.getThirdUnitProjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localProjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extProjectIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsProjectInfo> localProjects = projectInfoMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsProjectInfo>lambdaQuery().select(org.dromara.domain.ThirdUnitsProjectInfo::getId, org.dromara.domain.ThirdUnitsProjectInfo::getExternalId).in(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, extProjectIds));
                localProjectIdMap = localProjects.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, org.dromara.domain.ThirdUnitsProjectInfo::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsProjectSchedule> insertList = new ArrayList<>();
            List<ThirdUnitsProjectSchedule> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (ThirdUnitsProjectScheduleSyncDto dto : syncList) {
                ThirdUnitsProjectSchedule oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsProjectSchedule entity = thirdUnitsProjectScheduleSyncMapper.toEntity(dto);
                if (dto.getThirdUnitProjectId() != null) {
                    Long localProjectId = localProjectIdMap.get(String.valueOf(dto.getThirdUnitProjectId()));
                    if (localProjectId != null) entity.setThirdUnitProjectId(localProjectId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsProjectScheduleMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[项目进度]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位资质同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsQualificationBatch(String tenantId, List<ThirdUnitsQualificationSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[资质]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsQualificationSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsQualification> existingList = thirdUnitsQualificationMapper.selectList(Wrappers.<ThirdUnitsQualification>lambdaQuery().select(ThirdUnitsQualification::getId, ThirdUnitsQualification::getExternalId, ThirdUnitsQualification::getCertificateFile).in(ThirdUnitsQualification::getExternalId, externalIds));
            Map<String, ThirdUnitsQualification> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsQualification::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsQualification> insertList = new ArrayList<>();
            List<ThirdUnitsQualification> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (ThirdUnitsQualificationSyncDto dto : syncList) {
                ThirdUnitsQualification oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                OpenApiOssUtils.processAttachment(dto.getCertificateFile(), oldData != null ? oldData.getCertificateFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsQualification entity = thirdUnitsQualificationSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsQualificationMapper.deleteBatchIds(deleteIdList);
            if (!obsoleteOssIds.isEmpty()) org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class).deleteWithValidByIds(obsoleteOssIds, false);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[资质]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位安全教育培训记录同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsSafetyTrainingBatch(String tenantId, List<ThirdUnitsSafetyTrainingSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[安全培训]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsSafetyTrainingSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsSafetyTraining> existingList = thirdUnitsSafetyTrainingMapper.selectList(Wrappers.<ThirdUnitsSafetyTraining>lambdaQuery().select(ThirdUnitsSafetyTraining::getId, ThirdUnitsSafetyTraining::getExternalId).in(ThirdUnitsSafetyTraining::getExternalId, externalIds));
            Map<String, ThirdUnitsSafetyTraining> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsSafetyTraining::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.mapper.ThirdUnitsPersonMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsPersonMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getThirdPersonId() != null ? String.valueOf(dto.getThirdPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsPerson> localPersons = personMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsPerson>lambdaQuery().select(org.dromara.domain.ThirdUnitsPerson::getId, org.dromara.domain.ThirdUnitsPerson::getExternalId).in(org.dromara.domain.ThirdUnitsPerson::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsPerson::getExternalId, org.dromara.domain.ThirdUnitsPerson::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsSafetyTraining> insertList = new ArrayList<>();
            List<ThirdUnitsSafetyTraining> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (ThirdUnitsSafetyTrainingSyncDto dto : syncList) {
                ThirdUnitsSafetyTraining oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsSafetyTraining entity = thirdUnitsSafetyTrainingSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
                }
                if (dto.getThirdPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getThirdPersonId()));
                    if (localPersonId != null) entity.setThirdPersonId(localPersonId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsSafetyTrainingMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[安全培训]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方单位服务记录登记同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsServiceRecordBatch(String tenantId, List<ThirdUnitsServiceRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[服务记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsServiceRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsServiceRecord> existingList = thirdUnitsServiceRecordMapper.selectList(Wrappers.<ThirdUnitsServiceRecord>lambdaQuery().select(ThirdUnitsServiceRecord::getId, ThirdUnitsServiceRecord::getExternalId, ThirdUnitsServiceRecord::getAttachment).in(ThirdUnitsServiceRecord::getExternalId, externalIds));
            Map<String, ThirdUnitsServiceRecord> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsServiceRecord::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.mapper.ThirdUnitsProjectInfoMapper projectInfoMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsProjectInfoMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extProjectIds = syncList.stream().map(dto -> dto.getThirdUnitProjectId() != null ? String.valueOf(dto.getThirdUnitProjectId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localProjectIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extProjectIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnitsProjectInfo> localProjects = projectInfoMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnitsProjectInfo>lambdaQuery().select(org.dromara.domain.ThirdUnitsProjectInfo::getId, org.dromara.domain.ThirdUnitsProjectInfo::getExternalId).in(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, extProjectIds));
                localProjectIdMap = localProjects.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnitsProjectInfo::getExternalId, org.dromara.domain.ThirdUnitsProjectInfo::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsServiceRecord> insertList = new ArrayList<>();
            List<ThirdUnitsServiceRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (ThirdUnitsServiceRecordSyncDto dto : syncList) {
                ThirdUnitsServiceRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                OpenApiOssUtils.processAttachment(dto.getAttachment(), oldData != null ? oldData.getAttachment() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsServiceRecord entity = thirdUnitsServiceRecordSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
                }
                if (dto.getThirdUnitProjectId() != null) {
                    Long localProjectId = localProjectIdMap.get(String.valueOf(dto.getThirdUnitProjectId()));
                    if (localProjectId != null) entity.setThirdUnitProjectId(localProjectId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsServiceRecordMapper.deleteBatchIds(deleteIdList);
            if (!obsoleteOssIds.isEmpty()) org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class).deleteWithValidByIds(obsoleteOssIds, false);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[服务记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 第三方违规记录登记同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThirdUnitsViolationRecordsBatch(String tenantId, List<ThirdUnitsViolationRecordsSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[违规记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            List<String> externalIds = syncList.stream().map(ThirdUnitsViolationRecordsSyncDto::getExternalId).collect(Collectors.toList());
            List<ThirdUnitsViolationRecords> existingList = thirdUnitsViolationRecordsMapper.selectList(Wrappers.<ThirdUnitsViolationRecords>lambdaQuery().select(ThirdUnitsViolationRecords::getId, ThirdUnitsViolationRecords::getExternalId).in(ThirdUnitsViolationRecords::getExternalId, externalIds));
            Map<String, ThirdUnitsViolationRecords> existingMap = existingList.stream().collect(Collectors.toMap(ThirdUnitsViolationRecords::getExternalId, e -> e));

            org.dromara.mapper.ThirdUnitsMapper thirdUnitsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThirdUnitsMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extThirdUnitIds = syncList.stream().map(dto -> dto.getThirdUnitId() != null ? String.valueOf(dto.getThirdUnitId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localThirdUnitIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extThirdUnitIds.isEmpty()) {
                List<org.dromara.domain.ThirdUnits> localThirdUnits = thirdUnitsMapper.selectList(Wrappers.<org.dromara.domain.ThirdUnits>lambdaQuery().select(org.dromara.domain.ThirdUnits::getId, org.dromara.domain.ThirdUnits::getExternalId).in(org.dromara.domain.ThirdUnits::getExternalId, extThirdUnitIds));
                localThirdUnitIdMap = localThirdUnits.stream().collect(Collectors.toMap(org.dromara.domain.ThirdUnits::getExternalId, org.dromara.domain.ThirdUnits::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThirdUnitsViolationRecords> insertList = new ArrayList<>();
            List<ThirdUnitsViolationRecords> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (ThirdUnitsViolationRecordsSyncDto dto : syncList) {
                ThirdUnitsViolationRecords oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                ThirdUnitsViolationRecords entity = thirdUnitsViolationRecordsSyncMapper.toEntity(dto);
                if (dto.getThirdUnitId() != null) {
                    Long localThirdUnitId = localThirdUnitIdMap.get(String.valueOf(dto.getThirdUnitId()));
                    if (localThirdUnitId != null) entity.setThirdUnitId(localThirdUnitId);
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
            if (!deleteIdList.isEmpty()) thirdUnitsViolationRecordsMapper.deleteBatchIds(deleteIdList);
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[违规记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
