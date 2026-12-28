package org.dromara.domain.bo;

import org.dromara.domain.EnforcementPersonnel;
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
 * 执法人员业务对象 enforcement_personnel
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EnforcementPersonnel.class, reverseConvertGenerate = false)
public class EnforcementPersonnelBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personnelName;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别:0=男,1=女不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gender;

    /**
     * 执法期限
     */
    @NotNull(message = "执法期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date enforcementYears;

    /**
     * 所属单位
     */
    @NotBlank(message = "所属单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String affiliatedUnit;

    /**
     * 上级机关
     */
    @NotBlank(message = "上级机关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String superiorAuthority;

    /**
     * 执法检查部门
     */
    @NotBlank(message = "执法检查部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enforcementInspectionDept;

    /**
     * 办公室电话
     */
    @NotBlank(message = "办公室电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String officePhone;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactInfo;

    /**
     * 所辖案件名称
     */
    @NotBlank(message = "所辖案件名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jurisdictionCaseName;

    /**
     * 执法证件/附件
     */
    private String attachment;



    /**
     * 租户编号
     */
    private String tenantId;
}
