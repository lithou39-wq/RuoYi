package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EnforcementPersonnel;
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
 * 执法人员视图对象 enforcement_personnel
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EnforcementPersonnel.class)
public class EnforcementPersonnelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 人员名称
     */
    @ExcelProperty(value = "人员名称")
    private String personnelName;

    /**
     * 性别:0=男,1=女
     */
    @ExcelProperty(value = "性别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    private Long gender;

    /**
     * 执法期限
     */
    @ExcelProperty(value = "执法期限")
    private Date enforcementYears;

    /**
     * 所属单位
     */
    @ExcelProperty(value = "所属单位")
    private String affiliatedUnit;

    /**
     * 上级机关
     */
    @ExcelProperty(value = "上级机关")
    private String superiorAuthority;

    /**
     * 执法检查部门
     */
    @ExcelProperty(value = "执法检查部门")
    private String enforcementInspectionDept;

    /**
     * 办公室电话
     */
    @ExcelProperty(value = "办公室电话")
    private String officePhone;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String contactInfo;

    /**
     * 所辖案件名称
     */
    @ExcelProperty(value = "所辖案件名称")
    private String jurisdictionCaseName;

    /**
     * 执法证件/附件
     */
    private String attachment;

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
