package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

import java.util.Date;

/**
 * 报警处理记录 同步DTO
 */
@Data
public class AlarmDealAlarmRecordSyncDto {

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
     * 处理类型1:传感器报警2:视频报警
     */
    @NotNull(message = "处理类型1:传感器报警2:视频报警不能为空")
    private Long alarmType;

    /**
     * 报警ID
     */
    @NotNull(message = "报警ID不能为空")
    private Long alarmId;

    /**
     * 处理人
     */
    @NotBlank(message = "处理人不能为空")
    private String dealPerson;

    /**
     * 处理人电话
     */
    @NotBlank(message = "处理人电话不能为空")
    private String dealTel;

    /**
     * 处理意见
     */
    @NotBlank(message = "处理意见不能为空")
    private String dealOption;

    /**
     * 处理时间
     */
    @NotNull(message = "处理时间不能为空")
    private Date dealTime;

    /**
     * 现场图片
     */
    private String dealSituation;

    /**
     * 处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警
     */
    @NotNull(message = "处理结果不能为空")
    private Long dealResult;

}
