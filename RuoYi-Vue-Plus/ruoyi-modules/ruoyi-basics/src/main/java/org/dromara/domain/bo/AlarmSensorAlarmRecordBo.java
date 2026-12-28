package org.dromara.domain.bo;

import org.dromara.domain.AlarmSensorAlarmRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 传感器报警记录业务对象 alarm_sensor_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AlarmSensorAlarmRecord.class, reverseConvertGenerate = false)
public class AlarmSensorAlarmRecordBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 传感器名称
     */
    @NotBlank(message = "传感器名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String indicatorName;

    /**
     * 工艺位号
     */
    private String num;

    /**
     * 传感器id
     */
    @NotNull(message = "传感器id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long indicatorId;

    /**
     * 报警触发值
     */
    @NotNull(message = "报警触发值不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long indicatorValue;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    @NotNull(message = "参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long indicatorUnit;

    /**
     * 采集器ID
     */
    @NotBlank(message = "采集器ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String collectorId;

    /**
     * 报警类型:1低报警2低低报警3正常4高报警5高高报警
     */
    @NotNull(message = "报警类型:1低报警2低低报警3正常4高报警5高高报警不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmType;

    /**
     * 报警开始时间
     */
    @NotNull(message = "报警开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date alarmStartTime;

    /**
     * 报警结束时间
     */
    private Date alarmEndTime;

    /**
     * 报警状态0:正在报警1:报警结束
     */
    @NotNull(message = "报警状态0:正在报警1:报警结束不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmState;

    /**
     * 处置状态0未处理1已处理
     */
    @NotNull(message = "处置状态0未处理1已处理不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dealStatus;

    /**
     * 报警结束值
     */
    private Double indicatorLastValue;

    /**
     * 租户编号
     */
    private String tenantId;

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
