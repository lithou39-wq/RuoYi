package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 执法检查记录内容 同步DTO
 */
@Data
public class EnforcementRecordSyncDto {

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
     * 关联执法检查计划ID
     */
    @NotNull(message = "关联执法检查计划ID不能为空")
    private Long enforcementId;

    /**
     * 执法检查人员ID
     */
    @NotNull(message = "执法检查人员ID不能为空")
    private Long lawEnforcementOfficalsId;

    /**
     * 执法检查日期
     */
    @NotNull(message = "执法检查日期不能为空")
    private Date lawEnforcementDate;

    /**
     * 执法检查情况描述
     */
    @NotBlank(message = "执法检查情况描述不能为空")
    private String lawEnforcementContent;

    /**
     * 是否执法1=是0=否
     */
    @NotNull(message = "是否执法不能为空")
    private Long isLawEnforcement;

    /**
     * 是否责令停产整顿1=是0=否
     */
    @NotNull(message = "是否责令停产整顿不能为空")
    private Long isSuspendReorganization;

    /**
     * 是否提请关闭1=是0=否
     */
    @NotNull(message = "是否提请关闭不能为空")
    private Long isRequestClose;

    /**
     * 是否给予经济处罚1=是0=否
     */
    @NotNull(message = "是否给予经济处罚不能为空")
    private Long isEconomicPenalty;

    /**
     * 是否立案1=是0=否
     */
    private String register;

    /**
     * 罚款金额（元）
     */
    private BigDecimal fineAmount;

    /**
     * 查封扣押决定书（附件）
     */
    @NotBlank(message = "查封扣押决定书（附件）不能为空")
    private String sealConfiscationDecision;

    /**
     * 调查询问笔录（附件）
     */
    @NotBlank(message = "调查询问笔录（附件）不能为空")
    private String inquiryRecord;

    /**
     * 行政当场处罚决定书（附件）
     */
    @NotBlank(message = "行政当场处罚决定书（附件）不能为空")
    private String administrativeOnsitePenaltyDecision;

    /**
     * 执法检查现场照片
     */
    @NotBlank(message = "执法检查现场照片不能为空")
    private String enforcePic;

    /**
     * 部门ID
     */
    private Long deptId;

}
