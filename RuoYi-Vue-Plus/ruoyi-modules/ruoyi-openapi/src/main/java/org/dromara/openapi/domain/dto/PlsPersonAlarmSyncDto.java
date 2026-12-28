package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * PlsPersonAlarm 同步DTO
 */
@Data
public class PlsPersonAlarmSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 区域id
     */
    private Long zoneId;

    /**
     * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
     */
    @NotNull(message = "报警类型不能为空")
    private Long alarmType;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @NotNull(message = "人员类型不能为空")
    private Long personType;

    /**
     * 人员ID
     */
    @NotNull(message = "人员ID不能为空")
    private Long personId;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空")
    private String personName;

    /**
     * 报警时间
     */
    @NotNull(message = "报警时间不能为空")
    private Date alarmTime;

    /**
     * 销警时间
     */
    private Date dispelTime;

    /**
     * 报警描述
     */
    @NotBlank(message = "报警描述不能为空")
    private String describe;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

}
