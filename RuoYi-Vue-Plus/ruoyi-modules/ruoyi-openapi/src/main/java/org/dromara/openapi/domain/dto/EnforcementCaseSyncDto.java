package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 执法案件管理 同步DTO
 */
@Data
public class EnforcementCaseSyncDto {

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
     * 关联执法检查计划编号
     */
    @NotNull(message = "关联执法检查计划编号不能为空")
    private Long enforcementId;

    /**
     * 案件名称
     */
    @NotBlank(message = "案件名称不能为空")
    private String caseName;

    /**
     * 案件编号
     */
    @NotBlank(message = "案件编号不能为空")
    private String caseCode;

    /**
     * 执法部门
     */
    @NotBlank(message = "执法部门不能为空")
    private String lawEnforcementDepartment;

    /**
     * 执法人员ID
     */
    @NotNull(message = "执法人员ID不能为空")
    private Long inspectionPersonId;

    /**
     * 立案时间
     */
    @NotNull(message = "立案时间不能为空")
    private Date ilingTime;

    /**
     * 整改时间
     */
    @NotNull(message = "整改时间不能为空")
    private Date closingTime;

    /**
     * 执法文书附件
     */
    @NotBlank(message = "执法文书附件不能为空")
    private String enforceDoc;

    /**
     * 部门ID
     */
    private Long deptId;

}
