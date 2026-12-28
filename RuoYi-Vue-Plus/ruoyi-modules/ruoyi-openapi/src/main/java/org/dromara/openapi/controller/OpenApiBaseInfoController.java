package org.dromara.openapi.controller;

import cn.dev33.satoken.sign.annotation.SaCheckSign;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.domain.dto.BaseDangerSyncDto;
import org.dromara.openapi.service.OpenApiBaseInfoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【1】基础信息同步 Controller
 * 企业信息 / 重大危险源 / 设备设施 / 人员档案 / 资质证照 / 公用管线 / 化学品
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/base-info")
public class OpenApiBaseInfoController {

    private final OpenApiBaseInfoService baseInfoService;

    /**
     * 重大危险源同步 (包含新增、修改、逻辑删除)
     */
    @PostMapping("/danger")
    public R<Void> syncBaseDanger(@RequestHeader("Tenant-Id") String tenantId,
                                  @RequestBody @Valid List<BaseDangerSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDangerBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 人员档案同步
     */
    @PostMapping("/person-record")
    public R<Void> syncBasePersonRecord(@RequestHeader("Tenant-Id") String tenantId,
                                        @RequestBody List<org.dromara.openapi.domain.dto.BasePersonRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePersonRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 企业资质证照同步
     */
    @PostMapping("/company-certificate")
    public R<Void> syncBaseCompanyCertificate(@RequestHeader("Tenant-Id") String tenantId,
                                              @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseCompanyCertificateSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseCompanyCertificateBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 企业建设项目同步
     */
    @PostMapping("/company-project-record")
    public R<Void> syncBaseCompanyProjectRecord(@RequestHeader("Tenant-Id") String tenantId,
                                                @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseCompanyProjectRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseCompanyProjectRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 企业安全承诺同步
     */
    @PostMapping("/company-promise")
    public R<Void> syncBaseCompanyPromise(@RequestHeader("Tenant-Id") String tenantId,
                                          @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseCompanyPromiseSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseCompanyPromiseBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 企业基本信息同步
     */
    @PostMapping("/company-record")
    public R<Void> syncBaseCompanyRecord(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseCompanyRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseCompanyRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 重大危险源抽查记录同步
     */
    @PostMapping("/danger-check-record")
    public R<Void> syncBaseDangerCheckRecord(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDangerCheckRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDangerCheckRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 重大危险源评价报告同步
     */
    @PostMapping("/danger-evaluation")
    public R<Void> syncBaseDangerEvaluation(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDangerEvaluationSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDangerEvaluationBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 设备维保信息同步
     */
    @PostMapping("/device-maintenance-info")
    public R<Void> syncBaseDeviceMaintenanceInfo(@RequestHeader("Tenant-Id") String tenantId,
                                                 @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDeviceMaintenanceInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDeviceMaintenanceInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 设备启停记录同步
     */
    @PostMapping("/device-start-stop-info")
    public R<Void> syncBaseDeviceStartStopInfo(@RequestHeader("Tenant-Id") String tenantId,
                                               @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDeviceStartStopInfoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDeviceStartStopInfoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 值班管理同步
     */
    @PostMapping("/duty-manage")
    public R<Void> syncBaseDutyManage(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDutyManageSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDutyManageBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 值班人员同步
     */
    @PostMapping("/duty-person")
    public R<Void> syncBaseDutyPerson(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDutyPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDutyPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 值班记录同步
     */
    @PostMapping("/duty-record")
    public R<Void> syncBaseDutyRecord(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseDutyRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseDutyRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 设备台账同步
     */
    @PostMapping("/equipment-record")
    public R<Void> syncBaseEquipmentRecord(@RequestHeader("Tenant-Id") String tenantId,
                                           @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseEquipmentRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseEquipmentRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 装卸平台同步
     */
    @PostMapping("/loading-platform")
    public R<Void> syncBaseLoadingPlatform(@RequestHeader("Tenant-Id") String tenantId,
                                           @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseLoadingPlatformSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseLoadingPlatformBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 人员资质证书同步
     */
    @PostMapping("/person-certificate")
    public R<Void> syncBasePersonCertificate(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePersonCertificateSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePersonCertificateBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 重点工艺同步
     */
    @PostMapping("/process")
    public R<Void> syncBaseProcess(@RequestHeader("Tenant-Id") String tenantId,
                                   @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseProcessSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseProcessBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 生产装置同步
     */
    @PostMapping("/production-facility")
    public R<Void> syncBaseProductionFacility(@RequestHeader("Tenant-Id") String tenantId,
                                              @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseProductionFacilitySyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseProductionFacilityBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 公用管线同步
     */
    @PostMapping("/public-pipe")
    public R<Void> syncBasePublicPipe(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipeSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipeBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 管廊框架同步
     */
    @PostMapping("/public-pipeframe")
    public R<Void> syncBasePublicPipeframe(@RequestHeader("Tenant-Id") String tenantId,
                                           @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipeframeSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipeframeBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 管线巡检记录同步
     */
    @PostMapping("/public-pipe-inspection")
    public R<Void> syncBasePublicPipeInspection(@RequestHeader("Tenant-Id") String tenantId,
                                                @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipeInspectionSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipeInspectionBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 管线同步
     */
    @PostMapping("/public-pipeline")
    public R<Void> syncBasePublicPipeline(@RequestHeader("Tenant-Id") String tenantId,
                                          @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipelineSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipelineBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 管线组织机构同步
     */
    @PostMapping("/public-pipeline-org")
    public R<Void> syncBasePublicPipelineOrg(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipelineOrgSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipelineOrgBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 管线传感器同步
     */
    @PostMapping("/public-pipe-sensor")
    public R<Void> syncBasePublicPipeSensor(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<org.dromara.openapi.domain.dto.BasePublicPipeSensorSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBasePublicPipeSensorBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 重点监管化学品同步
     */
    @PostMapping("/sds")
    public R<Void> syncBaseSds(@RequestHeader("Tenant-Id") String tenantId,
                               @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseSdsSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseSdsBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 传感器基础信息同步
     */
    @PostMapping("/sensor")
    public R<Void> syncBaseSensor(@RequestHeader("Tenant-Id") String tenantId,
                                  @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseSensorSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseSensorBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 罐区同步
     */
    @PostMapping("/tank-area")
    public R<Void> syncBaseTankArea(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseTankAreaSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseTankAreaBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 储罐同步
     */
    @PostMapping("/tank")
    public R<Void> syncBaseTank(@RequestHeader("Tenant-Id") String tenantId,
                                @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseTankSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseTankBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 视频监控同步
     */
    @PostMapping("/video")
    public R<Void> syncBaseVideo(@RequestHeader("Tenant-Id") String tenantId,
                                 @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseVideoSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseVideoBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 库区同步
     */
    @PostMapping("/warehouse-area")
    public R<Void> syncBaseWarehouseArea(@RequestHeader("Tenant-Id") String tenantId,
                                         @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseWarehouseAreaSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseWarehouseAreaBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 仓库同步
     */
    @PostMapping("/warehouse")
    public R<Void> syncBaseWarehouse(@RequestHeader("Tenant-Id") String tenantId,
                                     @RequestBody @Valid List<org.dromara.openapi.domain.dto.BaseWarehouseSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncBaseWarehouseBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 组织机构/部门同步
     */
    @PostMapping("/sys-dept")
    public R<Void> syncSysDept(@RequestHeader("Tenant-Id") String tenantId,
                               @RequestBody @Valid List<org.dromara.openapi.domain.dto.SysDeptSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> baseInfoService.syncSysDeptBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
