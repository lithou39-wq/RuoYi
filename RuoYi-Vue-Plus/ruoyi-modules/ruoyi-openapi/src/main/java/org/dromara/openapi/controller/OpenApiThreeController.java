package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.ThreeInputTaskSyncDto;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckItemSyncDto;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckScoreSyncDto;
import org.dromara.openapi.service.OpenApiThreeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【11】三录入同步 Controller
 * 检查任务 / 检查项信息 / 检查项评分细则信息
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/three")
public class OpenApiThreeController {

    private final OpenApiThreeService threeService;

    /**
     * 三录入-检查任务同步
     */
    @PostMapping("/input-task")
    public R<Void> syncThreeInputTask(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<ThreeInputTaskSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> threeService.syncThreeInputTaskBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 三录入-检查项信息同步
     */
    @PostMapping("/input-task-check-item")
    public R<Void> syncThreeInputTaskCheckItem(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<ThreeInputTaskCheckItemSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> threeService.syncThreeInputTaskCheckItemBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 三录入-检查项评分细则信息同步
     */
    @PostMapping("/input-task-check-score")
    public R<Void> syncThreeInputTaskCheckScore(@RequestHeader("Tenant-Id") String tenantId,
                                                @RequestBody @Valid List<ThreeInputTaskCheckScoreSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> threeService.syncThreeInputTaskCheckScoreBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
