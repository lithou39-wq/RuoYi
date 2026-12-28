package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EnforcementPlan;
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
 * 执法检查计划视图对象 enforcement_plan
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EnforcementPlan.class)
public class EnforcementPlanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 执法检查单位[企业信息下拉框]
     */
    @ExcelProperty(value = "执法检查单位")
    private Long enforcementUnit;

    /**
     * 执法检查编号
     */
    @ExcelProperty(value = "执法检查编号")
    private String enforcementCode;

    /**
     * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
     */
    @ExcelProperty(value = "执法检查计划类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "enforcement_plan_enforcement_type")
    private Long enforcementType;

    /**
     * 执法检查开始时间
     */
    @ExcelProperty(value = "执法检查开始时间")
    private Date enforcementStartTime;

    /**
     * 执法检查结束时间
     */
    @ExcelProperty(value = "执法检查结束时间")
    private Date enforcementEndTime;

    /**
     * 是否明察暗访1=是0=否
     */
    @ExcelProperty(value = "是否明察暗访", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isCovertInspection;

    /**
     * 是否举报核实1=是0=否
     */
    @ExcelProperty(value = "是否举报核实", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isReportVerification;

    /**
     * 执法检查状态：0=未开始;1=检查中;2=已完成
     */
    @ExcelProperty(value = "执法检查状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "enforcement_plan_law_en_task_status")
    private String lawEnTaskStatus;

    /**
     * 发起人姓名
     */
    @ExcelProperty(value = "发起人姓名")
    private String initiatorName;

    /**
     * 发起时间
     */
    @ExcelProperty(value = "发起时间")
    private Date nitiatorTime;

    /**
     * 执法检查任务描述
     */
    @ExcelProperty(value = "执法检查任务描述")
    private String lawEnTaskDes;

    /**
     * 执法检查任务附件
     */
    private String lawEnTaskMission;

    /**
     * 执法检查单位名称
     */
    @ExcelProperty(value = "执法检查单位名称")
    private String enforcementUnitName;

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
