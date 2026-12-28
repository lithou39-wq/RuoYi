package org.dromara.domain.bo;

import org.dromara.domain.AlarmSensorPushConfig;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 感知报警推送配置业务对象 alarm_sensor_push_config
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AlarmSensorPushConfig.class, reverseConvertGenerate = false)
public class AlarmSensorPushConfigBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 报警级别:1=(高高报警)一级,2=(高报警)二级,3=(低报警)三级,4=(低低报警)一级
     */
    @NotNull(message = "报警级别:1=(高高报警)一级,2=(高报警)二级,3=(低报警)三级,4=(低低报警)一级", groups = { AddGroup.class, EditGroup.class })
    private Long alarmLevel;

    /**
     * 人员类型(对应企业人员类型)
     */
    @NotNull(message = "人员类型(对应企业人员类型)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personnelType;

    /**
     * 是否推送站内消息:0=否,1=是
     */
    @NotNull(message = "是否推送站内消息:0=否,1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pushAppMsg;

    /**
     * 是否推送短信:0=否,1=是
     */
    @NotNull(message = "是否推送短信:0=否,1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pushSms;

    /**
     * 重复提醒次数
     */
    @NotNull(message = "重复提醒次数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long retryTimes;

    /**
     * 重复提醒间隔(分钟)
     */
    private Long retryInterval;

    /**
     * 响应时限(分钟)
     */
    @NotNull(message = "响应时限(分钟)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long responseTime;


}
