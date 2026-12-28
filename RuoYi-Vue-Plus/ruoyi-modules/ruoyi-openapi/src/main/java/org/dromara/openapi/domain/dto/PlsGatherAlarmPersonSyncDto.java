package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * PlsGatherAlarmPerson 同步DTO
 */
@Data
public class PlsGatherAlarmPersonSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 人员ID
     */
    @NotNull(message = "人员ID不能为空")
    private Long personId;

    /**
     * 聚集报警ID
     */
    @NotNull(message = "聚集报警ID不能为空")
    private Long gatherAlarmId;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空")
    private String personName;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @NotNull(message = "人员类型不能为空")
    private Long personType;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

}
