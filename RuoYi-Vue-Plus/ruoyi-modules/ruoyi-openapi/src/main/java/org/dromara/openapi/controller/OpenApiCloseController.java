package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.service.OpenApiCloseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【2】封闭化管理数据同步 Controller
 * 人员通行记录 / 车辆通行记录
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/close")
public class OpenApiCloseController {

    private final OpenApiCloseService closeService;

    /**
     * 人员通行记录同步
     */
    @PostMapping("/close-person-access-record")
    public R<Void> syncClosePersonAccessRecord(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<org.dromara.openapi.domain.dto.ClosePersonAccessRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> closeService.syncClosePersonAccessRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 车辆通行记录同步
     */
    @PostMapping("/close-car-access-record")
    public R<Void> syncCloseCarAccessRecord(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<org.dromara.openapi.domain.dto.CloseCarAccessRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> closeService.syncCloseCarAccessRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
