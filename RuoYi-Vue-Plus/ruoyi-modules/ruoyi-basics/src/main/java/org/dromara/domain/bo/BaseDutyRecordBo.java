package org.dromara.domain.bo;

import org.dromara.domain.BaseDutyRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 值班记录业务对象 base_duty_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDutyRecord.class, reverseConvertGenerate = false)
public class BaseDutyRecordBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 值班记录ID
     */
    @NotNull(message = "值班记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dutyId;

    /**
     * 在岗状态1=计划值班2=已下班3=请假
     */
    @NotNull(message = "在岗状态1=计划值班2=已下班3=请假不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long workerStatus;

    /**
     * 值班记录
     */
    @NotBlank(message = "值班记录不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workRecord;

    /**
     * 交接内容
     */
    private String handoverContent;

    /**
     * 注意事项
     */
    @NotBlank(message = "注意事项不能为空", groups = { AddGroup.class, EditGroup.class })
    private String precautions;

    /**
     * 领导指示
     */
    private String leaderInstructions;

    /**
     * 重要事项
     */
    private String importantItems;

    /**
     * 工作内容
     */
    private String workContent;

    /**
     * 值班附件
     */
    private String dutyAttachment;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
