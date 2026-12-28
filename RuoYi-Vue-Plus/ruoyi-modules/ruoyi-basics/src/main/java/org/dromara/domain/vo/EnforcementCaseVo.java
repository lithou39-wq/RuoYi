package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EnforcementCase;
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
 * 执法案件管理视图对象 enforcement_case
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EnforcementCase.class)
public class EnforcementCaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 关联执法检查计划编号
     */
    private Long enforcementId;
    @ExcelProperty(value = "执法检查计划编号")
    private String enforcementCode;
    /**
     * 案件名称
     */
    @ExcelProperty(value = "案件名称")
    private String caseName;

    /**
     * 案件编号
     */
    @ExcelProperty(value = "案件编号")
    private String caseCode;

    /**
     * 执法部门
     */
    @ExcelProperty(value = "执法部门")
    private String lawEnforcementDepartment;

    /**
     * 执法人员ID
     */
    private Long inspectionPersonId;
    @ExcelProperty(value = "执法人员")
    private String inspectionPersonName;
    /**
     * 立案时间
     */
    @ExcelProperty(value = "立案时间")
    private Date ilingTime;

    /**
     * 整改时间
     */
    @ExcelProperty(value = "整改时间")
    private Date closingTime;

    /**
     * 执法文书附件
     */
    private String enforceDoc;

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
