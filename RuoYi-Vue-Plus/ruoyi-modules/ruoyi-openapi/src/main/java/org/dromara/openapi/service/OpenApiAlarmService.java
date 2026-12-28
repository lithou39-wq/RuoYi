package org.dromara.openapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class OpenApiAlarmService {

    /**
     * 区域报警 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsZoneAlarmBatch(String tenantId, List<org.dromara.openapi.domain.dto.PlsZoneAlarmSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[区域报警]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.PlsZoneAlarmMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsZoneAlarmMapper.class);
            org.dromara.openapi.convert.PlsZoneAlarmSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.PlsZoneAlarmSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.PlsZoneAlarmSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.PlsZoneAlarm> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsZoneAlarm>lambdaQuery().select(org.dromara.domain.PlsZoneAlarm::getId, org.dromara.domain.PlsZoneAlarm::getExternalId).in(org.dromara.domain.PlsZoneAlarm::getExternalId, externalIds));
            Map<String, org.dromara.domain.PlsZoneAlarm> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.PlsZoneAlarm::getExternalId, e -> e));
            List<org.dromara.domain.PlsZoneAlarm> insertList = new ArrayList<>();
            List<org.dromara.domain.PlsZoneAlarm> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.PlsZoneAlarmSyncDto dto : syncList) {
                org.dromara.domain.PlsZoneAlarm oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.PlsZoneAlarm entity = syncMap.toEntity(dto);
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[区域报警]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[区域报警]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 人员报警 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsPersonAlarmBatch(String tenantId, List<org.dromara.openapi.domain.dto.PlsPersonAlarmSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[人员报警]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.PlsPersonAlarmMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsPersonAlarmMapper.class);
            org.dromara.openapi.convert.PlsPersonAlarmSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.PlsPersonAlarmSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.PlsPersonAlarmSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.PlsPersonAlarm> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsPersonAlarm>lambdaQuery().select(org.dromara.domain.PlsPersonAlarm::getId, org.dromara.domain.PlsPersonAlarm::getExternalId).in(org.dromara.domain.PlsPersonAlarm::getExternalId, externalIds));
            Map<String, org.dromara.domain.PlsPersonAlarm> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.PlsPersonAlarm::getExternalId, e -> e));

            org.dromara.mapper.PlsZoneInfoMapper zoneMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsZoneInfoMapper.class);
            List<String> extZoneIds = syncList.stream().map(dto -> dto.getZoneId() != null ? String.valueOf(dto.getZoneId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localZoneIdMap = new java.util.HashMap<>();
            if (!extZoneIds.isEmpty()) {
                List<org.dromara.domain.PlsZoneInfo> localZones = zoneMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsZoneInfo>lambdaQuery().select(org.dromara.domain.PlsZoneInfo::getId, org.dromara.domain.PlsZoneInfo::getExternalId).in(org.dromara.domain.PlsZoneInfo::getExternalId, extZoneIds));
                localZoneIdMap = localZones.stream().collect(Collectors.toMap(org.dromara.domain.PlsZoneInfo::getExternalId, org.dromara.domain.PlsZoneInfo::getId));
            }

            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getPersonId() != null ? String.valueOf(dto.getPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }

            List<org.dromara.domain.PlsPersonAlarm> insertList = new ArrayList<>();
            List<org.dromara.domain.PlsPersonAlarm> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.PlsPersonAlarmSyncDto dto : syncList) {
                org.dromara.domain.PlsPersonAlarm oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.PlsPersonAlarm entity = syncMap.toEntity(dto);
                if (dto.getZoneId() != null) {
                    Long localZoneId = localZoneIdMap.get(String.valueOf(dto.getZoneId()));
                    if (localZoneId != null) entity.setZoneId(localZoneId);
                }
                if (dto.getPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getPersonId()));
                    if (localPersonId != null) entity.setPersonId(localPersonId);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[人员报警]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[人员报警]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 人员聚集报警 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsGatherAlarmBatch(String tenantId, List<org.dromara.openapi.domain.dto.PlsGatherAlarmSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[人员聚集报警]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.PlsGatherAlarmMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsGatherAlarmMapper.class);
            org.dromara.openapi.convert.PlsGatherAlarmSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.PlsGatherAlarmSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.PlsGatherAlarmSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.PlsGatherAlarm> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsGatherAlarm>lambdaQuery().select(org.dromara.domain.PlsGatherAlarm::getId, org.dromara.domain.PlsGatherAlarm::getExternalId).in(org.dromara.domain.PlsGatherAlarm::getExternalId, externalIds));
            Map<String, org.dromara.domain.PlsGatherAlarm> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.PlsGatherAlarm::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.PlsGatherAlarm> insertList = new ArrayList<>();
            List<org.dromara.domain.PlsGatherAlarm> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.PlsGatherAlarmSyncDto dto : syncList) {
                org.dromara.domain.PlsGatherAlarm oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.PlsGatherAlarm entity = syncMap.toEntity(dto);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[人员聚集报警]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[人员聚集报警]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 聚集报警人员 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncPlsGatherAlarmPersonBatch(String tenantId, List<org.dromara.openapi.domain.dto.PlsGatherAlarmPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[聚集报警人员]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.PlsGatherAlarmPersonMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsGatherAlarmPersonMapper.class);
            org.dromara.openapi.convert.PlsGatherAlarmPersonSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.PlsGatherAlarmPersonSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.PlsGatherAlarmPersonSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.PlsGatherAlarmPerson> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsGatherAlarmPerson>lambdaQuery().select(org.dromara.domain.PlsGatherAlarmPerson::getId, org.dromara.domain.PlsGatherAlarmPerson::getExternalId).in(org.dromara.domain.PlsGatherAlarmPerson::getExternalId, externalIds));
            Map<String, org.dromara.domain.PlsGatherAlarmPerson> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.PlsGatherAlarmPerson::getExternalId, e -> e));

            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getPersonId() != null ? String.valueOf(dto.getPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }

            org.dromara.mapper.PlsGatherAlarmMapper gatherAlarmMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.PlsGatherAlarmMapper.class);
            List<String> extGatherAlarmIds = syncList.stream().map(dto -> dto.getGatherAlarmId() != null ? String.valueOf(dto.getGatherAlarmId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localGatherAlarmIdMap = new java.util.HashMap<>();
            if (!extGatherAlarmIds.isEmpty()) {
                List<org.dromara.domain.PlsGatherAlarm> localGatherAlarms = gatherAlarmMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.PlsGatherAlarm>lambdaQuery().select(org.dromara.domain.PlsGatherAlarm::getId, org.dromara.domain.PlsGatherAlarm::getExternalId).in(org.dromara.domain.PlsGatherAlarm::getExternalId, extGatherAlarmIds));
                localGatherAlarmIdMap = localGatherAlarms.stream().collect(Collectors.toMap(org.dromara.domain.PlsGatherAlarm::getExternalId, org.dromara.domain.PlsGatherAlarm::getId));
            }

            List<org.dromara.domain.PlsGatherAlarmPerson> insertList = new ArrayList<>();
            List<org.dromara.domain.PlsGatherAlarmPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.PlsGatherAlarmPersonSyncDto dto : syncList) {
                org.dromara.domain.PlsGatherAlarmPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.PlsGatherAlarmPerson entity = syncMap.toEntity(dto);
                if (dto.getPersonId() != null) {
                    Long localPersonId = localPersonIdMap.get(String.valueOf(dto.getPersonId()));
                    if (localPersonId != null) entity.setPersonId(localPersonId);
                }
                if (dto.getGatherAlarmId() != null) {
                    Long localGatherAlarmId = localGatherAlarmIdMap.get(String.valueOf(dto.getGatherAlarmId()));
                    if (localGatherAlarmId != null) entity.setGatherAlarmId(localGatherAlarmId);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[聚集报警人员]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[聚集报警人员]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 传感器报警记录 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncAlarmSensorAlarmRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.AlarmSensorAlarmRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[传感器报警记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.AlarmSensorAlarmRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.AlarmSensorAlarmRecordMapper.class);
            org.dromara.openapi.convert.AlarmSensorAlarmRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.AlarmSensorAlarmRecordSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.AlarmSensorAlarmRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.AlarmSensorAlarmRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.AlarmSensorAlarmRecord>lambdaQuery().select(org.dromara.domain.AlarmSensorAlarmRecord::getId, org.dromara.domain.AlarmSensorAlarmRecord::getExternalId).in(org.dromara.domain.AlarmSensorAlarmRecord::getExternalId, externalIds));
            Map<String, org.dromara.domain.AlarmSensorAlarmRecord> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.AlarmSensorAlarmRecord::getExternalId, e -> e));

            org.dromara.mapper.BaseSensorMapper sensorMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseSensorMapper.class);
            List<String> extIndicatorIds = syncList.stream().map(dto -> dto.getIndicatorId() != null ? String.valueOf(dto.getIndicatorId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localIndicatorIdMap = new java.util.HashMap<>();
            if (!extIndicatorIds.isEmpty()) {
                List<org.dromara.domain.BaseSensor> localSensors = sensorMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseSensor>lambdaQuery().select(org.dromara.domain.BaseSensor::getId, org.dromara.domain.BaseSensor::getExternalId).in(org.dromara.domain.BaseSensor::getExternalId, extIndicatorIds));
                localIndicatorIdMap = localSensors.stream().collect(Collectors.toMap(org.dromara.domain.BaseSensor::getExternalId, org.dromara.domain.BaseSensor::getId));
            }

            List<org.dromara.domain.AlarmSensorAlarmRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.AlarmSensorAlarmRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.AlarmSensorAlarmRecordSyncDto dto : syncList) {
                org.dromara.domain.AlarmSensorAlarmRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.AlarmSensorAlarmRecord entity = syncMap.toEntity(dto);
                if (dto.getIndicatorId() != null) {
                    Long localIndicatorId = localIndicatorIdMap.get(String.valueOf(dto.getIndicatorId()));
                    if (localIndicatorId != null) entity.setIndicatorId(localIndicatorId);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[传感器报警记录]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[传感器报警记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 视频报警记录 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncAlarmVideoAlarmRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.AlarmVideoAlarmRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[视频报警记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.AlarmVideoAlarmRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.AlarmVideoAlarmRecordMapper.class);
            org.dromara.openapi.convert.AlarmVideoAlarmRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.AlarmVideoAlarmRecordSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.AlarmVideoAlarmRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.AlarmVideoAlarmRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.AlarmVideoAlarmRecord>lambdaQuery().select(org.dromara.domain.AlarmVideoAlarmRecord::getId, org.dromara.domain.AlarmVideoAlarmRecord::getExternalId).in(org.dromara.domain.AlarmVideoAlarmRecord::getExternalId, externalIds));
            Map<String, org.dromara.domain.AlarmVideoAlarmRecord> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.AlarmVideoAlarmRecord::getExternalId, e -> e));

            org.dromara.mapper.BaseVideoMapper videoMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseVideoMapper.class);
            List<String> extVideoIds = syncList.stream().map(dto -> dto.getVideoId() != null ? String.valueOf(dto.getVideoId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localVideoIdMap = new java.util.HashMap<>();
            if (!extVideoIds.isEmpty()) {
                List<org.dromara.domain.BaseVideo> localVideos = videoMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseVideo>lambdaQuery().select(org.dromara.domain.BaseVideo::getId, org.dromara.domain.BaseVideo::getExternalId).in(org.dromara.domain.BaseVideo::getExternalId, extVideoIds));
                localVideoIdMap = localVideos.stream().collect(Collectors.toMap(org.dromara.domain.BaseVideo::getExternalId, org.dromara.domain.BaseVideo::getId));
            }

            List<org.dromara.domain.AlarmVideoAlarmRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.AlarmVideoAlarmRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.AlarmVideoAlarmRecordSyncDto dto : syncList) {
                org.dromara.domain.AlarmVideoAlarmRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.AlarmVideoAlarmRecord entity = syncMap.toEntity(dto);
                if (dto.getVideoId() != null) {
                    Long localVideoId = localVideoIdMap.get(String.valueOf(dto.getVideoId()));
                    if (localVideoId != null) entity.setVideoId(localVideoId);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[视频报警记录]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[视频报警记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 报警处理记录 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncAlarmDealAlarmRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.AlarmDealAlarmRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[报警处理记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.AlarmDealAlarmRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.AlarmDealAlarmRecordMapper.class);
            org.dromara.openapi.convert.AlarmDealAlarmRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.AlarmDealAlarmRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.AlarmDealAlarmRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.AlarmDealAlarmRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.AlarmDealAlarmRecord>lambdaQuery().select(org.dromara.domain.AlarmDealAlarmRecord::getId, org.dromara.domain.AlarmDealAlarmRecord::getExternalId, org.dromara.domain.AlarmDealAlarmRecord::getDealSituation).in(org.dromara.domain.AlarmDealAlarmRecord::getExternalId, externalIds));
            Map<String, org.dromara.domain.AlarmDealAlarmRecord> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.AlarmDealAlarmRecord::getExternalId, e -> e));
            List<org.dromara.domain.AlarmDealAlarmRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.AlarmDealAlarmRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.AlarmDealAlarmRecordSyncDto dto : syncList) {
                org.dromara.domain.AlarmDealAlarmRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getDealSituation(), oldData != null ? oldData.getDealSituation() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.AlarmDealAlarmRecord entity = syncMap.toEntity(dto);
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[报警处理记录]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[报警处理记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
