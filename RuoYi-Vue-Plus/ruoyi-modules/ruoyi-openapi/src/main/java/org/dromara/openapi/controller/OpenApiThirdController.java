package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.ThirdUnitsSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistPersonSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonQualificationSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectContractSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectInfoSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectPersonSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectScheduleSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsQualificationSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsSafetyTrainingSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsServiceRecordSyncDto;
import org.dromara.openapi.domain.dto.ThirdUnitsViolationRecordsSyncDto;
import org.dromara.openapi.service.OpenApiThirdService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【10】第三方单位同步 Controller
 * 第三方单位 / 黑名单管理 / 黑名单管理-人员 / 第三方单位人员 / 第三方人员资质 / 第三方单位项目合同 / 项目基本信息 / 项目人员 / 项目进度 / 资质 / 安全培训 / 服务记录 / 违规记录
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/third")
public class OpenApiThirdController {

    private final OpenApiThirdService thirdService;

    /**
     * 第三方单位同步
     */
    @PostMapping("/units")
    public R<Void> syncThirdUnits(@RequestHeader("Tenant-Id") String tenantId,
                                  @RequestBody @Valid List<ThirdUnitsSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 黑名单管理同步
     */
    @PostMapping("/blacklist")
    public R<Void> syncThirdUnitsBlacklist(@RequestHeader("Tenant-Id") String tenantId,
                                           @RequestBody @Valid List<ThirdUnitsBlacklistSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsBlacklistBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 黑名单管理-人员同步
     */
    @PostMapping("/blacklist-person")
    public R<Void> syncThirdUnitsBlacklistPerson(@RequestHeader("Tenant-Id") String tenantId,
                                                 @RequestBody @Valid List<ThirdUnitsBlacklistPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsBlacklistPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位人员同步
     */
    @PostMapping("/person")
    public R<Void> syncThirdUnitsPerson(@RequestHeader("Tenant-Id") String tenantId,
                                        @RequestBody @Valid List<ThirdUnitsPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方人员资质同步
     */
    @PostMapping("/person-qualification")
    public R<Void> syncThirdUnitsPersonQualification(@RequestHeader("Tenant-Id") String tenantId,
                                                     @RequestBody @Valid List<ThirdUnitsPersonQualificationSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsPersonQualificationBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位项目合同同步
     */
    @PostMapping("/project-contract")
    public R<Void> syncThirdUnitsProjectContract(@RequestHeader("Tenant-Id") String tenantId,
                                                 @RequestBody @Valid List<ThirdUnitsProjectContractSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsProjectContractBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位项目基本信息同步
     */
    @PostMapping("/project-info")
    public R<Void> syncThirdUnitsProjectInfo(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<ThirdUnitsProjectInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsProjectInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位项目人员同步
     */
    @PostMapping("/project-person")
    public R<Void> syncThirdUnitsProjectPerson(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<ThirdUnitsProjectPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsProjectPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位项目进度同步
     */
    @PostMapping("/project-schedule")
    public R<Void> syncThirdUnitsProjectSchedule(@RequestHeader("Tenant-Id") String tenantId,
                                                 @RequestBody @Valid List<ThirdUnitsProjectScheduleSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsProjectScheduleBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位资质同步
     */
    @PostMapping("/qualification")
    public R<Void> syncThirdUnitsQualification(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<ThirdUnitsQualificationSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsQualificationBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位安全教育培训记录同步
     */
    @PostMapping("/safety-training")
    public R<Void> syncThirdUnitsSafetyTraining(@RequestHeader("Tenant-Id") String tenantId,
                                                @RequestBody @Valid List<ThirdUnitsSafetyTrainingSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsSafetyTrainingBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方单位服务记录登记同步
     */
    @PostMapping("/service-record")
    public R<Void> syncThirdUnitsServiceRecord(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<ThirdUnitsServiceRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsServiceRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 第三方违规记录登记同步
     */
    @PostMapping("/violation-records")
    public R<Void> syncThirdUnitsViolationRecords(@RequestHeader("Tenant-Id") String tenantId,
                                                  @RequestBody @Valid List<ThirdUnitsViolationRecordsSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> thirdService.syncThirdUnitsViolationRecordsBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
