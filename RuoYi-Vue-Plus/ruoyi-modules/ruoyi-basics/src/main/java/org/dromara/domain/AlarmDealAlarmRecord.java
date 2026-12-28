package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 报警处理记录对象 alarm_deal_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alarm_deal_alarm_record")
public class AlarmDealAlarmRecord extends TenantEntity {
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
     * 处理类型1:传感器报警2:视频报警
     */
    private Long alarmType;

    /**
     * 报警ID
     */
    private Long alarmId;

    /**
     * 处理人
     */
    private String dealPerson;

    /**
     * 处理人电话
     */
    private String dealTel;

    /**
     * 处理意见
     */
    private String dealOption;

    /**
     * 处理时间
     */
    private Date dealTime;

    /**
     * 现场图片
     */
    private String dealSituation;

    /**
     * 处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警
     */
    private Long dealResult;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
