package org.dromara.openapi.controller;

import cn.dev33.satoken.sign.annotation.SaCheckSign;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.EduTrainPersonSyncDto;
import org.dromara.openapi.domain.dto.EduTrainPlanSyncDto;
import org.dromara.openapi.service.OpenApiEduService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【4】安全教育培训同步 Controller
 * 安全教育培训计划 / 考试记录
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/edu")
public class OpenApiEduController {

    private final OpenApiEduService eduService;

    /**
     * 安全教育培训计划同步
     * 用于同步企业侧建立的安全教育培训计划 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/train-plan")
    public R<Void> syncEduTrainPlan(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<EduTrainPlanSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> eduService.syncEduTrainPlanBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 安全培训人员考试记录同步
     * 用于同步企业侧参与对应培训计划的人员及其考试成绩记录 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/train-person")
    public R<Void> syncEduTrainPerson(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<EduTrainPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> eduService.syncEduTrainPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
