package org.dromara.domain.vo;

import org.dromara.domain.ThirdUnitsPerson;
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
 * 第三方单位人员视图对象 third_units_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsPerson.class)
public class ThirdUnitsPersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 第三方单位id
     */
    @ExcelProperty(value = "第三方单位")
    private Long thirdUnitsId;
    private String thirdUnitsName;
    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    private String personName;

    /**
     * 人员编码
     */
    @ExcelProperty(value = "人员编码")
    private String personCode;

    /**
     * 身份证号
     */
    @ExcelProperty(value = "身份证号 ")
    private String idCode;

    /**
     * 年龄
     */
    @ExcelProperty(value = "年龄")
    private Long ages;

    /**
     * 性别:0=男,1=女
     */
    @ExcelProperty(value = "性别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    private Long gender;

    /**
     * 入园原因
     */
    @ExcelProperty(value = "入园原因")
    private String reason;

    /**
     * 状态 0=正常，3=已拉黑
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_unit_status")
    private Long status;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @ExcelProperty(value = "学历", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_education")
    private Long education;

    /**
     * 籍贯
     */
    @ExcelProperty(value = "籍贯")
    private String nativePlace;

    /**
     * 民族
     */
    @ExcelProperty(value = "民族")
    private String nation;

    /**
     * 黑名单原因。上传状态为拉黑， 该字段必填
     */
    @ExcelProperty(value = "黑名单原因。上传状态为拉黑， 该字段必填")
    private String reasonForBlacklist;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String mobilePhone;

    /**
     * 岗位名称
     */
    @ExcelProperty(value = "岗位名称")
    private String jobPosition;

    /**
     * 是否高风险岗位 0=否 1=是
     */
    @ExcelProperty(value = "是否高风险岗位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long whetherRisk;

    /**
     * 是否特种作业人员0=否1=是
     */
    @ExcelProperty(value = "是否特种作业人员", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师0=否1=是
     */
    @ExcelProperty(value = "是否注册安全工程师", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isRegisterSecurityPeople;

    /**
     * 是否专职安全人员0=否1=是
     */
    @ExcelProperty(value = "是否专职安全人员", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isSafetyProduceManagePeople;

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
