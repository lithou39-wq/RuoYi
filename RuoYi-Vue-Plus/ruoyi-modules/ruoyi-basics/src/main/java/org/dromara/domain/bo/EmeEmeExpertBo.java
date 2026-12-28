package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeExpert;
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
 * 应急专家业务对象 eme_eme_expert
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeExpert.class, reverseConvertGenerate = false)
public class EmeEmeExpertBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 专家编码
     */
    @NotBlank(message = "专家编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String expertCode;

    /**
     * 专家姓名
     */
    @NotBlank(message = "专家姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String expertName;

    /**
     * 专家所在行政区域
     */
    @NotBlank(message = "专家所在行政区域不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 性别:0=男,1=女
     */
    @NotNull(message = "性别:0=男,1=女不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gender;

    /**
     * 身份证号
     */
    @NotBlank(message = "身份证号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String idCard;

    /**
     * 出生年月
     */
    @NotNull(message = "出生年月不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date birthDate;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @NotNull(message = "学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long degree;

    /**
     * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
     */
    @NotNull(message = "专家类型1=安全生产专家2=应急救援专家3=其他类型专家不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long expertType;

    /**
     * 专家级别1=国家级2=省级3=市级4=县级5=企业
     */
    @NotNull(message = "专家级别1=国家级2=省级3=市级4=县级5=企业不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long exportLevel;

    /**
     * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
     */
    @NotNull(message = "擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long goodAccidentType;

    /**
     * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
     */
    @NotNull(message = "擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long goodWorkType;

    /**
     * 专业
     */
    @NotBlank(message = "专业不能为空", groups = { AddGroup.class, EditGroup.class })
    private String major;

    /**
     * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
     */
    @NotNull(message = "职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long title;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 工作经验
     */
    private String experience;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
