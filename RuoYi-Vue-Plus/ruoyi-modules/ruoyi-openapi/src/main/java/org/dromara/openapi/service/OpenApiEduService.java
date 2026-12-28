package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.EduTrainPlan;
import org.dromara.mapper.EduTrainPlanMapper;
import org.dromara.openapi.domain.dto.EduTrainPlanSyncDto;
import org.dromara.openapi.convert.EduTrainPlanSyncMapper;
import org.dromara.domain.EduTrainPerson;
import org.dromara.mapper.EduTrainPersonMapper;
import org.dromara.openapi.domain.dto.EduTrainPersonSyncDto;
import org.dromara.openapi.convert.EduTrainPersonSyncMapper;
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
public class OpenApiEduService {

    private final EduTrainPlanMapper eduTrainPlanMapper;
    private final EduTrainPlanSyncMapper eduTrainPlanSyncMapper;

    private final EduTrainPersonMapper eduTrainPersonMapper;
    private final EduTrainPersonSyncMapper eduTrainPersonSyncMapper;

    /**
     * EduTrainPlan 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEduTrainPlanBatch(String tenantId, List<EduTrainPlanSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) {
            return;
        }

        log.info("【API对接】收到企业[TenantId={}]的[安全教育培训计划]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EduTrainPlanSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EduTrainPlan> existingList = eduTrainPlanMapper.selectList(
                Wrappers.<EduTrainPlan>lambdaQuery()
                    .select(EduTrainPlan::getId, EduTrainPlan::getExternalId, EduTrainPlan::getTrainMaterialDocument)
                    .in(EduTrainPlan::getExternalId, externalIds)
            );
            Map<String, EduTrainPlan> existingMap = existingList.stream()
                .collect(Collectors.toMap(EduTrainPlan::getExternalId, e -> e));

            List<EduTrainPlan> insertList = new ArrayList<>();
            List<EduTrainPlan> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (EduTrainPlanSyncDto dto : syncList) {
                EduTrainPlan oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理：培训资料附件
                OpenApiOssUtils.processAttachment(
                    dto.getTrainMaterialDocument(),
                    oldData != null ? oldData.getTrainMaterialDocument() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EduTrainPlan entity = eduTrainPlanSyncMapper.toEntity(dto);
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
                eduTrainPlanMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[安全教育培训计划]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[安全教育培训计划]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * EduTrainPerson 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncEduTrainPersonBatch(String tenantId, List<EduTrainPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) {
            return;
        }

        log.info("【API对接】收到企业[TenantId={}]的[安全培训人员考试记录]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            List<String> externalIds = syncList.stream()
                .map(EduTrainPersonSyncDto::getExternalId)
                .collect(Collectors.toList());

            List<EduTrainPerson> existingList = eduTrainPersonMapper.selectList(
                Wrappers.<EduTrainPerson>lambdaQuery()
                    .select(EduTrainPerson::getId, EduTrainPerson::getExternalId)
                    .in(EduTrainPerson::getExternalId, externalIds)
            );
            Map<String, EduTrainPerson> existingMap = existingList.stream()
                .collect(Collectors.toMap(EduTrainPerson::getExternalId, e -> e));

            org.dromara.mapper.EduTrainPlanMapper trainPlanMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.EduTrainPlanMapper.class);
            List<String> extTrainIds = syncList.stream().map(dto -> dto.getTrainId() != null ? String.valueOf(dto.getTrainId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(Collectors.toList());
            java.util.Map<String, Long> localTrainIdMap = new java.util.HashMap<>();
            if (!extTrainIds.isEmpty()) {
                List<org.dromara.domain.EduTrainPlan> localTrains = trainPlanMapper.selectList(Wrappers.<org.dromara.domain.EduTrainPlan>lambdaQuery().select(org.dromara.domain.EduTrainPlan::getId, org.dromara.domain.EduTrainPlan::getExternalId).in(org.dromara.domain.EduTrainPlan::getExternalId, extTrainIds));
                localTrainIdMap = localTrains.stream().collect(Collectors.toMap(org.dromara.domain.EduTrainPlan::getExternalId, org.dromara.domain.EduTrainPlan::getId));
            }

            List<EduTrainPerson> insertList = new ArrayList<>();
            List<EduTrainPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();

            for (EduTrainPersonSyncDto dto : syncList) {
                EduTrainPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                EduTrainPerson entity = eduTrainPersonSyncMapper.toEntity(dto);
                if (dto.getTrainId() != null) {
                    Long localTrainId = localTrainIdMap.get(String.valueOf(dto.getTrainId()));
                    if (localTrainId != null) entity.setTrainId(localTrainId);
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
                eduTrainPersonMapper.deleteBatchIds(deleteIdList);
            }

            log.info("【API对接】企业[TenantId={}]的[安全培训人员考试记录]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[安全培训人员考试记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }
}
