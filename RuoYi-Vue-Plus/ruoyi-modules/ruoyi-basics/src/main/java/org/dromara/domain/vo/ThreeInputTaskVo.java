package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThreeInputTask;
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
 * 三录入-检查任务视图对象 three_input_task
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThreeInputTask.class)
public class ThreeInputTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 省厅下发任务ID
     */
    private String govTaskId;

    /**
     * 任务名称
     */
    @ExcelProperty(value = "任务名称 ")
    private String taskName;

    /**
     * 任务开始时间
     */
    @ExcelProperty(value = "任务开始时间")
    private Date taskStartTime;

    /**
     * 任务结束时间
     */
    @ExcelProperty(value = "任务结束时间")
    private Date taskEndTime;

    /**
     * 任务描述
     */
    @ExcelProperty(value = "任务描述")
    private String taskContent;

    /**
     * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
     */
    @ExcelProperty(value = "任务类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "three_input_task_task_type")
    private Long taskType;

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
