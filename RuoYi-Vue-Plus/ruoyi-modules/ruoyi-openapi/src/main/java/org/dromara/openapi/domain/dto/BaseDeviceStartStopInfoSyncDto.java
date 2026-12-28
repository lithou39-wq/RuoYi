package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDeviceStartStopInfo 同步DTO
 */
@Data
public class BaseDeviceStartStopInfoSyncDto {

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
     * 开停车类型：0=停车1=开车
     */
    @NotNull(message = "开停车类型：0=停车1=开车不能为空")
    private Long startStopType;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @NotNull(message = "当前状态1=进行中,2=已完成不能为空")
    private Long operationStatus;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空")
    private Date startTime;

    /**
     * 计划完成时间
     */
    @NotNull(message = "计划完成时间不能为空")
    private Date expireTime;

    /**
     * 实际完成时间
     */
    private Date endTime;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @NotNull(message = "是否摘除联锁：0=否1=是不能为空")
    private Long whetherRemove;

    /**
     * 责任人
     */
    @NotBlank(message = "责任人不能为空")
    private String responsiblePerson;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String contactInformation;

    /**
     * 绑定应急预案[附件]
     */
    private String emergencyFile;

    /**
     * 备案资料[附件]
     */
    @NotBlank(message = "备案资料[附件]不能为空")
    private String recordName;

}
