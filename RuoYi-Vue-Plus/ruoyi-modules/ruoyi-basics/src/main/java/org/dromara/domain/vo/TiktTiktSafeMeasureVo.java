package org.dromara.domain.vo;

import org.dromara.domain.TiktTiktSafeMeasure;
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
 * 安全措施清单视图对象 tikt_tikt_safe_measure
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktSafeMeasure.class)
public class TiktTiktSafeMeasureVo implements Serializable {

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
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 安全措施编码
     */
    @ExcelProperty(value = "安全措施编码")
    private Long safeMeasureCode;

    /**
     * 安全措施内容
     */
    @ExcelProperty(value = "安全措施内容")
    private String safeMeasureContent;

    /**
     * 是否涉及：1=是0=否
     */
    @ExcelProperty(value = "是否涉及", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isInvolve;

    /**
     * 确认人
     */
    @ExcelProperty(value = "确认人")
    private String confirmer;

    /**
     * 确认人签字
     */
    private String confirmerSign;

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
