package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 执法检查记录内容对象 enforcement_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("enforcement_record")
public class EnforcementRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 关联执法检查计划ID
     */
    private Long enforcementId;

    /**
     * 执法检查人员ID
     */
    private Long lawEnforcementOfficalsId;

    /**
     * 执法检查日期
     */
    private Date lawEnforcementDate;

    /**
     * 执法检查情况描述
     */
    private String lawEnforcementContent;

    /**
     * 是否执法1=是0=否
     */
    private Long isLawEnforcement;

    /**
     * 是否责令停产整顿1=是0=否
     */
    private Long isSuspendReorganization;

    /**
     * 是否提请关闭1=是0=否
     */
    private Long isRequestClose;

    /**
     * 是否给予经济处罚1=是0=否
     */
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
    private String sealConfiscationDecision;

    /**
     * 调查询问笔录（附件）
     */
    private String inquiryRecord;

    /**
     * 行政当场处罚决定书（附件）
     */
    private String administrativeOnsitePenaltyDecision;

    /**
     * 执法检查现场照片
     */
    private String enforcePic;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
