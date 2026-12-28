package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * CloseCarAccessRecord 同步DTO
 */
@Data
public class CloseCarAccessRecordSyncDto {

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
     * 卡口名称
     */
    @NotBlank(message = "卡口名称不能为空")
    private String barriergateName;

    /**
     * 车辆名称
     */
    @NotBlank(message = "车辆名称不能为空")
    private String carNo;

    /**
     * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
     */
    @NotNull(message = "车辆类型不能为空")
    private Long carType;

    /**
     * 车辆颜色
     */
    @NotBlank(message = "车辆颜色不能为空")
    private String carColor;

    /**
     * 进出类型1=进2出
     */
    @NotNull(message = "进出类型不能为空")
    private Long inOrOut;

    /**
     * 进出时间
     */
    @NotNull(message = "进出时间不能为空")
    private Date time;

    /**
     * 进出图片
     */
    @NotBlank(message = "进出图片不能为空")
    private String pic;

}
