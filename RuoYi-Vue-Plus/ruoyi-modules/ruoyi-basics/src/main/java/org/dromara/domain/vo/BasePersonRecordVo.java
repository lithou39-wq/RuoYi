package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BasePersonRecord;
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
 * 人员基础信息视图对象 base_person_record
 *
 * @author xuxioashuo
 * @date 2026-04-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePersonRecord.class)
public class BasePersonRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 人员名称
     */
    @ExcelProperty(value = "人员名称")
    private String name;

    /**
     * 工号
     */
    @ExcelProperty(value = "工号")
    private String jobCode;

    /**
     * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
     */
    @ExcelProperty(value = "人员类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_person_type")
    private Long personType;

    /**
     * 出生日期
     */
    @ExcelProperty(value = "出生日期")
    private Date birthDate;

    /**
     * 证件类型1=居民身份证2=士官证3=学生证4-驾驶证5=护照
     */
    @ExcelProperty(value = "证件类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_id_type")
    private Long idType;

    /**
     * 证件号码
     */
    @ExcelProperty(value = "证件号码")
    private String idCard;

    /**
     * 手机号码
     */
    @ExcelProperty(value = "手机号码")
    private String mobile;

    /**
     * 性别:0=男,1=女
     */
    @ExcelProperty(value = "性别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    private Long gender;

    /**
     * 所属部门
     */
    private Long deptId;
    @ExcelProperty(value = "所属部门")
    private String deptName;
    /**
     * 所属岗位
     */
    private Long positionId;
    @ExcelProperty(value = "所属岗位")
    private String positionName;
    /**
     * 最后毕业院校
     */
    @ExcelProperty(value = "最后毕业院校")
    private String lastGradCollege;

    /**
     * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
     */
    @ExcelProperty(value = "学历", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_education")
    private Long education;

    /**
     * 所学专业:1=化工类,2=安全工程类,3=其他
     */
    @ExcelProperty(value = "所学专业", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_major_type")
    private Long majorType;

    /**
     * 专业名称
     */
    @ExcelProperty(value = "专业名称")
    private String majorName;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
    private String duties;

    /**
     * 入职时间
     */
    @ExcelProperty(value = "入职时间")
    private Date entryDate;

    /**
     * 是否具备化工学历背景:1=是,0=否
     */
    @ExcelProperty(value = "是否具备化工学历背景", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long chemicalDiploma;

    /**
     * 是否专职安全人员:0= 否,1=是
     */
    @ExcelProperty(value = "是否专职安全人员:0= 否,1=是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long isSafetyProduceManagePeople;

    /**
     * 是否特种作业人员:0= 否,1=是
     */
    @ExcelProperty(value = "是否特种作业人员:0= 否,1=是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long isSecurityBuilderPeople;

    /**
     * 是否注册安全工程师:0=否,1=是
     */
    @ExcelProperty(value = "是否注册安全工程师:0=否,1=是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long isRegisterSecurityPeople;

    /**
     * 注册安全工程师资格类型:1=煤矿安全2=金属非金属矿山安全3=化工安全4=金属冶炼安全5建筑施工安全6=道路运输安全7=其他安全
     */
    @ExcelProperty(value = "注册安全工程师资格类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_security_qualication_type")
    private Long securityQualicationType;

    /**
     * 注册安全工程师证书名称
     */
    @ExcelProperty(value = "注册安全工程师证书名称")
    private String securityCertiName;

    /**
     * 注册安全工程师证书编号
     */
    @ExcelProperty(value = "注册安全工程师证书编号")
    private String securityCertiNum;

    /**
     * 注册安全工程师初领时间
     */
    @ExcelProperty(value = "注册安全工程师初领时间")
    private Date securityFirstIssuDate;

    /**
     * 注册安全工程师证书有效期起
     */
    @ExcelProperty(value = "注册安全工程师证书有效期起")
    private Date securityEffStime;

    /**
     * 注册安全工程师证书有效期止
     */
    @ExcelProperty(value = "注册安全工程师证书有效期止")
    private Date securityEffEtime;

    /**
     * 人员状态:1=禁用,2= 正常,3=冻结,4=离职
     */
    @ExcelProperty(value = "人员状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_status")
    private Long status;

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
