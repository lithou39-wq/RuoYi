package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseTankArea 同步DTO
 */
@Data
public class BaseTankAreaSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 所属危险源
     */
    private Long dangerId;

    /**
     * 储罐区编码
     */
    @NotBlank(message = "储罐区编码不能为空")
    private String tankAreaCode;

    /**
     * 储罐区名称
     */
    @NotBlank(message = "储罐区名称不能为空")
    private String tankAreaName;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 所处环境功能区
     */
    private String environmentFunctionZone;

    /**
     * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
     */
    @NotNull(message = "装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输不能为空")
    private Long loadingUnloadingMethod;

    /**
     * 有无消防通道:1=是0=否
     */
    @NotNull(message = "有无消防通道:1=是0=否不能为空")
    private Long fireAccessPathPresent;

    /**
     * 有无围堰:1=是0=否
     */
    @NotNull(message = "有无围堰:1=是0=否不能为空")
    private Long containmentWallPresent;

    /**
     * 储罐个数
     */
    @NotNull(message = "储罐个数不能为空")
    private Long storageAreaNum;

    /**
     * 储罐区总容积
     */
    @NotNull(message = "储罐区总容积不能为空")
    private BigDecimal totalTankCapacity;

    /**
     * 储罐区面积
     */
    @NotNull(message = "储罐区面积不能为空")
    private BigDecimal storageAreaSize;

    /**
     * 常规储存量
     */
    private BigDecimal regularStorageAmount;

    /**
     * 两罐间最小间距
     */
    @NotNull(message = "两罐间最小间距不能为空")
    private BigDecimal minimumTankSpacing;

    /**
     * 围堰所围面积
     */
    private BigDecimal containmentWallArea;

    /**
     * 围堰长度
     */
    private BigDecimal containmentWallLength;

    /**
     * 围堰高度
     */
    private BigDecimal containmentWallHeight;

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
     * 部门id
     */
    private Long deptId;

}
