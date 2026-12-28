package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.AlarmVideoAlarmRecord;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 视频报警记录视图对象 alarm_video_alarm_record
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AlarmVideoAlarmRecord.class)
public class AlarmVideoAlarmRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 摄像头id
     */
    @ExcelProperty(value = "摄像头id")
    private Long videoId;

    /**
     * 摄像头编码
     */
    @ExcelProperty(value = "摄像头编码")
    private String videoCode;

    /**
     * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
     */
    @ExcelProperty(value = "报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_video_alarm_record_alarm_type")
    private Long alarmType;

    /**
     * 报警状态 0正在报警 1报警结束
     */
    @ExcelProperty(value = "报警状态 0正在报警 1报警结束", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_alarm_state")
    private Long alarmStatus;

    /**
     * 处置状态0未处理1已处理
     */
    @ExcelProperty(value = "处置状态0未处理1已处理", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "alarm_sensor_alarm_record_deal_status")
    private Long dealStatus;

    /**
     * 报警开始时间
     */
    @ExcelProperty(value = "报警开始时间")
    private Date alarmStartTime;

    /**
     * 报警结束时间
     */
    @ExcelProperty(value = "报警结束时间")
    private Date alarmEndTime;

    /**
     * 原始报警图片
     */
    @ExcelProperty(value = "原始报警图片")
    private String alarmImg;

    /**
     * 标记报警图片
     */
    @ExcelProperty(value = "标记报警图片")
    private String signImg;



    private String videoName;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
