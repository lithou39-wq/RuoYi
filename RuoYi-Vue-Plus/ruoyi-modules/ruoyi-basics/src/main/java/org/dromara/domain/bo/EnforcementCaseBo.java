package org.dromara.domain.bo;

import org.dromara.domain.EnforcementCase;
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
 * 执法案件管理业务对象 enforcement_case
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EnforcementCase.class, reverseConvertGenerate = false)
public class EnforcementCaseBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 关联执法检查计划编号
     */
    @NotNull(message = "关联执法检查计划编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enforcementId;

    /**
     * 案件名称
     */
    @NotBlank(message = "案件名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String caseName;

    /**
     * 案件编号
     */
    @NotBlank(message = "案件编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String caseCode;

    /**
     * 执法部门
     */
    @NotBlank(message = "执法部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lawEnforcementDepartment;

    /**
     * 执法人员ID
     */
    @NotNull(message = "执法人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inspectionPersonId;

    /**
     * 立案时间
     */
    @NotNull(message = "立案时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ilingTime;

    /**
     * 整改时间
     */
    @NotNull(message = "整改时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date closingTime;

    /**
     * 执法文书附件
     */
    @NotBlank(message = "执法文书附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enforceDoc;



    /**
     * 租户编号
     */
    private String tenantId;
}
