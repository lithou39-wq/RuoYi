package org.dromara.domain.vo;

import org.dromara.domain.AlarmSensorPushConfig;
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
 * 感知报警推送配置视图对象 alarm_sensor_push_config
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AlarmSensorPushConfig.class)
public class AlarmSensorPushConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 报警级别:1=(高高报警)一级,2=(高报警)二级,3=(低报警)三级,4=(低低报警)一级
     */
    @ExcelProperty(value = "报警级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_push_config_alarm_level")
    private Long alarmLevel;

    /**
     * 人员类型(对应企业人员类型)
     */
    @ExcelProperty(value = "人员类型(对应企业人员类型)", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_record_person_type")
    private String personnelType;

    /**
     * 是否推送站内消息:0=否,1=是
     */
    @ExcelProperty(value = "是否推送站内消息", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long pushAppMsg;

    /**
     * 是否推送短信:0=否,1=是
     */
    @ExcelProperty(value = "是否推送短信", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long pushSms;

    /**
     * 重复提醒次数
     */
    @ExcelProperty(value = "重复提醒次数")
    private Long retryTimes;

    /**
     * 重复提醒间隔(分钟)
     */
    @ExcelProperty(value = "重复提醒间隔(分钟)")
    private Long retryInterval;

    /**
     * 响应时限(分钟)
     */
    @ExcelProperty(value = "响应时限(分钟)")
    private Long responseTime;


}
