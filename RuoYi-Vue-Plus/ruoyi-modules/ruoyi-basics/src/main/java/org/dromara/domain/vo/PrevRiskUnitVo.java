package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevRiskUnit;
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
 * 风险分析单元视图对象 prev_risk_unit
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskUnit.class)
public class PrevRiskUnitVo implements Serializable {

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
     * 风险分析单元名称
     */
    @ExcelProperty(value = "风险分析单元名称")
    private String riskUnitName;

    /**
     * 风险点类型编码1=作业活动2=设备设施
     */
    @ExcelProperty(value = "风险点类型编码", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_point_type")
    private Long pointType;

    /**
     * 判定方式1=ls;2=lec
     */
    @ExcelProperty(value = "判定方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_judgment_method")
    private Long judgmentMethod;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String deviceName;

    /**
     * 设备编码
     */
    @ExcelProperty(value = "设备编码")
    private String deviceCode;

    /**
     * 作业类型1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业【多选逗号隔开】
     */
    @ExcelProperty(value = "作业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_special_work_type")
    private String specialWorkType;

    /**
     * 作业内容
     */
    @ExcelProperty(value = "作业内容")
    private String specialWorkContent;

    /**
     * 计划复评时间
     */
    @ExcelProperty(value = "计划复评时间")
    private Date reviewDate;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "所属部门")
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

    /**
     * 单元状态1=正常0=停用
     */
    @ExcelProperty(value = "单元状态")
    @ExcelDictFormat(dictType = "task_status")
    private Long status;

}
