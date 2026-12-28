package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseProductionFacility 同步DTO
 */
@Data
public class BaseProductionFacilitySyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 生产装置名称
     */
    @NotBlank(message = "生产装置名称不能为空")
    private String productionFacilityName;

    /**
     * 生产装置编码
     */
    @NotBlank(message = "生产装置编码不能为空")
    private String productionFacilityCode;

    /**
     * 涉及重大危险源
     */
    private Long dangerId;

    /**
     * 投用时间
     */
    @NotNull(message = "投用时间不能为空")
    private Date useDate;

    /**
     * 运行状态:0=停用1=在用
     */
    @NotNull(message = "运行状态:0=停用1=在用不能为空")
    private Long runningStatus;

    /**
     * 是否关键装置:0=否1=是
     */
    @NotNull(message = "是否关键装置:0=否1=是不能为空")
    private Long isKeyImport;

    /**
     * 生产能力
     */
    @NotBlank(message = "生产能力不能为空")
    private String productionCapacity;

    /**
     * 位置信息
     */
    @NotBlank(message = "位置信息不能为空")
    private String location;

    /**
     * 涉及危化品
     */
    private Long sdsId;

    /**
     * 涉及重点工艺
     */
    private Long processId;

    /**
     * 自动化控制方式
     */
    private String autoControlMethod;

    /**
     * 安全仪表系统投用状态的指标编码
     */
    private String mainSwitchStatusTargetCode;

    /**
     * 安全仪表联锁回路旁路数的指标编码
     */
    private String bypassSwitchTotalTargetCode;

    /**
     * 装置功能
     */
    @NotBlank(message = "装置功能不能为空")
    private String function;

    /**
     * 安全仪表联锁回路总数
     */
    private Long interlockingCount;

    /**
     * 关联设备
     */
    private Long equipmentId;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

}
