package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsProjectSchedule;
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
 * 第三方单位项目进度业务对象 third_units_project_schedule
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsProjectSchedule.class, reverseConvertGenerate = false)
public class ThirdUnitsProjectScheduleBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位项目
     */
    @NotNull(message = "第三方单位项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitProjectId;

    /**
     * 项目时间
     */
    @NotNull(message = "项目时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date projectDate;

    /**
     * 进展内容
     */
    @NotBlank(message = "进展内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String processContent;

    /**
     * 备注
     */
    private String remark;



    /**
     * 租户编号
     */
    private String tenantId;
}
