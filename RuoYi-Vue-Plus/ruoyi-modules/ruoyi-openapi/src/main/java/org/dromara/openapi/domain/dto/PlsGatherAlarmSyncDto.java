package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * PlsGatherAlarm 同步DTO
 */
@Data
public class PlsGatherAlarmSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 聚集区域名称
     */
    @NotBlank(message = "聚集区域名称不能为空")
    private String gatherAreaName;

    /**
     * 聚集报警等级1=黄色2=橙色3=红色
     */
    @NotNull(message = "聚集报警等级不能为空")
    private Long gatherLevel;

    /**
     * 聚集报警时间
     */
    private Date time;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;

}
