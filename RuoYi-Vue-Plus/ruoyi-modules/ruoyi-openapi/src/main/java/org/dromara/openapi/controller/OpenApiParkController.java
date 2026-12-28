package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.ParkBanSyncDto;
import org.dromara.openapi.domain.dto.ParkBasicInfoSyncDto;
import org.dromara.openapi.domain.dto.ParkSafetySystemSyncDto;
import org.dromara.openapi.service.OpenApiParkService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【7】园区同步 Controller
 * 禁限控目录 / 园区基础信息 / 园区安全管理体系
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/park")
public class OpenApiParkController {

    private final OpenApiParkService parkService;

    /**
     * 禁限控目录同步
     */
    @PostMapping("/ban")
    public R<Void> syncParkBan(@RequestHeader("Tenant-Id") String tenantId,
                               @RequestBody @Valid List<ParkBanSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> parkService.syncParkBanBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 园区基础信息同步
     */
    @PostMapping("/basic-info")
    public R<Void> syncParkBasicInfo(@RequestHeader("Tenant-Id") String tenantId,
                                     @RequestBody @Valid List<ParkBasicInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> parkService.syncParkBasicInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 园区安全管理体系同步
     */
    @PostMapping("/safety-system")
    public R<Void> syncParkSafetySystem(@RequestHeader("Tenant-Id") String tenantId,
                                        @RequestBody @Valid List<ParkSafetySystemSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> parkService.syncParkSafetySystemBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
