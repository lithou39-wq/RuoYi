package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 人员实时定位数据 同步DTO
 */
@Data
public class PlsPersonLocationSyncDto {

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
     * 人员类型1=企业人员2=承包商3=访客
     */
    @NotNull(message = "人员类型不能为空")
    private Long personType;

    /**
     * 采集时间
     */
    @NotNull(message = "采集时间不能为空")
    private Date time;

    /**
     * 楼层
     */
    private Long floorNo;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 海拔(米)
     */
    private Long altitude;

    /**
     * 速度(m/s)
     */
    private Long speed;

    /**
     * 方向,正北 0,正东 90,正南180,正西270,范围
     */
    private String direction;

    /**
     * 部门ID
     */
    private Long deptId;

}
