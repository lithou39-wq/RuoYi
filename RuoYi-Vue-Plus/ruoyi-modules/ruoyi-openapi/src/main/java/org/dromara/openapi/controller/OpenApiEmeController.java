package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.EmeEmeAccidentSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeMaterialSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeDrillPlanSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeExpertSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeShelterSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeTeamSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeWarehouseSyncDto;
import org.dromara.openapi.domain.dto.EmeEmePlanInfoSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeInstitutionSyncDto;
import org.dromara.openapi.domain.dto.EmeEmeMedicalOrgSyncDto;
import org.dromara.openapi.service.OpenApiEmeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【5】应急救援同步 Controller
 * 事故事件信息 / 应急物资信息 / 应急演练计划 / 应急专家 / 应急避难场所 / 应急救援队伍 / 应急物资仓库 / 应急预案管理 / 应急机构 / 医疗机构资源
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/eme")
public class OpenApiEmeController {

    private final OpenApiEmeService emeService;

    /**
     * 事故事件信息同步
     * 接收企业上报的事故详情、伤亡情况、现场图片等 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/accident")
    public R<Void> syncEmeEmeAccident(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<EmeEmeAccidentSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeAccidentBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急物资信息同步
     * 同步企业侧应急物资名称、数量、仓库、状态等 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/material")
    public R<Void> syncEmeEmeMaterial(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<EmeEmeMaterialSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeMaterialBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急演练计划信息同步
     * 接收年度、季度计划信息及相关演练附件 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/drill-plan")
    public R<Void> syncEmeEmeDrillPlan(@RequestHeader("Tenant-Id") String tenantId,
                                       @RequestBody @Valid List<EmeEmeDrillPlanSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeDrillPlanBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急专家同步
     * 同步专家资源池 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/expert")
    public R<Void> syncEmeEmeExpert(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<EmeEmeExpertSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeExpertBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急避难场所同步
     * 同步企业侧应急避难场所 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/shelter")
    public R<Void> syncEmeEmeShelter(@RequestHeader("Tenant-Id") String tenantId,
                                     @RequestBody @Valid List<EmeEmeShelterSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeShelterBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急救援队伍同步
     * 同步企业侧应急救援队伍 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/team")
    public R<Void> syncEmeEmeTeam(@RequestHeader("Tenant-Id") String tenantId,
                                  @RequestBody @Valid List<EmeEmeTeamSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeTeamBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急物资仓库同步
     * 同步企业侧应急物资仓库 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/warehouse")
    public R<Void> syncEmeEmeWarehouse(@RequestHeader("Tenant-Id") String tenantId,
                                       @RequestBody @Valid List<EmeEmeWarehouseSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeWarehouseBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急预案管理同步
     * 同步企业侧应急预案管理 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/plan-info")
    public R<Void> syncEmeEmePlanInfo(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<EmeEmePlanInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmePlanInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 应急机构同步
     * 同步企业侧应急机构 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/institution")
    public R<Void> syncEmeEmeInstitution(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<EmeEmeInstitutionSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeInstitutionBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 医疗机构资源同步
     * 同步企业侧医疗机构资源 (支持新增、修改、逻辑删除)
     */
    @PostMapping("/medical-org")
    public R<Void> syncEmeEmeMedicalOrg(@RequestHeader("Tenant-Id") String tenantId,
                                        @RequestBody @Valid List<EmeEmeMedicalOrgSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> emeService.syncEmeEmeMedicalOrgBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
