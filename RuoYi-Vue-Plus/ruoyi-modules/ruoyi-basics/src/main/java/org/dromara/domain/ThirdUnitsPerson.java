package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 第三方单位人员对象 third_units_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_person")
public class ThirdUnitsPerson extends TenantEntity {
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
     * 第三方单位id
     */
    private Long thirdUnitsId;

    /**
     * 姓名
     */
    private String personName;

    /**
     * 人员编码
     */
    private String personCode;

    /**
     * 身份证号
     */
    private String idCode;

    /**
     * 年龄
     */
    private Long ages;

    /**
     * 性别:0=男,1=女
     */
    private Long gender;

    /**
     * 入园原因
     */
    private String reason;

    /**
     * 状态 0=正常，3=已拉黑
     */
    private Long status;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    private Long education;

    /**
     * 籍贯
     */
    private String nativePlace;

    /**
     * 民族
     */
    private String nation;

    /**
     * 黑名单原因。上传状态为拉黑， 该字段必填
     */
    private String reasonForBlacklist;

    /**
     * 联系电话
     */
    private String mobilePhone;

    /**
     * 岗位名称
     */
    private String jobPosition;

    /**
     * 是否高风险岗位 0=否 1=是
     */
    private Long whetherRisk;

    /**
     * 是否特种作业人员0=否1=是
     */
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师0=否1=是
     */
    private Long isRegisterSecurityPeople;

    /**
     * 是否专职安全人员0=否1=是
     */
    private Long isSafetyProduceManagePeople;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
