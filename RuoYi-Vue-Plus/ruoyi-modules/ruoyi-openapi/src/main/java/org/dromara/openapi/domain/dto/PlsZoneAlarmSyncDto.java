package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * PlsZoneAlarm 同步DTO
 */
@Data
public class PlsZoneAlarmSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 区域ID
     */
    @NotBlank(message = "区域ID不能为空")
    private String zoneId;

    /**
     * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
     */
    @NotNull(message = "报警类型不能为空")
    private Long alarmType;

    /**
     * 报警时间
     */
    @NotNull(message = "报警时间不能为空")
    private Date time;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 销警时间
     */
    private Date dispelTime;

    /**
     * 报警描述
     */
    @NotBlank(message = "报警描述不能为空")
    private String describe;

}
