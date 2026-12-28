package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 执法人员 同步DTO
 */
@Data
public class EnforcementPersonnelSyncDto {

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
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空")
    private String personnelName;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别不能为空")
    private Long gender;

    /**
     * 执法期限
     */
    @NotNull(message = "执法期限不能为空")
    private Date enforcementYears;

    /**
     * 所属单位
     */
    @NotBlank(message = "所属单位不能为空")
    private String affiliatedUnit;

    /**
     * 上级机关
     */
    @NotBlank(message = "上级机关不能为空")
    private String superiorAuthority;

    /**
     * 执法检查部门
     */
    @NotBlank(message = "执法检查部门不能为空")
    private String enforcementInspectionDept;

    /**
     * 办公室电话
     */
    @NotBlank(message = "办公室电话不能为空")
    private String officePhone;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String contactInfo;

    /**
     * 所辖案件名称
     */
    @NotBlank(message = "所辖案件名称不能为空")
    private String jurisdictionCaseName;

    /**
     * 执法证件/附件
     */
    private String attachment;

    /**
     * 部门ID
     */
    private Long deptId;

}
