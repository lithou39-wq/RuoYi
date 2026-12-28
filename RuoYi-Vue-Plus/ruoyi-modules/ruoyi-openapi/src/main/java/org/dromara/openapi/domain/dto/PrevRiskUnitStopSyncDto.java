package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 停用/检修记录 同步DTO
 */
@Data
public class PrevRiskUnitStopSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 所属风险单元ID
     */
    @NotNull(message = "所属风险单元ID不能为空")
    private Long riskUnitId;

    /**
     * 装置停用或者检维修开始时间
     */
    @NotNull(message = "装置停用或者检维修开始时间不能为空")
    private Date stopStartTime;

    /**
     * 装置停用或者检维修结束时间
     */
    @NotNull(message = "装置停用或者检维修结束时间不能为空")
    private Date stopEndTime;

    /**
     * 描述停用原因
     */
    @NotBlank(message = "描述停用原因不能为空")
    private String stopReason;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
