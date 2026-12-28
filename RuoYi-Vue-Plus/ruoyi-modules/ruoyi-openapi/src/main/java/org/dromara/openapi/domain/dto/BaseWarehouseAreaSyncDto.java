package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseWarehouseArea 同步DTO
 */
@Data
public class BaseWarehouseAreaSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 相邻库房最小间距（米）
     */
    @NotNull(message = "相邻库房最小间距（米）不能为空")
    private BigDecimal minDistance;

    /**
     * 库房个数
     */
    @NotNull(message = "库房个数不能为空")
    private Long warehouseHouseCount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

    /**
     * 库区面积
     */
    private BigDecimal warehouseAreaSize;

    /**
     * 库区名称
     */
    @NotBlank(message = "库区名称不能为空")
    private String warehouseAreaName;

    /**
     * 所处环境功能区
     */
    private String warehouseAreaFunctional;

    /**
     * 库区编码
     */
    @NotNull(message = "库区编码不能为空")
    private Long warehouseAreaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    @NotNull(message = "火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊不能为空")
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @NotNull(message = "风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险不能为空")
    private Long riskLevel;

    /**
     * 所属部门
     */
    @NotNull(message = "所属部门不能为空")
    private Long deptId;

}
