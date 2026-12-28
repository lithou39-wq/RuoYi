package org.dromara.domain.bo;

import org.dromara.domain.PrevKnowCard;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 三卡信息-应知卡业务对象 prev_know_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevKnowCard.class, reverseConvertGenerate = false)
public class PrevKnowCardBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskObjectId;

    /**
     * 应知卡名称
     */
    @NotBlank(message = "应知卡名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String knowName;

    /**
     * 承诺人
     */
    @NotBlank(message = "承诺人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String knower;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String position;

    /**
     * 制卡时间
     */
    @NotNull(message = "制卡时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date knowDate;

    /**
     * 主要危险有害因素
     */
    @NotBlank(message = "主要危险有害因素不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hazardous;

    /**
     * 易导致事故风险
     */
    @NotBlank(message = "易导致事故风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentRisk;

    /**
     * 应知卡附件
     */
    @NotBlank(message = "应知卡附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String file;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @NotNull(message = "风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskLevel;

    /**
     * 风险管控措施
     */
    @NotBlank(message = "风险管控措施不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskMeasure;

    /**
     * 应急处置对策
     */
    @NotBlank(message = "应急处置对策不能为空", groups = { AddGroup.class, EditGroup.class })
    private String emergencyMeasures;

    /**
     * 安全警示标示1=指示标志；2=警示作业安全警示标志；3=逃生避难警示标志；4=风向警示标志
     */
    private Long safetyWarningSign;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
