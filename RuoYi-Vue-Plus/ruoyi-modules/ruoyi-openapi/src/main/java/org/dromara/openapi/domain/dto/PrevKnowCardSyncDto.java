package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 应知卡 同步DTO
 */
@Data
public class PrevKnowCardSyncDto {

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
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空")
    private Long riskObjectId;

    /**
     * 应知卡名称
     */
    @NotBlank(message = "应知卡名称不能为空")
    private String knowName;

    /**
     * 承诺人
     */
    @NotBlank(message = "承诺人不能为空")
    private String knower;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空")
    private String position;

    /**
     * 制卡时间
     */
    @NotNull(message = "制卡时间不能为空")
    private Date knowDate;

    /**
     * 主要危险有害因素
     */
    @NotBlank(message = "主要危险有害因素不能为空")
    private String hazardous;

    /**
     * 易导致事故风险
     */
    @NotBlank(message = "易导致事故风险不能为空")
    private String accidentRisk;

    /**
     * 应知卡附件
     */
    @NotBlank(message = "应知卡附件不能为空")
    private String file;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @NotNull(message = "风险等级不能为空")
    private Long riskLevel;

    /**
     * 风险管控措施
     */
    @NotBlank(message = "风险管控措施不能为空")
    private String riskMeasure;

    /**
     * 应急处置对策
     */
    @NotBlank(message = "应急处置对策不能为空")
    private String emergencyMeasures;

    /**
     * 安全警示标示1=指示标志；2=警示作业安全警示标志；3=逃生避难警示标志；4=风向警示标志
     */
    private Long safetyWarningSign;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
