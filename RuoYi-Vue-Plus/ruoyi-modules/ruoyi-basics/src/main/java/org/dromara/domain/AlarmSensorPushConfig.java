package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 感知报警推送配置对象 alarm_sensor_push_config
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alarm_sensor_push_config")
public class AlarmSensorPushConfig extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 报警级别:1=(高高报警)一级,2=(高报警)二级,3=(低报警)三级,4=(低低报警)一级
     */
    private Long alarmLevel;

    /**
     * 人员类型(对应企业人员类型)
     */
    private String personnelType;

    /**
     * 是否推送站内消息:0=否,1=是
     */
    private Long pushAppMsg;

    /**
     * 是否推送短信:0=否,1=是
     */
    private Long pushSms;

    /**
     * 重复提醒次数
     */
    private Long retryTimes;

    /**
     * 重复提醒间隔(分钟)
     */
    private Long retryInterval;

    /**
     * 响应时限(分钟)
     */
    private Long responseTime;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
