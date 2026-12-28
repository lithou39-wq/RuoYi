package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 视频报警记录对象 alarm_video_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alarm_video_alarm_record")
public class AlarmVideoAlarmRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 摄像头id
     */
    private Long videoId;

    /**
     * 摄像头编码
     */
    private String videoCode;

    /**
     * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
     */
    private Long alarmType;

    /**
     * 报警状态 0正在报警 1报警结束
     */
    private Long alarmStatus;

    /**
     * 处置状态0未处理1已处理
     */
    private Long dealStatus;

    /**
     * 报警开始时间
     */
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
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
