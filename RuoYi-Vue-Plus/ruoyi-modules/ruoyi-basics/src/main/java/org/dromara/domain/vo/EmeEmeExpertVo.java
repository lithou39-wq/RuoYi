package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeExpert;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 应急专家视图对象 eme_eme_expert
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeExpert.class)
public class EmeEmeExpertVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 专家编码
     */
    @ExcelProperty(value = "专家编码")
    private String expertCode;

    /**
     * 专家姓名
     */
    @ExcelProperty(value = "专家姓名")
    private String expertName;

    /**
     * 专家所在行政区域
     */
    @ExcelProperty(value = "专家所在行政区域")
    private String areaCode;

    /**
     * 性别:0=男,1=女
     */
    @ExcelProperty(value = "性别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    private Long gender;

    /**
     * 身份证号
     */
    @ExcelProperty(value = "身份证号")
    private String idCard;

    /**
     * 出生年月
     */
    @ExcelProperty(value = "出生年月")
    private Date birthDate;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @ExcelProperty(value = "学历", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_degree")
    private Long degree;

    /**
     * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
     */
    @ExcelProperty(value = "专家类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_expert_type")
    private Long expertType;

    /**
     * 专家级别1=国家级2=省级3=市级4=县级5=企业
     */
    @ExcelProperty(value = "专家级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_export_level")
    private Long exportLevel;

    /**
     * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
     */
    @ExcelProperty(value = "擅长事故类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_good_accident_type")
    private Long goodAccidentType;

    /**
     * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
     */
    @ExcelProperty(value = "擅长工作类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_good_work_type")
    private Long goodWorkType;

    /**
     * 专业
     */
    @ExcelProperty(value = "专业")
    private String major;

    /**
     * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
     */
    @ExcelProperty(value = "职称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_title")
    private Long title;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String phone;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    private String email;

    /**
     * 工作经验
     */
    @ExcelProperty(value = "工作经验")
    private String experience;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
