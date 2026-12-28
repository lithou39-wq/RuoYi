package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskTask;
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
 * 隐患排查任务数据业务对象 prev_risk_task
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskTask.class, reverseConvertGenerate = false)
public class PrevRiskTaskBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 管控措施 ID
     */
    @NotNull(message = "管控措施 ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskMeasureId;

    /**
     * 隐患排查内容
     */
    @NotBlank(message = "隐患排查内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String troubleshootContent;

    /**
     * 巡检周期
     */
    @NotNull(message = "巡检周期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkCycle;

    /**
     * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
     */
    private Long checkCycleUnit;

    /**
     * 任务开始时间
     */
    @NotNull(message = "任务开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date taskStartTime;

    /**
     * 工作开始时间，指每日该任务开始执行的时间，当巡检周期是小时的时候为必填
     */
    private Date workStartTime;

    /**
     * 工作结束时间，指每日该任务结束执行的时间，当巡检周期是小时的时候为必填
     */
    private Date workEndTime;

    /**
     * 工作日类型：0 = 每天；1 = 法定工作日（我国职工的标准工作日，即国家机关、事业单位实行的统一工作时间）;2 = 非法定工作日（法定节假日及非调休周末，即除法定工作日外的时间）
     */
    private Long workDayType;

    /**
     * 任务类型：0 = 日常任务；1 = 主要负责人任务；2 = 技术负责人任务；3 = 操作负责人任务
     */
    @NotNull(message = "任务类型：0 = 日常任务；1 = 主要负责人任务；2 = 技术负责人任务；3 = 操作负责人任务不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long workType;

    /**
     * 包保任务对应项,当任务类型为主要负责人任务1-9、技术负责人任务1-9，操作负责人任务时1-10，此项为必填。
     */
    private Long taskNum;

    /**
     * 任务状态0=停用;1=启用
     */
    @NotNull(message = "任务状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskStatus;

    /**
     * 排查人多选
     */
    @NotBlank(message = "排查人多选不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkPersonIds;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 风险事件ID
     */
    private Long riskEventId;

    /**
     * 风险分析单元ID
     */
    private Long riskUnitId;

    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;

    /**
     * 租户编号
     */
    private String tenantId;
}
