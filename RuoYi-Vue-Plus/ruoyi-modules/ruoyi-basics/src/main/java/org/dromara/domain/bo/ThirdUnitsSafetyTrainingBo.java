package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsSafetyTraining;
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
 * 第三方单位安全教育培训记录业务对象 third_units_safety_training
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsSafetyTraining.class, reverseConvertGenerate = false)
public class ThirdUnitsSafetyTrainingBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 第三方人员
     */
    @NotNull(message = "第三方人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdPersonId;

    /**
     * 培训类型：1=入场培训2=车间培训3=班组培训
     */
    @NotNull(message = "培训类型：1=入场培训2=车间培训3=班组培训不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainType;

    /**
     * 培训名称
     */
    @NotBlank(message = "培训名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainName;

    /**
     * 培训内容
     */
    private String trainContent;

    /**
     * 培训时间
     */
    @NotNull(message = "培训时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date trainTimed;

    /**
     * 培训成绩
     */
    @NotNull(message = "培训成绩不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainScore;

    /**
     * 是否合格：1=是0=否
     */
    @NotNull(message = "是否合格：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long whetherValid;



    /**
     * 租户编号
     */
    private String tenantId;
}
