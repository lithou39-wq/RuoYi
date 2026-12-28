package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 隐患排查任务数据对象 prev_risk_task
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_task")
public class PrevRiskTask extends TenantEntity {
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
     * 管控措施 ID
     */
    private Long riskMeasureId;

    /**
     * 隐患排查内容
     */
    private String troubleshootContent;

    /**
     * 巡检周期
     */
    private Long checkCycle;

    /**
     * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
     */
    private Long checkCycleUnit;

    /**
     * 任务开始时间
     */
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
    private Long workType;

    /**
     * 包保任务对应项,当任务类型为主要负责人任务1-9、技术负责人任务1-9，操作负责人任务时1-10，此项为必填。
     */
    private Long taskNum;

    /**
     * 任务状态0=停用;1=启用
     */
    private Long taskStatus;

    /**
     * 排查人多选
     */
    private String checkPersonIds;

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
