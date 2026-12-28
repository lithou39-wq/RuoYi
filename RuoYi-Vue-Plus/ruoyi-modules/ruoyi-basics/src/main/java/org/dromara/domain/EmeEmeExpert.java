package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急专家对象 eme_eme_expert
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_expert")
public class EmeEmeExpert extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 专家编码
     */
    private String expertCode;

    /**
     * 专家姓名
     */
    private String expertName;

    /**
     * 专家所在行政区域
     */
    private String areaCode;

    /**
     * 性别:0=男,1=女
     */
    private Long gender;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 出生年月
     */
    private Date birthDate;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    private Long degree;

    /**
     * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
     */
    private Long expertType;

    /**
     * 专家级别1=国家级2=省级3=市级4=县级5=企业
     */
    private Long exportLevel;

    /**
     * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
     */
    private Long goodAccidentType;

    /**
     * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
     */
    private Long goodWorkType;

    /**
     * 专业
     */
    private String major;

    /**
     * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
     */
    private Long title;

    /**
     * 联系方式
     */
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
    private String geo;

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
