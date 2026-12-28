package org.dromara.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.domain.AlarmSensorPushSms;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 感知报警推送记录视图对象 alarm_sensor_push_sms
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AlarmSensorPushSms.class)
public class AlarmSensorPushSmsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 报警记录ID
     */
    @ExcelProperty(value = "报警记录ID")
    private Long alarmId;

    /**
     * 接收人用户ID
     */
    @ExcelProperty(value = "接收人用户ID")
    private String userId;

    /**
     * 接收人姓名
     */
    @ExcelProperty(value = "接收人姓名")
    private String userName;

    /**
     * 接收人手机号
     */
    @ExcelProperty(value = "接收人手机号")
    private String userPhone;

    /**
     * 推送类型:1=站内消息,2=短信
     */
    @ExcelProperty(value = "推送类型:1=站内消息,2=短信", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "push_type")
    private Long pushType;

    /**
     * 推送内容
     */
    @ExcelProperty(value = "推送内容")
    private String pushContent;


}
