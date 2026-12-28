package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 隐患排查任务数据 同步DTO
 */
@Data
public class PrevRiskTaskSyncDto {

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
     * 管控措施 ID
     */
    @NotNull(message = "管控措施 ID不能为空")
    private Long riskMeasureId;

    /**
     * 隐患排查内容
     */
    @NotBlank(message = "隐患排查内容不能为空")
    private String troubleshootContent;

    /**
     * 巡检周期
     */
    @NotNull(message = "巡检周期不能为空")
    private Long checkCycle;

    /**
     * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
     */
    private Long checkCycleUnit;

    /**
     * 任务开始时间
     */
    @NotNull(message = "任务开始时间不能为空")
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
     * 工作日类型：0 = 每天；1 = 法定工作日；2 = 非法定工作日
     */
    private Long workDayType;

    /**
     * 任务类型：0 = 日常任务；1 = 主要负责人任务；2 = 技术负责人任务；3 = 操作负责人任务
     */
    @NotNull(message = "任务类型不能为空")
    private Long workType;

    /**
     * 包保任务对应项,当任务类型为主要负责人任务1-9、技术负责人任务1-9，操作负责人任务时1-10，此项为必填。
     */
    private Long taskNum;

    /**
     * 任务状态0=停用;1=启用
     */
    @NotNull(message = "任务状态不能为空")
    private Long taskStatus;

    /**
     * 排查人多选
     */
    @NotBlank(message = "排查人多选不能为空")
    private String checkPersonIds;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
