package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.ThreeInputTask;
import org.dromara.mapper.ThreeInputTaskMapper;
import org.dromara.openapi.convert.ThreeInputTaskSyncMapper;
import org.dromara.openapi.domain.dto.ThreeInputTaskSyncDto;

import org.dromara.domain.ThreeInputTaskCheckItem;
import org.dromara.mapper.ThreeInputTaskCheckItemMapper;
import org.dromara.openapi.convert.ThreeInputTaskCheckItemSyncMapper;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckItemSyncDto;

import org.dromara.domain.ThreeInputTaskCheckScore;
import org.dromara.mapper.ThreeInputTaskCheckScoreMapper;
import org.dromara.openapi.convert.ThreeInputTaskCheckScoreSyncMapper;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckScoreSyncDto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class OpenApiThreeService {

    private final ThreeInputTaskMapper threeInputTaskMapper;
    private final ThreeInputTaskSyncMapper threeInputTaskSyncMapper;

    private final ThreeInputTaskCheckItemMapper threeInputTaskCheckItemMapper;
    private final ThreeInputTaskCheckItemSyncMapper threeInputTaskCheckItemSyncMapper;

    private final ThreeInputTaskCheckScoreMapper threeInputTaskCheckScoreMapper;
    private final ThreeInputTaskCheckScoreSyncMapper threeInputTaskCheckScoreSyncMapper;

    /**
     * 三录入-检查任务同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThreeInputTaskBatch(String tenantId, List<ThreeInputTaskSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[三录入-检查任务]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThreeInputTaskSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThreeInputTask> existingList = threeInputTaskMapper.selectList(
                Wrappers.<ThreeInputTask>lambdaQuery()
                    .select(ThreeInputTask::getId, ThreeInputTask::getExternalId)
                    .in(ThreeInputTask::getExternalId, externalIds)
            );
            Map<String, ThreeInputTask> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThreeInputTask::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThreeInputTask> insertList = new ArrayList<>();
            List<ThreeInputTask> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThreeInputTaskSyncDto dto : syncList) {
                ThreeInputTask oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThreeInputTask entity = threeInputTaskSyncMapper.toEntity(dto);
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
                threeInputTaskMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[三录入-检查任务]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[三录入-检查任务]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 三录入-检查项信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThreeInputTaskCheckItemBatch(String tenantId, List<ThreeInputTaskCheckItemSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[三录入-检查项信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThreeInputTaskCheckItemSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThreeInputTaskCheckItem> existingList = threeInputTaskCheckItemMapper.selectList(
                Wrappers.<ThreeInputTaskCheckItem>lambdaQuery()
                    .select(ThreeInputTaskCheckItem::getId, ThreeInputTaskCheckItem::getExternalId)
                    .in(ThreeInputTaskCheckItem::getExternalId, externalIds)
            );
            Map<String, ThreeInputTaskCheckItem> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThreeInputTaskCheckItem::getExternalId, e -> e));

            org.dromara.mapper.ThreeInputTaskMapper taskMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThreeInputTaskMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extTaskIds = syncList.stream().map(dto -> dto.getTaskId() != null ? String.valueOf(dto.getTaskId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localTaskIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extTaskIds.isEmpty()) {
                List<org.dromara.domain.ThreeInputTask> localTasks = taskMapper.selectList(Wrappers.<org.dromara.domain.ThreeInputTask>lambdaQuery().select(org.dromara.domain.ThreeInputTask::getId, org.dromara.domain.ThreeInputTask::getExternalId).in(org.dromara.domain.ThreeInputTask::getExternalId, extTaskIds));
                localTaskIdMap = localTasks.stream().collect(Collectors.toMap(org.dromara.domain.ThreeInputTask::getExternalId, org.dromara.domain.ThreeInputTask::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThreeInputTaskCheckItem> insertList = new ArrayList<>();
            List<ThreeInputTaskCheckItem> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThreeInputTaskCheckItemSyncDto dto : syncList) {
                ThreeInputTaskCheckItem oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThreeInputTaskCheckItem entity = threeInputTaskCheckItemSyncMapper.toEntity(dto);
                if (dto.getTaskId() != null) {
                    Long localTaskId = localTaskIdMap.get(String.valueOf(dto.getTaskId()));
                    if (localTaskId != null) entity.setTaskId(localTaskId);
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
                threeInputTaskCheckItemMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[三录入-检查项信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[三录入-检查项信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 三录入-检查项评分细则信息同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncThreeInputTaskCheckScoreBatch(String tenantId, List<ThreeInputTaskCheckScoreSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;

        log.info("【API对接】收到企业[TenantId={}]的[三录入-检查项评分细则信息]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(ThreeInputTaskCheckScoreSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<ThreeInputTaskCheckScore> existingList = threeInputTaskCheckScoreMapper.selectList(
                Wrappers.<ThreeInputTaskCheckScore>lambdaQuery()
                    .select(ThreeInputTaskCheckScore::getId, ThreeInputTaskCheckScore::getExternalId)
                    .in(ThreeInputTaskCheckScore::getExternalId, externalIds)
            );
            Map<String, ThreeInputTaskCheckScore> existingMap = existingList.stream()
                .collect(Collectors.toMap(ThreeInputTaskCheckScore::getExternalId, e -> e));

            org.dromara.mapper.ThreeInputTaskMapper taskMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThreeInputTaskMapper.class);
            org.dromara.mapper.ThreeInputTaskCheckItemMapper checkItemMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ThreeInputTaskCheckItemMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extTaskIds = syncList.stream().map(dto -> dto.getTaskId() != null ? String.valueOf(dto.getTaskId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extCheckItemIds = syncList.stream().map(dto -> dto.getCheckItemId() != null ? String.valueOf(dto.getCheckItemId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());

            java.util.Map<String, Long> localTaskIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localCheckItemIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extTaskIds.isEmpty()) {
                List<org.dromara.domain.ThreeInputTask> localTasks = taskMapper.selectList(Wrappers.<org.dromara.domain.ThreeInputTask>lambdaQuery().select(org.dromara.domain.ThreeInputTask::getId, org.dromara.domain.ThreeInputTask::getExternalId).in(org.dromara.domain.ThreeInputTask::getExternalId, extTaskIds));
                localTaskIdMap = localTasks.stream().collect(Collectors.toMap(org.dromara.domain.ThreeInputTask::getExternalId, org.dromara.domain.ThreeInputTask::getId));
            }
            if (!extCheckItemIds.isEmpty()) {
                List<org.dromara.domain.ThreeInputTaskCheckItem> localCheckItems = checkItemMapper.selectList(Wrappers.<org.dromara.domain.ThreeInputTaskCheckItem>lambdaQuery().select(org.dromara.domain.ThreeInputTaskCheckItem::getId, org.dromara.domain.ThreeInputTaskCheckItem::getExternalId).in(org.dromara.domain.ThreeInputTaskCheckItem::getExternalId, extCheckItemIds));
                localCheckItemIdMap = localCheckItems.stream().collect(Collectors.toMap(org.dromara.domain.ThreeInputTaskCheckItem::getExternalId, org.dromara.domain.ThreeInputTaskCheckItem::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<ThreeInputTaskCheckScore> insertList = new ArrayList<>();
            List<ThreeInputTaskCheckScore> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (ThreeInputTaskCheckScoreSyncDto dto : syncList) {
                ThreeInputTaskCheckScore oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                ThreeInputTaskCheckScore entity = threeInputTaskCheckScoreSyncMapper.toEntity(dto);
                if (dto.getTaskId() != null) {
                    Long localTaskId = localTaskIdMap.get(String.valueOf(dto.getTaskId()));
                    if (localTaskId != null) entity.setTaskId(localTaskId);
                }
                if (dto.getCheckItemId() != null) {
                    Long localCheckItemId = localCheckItemIdMap.get(String.valueOf(dto.getCheckItemId()));
                    if (localCheckItemId != null) entity.setCheckItemId(localCheckItemId);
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
                threeInputTaskCheckScoreMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[三录入-检查项评分细则信息]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[三录入-检查项评分细则信息]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
