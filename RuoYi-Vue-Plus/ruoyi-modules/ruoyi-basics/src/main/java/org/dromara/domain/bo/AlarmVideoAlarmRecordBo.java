package org.dromara.domain.bo;

import org.dromara.domain.AlarmVideoAlarmRecord;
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
 * 视频报警记录业务对象 alarm_video_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AlarmVideoAlarmRecord.class, reverseConvertGenerate = false)
public class AlarmVideoAlarmRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 摄像头id
     */
    @NotNull(message = "摄像头id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long videoId;

    /**
     * 摄像头编码
     */
    @NotBlank(message = "摄像头编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String videoCode;

    /**
     * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
     */
    @NotNull(message = "报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmType;

    /**
     * 报警状态 0正在报警 1报警结束
     */
    @NotNull(message = "报警状态 0正在报警 1报警结束不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmStatus;

    /**
     * 处置状态0未处理1已处理
     */
    private Long dealStatus;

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
     * 原始报警图片
     */
    private String alarmImg;

    /**
     * 标记报警图片
     */
    private String signImg;



    /**
     * 租户编号
     */
    private String tenantId;
}
