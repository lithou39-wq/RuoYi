package org.dromara.openapi.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.BaseDanger;
import org.dromara.mapper.BaseDangerMapper;
import org.dromara.openapi.domain.dto.BaseDangerSyncDto;
import org.dromara.openapi.convert.BaseDangerSyncMapper;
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
public class OpenApiBaseInfoService {

    private final BaseDangerMapper baseDangerMapper;
    private final BaseDangerSyncMapper syncMapper;

    /**
     * 重大危险源-智能全自动同步 (增/改/删)
     * 此处的上下文已经被 Controller 里的 TenantHelper 切换到了对应的企业沙箱中
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDangerBatch(String tenantId, List<BaseDangerSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) {
            return;
        }

        log.info("【API对接】收到企业[TenantId={}]的[重大危险源]同步请求，共 {} 条数据", tenantId, syncList.size());

        try {
            // 1. 提取本次所有外部传进来的 external_id
            List<String> externalIds = syncList.stream()
                .map(BaseDangerSyncDto::getExternalId)
                .collect(Collectors.toList());

            // 2. 查出库里现有的数据，建立 [外部ID -> 实体] 的映射（需要取attachmentPath用于附件比对）
            List<BaseDanger> existingList = baseDangerMapper.selectList(
                Wrappers.<BaseDanger>lambdaQuery()
                    .select(BaseDanger::getId, BaseDanger::getExternalId, BaseDanger::getAttachmentPath)
                    .in(BaseDanger::getExternalId, externalIds)
            );
            Map<String, BaseDanger> existingMap = existingList.stream()
                .collect(Collectors.toMap(BaseDanger::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(Collectors.toList());
            Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            // 3. 遍历并分流为【新增集合】、【修改集合】与【删除集合】
            List<BaseDanger> insertList = new ArrayList<>();
            List<BaseDanger> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();

            for (BaseDangerSyncDto dto : syncList) {
                BaseDanger oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;

                // 附件处理：新旧比对、僵尸文件清理
                OpenApiOssUtils.processAttachment(
                    dto.getAttachmentPath(),
                    oldData != null ? oldData.getAttachmentPath() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);

                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) {
                        deleteIdList.add(existId);
                    }
                    continue;
                }

                BaseDanger entity = syncMapper.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
                }
                
                if (existId != null) {
                    entity.setId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }

            // 4. 执行真正的批量操作
            if (!insertList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            }
            if (!updateList.isEmpty()) {
                com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            }
            if (!deleteIdList.isEmpty()) {
                baseDangerMapper.deleteBatchIds(deleteIdList);
            }
            if (!obsoleteOssIds.isEmpty()) {
                org.dromara.system.service.ISysOssService sysOssService =
                    org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }

            log.info("【API对接】企业[TenantId={}]的[重大危险源]同步成功！新增:{}条，修改:{}条，删除:{}条",
                     tenantId, insertList.size(), updateList.size(), deleteIdList.size());

        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[重大危险源]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }


    // ==========================================
    /**
     * BaseCompanyCertificate 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseCompanyCertificateBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseCompanyCertificateSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseCompanyCertificate]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseCompanyCertificateMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseCompanyCertificateMapper.class);
            org.dromara.openapi.convert.BaseCompanyCertificateSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseCompanyCertificateSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseCompanyCertificateSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseCompanyCertificate> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseCompanyCertificate>lambdaQuery().select(org.dromara.domain.BaseCompanyCertificate::getId, org.dromara.domain.BaseCompanyCertificate::getExternalId, org.dromara.domain.BaseCompanyCertificate::getSsoId).in(org.dromara.domain.BaseCompanyCertificate::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseCompanyCertificate> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseCompanyCertificate::getExternalId, e -> e));
            List<org.dromara.domain.BaseCompanyCertificate> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseCompanyCertificate> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseCompanyCertificateSyncDto dto : syncList) {
                org.dromara.domain.BaseCompanyCertificate oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(
                    dto.getSsoId() != null ? dto.getSsoId().toString() : null,
                    oldData != null && oldData.getSsoId() != null ? oldData.getSsoId().toString() : null,
                    "1".equals(dto.getDelFlag()),
                    obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseCompanyCertificate entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BaseCompanyCertificate]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseCompanyCertificate]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseCompanyProjectRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseCompanyProjectRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseCompanyProjectRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseCompanyProjectRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseCompanyProjectRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseCompanyProjectRecordMapper.class);
            org.dromara.openapi.convert.BaseCompanyProjectRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseCompanyProjectRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseCompanyProjectRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseCompanyProjectRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseCompanyProjectRecord>lambdaQuery().select(org.dromara.domain.BaseCompanyProjectRecord::getId, org.dromara.domain.BaseCompanyProjectRecord::getExternalId, org.dromara.domain.BaseCompanyProjectRecord::getApprovlFile, org.dromara.domain.BaseCompanyProjectRecord::getDesignFile, org.dromara.domain.BaseCompanyProjectRecord::getBuildFile, org.dromara.domain.BaseCompanyProjectRecord::getTestProductionFile, org.dromara.domain.BaseCompanyProjectRecord::getAcceptanceFile).in(org.dromara.domain.BaseCompanyProjectRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseCompanyProjectRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseCompanyProjectRecord::getExternalId, e -> e));
            List<org.dromara.domain.BaseCompanyProjectRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseCompanyProjectRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseCompanyProjectRecordSyncDto dto : syncList) {
                org.dromara.domain.BaseCompanyProjectRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getApprovlFile(), oldData != null ? oldData.getApprovlFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getDesignFile(), oldData != null ? oldData.getDesignFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getBuildFile(), oldData != null ? oldData.getBuildFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getTestProductionFile(), oldData != null ? oldData.getTestProductionFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getAcceptanceFile(), oldData != null ? oldData.getAcceptanceFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseCompanyProjectRecord entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BaseCompanyProjectRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseCompanyProjectRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseCompanyPromise 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseCompanyPromiseBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseCompanyPromiseSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseCompanyPromise]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseCompanyPromiseMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseCompanyPromiseMapper.class);
            org.dromara.openapi.convert.BaseCompanyPromiseSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseCompanyPromiseSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseCompanyPromiseSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseCompanyPromise> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseCompanyPromise>lambdaQuery().select(org.dromara.domain.BaseCompanyPromise::getId, org.dromara.domain.BaseCompanyPromise::getExternalId).in(org.dromara.domain.BaseCompanyPromise::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseCompanyPromise> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseCompanyPromise::getExternalId, e -> e));
            List<org.dromara.domain.BaseCompanyPromise> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseCompanyPromise> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseCompanyPromiseSyncDto dto : syncList) {
                org.dromara.domain.BaseCompanyPromise oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseCompanyPromise entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BaseCompanyPromise]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseCompanyPromise]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseCompanyRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseCompanyRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseCompanyRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseCompanyRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseCompanyRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseCompanyRecordMapper.class);
            org.dromara.openapi.convert.BaseCompanyRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseCompanyRecordSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseCompanyRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseCompanyRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseCompanyRecord>lambdaQuery().select(org.dromara.domain.BaseCompanyRecord::getId, org.dromara.domain.BaseCompanyRecord::getExternalId).in(org.dromara.domain.BaseCompanyRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseCompanyRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseCompanyRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseCompanyRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseCompanyRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseCompanyRecordSyncDto dto : syncList) {
                org.dromara.domain.BaseCompanyRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseCompanyRecord entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BaseCompanyRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseCompanyRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDangerCheckRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDangerCheckRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDangerCheckRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDangerCheckRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDangerCheckRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerCheckRecordMapper.class);
            org.dromara.openapi.convert.BaseDangerCheckRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDangerCheckRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDangerCheckRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDangerCheckRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDangerCheckRecord>lambdaQuery().select(org.dromara.domain.BaseDangerCheckRecord::getId, org.dromara.domain.BaseDangerCheckRecord::getExternalId, org.dromara.domain.BaseDangerCheckRecord::getAttachment).in(org.dromara.domain.BaseDangerCheckRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDangerCheckRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDangerCheckRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseDangerCheckRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDangerCheckRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDangerCheckRecordSyncDto dto : syncList) {
                org.dromara.domain.BaseDangerCheckRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getAttachment(), oldData != null ? oldData.getAttachment() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDangerCheckRecord entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BaseDangerCheckRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDangerCheckRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDangerEvaluation 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDangerEvaluationBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDangerEvaluationSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDangerEvaluation]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDangerEvaluationMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerEvaluationMapper.class);
            org.dromara.openapi.convert.BaseDangerEvaluationSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDangerEvaluationSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDangerEvaluationSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDangerEvaluation> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDangerEvaluation>lambdaQuery().select(org.dromara.domain.BaseDangerEvaluation::getId, org.dromara.domain.BaseDangerEvaluation::getExternalId, org.dromara.domain.BaseDangerEvaluation::getAttachment).in(org.dromara.domain.BaseDangerEvaluation::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDangerEvaluation> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDangerEvaluation::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            List<String> extDangerIds = syncList.stream()
                .map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery()
                        .select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId)
                        .in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }

            List<org.dromara.domain.BaseDangerEvaluation> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDangerEvaluation> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDangerEvaluationSyncDto dto : syncList) {
                org.dromara.domain.BaseDangerEvaluation oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getAttachment(), oldData != null ? oldData.getAttachment() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDangerEvaluation entity = syncMap.toEntity(dto);
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) {
                        entity.setDangerId(localDangerId);
                    }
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BaseDangerEvaluation]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDangerEvaluation]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDeviceMaintenanceInfo 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDeviceMaintenanceInfoBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDeviceMaintenanceInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDeviceMaintenanceInfo]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDeviceMaintenanceInfoMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDeviceMaintenanceInfoMapper.class);
            org.dromara.openapi.convert.BaseDeviceMaintenanceInfoSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDeviceMaintenanceInfoSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDeviceMaintenanceInfoSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDeviceMaintenanceInfo> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDeviceMaintenanceInfo>lambdaQuery().select(org.dromara.domain.BaseDeviceMaintenanceInfo::getId, org.dromara.domain.BaseDeviceMaintenanceInfo::getExternalId, org.dromara.domain.BaseDeviceMaintenanceInfo::getEmergencyFile, org.dromara.domain.BaseDeviceMaintenanceInfo::getPlanFile).in(org.dromara.domain.BaseDeviceMaintenanceInfo::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDeviceMaintenanceInfo> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDeviceMaintenanceInfo::getExternalId, e -> e));

            org.dromara.mapper.BaseProductionFacilityMapper facilityMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseProductionFacilityMapper.class);
            List<String> extFacilityIds = syncList.stream()
                .map(dto -> dto.getProductionFacilityId() != null ? String.valueOf(dto.getProductionFacilityId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localFacilityIdMap = new java.util.HashMap<>();
            if (!extFacilityIds.isEmpty()) {
                List<org.dromara.domain.BaseProductionFacility> localFacilities = facilityMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseProductionFacility>lambdaQuery()
                        .select(org.dromara.domain.BaseProductionFacility::getId, org.dromara.domain.BaseProductionFacility::getExternalId)
                        .in(org.dromara.domain.BaseProductionFacility::getExternalId, extFacilityIds));
                localFacilityIdMap = localFacilities.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseProductionFacility::getExternalId, org.dromara.domain.BaseProductionFacility::getId));
            }

            List<org.dromara.domain.BaseDeviceMaintenanceInfo> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDeviceMaintenanceInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDeviceMaintenanceInfoSyncDto dto : syncList) {
                org.dromara.domain.BaseDeviceMaintenanceInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getEmergencyFile(), oldData != null ? oldData.getEmergencyFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getPlanFile(), oldData != null ? oldData.getPlanFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDeviceMaintenanceInfo entity = syncMap.toEntity(dto);
                if (dto.getProductionFacilityId() != null) {
                    Long localFacilityId = localFacilityIdMap.get(String.valueOf(dto.getProductionFacilityId()));
                    if (localFacilityId != null) {
                        entity.setProductionFacilityId(localFacilityId);
                    }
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BaseDeviceMaintenanceInfo]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDeviceMaintenanceInfo]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDeviceStartStopInfo 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDeviceStartStopInfoBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDeviceStartStopInfoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDeviceStartStopInfo]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDeviceStartStopInfoMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDeviceStartStopInfoMapper.class);
            org.dromara.openapi.convert.BaseDeviceStartStopInfoSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDeviceStartStopInfoSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDeviceStartStopInfoSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDeviceStartStopInfo> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDeviceStartStopInfo>lambdaQuery().select(org.dromara.domain.BaseDeviceStartStopInfo::getId, org.dromara.domain.BaseDeviceStartStopInfo::getExternalId, org.dromara.domain.BaseDeviceStartStopInfo::getEmergencyFile).in(org.dromara.domain.BaseDeviceStartStopInfo::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDeviceStartStopInfo> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDeviceStartStopInfo::getExternalId, e -> e));

            org.dromara.mapper.BaseProductionFacilityMapper facilityMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseProductionFacilityMapper.class);
            List<String> extFacilityIds = syncList.stream()
                .map(dto -> dto.getProductionFacilityId() != null ? String.valueOf(dto.getProductionFacilityId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localFacilityIdMap = new java.util.HashMap<>();
            if (!extFacilityIds.isEmpty()) {
                List<org.dromara.domain.BaseProductionFacility> localFacilities = facilityMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseProductionFacility>lambdaQuery()
                        .select(org.dromara.domain.BaseProductionFacility::getId, org.dromara.domain.BaseProductionFacility::getExternalId)
                        .in(org.dromara.domain.BaseProductionFacility::getExternalId, extFacilityIds));
                localFacilityIdMap = localFacilities.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseProductionFacility::getExternalId, org.dromara.domain.BaseProductionFacility::getId));
            }

            List<org.dromara.domain.BaseDeviceStartStopInfo> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDeviceStartStopInfo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDeviceStartStopInfoSyncDto dto : syncList) {
                org.dromara.domain.BaseDeviceStartStopInfo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getEmergencyFile(), oldData != null ? oldData.getEmergencyFile() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDeviceStartStopInfo entity = syncMap.toEntity(dto);
                if (dto.getProductionFacilityId() != null) {
                    Long localFacilityId = localFacilityIdMap.get(String.valueOf(dto.getProductionFacilityId()));
                    if (localFacilityId != null) {
                        entity.setProductionFacilityId(localFacilityId);
                    }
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BaseDeviceStartStopInfo]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDeviceStartStopInfo]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDutyManage 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDutyManageBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDutyManageSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDutyManage]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDutyManageMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDutyManageMapper.class);
            org.dromara.openapi.convert.BaseDutyManageSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDutyManageSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDutyManageSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDutyManage> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDutyManage>lambdaQuery().select(org.dromara.domain.BaseDutyManage::getId, org.dromara.domain.BaseDutyManage::getExternalId).in(org.dromara.domain.BaseDutyManage::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDutyManage> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDutyManage::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseDutyManage> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDutyManage> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDutyManageSyncDto dto : syncList) {
                org.dromara.domain.BaseDutyManage oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDutyManage entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BaseDutyManage]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDutyManage]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDutyPerson 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDutyPersonBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDutyPersonSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDutyPerson]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDutyPersonMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDutyPersonMapper.class);
            org.dromara.openapi.convert.BaseDutyPersonSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDutyPersonSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDutyPersonSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDutyPerson> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDutyPerson>lambdaQuery().select(org.dromara.domain.BaseDutyPerson::getId, org.dromara.domain.BaseDutyPerson::getExternalId).in(org.dromara.domain.BaseDutyPerson::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDutyPerson> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDutyPerson::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            org.dromara.mapper.BaseDutyManageMapper dutyMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDutyManageMapper.class);
            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDutyIds = syncList.stream().map(dto -> dto.getDutyId() != null ? String.valueOf(dto.getDutyId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getPersonId() != null ? String.valueOf(dto.getPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDutyIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }
            if (!extDutyIds.isEmpty()) {
                List<org.dromara.domain.BaseDutyManage> localDuties = dutyMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDutyManage>lambdaQuery().select(org.dromara.domain.BaseDutyManage::getId, org.dromara.domain.BaseDutyManage::getExternalId).in(org.dromara.domain.BaseDutyManage::getExternalId, extDutyIds));
                localDutyIdMap = localDuties.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDutyManage::getExternalId, org.dromara.domain.BaseDutyManage::getId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }

            List<org.dromara.domain.BaseDutyPerson> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDutyPerson> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDutyPersonSyncDto dto : syncList) {
                org.dromara.domain.BaseDutyPerson oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDutyPerson entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getDutyId() != null) {
                    Long localDutyId = localDutyIdMap.get(String.valueOf(dto.getDutyId()));
                    if (localDutyId != null) entity.setDutyId(localDutyId);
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
            log.info("【API对接】企业[TenantId={}]的[BaseDutyPerson]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDutyPerson]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseDutyRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseDutyRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseDutyRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseDutyRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseDutyRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDutyRecordMapper.class);
            org.dromara.openapi.convert.BaseDutyRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseDutyRecordSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseDutyRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseDutyRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDutyRecord>lambdaQuery().select(org.dromara.domain.BaseDutyRecord::getId, org.dromara.domain.BaseDutyRecord::getExternalId, org.dromara.domain.BaseDutyRecord::getDutyAttachment).in(org.dromara.domain.BaseDutyRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseDutyRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDutyRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            org.dromara.mapper.BaseDutyManageMapper dutyMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDutyManageMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDutyIds = syncList.stream().map(dto -> dto.getDutyId() != null ? String.valueOf(dto.getDutyId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDutyIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }
            if (!extDutyIds.isEmpty()) {
                List<org.dromara.domain.BaseDutyManage> localDuties = dutyMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDutyManage>lambdaQuery().select(org.dromara.domain.BaseDutyManage::getId, org.dromara.domain.BaseDutyManage::getExternalId).in(org.dromara.domain.BaseDutyManage::getExternalId, extDutyIds));
                localDutyIdMap = localDuties.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDutyManage::getExternalId, org.dromara.domain.BaseDutyManage::getId));
            }

            List<org.dromara.domain.BaseDutyRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseDutyRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseDutyRecordSyncDto dto : syncList) {
                org.dromara.domain.BaseDutyRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getDutyAttachment(), oldData != null ? oldData.getDutyAttachment() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseDutyRecord entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getDutyId() != null) {
                    Long localDutyId = localDutyIdMap.get(String.valueOf(dto.getDutyId()));
                    if (localDutyId != null) entity.setDutyId(localDutyId);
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BaseDutyRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseDutyRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseEquipmentRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseEquipmentRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseEquipmentRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseEquipmentRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseEquipmentRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseEquipmentRecordMapper.class);
            org.dromara.openapi.convert.BaseEquipmentRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseEquipmentRecordSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseEquipmentRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseEquipmentRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseEquipmentRecord>lambdaQuery().select(org.dromara.domain.BaseEquipmentRecord::getId, org.dromara.domain.BaseEquipmentRecord::getExternalId).in(org.dromara.domain.BaseEquipmentRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseEquipmentRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseEquipmentRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseEquipmentRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseEquipmentRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseEquipmentRecordSyncDto dto : syncList) {
                org.dromara.domain.BaseEquipmentRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseEquipmentRecord entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BaseEquipmentRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseEquipmentRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseLoadingPlatform 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseLoadingPlatformBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseLoadingPlatformSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseLoadingPlatform]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseLoadingPlatformMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseLoadingPlatformMapper.class);
            org.dromara.openapi.convert.BaseLoadingPlatformSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseLoadingPlatformSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseLoadingPlatformSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseLoadingPlatform> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseLoadingPlatform>lambdaQuery().select(org.dromara.domain.BaseLoadingPlatform::getId, org.dromara.domain.BaseLoadingPlatform::getExternalId).in(org.dromara.domain.BaseLoadingPlatform::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseLoadingPlatform> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseLoadingPlatform::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }
            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }

            List<org.dromara.domain.BaseLoadingPlatform> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseLoadingPlatform> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseLoadingPlatformSyncDto dto : syncList) {
                org.dromara.domain.BaseLoadingPlatform oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseLoadingPlatform entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
                }
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) entity.setDangerId(localDangerId);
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
            log.info("【API对接】企业[TenantId={}]的[BaseLoadingPlatform]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseLoadingPlatform]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePersonCertificate 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePersonCertificateBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePersonCertificateSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePersonCertificate]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePersonCertificateMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonCertificateMapper.class);
            org.dromara.openapi.convert.BasePersonCertificateSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePersonCertificateSyncMapper.class);
            org.dromara.system.service.ISysOssService sysOssService = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.service.ISysOssService.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePersonCertificateSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePersonCertificate> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonCertificate>lambdaQuery().select(org.dromara.domain.BasePersonCertificate::getId, org.dromara.domain.BasePersonCertificate::getExternalId, org.dromara.domain.BasePersonCertificate::getAttachments).in(org.dromara.domain.BasePersonCertificate::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePersonCertificate> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePersonCertificate::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            org.dromara.mapper.BasePersonRecordMapper personMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);

            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extPersonIds = syncList.stream().map(dto -> dto.getPersonId() != null ? String.valueOf(dto.getPersonId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPersonIdMap = new java.util.HashMap<>();

            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }
            if (!extPersonIds.isEmpty()) {
                List<org.dromara.domain.BasePersonRecord> localPersons = personMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, extPersonIds));
                localPersonIdMap = localPersons.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, org.dromara.domain.BasePersonRecord::getId));
            }

            List<org.dromara.domain.BasePersonCertificate> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePersonCertificate> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            List<Long> obsoleteOssIds = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePersonCertificateSyncDto dto : syncList) {
                org.dromara.domain.BasePersonCertificate oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                org.dromara.openapi.utils.OpenApiOssUtils.processAttachment(dto.getAttachments(), oldData != null ? oldData.getAttachments() : null, "1".equals(dto.getDelFlag()), obsoleteOssIds);
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePersonCertificate entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) entity.setDeptId(localDeptId);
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
            if (!obsoleteOssIds.isEmpty()) {
                log.info("【API对接】识别到被替换/删除的业务老文件，共 {} 个，执行物理删除", obsoleteOssIds.size());
                sysOssService.deleteWithValidByIds(obsoleteOssIds, false);
            }
            log.info("【API对接】企业[TenantId={}]的[BasePersonCertificate]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePersonCertificate]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePersonRecord 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePersonRecordBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePersonRecordSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePersonRecord]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePersonRecordMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePersonRecordMapper.class);
            org.dromara.openapi.convert.BasePersonRecordSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePersonRecordSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePersonRecordSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePersonRecord> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().select(org.dromara.domain.BasePersonRecord::getId, org.dromara.domain.BasePersonRecord::getExternalId).in(org.dromara.domain.BasePersonRecord::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePersonRecord> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePersonRecord::getExternalId, e -> e));

            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            List<String> extDeptIds = syncList.stream()
                .map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BasePersonRecord> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePersonRecord> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePersonRecordSyncDto dto : syncList) {
                org.dromara.domain.BasePersonRecord oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePersonRecord entity = syncMap.toEntity(dto);
                if (dto.getDeptId() != null) {
                    Long localDeptId = localDeptIdMap.get(String.valueOf(dto.getDeptId()));
                    if (localDeptId != null) {
                        entity.setDeptId(localDeptId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BasePersonRecord]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePersonRecord]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseProcess 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseProcessBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseProcessSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseProcess]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseProcessMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseProcessMapper.class);
            org.dromara.openapi.convert.BaseProcessSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseProcessSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseProcessSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseProcess> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseProcess>lambdaQuery().select(org.dromara.domain.BaseProcess::getId, org.dromara.domain.BaseProcess::getExternalId).in(org.dromara.domain.BaseProcess::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseProcess> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseProcess::getExternalId, e -> e));
            List<org.dromara.domain.BaseProcess> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseProcess> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseProcessSyncDto dto : syncList) {
                org.dromara.domain.BaseProcess oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseProcess entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BaseProcess]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseProcess]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseProductionFacility 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseProductionFacilityBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseProductionFacilitySyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseProductionFacility]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseProductionFacilityMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseProductionFacilityMapper.class);
            org.dromara.openapi.convert.BaseProductionFacilitySyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseProductionFacilitySyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseProductionFacilitySyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseProductionFacility> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseProductionFacility>lambdaQuery().select(org.dromara.domain.BaseProductionFacility::getId, org.dromara.domain.BaseProductionFacility::getExternalId).in(org.dromara.domain.BaseProductionFacility::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseProductionFacility> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseProductionFacility::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.mapper.BaseSdsMapper sdsMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseSdsMapper.class);
            org.dromara.mapper.BaseProcessMapper processMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseProcessMapper.class);
            org.dromara.mapper.BaseEquipmentRecordMapper equipmentMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseEquipmentRecordMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extSdsIds = syncList.stream().map(dto -> dto.getSdsId() != null ? String.valueOf(dto.getSdsId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extProcessIds = syncList.stream().map(dto -> dto.getProcessId() != null ? String.valueOf(dto.getProcessId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extEquipmentIds = syncList.stream().map(dto -> dto.getEquipmentId() != null ? String.valueOf(dto.getEquipmentId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localSdsIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localProcessIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localEquipmentIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extSdsIds.isEmpty()) {
                List<org.dromara.domain.BaseSds> localSdsList = sdsMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseSds>lambdaQuery().select(org.dromara.domain.BaseSds::getId, org.dromara.domain.BaseSds::getExternalId).in(org.dromara.domain.BaseSds::getExternalId, extSdsIds));
                localSdsIdMap = localSdsList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseSds::getExternalId, org.dromara.domain.BaseSds::getId));
            }
            if (!extProcessIds.isEmpty()) {
                List<org.dromara.domain.BaseProcess> localProcesses = processMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseProcess>lambdaQuery().select(org.dromara.domain.BaseProcess::getId, org.dromara.domain.BaseProcess::getExternalId).in(org.dromara.domain.BaseProcess::getExternalId, extProcessIds));
                localProcessIdMap = localProcesses.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseProcess::getExternalId, org.dromara.domain.BaseProcess::getId));
            }
            if (!extEquipmentIds.isEmpty()) {
                List<org.dromara.domain.BaseEquipmentRecord> localEquipments = equipmentMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseEquipmentRecord>lambdaQuery().select(org.dromara.domain.BaseEquipmentRecord::getId, org.dromara.domain.BaseEquipmentRecord::getExternalId).in(org.dromara.domain.BaseEquipmentRecord::getExternalId, extEquipmentIds));
                localEquipmentIdMap = localEquipments.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseEquipmentRecord::getExternalId, org.dromara.domain.BaseEquipmentRecord::getId));
            }

            List<org.dromara.domain.BaseProductionFacility> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseProductionFacility> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseProductionFacilitySyncDto dto : syncList) {
                org.dromara.domain.BaseProductionFacility oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseProductionFacility entity = syncMap.toEntity(dto);
                if (dto.getDangerId() != null) {
                    Long localDangerId = localDangerIdMap.get(String.valueOf(dto.getDangerId()));
                    if (localDangerId != null) entity.setDangerId(localDangerId);
                }
                if (dto.getSdsId() != null) {
                    Long localSdsId = localSdsIdMap.get(String.valueOf(dto.getSdsId()));
                    if (localSdsId != null) entity.setSdsId(localSdsId);
                }
                if (dto.getProcessId() != null) {
                    Long localProcessId = localProcessIdMap.get(String.valueOf(dto.getProcessId()));
                    if (localProcessId != null) entity.setProcessId(localProcessId);
                }
                if (dto.getEquipmentId() != null) {
                    Long localEquipmentId = localEquipmentIdMap.get(String.valueOf(dto.getEquipmentId()));
                    if (localEquipmentId != null) entity.setEquipmentId(localEquipmentId);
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
            log.info("【API对接】企业[TenantId={}]的[BaseProductionFacility]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseProductionFacility]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipe 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipeBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipeSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipe]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipeMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeMapper.class);
            org.dromara.openapi.convert.BasePublicPipeSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipeSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipeSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipe> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipe>lambdaQuery().select(org.dromara.domain.BasePublicPipe::getId, org.dromara.domain.BasePublicPipe::getExternalId).in(org.dromara.domain.BasePublicPipe::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipe> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipe::getExternalId, e -> e));
            List<org.dromara.domain.BasePublicPipe> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipe> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipeSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipe oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipe entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipe]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipe]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipeframe 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipeframeBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipeframeSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipeframe]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipeframeMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeframeMapper.class);
            org.dromara.openapi.convert.BasePublicPipeframeSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipeframeSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipeframeSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipeframe> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeframe>lambdaQuery().select(org.dromara.domain.BasePublicPipeframe::getId, org.dromara.domain.BasePublicPipeframe::getExternalId).in(org.dromara.domain.BasePublicPipeframe::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipeframe> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeframe::getExternalId, e -> e));

            org.dromara.mapper.BasePublicPipeMapper pipeMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeMapper.class);
            List<String> extPipeIds = syncList.stream()
                .map(dto -> dto.getPipeId() != null ? String.valueOf(dto.getPipeId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localPipeIdMap = new java.util.HashMap<>();
            if (!extPipeIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipe> localPipes = pipeMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipe>lambdaQuery()
                        .select(org.dromara.domain.BasePublicPipe::getId, org.dromara.domain.BasePublicPipe::getExternalId)
                        .in(org.dromara.domain.BasePublicPipe::getExternalId, extPipeIds));
                localPipeIdMap = localPipes.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipe::getExternalId, org.dromara.domain.BasePublicPipe::getId));
            }

            List<org.dromara.domain.BasePublicPipeframe> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipeframe> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipeframeSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipeframe oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipeframe entity = syncMap.toEntity(dto);
                if (dto.getPipeId() != null) {
                    Long localPipeId = localPipeIdMap.get(String.valueOf(dto.getPipeId()));
                    if (localPipeId != null) {
                        entity.setPipeId(localPipeId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipeframe]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipeframe]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipeInspection 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipeInspectionBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipeInspectionSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipeInspection]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipeInspectionMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeInspectionMapper.class);
            org.dromara.openapi.convert.BasePublicPipeInspectionSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipeInspectionSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipeInspectionSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipeInspection> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeInspection>lambdaQuery().select(org.dromara.domain.BasePublicPipeInspection::getId, org.dromara.domain.BasePublicPipeInspection::getExternalId).in(org.dromara.domain.BasePublicPipeInspection::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipeInspection> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeInspection::getExternalId, e -> e));

            org.dromara.mapper.BasePublicPipeMapper pipeMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeMapper.class);
            List<String> extPipeIds = syncList.stream()
                .map(dto -> dto.getPipeId() != null ? String.valueOf(dto.getPipeId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localPipeIdMap = new java.util.HashMap<>();
            if (!extPipeIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipe> localPipes = pipeMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipe>lambdaQuery()
                        .select(org.dromara.domain.BasePublicPipe::getId, org.dromara.domain.BasePublicPipe::getExternalId)
                        .in(org.dromara.domain.BasePublicPipe::getExternalId, extPipeIds));
                localPipeIdMap = localPipes.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipe::getExternalId, org.dromara.domain.BasePublicPipe::getId));
            }

            List<org.dromara.domain.BasePublicPipeInspection> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipeInspection> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipeInspectionSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipeInspection oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipeInspection entity = syncMap.toEntity(dto);
                if (dto.getPipeId() != null) {
                    Long localPipeId = localPipeIdMap.get(String.valueOf(dto.getPipeId()));
                    if (localPipeId != null) {
                        entity.setPipeId(localPipeId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipeInspection]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipeInspection]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipeline 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipelineBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipelineSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipeline]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipelineMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipelineMapper.class);
            org.dromara.openapi.convert.BasePublicPipelineSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipelineSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipelineSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipeline> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeline>lambdaQuery().select(org.dromara.domain.BasePublicPipeline::getId, org.dromara.domain.BasePublicPipeline::getExternalId).in(org.dromara.domain.BasePublicPipeline::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipeline> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeline::getExternalId, e -> e));

            org.dromara.mapper.BasePublicPipeMapper pipeMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeMapper.class);
            List<String> extPipeIds = syncList.stream()
                .map(dto -> dto.getPipeId() != null ? String.valueOf(dto.getPipeId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localPipeIdMap = new java.util.HashMap<>();
            if (!extPipeIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipe> localPipes = pipeMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipe>lambdaQuery()
                        .select(org.dromara.domain.BasePublicPipe::getId, org.dromara.domain.BasePublicPipe::getExternalId)
                        .in(org.dromara.domain.BasePublicPipe::getExternalId, extPipeIds));
                localPipeIdMap = localPipes.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipe::getExternalId, org.dromara.domain.BasePublicPipe::getId));
            }

            List<org.dromara.domain.BasePublicPipeline> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipeline> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipelineSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipeline oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipeline entity = syncMap.toEntity(dto);
                if (dto.getPipeId() != null) {
                    Long localPipeId = localPipeIdMap.get(String.valueOf(dto.getPipeId()));
                    if (localPipeId != null) {
                        entity.setPipeId(localPipeId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipeline]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipeline]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipelineOrg 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipelineOrgBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipelineOrgSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipelineOrg]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipelineOrgMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipelineOrgMapper.class);
            org.dromara.openapi.convert.BasePublicPipelineOrgSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipelineOrgSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipelineOrgSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipelineOrg> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipelineOrg>lambdaQuery().select(org.dromara.domain.BasePublicPipelineOrg::getId, org.dromara.domain.BasePublicPipelineOrg::getExternalId).in(org.dromara.domain.BasePublicPipelineOrg::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipelineOrg> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipelineOrg::getExternalId, e -> e));

            org.dromara.mapper.BasePublicPipelineMapper pipelineMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipelineMapper.class);
            List<String> extPipelineIds = syncList.stream()
                .map(dto -> dto.getPipelineId() != null ? String.valueOf(dto.getPipelineId()) : null)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localPipelineIdMap = new java.util.HashMap<>();
            if (!extPipelineIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipeline> localPipelines = pipelineMapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeline>lambdaQuery()
                        .select(org.dromara.domain.BasePublicPipeline::getId, org.dromara.domain.BasePublicPipeline::getExternalId)
                        .in(org.dromara.domain.BasePublicPipeline::getExternalId, extPipelineIds));
                localPipelineIdMap = localPipelines.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeline::getExternalId, org.dromara.domain.BasePublicPipeline::getId));
            }

            List<org.dromara.domain.BasePublicPipelineOrg> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipelineOrg> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipelineOrgSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipelineOrg oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipelineOrg entity = syncMap.toEntity(dto);
                if (dto.getPipelineId() != null) {
                    Long localPipelineId = localPipelineIdMap.get(String.valueOf(dto.getPipelineId()));
                    if (localPipelineId != null) {
                        entity.setPipelineId(localPipelineId);
                    }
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipelineOrg]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipelineOrg]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BasePublicPipeSensor 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBasePublicPipeSensorBatch(String tenantId, List<org.dromara.openapi.domain.dto.BasePublicPipeSensorSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BasePublicPipeSensor]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BasePublicPipeSensorMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeSensorMapper.class);
            org.dromara.openapi.convert.BasePublicPipeSensorSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BasePublicPipeSensorSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BasePublicPipeSensorSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BasePublicPipeSensor> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeSensor>lambdaQuery().select(org.dromara.domain.BasePublicPipeSensor::getId, org.dromara.domain.BasePublicPipeSensor::getExternalId).in(org.dromara.domain.BasePublicPipeSensor::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BasePublicPipeSensor> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeSensor::getExternalId, e -> e));

            org.dromara.mapper.BasePublicPipeMapper pipeMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipeMapper.class);
            org.dromara.mapper.BasePublicPipelineMapper pipelineMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BasePublicPipelineMapper.class);

            List<String> extPipeIds = syncList.stream().map(dto -> dto.getPipeId() != null ? String.valueOf(dto.getPipeId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extPipelineIds = syncList.stream().map(dto -> dto.getPipelineId() != null ? String.valueOf(dto.getPipelineId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localPipeIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localPipelineIdMap = new java.util.HashMap<>();

            if (!extPipeIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipe> localPipes = pipeMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipe>lambdaQuery().select(org.dromara.domain.BasePublicPipe::getId, org.dromara.domain.BasePublicPipe::getExternalId).in(org.dromara.domain.BasePublicPipe::getExternalId, extPipeIds));
                localPipeIdMap = localPipes.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipe::getExternalId, org.dromara.domain.BasePublicPipe::getId));
            }
            if (!extPipelineIds.isEmpty()) {
                List<org.dromara.domain.BasePublicPipeline> localPipelines = pipelineMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BasePublicPipeline>lambdaQuery().select(org.dromara.domain.BasePublicPipeline::getId, org.dromara.domain.BasePublicPipeline::getExternalId).in(org.dromara.domain.BasePublicPipeline::getExternalId, extPipelineIds));
                localPipelineIdMap = localPipelines.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BasePublicPipeline::getExternalId, org.dromara.domain.BasePublicPipeline::getId));
            }

            List<org.dromara.domain.BasePublicPipeSensor> insertList = new ArrayList<>();
            List<org.dromara.domain.BasePublicPipeSensor> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BasePublicPipeSensorSyncDto dto : syncList) {
                org.dromara.domain.BasePublicPipeSensor oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BasePublicPipeSensor entity = syncMap.toEntity(dto);
                if (dto.getPipeId() != null) {
                    Long localPipeId = localPipeIdMap.get(String.valueOf(dto.getPipeId()));
                    if (localPipeId != null) entity.setPipeId(localPipeId);
                }
                if (dto.getPipelineId() != null) {
                    Long localPipelineId = localPipelineIdMap.get(String.valueOf(dto.getPipelineId()));
                    if (localPipelineId != null) entity.setPipelineId(localPipelineId);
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
            log.info("【API对接】企业[TenantId={}]的[BasePublicPipeSensor]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BasePublicPipeSensor]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseSds 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseSdsBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseSdsSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseSds]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseSdsMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseSdsMapper.class);
            org.dromara.openapi.convert.BaseSdsSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseSdsSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseSdsSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseSds> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseSds>lambdaQuery().select(org.dromara.domain.BaseSds::getId, org.dromara.domain.BaseSds::getExternalId).in(org.dromara.domain.BaseSds::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseSds> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseSds::getExternalId, e -> e));
            List<org.dromara.domain.BaseSds> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseSds> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseSdsSyncDto dto : syncList) {
                org.dromara.domain.BaseSds oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseSds entity = syncMap.toEntity(dto);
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
            log.info("【API对接】企业[TenantId={}]的[BaseSds]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseSds]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseSensor 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseSensorBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseSensorSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseSensor]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseSensorMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseSensorMapper.class);
            org.dromara.openapi.convert.BaseSensorSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseSensorSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseSensorSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseSensor> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseSensor>lambdaQuery().select(org.dromara.domain.BaseSensor::getId, org.dromara.domain.BaseSensor::getExternalId).in(org.dromara.domain.BaseSensor::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseSensor> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseSensor::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseSensor> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseSensor> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseSensorSyncDto dto : syncList) {
                org.dromara.domain.BaseSensor oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseSensor entity = syncMap.toEntity(dto);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseSensor]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseSensor]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseTankArea 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseTankAreaBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseTankAreaSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseTankArea]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseTankAreaMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseTankAreaMapper.class);
            org.dromara.openapi.convert.BaseTankAreaSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseTankAreaSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseTankAreaSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseTankArea> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseTankArea>lambdaQuery().select(org.dromara.domain.BaseTankArea::getId, org.dromara.domain.BaseTankArea::getExternalId).in(org.dromara.domain.BaseTankArea::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseTankArea> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseTankArea::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseTankArea> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseTankArea> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseTankAreaSyncDto dto : syncList) {
                org.dromara.domain.BaseTankArea oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseTankArea entity = syncMap.toEntity(dto);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseTankArea]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseTankArea]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseTank 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseTankBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseTankSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseTank]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseTankMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseTankMapper.class);
            org.dromara.openapi.convert.BaseTankSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseTankSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseTankSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseTank> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseTank>lambdaQuery().select(org.dromara.domain.BaseTank::getId, org.dromara.domain.BaseTank::getExternalId).in(org.dromara.domain.BaseTank::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseTank> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseTank::getExternalId, e -> e));

            org.dromara.mapper.BaseTankAreaMapper tankAreaMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseTankAreaMapper.class);
            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extTankAreaIds = syncList.stream().map(dto -> dto.getTankAreaId() != null ? String.valueOf(dto.getTankAreaId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localTankAreaIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extTankAreaIds.isEmpty()) {
                List<org.dromara.domain.BaseTankArea> localTankAreas = tankAreaMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseTankArea>lambdaQuery().select(org.dromara.domain.BaseTankArea::getId, org.dromara.domain.BaseTankArea::getExternalId).in(org.dromara.domain.BaseTankArea::getExternalId, extTankAreaIds));
                localTankAreaIdMap = localTankAreas.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseTankArea::getExternalId, org.dromara.domain.BaseTankArea::getId));
            }
            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseTank> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseTank> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseTankSyncDto dto : syncList) {
                org.dromara.domain.BaseTank oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseTank entity = syncMap.toEntity(dto);
                if (dto.getTankAreaId() != null) {
                    Long localTankAreaId = localTankAreaIdMap.get(String.valueOf(dto.getTankAreaId()));
                    if (localTankAreaId != null) entity.setTankAreaId(localTankAreaId);
                }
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseTank]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseTank]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseVideo 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseVideoBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseVideoSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseVideo]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseVideoMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseVideoMapper.class);
            org.dromara.openapi.convert.BaseVideoSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseVideoSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseVideoSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseVideo> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseVideo>lambdaQuery().select(org.dromara.domain.BaseVideo::getId, org.dromara.domain.BaseVideo::getExternalId).in(org.dromara.domain.BaseVideo::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseVideo> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseVideo::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseVideo> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseVideo> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseVideoSyncDto dto : syncList) {
                org.dromara.domain.BaseVideo oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseVideo entity = syncMap.toEntity(dto);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseVideo]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseVideo]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseWarehouseArea 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseWarehouseAreaBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseWarehouseAreaSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseWarehouseArea]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseWarehouseAreaMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseWarehouseAreaMapper.class);
            org.dromara.openapi.convert.BaseWarehouseAreaSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseWarehouseAreaSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseWarehouseAreaSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseWarehouseArea> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseWarehouseArea>lambdaQuery().select(org.dromara.domain.BaseWarehouseArea::getId, org.dromara.domain.BaseWarehouseArea::getExternalId).in(org.dromara.domain.BaseWarehouseArea::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseWarehouseArea> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseWarehouseArea::getExternalId, e -> e));

            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseWarehouseArea> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseWarehouseArea> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseWarehouseAreaSyncDto dto : syncList) {
                org.dromara.domain.BaseWarehouseArea oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseWarehouseArea entity = syncMap.toEntity(dto);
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseWarehouseArea]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseWarehouseArea]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * BaseWarehouse 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncBaseWarehouseBatch(String tenantId, List<org.dromara.openapi.domain.dto.BaseWarehouseSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[BaseWarehouse]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.mapper.BaseWarehouseMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseWarehouseMapper.class);
            org.dromara.openapi.convert.BaseWarehouseSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.BaseWarehouseSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.BaseWarehouseSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.domain.BaseWarehouse> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseWarehouse>lambdaQuery().select(org.dromara.domain.BaseWarehouse::getId, org.dromara.domain.BaseWarehouse::getExternalId).in(org.dromara.domain.BaseWarehouse::getExternalId, externalIds));
            java.util.Map<String, org.dromara.domain.BaseWarehouse> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseWarehouse::getExternalId, e -> e));

            org.dromara.mapper.BaseWarehouseAreaMapper warehouseAreaMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseWarehouseAreaMapper.class);
            org.dromara.mapper.BaseDangerMapper dangerMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.mapper.BaseDangerMapper.class);
            org.dromara.system.mapper.SysDeptMapper deptMapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);

            List<String> extWarehouseAreaIds = syncList.stream().map(dto -> dto.getWarehouseAreaId() != null ? String.valueOf(dto.getWarehouseAreaId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDangerIds = syncList.stream().map(dto -> dto.getDangerId() != null ? String.valueOf(dto.getDangerId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());
            List<String> extDeptIds = syncList.stream().map(dto -> dto.getDeptId() != null ? String.valueOf(dto.getDeptId()) : null).filter(org.dromara.common.core.utils.StringUtils::isNotBlank).distinct().collect(java.util.stream.Collectors.toList());

            java.util.Map<String, Long> localWarehouseAreaIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDangerIdMap = new java.util.HashMap<>();
            java.util.Map<String, Long> localDeptIdMap = new java.util.HashMap<>();

            if (!extWarehouseAreaIds.isEmpty()) {
                List<org.dromara.domain.BaseWarehouseArea> localWarehouseAreas = warehouseAreaMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseWarehouseArea>lambdaQuery().select(org.dromara.domain.BaseWarehouseArea::getId, org.dromara.domain.BaseWarehouseArea::getExternalId).in(org.dromara.domain.BaseWarehouseArea::getExternalId, extWarehouseAreaIds));
                localWarehouseAreaIdMap = localWarehouseAreas.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseWarehouseArea::getExternalId, org.dromara.domain.BaseWarehouseArea::getId));
            }
            if (!extDangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> localDangers = dangerMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.domain.BaseDanger>lambdaQuery().select(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getExternalId).in(org.dromara.domain.BaseDanger::getExternalId, extDangerIds));
                localDangerIdMap = localDangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getExternalId, org.dromara.domain.BaseDanger::getId));
            }
            if (!extDeptIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = deptMapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, extDeptIds));
                localDeptIdMap = localDepts.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getDeptId));
            }

            List<org.dromara.domain.BaseWarehouse> insertList = new ArrayList<>();
            List<org.dromara.domain.BaseWarehouse> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.BaseWarehouseSyncDto dto : syncList) {
                org.dromara.domain.BaseWarehouse oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.domain.BaseWarehouse entity = syncMap.toEntity(dto);
                if (dto.getWarehouseAreaId() != null) {
                    Long localWarehouseAreaId = localWarehouseAreaIdMap.get(String.valueOf(dto.getWarehouseAreaId()));
                    if (localWarehouseAreaId != null) entity.setWarehouseAreaId(localWarehouseAreaId);
                }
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
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[BaseWarehouse]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[BaseWarehouse]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * SysDept 同步
     */
    @Transactional(rollbackFor = Exception.class)
    public void syncSysDeptBatch(String tenantId, List<org.dromara.openapi.domain.dto.SysDeptSyncDto> syncList) {
        if (syncList == null || syncList.isEmpty()) return;
        log.info("【API对接】收到企业[TenantId={}]的[SysDept]同步请求，共 {} 条数据", tenantId, syncList.size());
        try {
            org.dromara.system.mapper.SysDeptMapper mapper = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.system.mapper.SysDeptMapper.class);
            org.dromara.openapi.convert.SysDeptSyncMapper syncMap = org.dromara.common.core.utils.SpringUtils.getBean(org.dromara.openapi.convert.SysDeptSyncMapper.class);
            List<String> externalIds = syncList.stream().map(org.dromara.openapi.domain.dto.SysDeptSyncDto::getExternalId).collect(java.util.stream.Collectors.toList());
            List<org.dromara.system.domain.SysDept> existingList = mapper.selectList(com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery().select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId).in(org.dromara.system.domain.SysDept::getExternalId, externalIds));
            java.util.Map<String, org.dromara.system.domain.SysDept> existingMap = existingList.stream().collect(java.util.stream.Collectors.toMap(org.dromara.system.domain.SysDept::getExternalId, e -> e));

