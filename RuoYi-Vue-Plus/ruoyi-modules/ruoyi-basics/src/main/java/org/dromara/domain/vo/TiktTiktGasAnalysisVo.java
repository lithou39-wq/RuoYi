package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.TiktTiktGasAnalysis;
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
 * 气体分析数据视图对象 tikt_tikt_gas_analysis
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktGasAnalysis.class)
public class TiktTiktGasAnalysisVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @ExcelProperty(value = "作业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_special_work_type")
    private Long ticketType;

    /**
     * 特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 采样分析部位1=上部2=中部3=下部
     */
    @ExcelProperty(value = "采样分析部位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_gas_analysis_analysis_site")
    private Long analysisSite;

    /**
     * 采样地点
     */
    @ExcelProperty(value = "采样地点")
    private String sampPosition;

    /**
     * 气体名称
     */
    @ExcelProperty(value = "气体名称")
    private String gasName;

    /**
     * 合理标准【气体上限-下限】
     */
    @ExcelProperty(value = "合理标准【气体上限-下限】")
    private String eligibility;

    /**
     * 气体cas号
     */
    @ExcelProperty(value = "气体cas号")
    private String gasCash;

    /**
     * 气体类型1=有毒2=可燃3=氧气
     */
    @ExcelProperty(value = "气体类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_gas_analysis_gas_type")
    private Long gasType;

    /**
     * 采样时间
     */
    @ExcelProperty(value = "采样时间")
    private Date sampTime;

    /**
     * 分析结果:1=合格2=不合格
     */
    @ExcelProperty(value = "分析结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_gas_analysis_analytic_result")
    private Long analyticResult;

    /**
     * 分析人
     */
    @ExcelProperty(value = "分析人")
    private String assayer;

    /**
     * 签名
     */
    @ExcelProperty(value = "签名")
    private String sign;

    /**
     * 采集数值
     */
    @ExcelProperty(value = "采集数值")
    private String value;

    /**
     * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
     */
    @ExcelProperty(value = "分析结果单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_gas_analysis_unit")
    private Long unit;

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
