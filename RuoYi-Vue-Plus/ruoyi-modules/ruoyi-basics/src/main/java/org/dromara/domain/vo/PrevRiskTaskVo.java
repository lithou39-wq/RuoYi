package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevRiskTask;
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
 * 隐患排查任务数据视图对象 prev_risk_task
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskTask.class)
public class PrevRiskTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 管控措施 ID
     */
    private Long riskMeasureId;
    @ExcelProperty(value = "管控措施描述")
    private String riskMeasureDesc;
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
     * 巡检周期
     */
    @ExcelProperty(value = "巡检周期")
    private Long checkCycle;

    /**
     * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
     */
    @ExcelProperty(value = "巡检周期单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_task_check_cycle_unit")
    private Long checkCycleUnit;

    /**
     * 任务开始时间
     */
    @ExcelProperty(value = "任务开始时间")
    private Date taskStartTime;

    /**
     * 工作开始时间，指每日该任务开始执行的时间，当巡检周期是小时的时候为必填
     */
    @ExcelProperty(value = "工作开始时间")
    private Date workStartTime;

    /**
     * 工作结束时间，指每日该任务结束执行的时间，当巡检周期是小时的时候为必填
     */
    @ExcelProperty(value = "工作结束时间")
    private Date workEndTime;

    /**
     * 工作日类型：0 = 每天；1 = 法定工作日（我国职工的标准工作日，即国家机关、事业单位实行的统一工作时间）;2 = 非法定工作日（法定节假日及非调休周末，即除法定工作日外的时间）
     */
    @ExcelProperty(value = "工作日类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_task_work_day_type")
    private Long workDayType;

    /**
     * 任务类型：0 = 日常任务；1 = 主要负责人任务；2 = 技术负责人任务；3 = 操作负责人任务
     */
    @ExcelProperty(value = "任务类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_task_work_type")
    private Long workType;

    /**
     * 包保任务对应项,当任务类型为主要负责人任务1-9、技术负责人任务1-9，操作负责人任务时1-10，此项为必填。
     */
    @ExcelProperty(value = "包保任务对应项,当任务类型为主要负责人任务1-9、技术负责人任务1-9，操作负责人任务时1-10，此项为必填。")
    private Long taskNum;

    /**
     * 任务状态0=停用;1=启用
     */
    @ExcelProperty(value = "任务状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "task_status")
    private Long taskStatus;

    /**
     * 排查人多选
     */
    private String checkPersonIds;
    @ExcelProperty(value = "排查人")
    private String checkPersonNames;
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

}
