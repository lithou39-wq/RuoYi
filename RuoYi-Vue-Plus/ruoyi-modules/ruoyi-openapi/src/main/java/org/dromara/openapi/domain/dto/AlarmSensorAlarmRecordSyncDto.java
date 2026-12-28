package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

import java.util.Date;

/**
 * 传感器报警记录 同步DTO
 */
@Data
public class AlarmSensorAlarmRecordSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 传感器名称
     */
    @NotBlank(message = "传感器名称不能为空")
    private String indicatorName;

    /**
     * 工艺位号
     */
    private String num;

    /**
     * 传感器id
     */
    @NotNull(message = "传感器id不能为空")
    private Long indicatorId;

    /**
     * 报警触发值
     */
    @NotNull(message = "报警触发值不能为空")
    private Long indicatorValue;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    @NotNull(message = "参数单位不能为空")
    private Long indicatorUnit;

    /**
     * 采集器ID
     */
    @NotBlank(message = "采集器ID不能为空")
    private String collectorId;

    /**
     * 报警类型:1低报警2低低报警3正常4高报警5高高报警
     */
    @NotNull(message = "报警类型不能为空")
    private Long alarmType;

    /**
     * 报警开始时间
     */
    @NotNull(message = "报警开始时间不能为空")
    private Date alarmStartTime;

    /**
     * 报警结束时间
     */
    private Date alarmEndTime;

    /**
     * 报警状态0:正在报警1:报警结束
     */
    @NotNull(message = "报警状态不能为空")
    private Long alarmState;

    /**
     * 处置状态0未处理1已处理
     */
    @NotNull(message = "处置状态不能为空")
    private Long dealStatus;

    /**
     * 报警结束值
     */
    private Double indicatorLastValue;

}
