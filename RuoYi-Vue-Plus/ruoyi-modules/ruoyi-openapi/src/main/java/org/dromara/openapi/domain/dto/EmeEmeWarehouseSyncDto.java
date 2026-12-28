package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 应急物资仓库 同步DTO
 */
@Data
public class EmeEmeWarehouseSyncDto {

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
     * 物资仓库编码
     */
    @NotBlank(message = "物资仓库编码不能为空")
    private String warehouseCode;

    /**
     * 物资仓库名称
     */
    @NotBlank(message = "物资仓库名称不能为空")
    private String warehouseName;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空")
    private String areaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    @NotNull(message = "火灾危险性不能为空")
    private Long fireRisk;

    /**
     * 储量(m³)
     */
    @NotNull(message = "储量(m³)不能为空")
    private Long capacity;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String leaderTel;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空")
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
