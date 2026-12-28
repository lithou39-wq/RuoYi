package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 三录入-检查任务对象 three_input_task
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("three_input_task")
public class ThreeInputTask extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 省厅下发任务ID
     */
    private String govTaskId;

    /**
     * 任务名称 
     */
    private String taskName;

    /**
     * 任务开始时间
     */
    private Date taskStartTime;

    /**
     * 任务结束时间
     */
    private Date taskEndTime;

    /**
     * 任务描述
     */
    private String taskContent;

    /**
     * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
     */
    private Long taskType;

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
