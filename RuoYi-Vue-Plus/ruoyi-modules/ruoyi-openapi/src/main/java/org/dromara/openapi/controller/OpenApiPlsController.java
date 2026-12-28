package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.PlsPersonLocationSyncDto;
import org.dromara.openapi.domain.dto.PlsZoneInfoSyncDto;
import org.dromara.openapi.service.OpenApiPlsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【8】人员定位同步 Controller
 * 人员实时定位数据 / 区域边界信息
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/pls")
public class OpenApiPlsController {

    private final OpenApiPlsService plsService;

    /**
     * 人员实时定位数据同步
     */
    @PostMapping("/person-location")
    public R<Void> syncPlsPersonLocation(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<PlsPersonLocationSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> plsService.syncPlsPersonLocationBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 区域边界信息同步
     */
    @PostMapping("/zone-info")
    public R<Void> syncPlsZoneInfo(@RequestHeader("Tenant-Id") String tenantId,
                                   @RequestBody @Valid List<PlsZoneInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> plsService.syncPlsZoneInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
