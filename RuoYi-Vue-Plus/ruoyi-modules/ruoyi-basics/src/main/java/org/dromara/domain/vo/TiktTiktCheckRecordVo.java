package org.dromara.domain.vo;

import org.dromara.domain.TiktTiktCheckRecord;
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
 * 作业票抽查记录视图对象 tikt_tikt_check_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktCheckRecord.class)
public class TiktTiktCheckRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 作业类型:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @ExcelProperty(value = "作业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_special_work_type")
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;
    @ExcelProperty(value = "特殊作业内容")
    private Long ticketName;

    /**
     * 抽查人员
     */
    @ExcelProperty(value = "抽查人员")
    private String checker;

    /**
     * 检查位置
     */
    @ExcelProperty(value = "检查位置")
    private String checkPosition;

    /**
     * 是否必须现场监督作业：1=是0=否
     */
    @ExcelProperty(value = "是否必须现场监督作业", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long xcjd;

    /**
     * 风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确
     */
    @ExcelProperty(value = "风险辨识结果准确度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_check_record_risk_result")
    private Long riskResult;

    /**
     * 安全措施落实4=全面落实3=基本落实2=部分落实1=未落实
     */
    @ExcelProperty(value = "安全措施落实", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_check_record_measure_result")
    private Long measureResult;

    /**
     * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
     */
    @ExcelProperty(value = "特殊作业结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_gas_analysis_analytic_result")
    private Long tiktResult;

    /**
     * 有无违章:0=无1=有
     */
    @ExcelProperty(value = "有无违章", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_warehouse_firewall_status")
    private Long isViolation;

    /**
     * 违章人员
     */
    @ExcelProperty(value = "违章人员")
    private String violationPerson;

    /**
     * 违章类型[多选]:1=票证过期2=未经审批擅自作业3=监护人离岗4=作业人员无证上岗5=交底不到位6=不正确佩戴防护用品7=未做风险辨识8=违章指挥、强令冒险作业9=擅自改变作业方案
     */
    @ExcelProperty(value = "违章类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_check_record_violation_type")
    private String violationType;

    /**
     * 有无隐患:0=无1=有
     */
    @ExcelProperty(value = "有无隐患", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_warehouse_firewall_status")
    private Long isDanger;

    /**
     * 隐患名称
     */
    @ExcelProperty(value = "隐患名称")
    private String dangerName;

    /**
     * 隐患描述
     */
    @ExcelProperty(value = "隐患描述")
    private String dangerContent;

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
