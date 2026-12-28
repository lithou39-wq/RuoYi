package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsPerson;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 第三方单位人员业务对象 third_units_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsPerson.class, reverseConvertGenerate = false)
public class ThirdUnitsPersonBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位id
     */
    @NotNull(message = "第三方单位id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitsId;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 人员编码
     */
    @NotBlank(message = "人员编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personCode;

    /**
     * 身份证号
     */
    @NotBlank(message = "身份证号 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String idCode;

    /**
     * 年龄
     */
    @NotNull(message = "年龄不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ages;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别:0=男,1=女不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gender;

    /**
     * 入园原因
     */
    private String reason;

    /**
     * 状态 0=正常，3=已拉黑
     */
    @NotNull(message = "状态 0=正常，3=已拉黑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long status;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @NotNull(message = "学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long education;

    /**
     * 籍贯
     */
    @NotBlank(message = "籍贯不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nativePlace;

    /**
     * 民族
     */
    @NotBlank(message = "民族不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nation;

    /**
     * 黑名单原因。上传状态为拉黑， 该字段必填
     */
    private String reasonForBlacklist;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobilePhone;

    /**
     * 岗位名称
     */
    @NotBlank(message = "岗位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobPosition;

    /**
     * 是否高风险岗位 0=否 1=是
     */
    @NotNull(message = "是否高风险岗位 0=否 1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long whetherRisk;

    /**
     * 是否特种作业人员0=否1=是
     */
    @NotNull(message = "是否特种作业人员0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师0=否1=是
     */
    @NotNull(message = "是否注册安全工程师0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isRegisterSecurityPeople;

    /**
     * 是否专职安全人员0=否1=是
     */
    @NotNull(message = "是否专职安全人员0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isSafetyProduceManagePeople;



    /**
     * 租户编号
     */
    private String tenantId;
}
