package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

@Data
public class BasePersonRecordSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空")
    private String name;

    /**
     * 工号
     */
    private String jobCode;

    /**
     * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
     */
    @NotNull(message = "人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他不能为空")
    private Long personType;

    /**
     * 出生日期
     */
    @NotNull(message = "出生日期不能为空")
    private Date birthDate;

    /**
     * 证件类型1=居民身份证2=士官证3=学生证4-驾驶证5=护照
     */
    @NotNull(message = "证件类型1=居民身份证2=士官证3=学生证4-驾驶证5=护照不能为空")
    private Long idType;

    /**
     * 证件号码
     */
    @NotBlank(message = "证件号码不能为空")
    private String idCard;

    /**
     * 手机号码
     */
    @NotBlank(message = "手机号码不能为空")
    private String mobile;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别:0=男,1=女不能为空")
    private Long gender;

    /**
     * 所属岗位
     */
    @NotNull(message = "所属岗位不能为空")
    private Long positionId;

    /**
     * 最后毕业院校
     */
    private String lastGradCollege;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科
     * 学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    private Long education;

    /**
     * 所学专业:1=化工类,2=安全工程类,3=其他
     */
    @NotNull(message = "所学专业:1=化工类,2=安全工程类,3=其他不能为空")
    private Long majorType;

    /**
     * 专业名称
     */
    private String majorName;

    /**
     * 职务
     */
    @NotBlank(message = "职务不能为空")
    private String duties;

    /**
     * 入职时间
     */
    @NotNull(message = "入职时间不能为空")
    private Date entryDate;

    /**
     * 是否具备化工学历背景:1=是,0=否
     */
    private Long chemicalDiploma;

    /**
     * 是否专职安全人员:0= 否,1=是
     */
    private Long isSafetyProduceManagePeople;

    /**
     * 是否特种作业人员:0= 否,1=是
     */
    @NotNull(message = "是否特种作业人员:0= 否,1=是不能为空")
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师:0=否,1=是
     */
    private Long isRegisterSecurityPeople;

    /**
     * 注册安全工程师资格类型:1=煤矿安全2=金属非金属矿山安全3=化工安全4=金属冶炼安全5建筑施工安全6=道路运输安全7=其他安全
     */
    private Long securityQualicationType;

    /**
     * 注册安全工程师证书名称
     */
    private String securityCertiName;

    /**
     * 注册安全工程师证书编号
     */
    private String securityCertiNum;

    /**
     * 注册安全工程师初领时间
     */
    private Date securityFirstIssuDate;

    /**
     * 注册安全工程师证书有效期起
     */
    private Date securityEffStime;

    /**
     * 注册安全工程师证书有效期止
     */
    private Date securityEffEtime;

    /**
     * 人员状态:1=禁用,2= 正常,3=冻结,4=离职
     */
    private Long status;

    /**
     * 所属部门
     */
    private Long deptId;

}
