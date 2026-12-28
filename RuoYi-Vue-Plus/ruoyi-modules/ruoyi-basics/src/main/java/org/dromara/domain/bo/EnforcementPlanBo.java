package org.dromara.domain.bo;

import org.dromara.domain.EnforcementPlan;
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
 * 执法检查计划业务对象 enforcement_plan
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EnforcementPlan.class, reverseConvertGenerate = false)
public class EnforcementPlanBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 执法检查单位[企业信息下拉框]
     */
    @NotNull(message = "执法检查单位[企业信息下拉框]不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enforcementUnit;

    /**
     * 执法检查编号
     */
    @NotBlank(message = "执法检查编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enforcementCode;

    /**
     * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
     */
    @NotNull(message = "执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enforcementType;

    /**
     * 执法检查开始时间
     */
    @NotNull(message = "执法检查开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date enforcementStartTime;

    /**
     * 执法检查结束时间
     */
    @NotNull(message = "执法检查结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date enforcementEndTime;

    /**
     * 是否明察暗访1=是0=否
     */
    @NotNull(message = "是否明察暗访1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isCovertInspection;

    /**
     * 是否举报核实1=是0=否
     */
    @NotNull(message = "是否举报核实1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isReportVerification;

    /**
     * 执法检查状态：0=未开始;1=检查中;2=已完成
     */
    @NotBlank(message = "执法检查状态：0=未开始;1=检查中;2=已完成不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lawEnTaskStatus;

    /**
     * 发起人姓名
     */
    @NotBlank(message = "发起人姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String initiatorName;

    /**
     * 发起时间
     */
    @NotNull(message = "发起时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date nitiatorTime;

    /**
     * 执法检查任务描述
     */
    @NotBlank(message = "执法检查任务描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lawEnTaskDes;

    /**
     * 执法检查任务附件
     */
    @NotBlank(message = "执法检查任务附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lawEnTaskMission;



    /**
     * 租户编号
     */
    private String tenantId;
}
