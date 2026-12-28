package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.AlarmSensorAlarmRecord;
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
 * 传感器报警记录视图对象 alarm_sensor_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AlarmSensorAlarmRecord.class)
public class AlarmSensorAlarmRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 传感器名称
     */
    @ExcelProperty(value = "传感器名称")
    private String indicatorName;

    /**
     * 工艺位号
     */
    @ExcelProperty(value = "工艺位号")
    private String num;

    /**
     * 传感器id
     */
    @ExcelProperty(value = "传感器id")
    private Long indicatorId;

    /**
     * 报警触发值
     */
    @ExcelProperty(value = "报警触发值")
    private Long indicatorValue;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    @ExcelProperty(value = "参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_indicator_unit")
    private Long indicatorUnit;

    /**
     * 采集器ID
     */
    @ExcelProperty(value = "采集器ID")
    private String collectorId;

    /**
     * 报警类型:1低报警2低低报警3正常4高报警5高高报警
     */
    @ExcelProperty(value = "报警类型:1低报警2低低报警3正常4高报警5高高报警", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_alarm_type")
    private Long alarmType;

    /**
     * 报警开始时间
     */
    @ExcelProperty(value = "报警开始时间")
    private Date alarmStartTime;

    /**
     * 报警结束时间
     */
    @ExcelProperty(value = "报警结束时间")
    private Date alarmEndTime;

    /**
     * 报警状态0:正在报警1:报警结束
     */
    @ExcelProperty(value = "报警状态0:正在报警1:报警结束", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_alarm_state")
    private Long alarmState;

    /**
     * 处置状态0未处理1已处理
     */
    @ExcelProperty(value = "处置状态0未处理1已处理", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_deal_status")
    private Long dealStatus;

    /**
     * 报警结束值
     */
    @ExcelProperty(value = "报警结束值")
    private Double indicatorLastValue;

    /**
     * 危险源ID
     */
    @ExcelProperty(value = "危险源ID")
    private Long dangerId;

    /**
     * 危险源名称
     */
    @ExcelProperty(value = "危险源名称")
    private String dangerName;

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
     * 设备设施id
     */
    private Long poiId;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    private Long poiType;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String poiName;

    private BaseSensorVo sensorVo;

}
