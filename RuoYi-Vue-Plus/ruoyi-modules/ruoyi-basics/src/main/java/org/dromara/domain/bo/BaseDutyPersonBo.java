package org.dromara.domain.bo;

import org.dromara.domain.BaseDutyPerson;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 值班人员业务对象 base_duty_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDutyPerson.class, reverseConvertGenerate = false)
public class BaseDutyPersonBo extends BaseEntity {

    @NotNull(message = "20不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 值班记录ID
     */
    @NotNull(message = "值班记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dutyId;

    /**
     * 人员类型:1=带班领导2=值班领导3=值班员
     */
    @NotNull(message = "人员类型:1=带班领导2=值班领导3=值班员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personType;

    /**
     * 值班人员
     */
    @NotNull(message = "值班人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personId;

    /**
     * 人员姓名
     */
    @NotBlank(message = "人员姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 人员电话
     */
    @NotBlank(message = "人员电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personTel;

    /**
     * 人员部门
     */
    @NotBlank(message = "人员部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personDept;

    /**
     * 人员岗位
     */
    @NotBlank(message = "人员岗位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personPost;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
