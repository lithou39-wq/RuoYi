package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseLoadingPlatform 同步DTO
 */
@Data
public class BaseLoadingPlatformSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 装卸台名称
     */
    @NotBlank(message = "装卸台名称不能为空")
    private String loadingPlatformName;

    /**
     * 装卸台编码
     */
    @NotBlank(message = "装卸台编码不能为空")
    private String loadingPlatformCode;

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
     */
    @NotNull(message = "装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头不能为空")
    private Long storeType;

    /**
     * 投产日期
     */
    private Date startDate;

    /**
     * 建设日期
     */
    private Date buildDate;

    /**
     * 装卸物质名称
     */
    private String casName;

    /**
     * CAS 号
     */
    private String casNo;

    /**
     * 所在位置
     */
    @NotBlank(message = "所在位置不能为空")
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 使用状态0=停用1=在用
     */
    @NotNull(message = "使用状态0=停用1=在用不能为空")
    private Long runningStatus;

    /**
     * 部门id
     */
    private Long deptId;

}
