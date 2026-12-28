package org.dromara.domain.vo;

import org.dromara.domain.PrevRiskEventMeasures;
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
 * 风险管控措施数据视图对象 prev_risk_event_measures
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskEventMeasures.class)
public class PrevRiskEventMeasuresVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险事件 ID
     */
    private Long riskEventId;
    @ExcelProperty(value = "风险事件")
    private String riskEventName;
    /**
     * 管控方式：1 = 自动化监控；2 = 隐患排查;
     */
    @ExcelProperty(value = "管控方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_measures_data_src")
    private Long dataSrc;

    /**
     * 管控措施描述
     */
    @ExcelProperty(value = "管控措施描述")
    private String riskMeasureDesc;

    /**
     * 隐患排查内容
     */
    @ExcelProperty(value = "隐患排查内容")
    private String troubleshootContent;

    /**
     * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
     */
    @ExcelProperty(value = "管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_measures_classify1")
    private Long classify1;

    /**
     * 管控措施分类 2：1-1 = 工艺控制；1-2 = 关键设备 / 部件；1-3 = 安全附件；1-4 = 安全仪表；1-5 = 其它；2-1 = 动设备；2-2 = 静设备；2-3 = 其它；3-1 = 人员资质；3-2 = 操作记录；3-3 = 交接班；3-4 = 其它；4-1 = 应急设施；4-2 = 个体防护；4-3 = 消防设施；4-4 = 应急预案；4-5 = 其它
     */
    @ExcelProperty(value = "管控措施分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_measures_classify2")
    private String classify2;

    /**
     * 管控措施分类 3
     */
    @ExcelProperty(value = "管控措施分类 3")
    private String classify3;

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
