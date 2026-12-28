package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.PrevDangerInvestigationSyncDto;
import org.dromara.openapi.domain.dto.PrevEmergencyCardSyncDto;
import org.dromara.openapi.domain.dto.PrevGovCheckRecordSyncDto;
import org.dromara.openapi.domain.dto.PrevGovDangerTroubleSyncDto;
import org.dromara.openapi.domain.dto.PrevKnowCardSyncDto;
import org.dromara.openapi.domain.dto.PrevOperationEffectSyncDto;
import org.dromara.openapi.domain.dto.PrevPromiseCardSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskDistributionMapSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskEventSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskEventMeasuresSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskObjectSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskTaskSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskTaskRecordSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskUnitSyncDto;
import org.dromara.openapi.domain.dto.PrevRiskUnitStopSyncDto;
import org.dromara.openapi.service.OpenApiPrevService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【9】双重预防同步 Controller
 * 隐患信息数据 / 应急卡 / 专项检查记录 / 专项检查隐患信息 / 应知卡 / 运行效果得分 / 承诺卡 / 风险分布图 / 风险事件 / 风险管控措施 / 风险分析对象 / 隐患排查任务 / 隐患排查记录 / 风险单元 / 停用检修记录
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/prev")
public class OpenApiPrevController {

    private final OpenApiPrevService prevService;

    /**
     * 隐患信息数据同步
     */
    @PostMapping("/danger-investigation")
    public R<Void> syncPrevDangerInvestigation(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<PrevDangerInvestigationSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevDangerInvestigationBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急卡同步
     */
    @PostMapping("/emergency-card")
    public R<Void> syncPrevEmergencyCard(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<PrevEmergencyCardSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevEmergencyCardBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 专项检查记录同步
     */
    @PostMapping("/gov-check-record")
    public R<Void> syncPrevGovCheckRecord(@RequestHeader("Tenant-Id") String tenantId,
                                          @RequestBody @Valid List<PrevGovCheckRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevGovCheckRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 专项检查隐患信息同步
     */
    @PostMapping("/gov-danger-trouble")
    public R<Void> syncPrevGovDangerTrouble(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<PrevGovDangerTroubleSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevGovDangerTroubleBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应知卡同步
     */
    @PostMapping("/know-card")
    public R<Void> syncPrevKnowCard(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<PrevKnowCardSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevKnowCardBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 双重预防机制运行效果得分同步
     */
    @PostMapping("/operation-effect")
    public R<Void> syncPrevOperationEffect(@RequestHeader("Tenant-Id") String tenantId,
                                           @RequestBody @Valid List<PrevOperationEffectSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevOperationEffectBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 三卡信息-承诺卡同步
     */
    @PostMapping("/promise-card")
    public R<Void> syncPrevPromiseCard(@RequestHeader("Tenant-Id") String tenantId,
                                       @RequestBody @Valid List<PrevPromiseCardSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevPromiseCardBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 风险分布图同步
     */
    @PostMapping("/risk-distribution-map")
    public R<Void> syncPrevRiskDistributionMap(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<PrevRiskDistributionMapSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskDistributionMapBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 风险事件信息同步
     */
    @PostMapping("/risk-event")
    public R<Void> syncPrevRiskEvent(@RequestHeader("Tenant-Id") String tenantId,
                                     @RequestBody @Valid List<PrevRiskEventSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskEventBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 风险管控措施数据同步
     */
    @PostMapping("/risk-event-measures")
    public R<Void> syncPrevRiskEventMeasures(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<PrevRiskEventMeasuresSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskEventMeasuresBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 风险分析对象同步
     */
    @PostMapping("/risk-object")
    public R<Void> syncPrevRiskObject(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<PrevRiskObjectSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskObjectBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 隐患排查任务数据同步
     */
    @PostMapping("/risk-task")
    public R<Void> syncPrevRiskTask(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<PrevRiskTaskSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskTaskBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 隐患排查记录同步
     */
    @PostMapping("/risk-task-record")
    public R<Void> syncPrevRiskTaskRecord(@RequestHeader("Tenant-Id") String tenantId,
                                          @RequestBody @Valid List<PrevRiskTaskRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskTaskRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 风险分析单元同步
     */
    @PostMapping("/risk-unit")
    public R<Void> syncPrevRiskUnit(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<PrevRiskUnitSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskUnitBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 停用/检修记录同步
     */
    @PostMapping("/risk-unit-stop")
    public R<Void> syncPrevRiskUnitStop(@RequestHeader("Tenant-Id") String tenantId,
                                        @RequestBody @Valid List<PrevRiskUnitStopSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> prevService.syncPrevRiskUnitStopBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
