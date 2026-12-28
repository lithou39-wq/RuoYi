package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsProjectPerson;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 第三方单位项目人员业务对象 third_units_project_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsProjectPerson.class, reverseConvertGenerate = false)
public class ThirdUnitsProjectPersonBo extends BaseEntity {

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
     * 第三方单位项目
     */
    @NotNull(message = "第三方单位项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitProjectId;

    /**
     * 第三方单位人员
     */
    @NotNull(message = "第三方单位人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitPersonId;



    /**
     * 租户编号
     */
    private String tenantId;
}
