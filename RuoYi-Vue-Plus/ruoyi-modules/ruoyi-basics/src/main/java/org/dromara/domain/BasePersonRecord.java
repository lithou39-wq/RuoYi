package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员基础信息对象 base_person_record
 *
 * @author xuxioashuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_person_record")
public class BasePersonRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 人员名称
     */
    private String name;

    /**
     * 工号
     */
    private String jobCode;

    /**
     * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
     */
    private Long personType;

    /**
     * 出生日期
     */
    private Date birthDate;

    /**
     * 证件类型1=居民身份证2=士官证3=学生证4-驾驶证5=护照
     */
    private Long idType;

    /**
     * 证件号码
     */
    private String idCard;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 性别:0=男,1=女
     */
    private Long gender;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 所属岗位
     */
    private Long positionId;

    /**
     * 最后毕业院校
     */
    private String lastGradCollege;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    private Long education;

    /**
     * 所学专业:1=化工类,2=安全工程类,3=其他
     */
    private Long majorType;

    /**
     * 专业名称
     */
    private String majorName;

    /**
     * 职务
     */
    private String duties;

    /**
     * 入职时间
     */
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
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
