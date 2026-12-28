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
public class OpenApiCloseService {

    /**
     * 人员通行记录 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncClosePersonAccessRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.ClosePersonAccessRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[人员通行记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.ClosePersonAccessRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.ClosePersonAccessRecordMapper.class);
            org.dromara.openapi.convert.ClosePersonAccessRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.ClosePersonAccessRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.ClosePersonAccessRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.ClosePersonAccessRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.ClosePersonAccessRecord>lambdaQuery().select(org.dromara.domain.ClosePersonAccessRecord::getId, org.dromara.domain.ClosePersonAccessRecord::getExternalId, org.dromara.domain.ClosePersonAccessRecord::getPic).in(org.dromara.domain.ClosePersonAccessRecord::getExternalId, externalIds));
            Map<String, org.dromara.domain.ClosePersonAccessRecord> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.ClosePersonAccessRecord::getExternalId, e -> e));
            List<org.dromara.domain.ClosePersonAccessRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.ClosePersonAccessRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.ClosePersonAccessRecordSyncDto dto : syncList) {
                org.dromara.domain.ClosePersonAccessRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getPic(), oldData != null ? oldData.getPic() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.ClosePersonAccessRecord entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[人员通行记录]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[人员通行记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 车辆通行记录 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncCloseCarAccessRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.CloseCarAccessRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[车辆通行记录]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.CloseCarAccessRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.CloseCarAccessRecordMapper.class);
            org.dromara.openapi.convert.CloseCarAccessRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.CloseCarAccessRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.CloseCarAccessRecordSyncDto::getExternalId).collect(Collectors.toList());
            List<org.dromara.domain.CloseCarAccessRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.CloseCarAccessRecord>lambdaQuery().select(org.dromara.domain.CloseCarAccessRecord::getId, org.dromara.domain.CloseCarAccessRecord::getExternalId, org.dromara.domain.CloseCarAccessRecord::getPic).in(org.dromara.domain.CloseCarAccessRecord::getExternalId, externalIds));
            Map<String, org.dromara.domain.CloseCarAccessRecord> existingMap = existingList.stream().collect(Collectors.toMap(org.dromara.domain.CloseCarAccessRecord::getExternalId, e -> e));
            List<org.dromara.domain.CloseCarAccessRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.CloseCarAccessRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.CloseCarAccessRecordSyncDto dto : syncList) {
                org.dromara.domain.CloseCarAccessRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getPic(), oldData != null ? oldData.getPic() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.CloseCarAccessRecord entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[车辆通行记录]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[车辆通行记录]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
