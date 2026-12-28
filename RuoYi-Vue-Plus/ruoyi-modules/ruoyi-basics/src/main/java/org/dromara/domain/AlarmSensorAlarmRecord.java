package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 传感器报警记录对象 alarm_sensor_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alarm_sensor_alarm_record")
public class AlarmSensorAlarmRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 传感器名称
     */
    private String indicatorName;

    /**
     * 工艺位号
     */
    private String num;

    /**
     * 传感器id
     */
    private Long indicatorId;

    /**
     * 报警触发值
     */
    private Long indicatorValue;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    private Long indicatorUnit;

    /**
     * 采集器ID
     */
    private String collectorId;

    /**
     * 报警类型:1低报警2低低报警3正常4高报警5高高报警
     */
    private Long alarmType;

    /**
     * 报警开始时间
     */
    private Date alarmStartTime;

    /**
     * 报警结束时间
     */
    private Date alarmEndTime;

    /**
     * 报警状态0:正在报警1:报警结束
     */
    private Long alarmState;

    /**
     * 处置状态0未处理1已处理
     */
    private Long dealStatus;

    /**
     * 报警结束值
     */
    private Double indicatorLastValue;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 危险源id
     */
    private Long dangerId;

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
    private String poiName;
}
