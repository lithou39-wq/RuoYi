package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 感知报警推送记录对象 alarm_sensor_push_sms
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alarm_sensor_push_sms")
public class AlarmSensorPushSms extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 报警记录ID
     */
    private Long alarmId;

    /**
     * 接收人用户ID
     */
    private String userId;

    /**
     * 接收人姓名
     */
    private String userName;

    /**
     * 接收人手机号
     */
    private String userPhone;

    /**
     * 推送类型:1=站内消息,2=短信
     */
    private Long pushType;

    /**
     * 推送内容
     */
    private String pushContent;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
