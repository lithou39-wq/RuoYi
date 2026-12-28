package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 第三方单位人员 同步DTO
 */
@Data
public class ThirdUnitsPersonSyncDto {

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
     * 第三方单位id
     */
    @NotNull(message = "第三方单位id不能为空")
    private Long thirdUnitsId;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空")
    private String personName;

    /**
     * 人员编码
     */
    @NotBlank(message = "人员编码不能为空")
    private String personCode;

    /**
     * 身份证号
     */
    @NotBlank(message = "身份证号不能为空")
    private String idCode;

    /**
     * 年龄
     */
    @NotNull(message = "年龄不能为空")
    private Long ages;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别不能为空")
    private Long gender;

    /**
     * 入园原因
     */
    private String reason;

    /**
     * 状态 0=正常，3=已拉黑
     */
    @NotNull(message = "状态不能为空")
    private Long status;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @NotNull(message = "学历不能为空")
    private Long education;

    /**
     * 籍贯
     */
    @NotBlank(message = "籍贯不能为空")
    private String nativePlace;

    /**
     * 民族
     */
    @NotBlank(message = "民族不能为空")
    private String nation;

    /**
     * 黑名单原因。上传状态为拉黑， 该字段必填
     */
    private String reasonForBlacklist;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空")
    private String mobilePhone;

    /**
     * 岗位名称
     */
    @NotBlank(message = "岗位名称不能为空")
    private String jobPosition;

    /**
     * 是否高风险岗位 0=否 1=是
     */
    @NotNull(message = "是否高风险岗位不能为空")
    private Long whetherRisk;

    /**
     * 是否特种作业人员0=否1=是
     */
    @NotNull(message = "是否特种作业人员不能为空")
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师0=否1=是
     */
    @NotNull(message = "是否注册安全工程师不能为空")
    private Long isRegisterSecurityPeople;

    /**
     * 是否专职安全人员0=否1=是
     */
    @NotNull(message = "是否专职安全人员不能为空")
    private Long isSafetyProduceManagePeople;

    /**
     * 部门ID
     */
    private Long deptId;

}
