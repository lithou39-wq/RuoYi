package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDeviceMaintenanceInfo 同步DTO
 */
@Data
public class BaseDeviceMaintenanceInfoSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 装置id
     */
    @NotNull(message = "装置id不能为空")
    private Long productionFacilityId;

    /**
     * 装置编号
     */
    @NotBlank(message = "装置编号不能为空")
    private String productionFacilityCode;

    /**
     * 装置名称
     */
    @NotBlank(message = "装置名称不能为空")
    private String productionFacilityName;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 装置责任人
     */
    @NotBlank(message = "装置责任人不能为空")
    private String deviceOwner;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String deviceOwnerTelephone;

    /**
     * 检修名称
     */
    @NotBlank(message = "检修名称不能为空")
    private String maintenanceName;

    /**
     * 检修内容
     */
    @NotBlank(message = "检修内容不能为空")
    private String maintenanceContent;

    /**
     * 大检修开始时间
     */
    @NotNull(message = "大检修开始时间不能为空")
    private Date maintenanceStartTime;

    /**
     * 大检修计划结束时间
     */
    @NotNull(message = "大检修计划结束时间不能为空")
    private Date maintenanceExpireTime;

    /**
     * 大检修实际结束时间
     */
    @NotNull(message = "大检修实际结束时间不能为空")
    private Date maintenanceEndTime;

    /**
     * 大检修责任人
     */
    @NotBlank(message = "大检修责任人不能为空")
    private String maintenanceResponsiblePerson;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String contactInformation;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @NotNull(message = "是否摘除联锁：0=否1=是不能为空")
    private Long whetherRemove;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @NotNull(message = "当前状态1=进行中,2=已完成不能为空")
    private Long operationStatus;

    /**
     * 应急预案文件
     */
    private String emergencyFile;

    /**
     * 大检修方案
     */
    @NotBlank(message = "大检修方案不能为空")
    private String planFile;

}
