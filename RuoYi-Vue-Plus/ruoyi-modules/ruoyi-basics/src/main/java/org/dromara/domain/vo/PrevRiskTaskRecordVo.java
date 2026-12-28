package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevRiskTaskRecord;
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
 * 隐患排查记录视图对象 prev_risk_task_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskTaskRecord.class)
public class PrevRiskTaskRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 隐患排查任务 ID
     */
    private Long checkTaskId;

    /**
     * 管控措施ID
     */
    private Long riskMeasureId;

    /**
     * 风险事件ID
     */
    private Long riskEventId;
    @ExcelProperty(value = "风险事件")
    private String riskEventName;
    /**
     * 风险分析单元ID
     */
    private Long riskUnitId;
    @ExcelProperty(value = "风险分析单元")
    private String riskUnitName;
    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;
    @ExcelProperty(value = "风险分析对象")
    private String riskObjectName;

    /**
     * 隐患排查内容
     */
    @ExcelProperty(value = "隐患排查内容")
    private String troubleshootContent;

    /**
     * 管控措施描述
     */
    @ExcelProperty(value = "管控措施描述")
    private String riskMeasureDesc;

    /**
     * 排查人
     */
    private Long checkPersonId;

    /**
     * 排查人名称
     */
    @ExcelProperty(value = "排查人名称")
    private String checkPersonName;

    /**
     * 排查人电话
     */
    @ExcelProperty(value = "排查人电话")
    private String checkPersonTel;

    /**
     * 排查时间
     */
    @ExcelProperty(value = "排查时间")
    private Date checkTime;

    /**
     * 手机识别码 IMEI
     */
    @ExcelProperty(value = "手机识别码 IMEI")
    private String mobileMe;

    /**
     * 是否包保责任人任务标识：1=是0=否
     */
    @ExcelProperty(value = "是否包保责任人任务", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isDefend;

    /**
     * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
     */
    @ExcelProperty(value = "排查结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_task_record_check_status")
    private Long checkStatus;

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
