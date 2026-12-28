package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 执法检查计划对象 enforcement_plan
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("enforcement_plan")
public class EnforcementPlan extends TenantEntity {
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
     * 执法检查单位[企业信息下拉框]
     */
    private Long enforcementUnit;

    /**
     * 执法检查编号
     */
    private String enforcementCode;

    /**
     * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
     */
    private Long enforcementType;

    /**
     * 执法检查开始时间
     */
    private Date enforcementStartTime;

    /**
     * 执法检查结束时间
     */
    private Date enforcementEndTime;

    /**
     * 是否明察暗访1=是0=否
     */
    private Long isCovertInspection;

    /**
     * 是否举报核实1=是0=否
     */
    private Long isReportVerification;

    /**
     * 执法检查状态：0=未开始;1=检查中;2=已完成
     */
    private String lawEnTaskStatus;

    /**
     * 发起人姓名
     */
    private String initiatorName;

    /**
     * 发起时间
     */
    private Date nitiatorTime;

    /**
     * 执法检查任务描述
     */
    private String lawEnTaskDes;

    /**
     * 执法检查任务附件
     */
    private String lawEnTaskMission;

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
