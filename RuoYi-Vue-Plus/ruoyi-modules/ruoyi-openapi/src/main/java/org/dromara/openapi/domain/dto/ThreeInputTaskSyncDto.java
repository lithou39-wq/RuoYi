package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 三录入-检查任务 同步DTO
 */
@Data
public class ThreeInputTaskSyncDto {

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
     * 省厅下发任务ID
     */
    private String govTaskId;

    /**
     * 任务名称
     */
    @NotBlank(message = "任务名称不能为空")
    private String taskName;

    /**
     * 任务开始时间
     */
    @NotNull(message = "任务开始时间不能为空")
    private Date taskStartTime;

    /**
     * 任务结束时间
     */
    @NotNull(message = "任务结束时间不能为空")
    private Date taskEndTime;

    /**
     * 任务描述
     */
    @NotBlank(message = "任务描述不能为空")
    private String taskContent;

    /**
     * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
     */
    @NotNull(message = "任务类型不能为空")
    private Long taskType;

    /**
     * 部门ID
     */
    private Long deptId;

}
