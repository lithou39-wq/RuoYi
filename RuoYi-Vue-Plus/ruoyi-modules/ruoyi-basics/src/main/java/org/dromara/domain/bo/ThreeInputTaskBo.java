package org.dromara.domain.bo;

import org.dromara.domain.ThreeInputTask;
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
 * 三录入-检查任务业务对象 three_input_task
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThreeInputTask.class, reverseConvertGenerate = false)
public class ThreeInputTaskBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 省厅下发任务ID
     */
    private String govTaskId;

    /**
     * 任务名称 
     */
    @NotBlank(message = "任务名称 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskName;

    /**
     * 任务开始时间
     */
    @NotNull(message = "任务开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date taskStartTime;

    /**
     * 任务结束时间
     */
    @NotNull(message = "任务结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date taskEndTime;

    /**
     * 任务描述
     */
    @NotBlank(message = "任务描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskContent;

    /**
     * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
     */
    @NotNull(message = "任务类型0=重大危险源企业专项检查1=油气储存企业专项检查不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskType;



    /**
     * 租户编号
     */
    private String tenantId;
}
