package org.dromara.domain.bo;

import org.dromara.domain.EnforcementRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 执法检查记录内容业务对象 enforcement_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EnforcementRecord.class, reverseConvertGenerate = false)
public class EnforcementRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 关联执法检查计划ID
     */
    @NotNull(message = "关联执法检查计划ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enforcementId;

    /**
     * 执法检查人员ID
     */
    @NotNull(message = "执法检查人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long lawEnforcementOfficalsId;

    /**
     * 执法检查日期
     */
    @NotNull(message = "执法检查日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lawEnforcementDate;

    /**
     * 执法检查情况描述
     */
    @NotBlank(message = "执法检查情况描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lawEnforcementContent;

    /**
     * 是否执法1=是0=否
     */
    @NotNull(message = "是否执法1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isLawEnforcement;

    /**
     * 是否责令停产整顿1=是0=否
     */
    @NotNull(message = "是否责令停产整顿1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isSuspendReorganization;

    /**
     * 是否提请关闭1=是0=否
     */
    @NotNull(message = "是否提请关闭1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isRequestClose;

    /**
     * 是否给予经济处罚1=是0=否
     */
    @NotNull(message = "是否给予经济处罚1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "查封扣押决定书（附件）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sealConfiscationDecision;

    /**
     * 调查询问笔录（附件）
     */
    @NotBlank(message = "调查询问笔录（附件）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inquiryRecord;

    /**
     * 行政当场处罚决定书（附件）
     */
    @NotBlank(message = "行政当场处罚决定书（附件）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String administrativeOnsitePenaltyDecision;

    /**
     * 执法检查现场照片
     */
    @NotBlank(message = "执法检查现场照片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enforcePic;



    /**
     * 租户编号
     */
    private String tenantId;
}
