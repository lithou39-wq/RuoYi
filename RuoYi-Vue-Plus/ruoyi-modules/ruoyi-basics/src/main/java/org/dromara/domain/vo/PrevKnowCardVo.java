package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevKnowCard;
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
 * 三卡信息-应知卡视图对象 prev_know_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevKnowCard.class)
public class PrevKnowCardVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;
    @ExcelProperty(value = "风险分析对象")
    private String riskObjectName;
    /**
     * 应知卡名称
     */
    @ExcelProperty(value = "应知卡名称")
    private String knowName;

    /**
     * 承诺人
     */
    @ExcelProperty(value = "承诺人")
    private String knower;

    /**
     * 所属岗位
     */
    @ExcelProperty(value = "所属岗位")
    private String position;

    /**
     * 制卡时间
     */
    @ExcelProperty(value = "制卡时间")
    private Date knowDate;

    /**
     * 主要危险有害因素
     */
    @ExcelProperty(value = "主要危险有害因素")
    private String hazardous;

    /**
     * 易导致事故风险
     */
    @ExcelProperty(value = "易导致事故风险")
    private String accidentRisk;

    /**
     * 应知卡附件
     */
    @ExcelProperty(value = "应知卡附件")
    private String file;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @ExcelProperty(value = "风险等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_know_card_risk_level")
    private Long riskLevel;

    /**
     * 风险管控措施
     */
    @ExcelProperty(value = "风险管控措施")
    private String riskMeasure;

    /**
     * 应急处置对策
     */
    @ExcelProperty(value = "应急处置对策")
    private String emergencyMeasures;

    /**
     * 安全警示标示1=指示标志；2=警示作业安全警示标志；3=逃生避难警示标志；4=风向警示标志
     */
    @ExcelProperty(value = "安全警示标示", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_know_card_safety_warning_sign")
    private Long safetyWarningSign;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
    private String deptName;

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
