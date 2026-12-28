package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeDrillPlan;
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
 * 应急演练计划信息视图对象 eme_eme_drill_plan
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeDrillPlan.class)
public class EmeEmeDrillPlanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 演练计划编码
     */
    @ExcelProperty(value = "演练计划编码")
    private String drillCode;

    /**
     * 演练计划名称
     */
    @ExcelProperty(value = "演练计划名称")
    private String drillName;

    /**
     * 演练类型：1=桌面演练;2=实战演练
     */
    @ExcelProperty(value = "演练类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_drill_plan_drill_type")
    private Long drillType;

    /**
     * 预案ID
     */
    private Long planId;
    @ExcelProperty(value = "预案名称")
    private String planName;
    /**
     * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
     */
    @ExcelProperty(value = "演练级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_drill_plan_drill_level")
    private Long drillLevel;

    /**
     * 演练场景
     */
    @ExcelProperty(value = "演练场景")
    private String drillScene;

    /**
     * 演练地点
     */
    @ExcelProperty(value = "演练地点")
    private String drillPlace;

    /**
     * 预计完成日期
     */
    @ExcelProperty(value = "预计完成日期")
    private Date finishDate;

    /**
     * 参与人数
     */
    @ExcelProperty(value = "参与人数")
    private Long particNum;

    /**
     * 附件
     */
    private String attach;

    /**
     * 计划状态：1=已发布;2=已废止
     */
    @ExcelProperty(value = "计划状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_drill_plan_plan_state")
    private Long planState;

    /**
     * 编制人
     */
    @ExcelProperty(value = "编制人")
    private String writerByName;

    /**
     * 审核人
     */
    @ExcelProperty(value = "审核人")
    private String checkByName;

    /**
     * 批准时间
     */
    @ExcelProperty(value = "批准时间")
    private Date authorizeTime;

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
