package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.AlarmDealAlarmRecord;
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
 * 报警处理记录视图对象 alarm_deal_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AlarmDealAlarmRecord.class)
public class AlarmDealAlarmRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 处理类型1:传感器报警2:视频报警
     */
    @ExcelProperty(value = "处理类型1:传感器报警2:视频报警", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_deal_alarm_record_alarm_type")
    private Long alarmType;

    /**
     * 报警ID
     */
    @ExcelProperty(value = "报警ID")
    private Long alarmId;

    /**
     * 处理人
     */
    @ExcelProperty(value = "处理人")
    private String dealPerson;

    /**
     * 处理人电话
     */
    @ExcelProperty(value = "处理人电话")
    private String dealTel;

    /**
     * 处理意见
     */
    @ExcelProperty(value = "处理意见")
    private String dealOption;

    /**
     * 处理时间
     */
    @ExcelProperty(value = "处理时间")
    private Date dealTime;

    /**
     * 现场图片
     */
    @ExcelProperty(value = "现场图片")
    private String dealSituation;

    /**
     * 处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警
     */
    @ExcelProperty(value = "处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_deal_alarm_record_deal_result")
    private Long dealResult;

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
