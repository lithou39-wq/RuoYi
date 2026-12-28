package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.EnforcementCaseSyncDto;
import org.dromara.openapi.domain.dto.EnforcementPersonnelSyncDto;
import org.dromara.openapi.domain.dto.EnforcementPlanSyncDto;
import org.dromara.openapi.domain.dto.EnforcementRecordSyncDto;
import org.dromara.openapi.domain.dto.EnforcementTroubleSyncDto;
import org.dromara.openapi.service.OpenApiEnforcementService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【6】执法检查同步 Controller
 * 执法案件管理 / 执法人员 / 执法检查计划 / 执法检查记录内容 / 执法检查隐患
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/enforcement")
public class OpenApiEnforcementController {

    private final OpenApiEnforcementService enforcementService;

    /**
     * 执法案件管理同步
     */
    @PostMapping("/case")
    public R<Void> syncEnforcementCase(@RequestHeader("Tenant-Id") String tenantId,
                                       @RequestBody @Valid List<EnforcementCaseSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> enforcementService.syncEnforcementCaseBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 执法人员同步
     */
    @PostMapping("/personnel")
    public R<Void> syncEnforcementPersonnel(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<EnforcementPersonnelSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> enforcementService.syncEnforcementPersonnelBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 执法检查计划同步
     */
    @PostMapping("/plan")
    public R<Void> syncEnforcementPlan(@RequestHeader("Tenant-Id") String tenantId,
                                       @RequestBody @Valid List<EnforcementPlanSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> enforcementService.syncEnforcementPlanBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 执法检查记录内容同步
     */
    @PostMapping("/record")
    public R<Void> syncEnforcementRecord(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<EnforcementRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> enforcementService.syncEnforcementRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 执法检查隐患同步
     */
    @PostMapping("/trouble")
    public R<Void> syncEnforcementTrouble(@RequestHeader("Tenant-Id") String tenantId,
                                          @RequestBody @Valid List<EnforcementTroubleSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> enforcementService.syncEnforcementTroubleBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
