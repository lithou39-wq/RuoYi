package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDangerEvaluation 同步DTO
 */
@Data
public class BaseDangerEvaluationSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 报告名称
     */
    @NotBlank(message = "报告名称不能为空")
    private String reportName;

    /**
     * 重大危险源id
     */
    @NotNull(message = "重大危险源id不能为空")
    private Long dangerId;

    /**
     * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
     */
    @NotNull(message = "资质证书分类:1=安全评价报告2=SIL 等级评估报告不能为空")
    private Long certificateType;

    /**
     * 报告生效日期
     */
    @NotNull(message = "报告生效日期不能为空")
    private Date regtime;

    /**
     * 有效时间
     */
    @NotNull(message = "有效时间不能为空")
    private Date endtime;

    /**
     * 评价/评估机构名称
     */
    @NotBlank(message = "评价/评估机构名称不能为空")
    private String organizationName;

    /**
     * 经办人
     */
    @NotBlank(message = "经办人不能为空")
    private String agentName;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String contactPhone;

    /**
     * 报告附件
     */
    @NotBlank(message = "报告附件不能为空")
    private String attachment;

}