            List<String> extParentIds = syncList.stream()
                .map(org.dromara.openapi.domain.dto.SysDeptSyncDto::getExtParentId)
                .filter(org.dromara.common.core.utils.StringUtils::isNotBlank)
                .distinct()
                .collect(java.util.stream.Collectors.toList());
            java.util.Map<String, Long> localParentIdMap = new java.util.HashMap<>();
            java.util.Map<Long, String> parentAncestorsMap = new java.util.HashMap<>();
            if (!extParentIds.isEmpty()) {
                List<org.dromara.system.domain.SysDept> localDepts = mapper.selectList(
                    com.baomidou.mybatisplus.core.toolkit.Wrappers.<org.dromara.system.domain.SysDept>lambdaQuery()
                        .select(org.dromara.system.domain.SysDept::getDeptId, org.dromara.system.domain.SysDept::getExternalId, org.dromara.system.domain.SysDept::getAncestors)
                        .in(org.dromara.system.domain.SysDept::getExternalId, extParentIds));
                for (org.dromara.system.domain.SysDept dept : localDepts) {
                    localParentIdMap.put(dept.getExternalId(), dept.getDeptId());
                    parentAncestorsMap.put(dept.getDeptId(), dept.getAncestors());
                }
            }

            List<org.dromara.system.domain.SysDept> insertList = new ArrayList<>();
            List<org.dromara.system.domain.SysDept> updateList = new ArrayList<>();
            List<Long> deleteIdList = new ArrayList<>();
            for (org.dromara.openapi.domain.dto.SysDeptSyncDto dto : syncList) {
                org.dromara.system.domain.SysDept oldData = existingMap.get(dto.getExternalId());
                Long existId = oldData != null ? oldData.getDeptId() : null;
                if ("1".equals(dto.getDelFlag())) {
                    if (existId != null) deleteIdList.add(existId);
                    continue;
                }
                org.dromara.system.domain.SysDept entity = syncMap.toEntity(dto);
                if (dto.getExtParentId() != null) {
                    Long localParentId = localParentIdMap.get(dto.getExtParentId());
                    if (localParentId != null) {
                        entity.setParentId(localParentId);
                        String parentAncestors = parentAncestorsMap.get(localParentId);
                        if (org.dromara.common.core.utils.StringUtils.isNotBlank(parentAncestors)) {
                            entity.setAncestors(parentAncestors + "," + localParentId);
                        } else {
                            entity.setAncestors(String.valueOf(localParentId));
                        }
                    } else {
                        entity.setAncestors("0");
                    }
                } else if (dto.getParentId() != null && dto.getParentId() == 0) {
                    entity.setAncestors("0");
                }
                
                if (existId != null) {
                    entity.setDeptId(existId);
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }
            if (!insertList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.saveBatch(insertList);
            if (!updateList.isEmpty()) com.baomidou.mybatisplus.extension.toolkit.Db.updateBatchById(updateList);
            if (!deleteIdList.isEmpty()) mapper.deleteBatchIds(deleteIdList);
            log.info("【API对接】企业[TenantId={}]的[SysDept]同步成功！新增:{}条，修改:{}条，删除:{}条", tenantId, insertList.size(), updateList.size(), deleteIdList.size());
        } catch (Exception e) {
            log.error("【API对接】企业[TenantId={}]同步[SysDept]失败！异常原因：{}", tenantId, e.getMessage(), e);
            throw e;
        }
    }

}
