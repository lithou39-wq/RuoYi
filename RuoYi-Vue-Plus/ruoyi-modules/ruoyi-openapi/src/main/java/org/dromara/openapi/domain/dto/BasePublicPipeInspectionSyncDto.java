package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePublicPipeInspection 同步DTO
 */
@Data
public class BasePublicPipeInspectionSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 巡检管廊ID
     */
    @NotNull(message = "巡检管廊ID不能为空")
    private Long pipeId;

    /**
     * 巡检开始时间
     */
    @NotNull(message = "巡检开始时间不能为空")
    private Date inspectionStartTime;

    /**
     * 巡检结束时间
     */
    @NotNull(message = "巡检结束时间不能为空")
    private Date inspectionEndTime;

    /**
     * 巡检人
     */
    @NotBlank(message = "巡检人不能为空")
    private String inspectionPerson;

    /**
     * 巡检单位
     */
    @NotBlank(message = "巡检单位不能为空")
    private String inspectionOrg;

    /**
     * 巡检结果
     */
    @NotBlank(message = "巡检结果不能为空")
    private String inspectionResult;

    /**
     * 巡检记录附件
     */
    private String inspectionRecord;

}
