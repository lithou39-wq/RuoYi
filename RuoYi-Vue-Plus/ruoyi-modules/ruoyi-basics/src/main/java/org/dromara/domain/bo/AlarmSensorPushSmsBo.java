package org.dromara.domain.bo;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.dromara.domain.AlarmSensorPushSms;

/**
 * 感知报警推送记录业务对象 alarm_sensor_push_sms
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AlarmSensorPushSms.class, reverseConvertGenerate = false)
public class AlarmSensorPushSmsBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 报警记录ID
     */
    @NotNull(message = "报警记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmId;

    /**
     * 接收人用户ID
     */
    @NotBlank(message = "接收人用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userId;

    /**
     * 接收人姓名
     */
    @NotBlank(message = "接收人姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userName;

    /**
     * 接收人手机号
     */
    @NotBlank(message = "接收人手机号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userPhone;

    /**
     * 推送类型:1=站内消息,2=短信
     */
    @NotNull(message = "推送类型:1=站内消息,2=短信不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pushType;

    /**
     * 推送内容
     */
    private String pushContent;


}
