package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 执法检查计划 同步DTO
 */
@Data
public class EnforcementPlanSyncDto {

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
     * 执法检查单位[企业信息下拉框]
     */
    @NotNull(message = "执法检查单位不能为空")
    private Long enforcementUnit;

    /**
     * 执法检查编号
     */
    @NotBlank(message = "执法检查编号不能为空")
    private String enforcementCode;

    /**
     * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
     */
    @NotNull(message = "执法检查计划类型不能为空")
    private Long enforcementType;

    /**
     * 执法检查开始时间
     */
    @NotNull(message = "执法检查开始时间不能为空")
    private Date enforcementStartTime;

    /**
     * 执法检查结束时间
     */
    @NotNull(message = "执法检查结束时间不能为空")
    private Date enforcementEndTime;

    /**
     * 是否明察暗访1=是0=否
     */
    @NotNull(message = "是否明察暗访不能为空")
    private Long isCovertInspection;

    /**
     * 是否举报核实1=是0=否
     */
    @NotNull(message = "是否举报核实不能为空")
    private Long isReportVerification;

    /**
     * 执法检查状态：0=未开始;1=检查中;2=已完成
     */
    @NotBlank(message = "执法检查状态不能为空")
    private String lawEnTaskStatus;

    /**
     * 发起人姓名
     */
    @NotBlank(message = "发起人姓名不能为空")
    private String initiatorName;

    /**
     * 发起时间
     */
    @NotNull(message = "发起时间不能为空")
    private Date nitiatorTime;

    /**
     * 执法检查任务描述
     */
    @NotBlank(message = "执法检查任务描述不能为空")
    private String lawEnTaskDes;

    /**
     * 执法检查任务附件
     */
    @NotBlank(message = "执法检查任务附件不能为空")
    private String lawEnTaskMission;

    /**
     * 部门ID
     */
    private Long deptId;

}
