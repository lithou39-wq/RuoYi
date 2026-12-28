package org.dromara.domain.vo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class AlarmSensorPushCountVo {

    /**
     * 一级报警
     */
    private Integer count1;

    /**
     * 一级报警百分比
     */
    private Double count1Percentage;
    /**
     * 二级报警
     */
    private Integer count2;
    /**
     * 二级报警百分比
     */
    private Double count2Percentage;
    /**
     * 三级报警
     */
    private Integer count3;
    /**
     * 三级报警百分比
     */
    private Double count3Percentage;

    /**
     * 企业报警top3
     */
    List<CompanyAlarm> top3Company ;

    /**
     * 具体报警信息
     */
    List<AlarmSensor> listAlarmSensor;

    @Data
    public static class AlarmSensor {

        /**
         *
         */
        private Long id;

        /**
         * 报警等级
         */
        private Integer alarmLeve;

        /**
         * 公司名称
         */
        private String companyName;

        /**
         * 传感器id
         */
        private Long indicatorId;

        /**
         * 传感器名称
         */
        private String indicatorName;


        /**
         * 设备/位号
         */
        private String poiNameAddNum;

        /**
         * 传感器值
         */
        private Long indicatorValue;

        /**
         * 传感器值单位
         */
        private Long indicatorUnit;

        /**
         * 报警类型
         */
        private Long alarmType;

        /**
         * 报警开始时间
         */
        private Date alarmStartTime;

        /**
         * 状态
         */
        private Long alarmState;


    }

    @Data
    public static class CompanyAlarm {
        /**
         * 企业id
         */
        private Long id;
        /**
         * 企业名称
         */
        private String companyName;
        /**
         * 报警数量
         */
        private Long alarmCount;
    }
}

