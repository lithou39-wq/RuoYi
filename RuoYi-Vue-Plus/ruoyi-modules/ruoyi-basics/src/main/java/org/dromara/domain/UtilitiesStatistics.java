package org.dromara.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公用工程汇总统计数据对象 utilities_statistics
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("utilities_statistics")
public class UtilitiesStatistics extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 汇总时间
     */
    private Date statisticsDate;

    /**
     * 汇总编号
     */
    private String consumptionCode;

    /**
     * 周期1=年2=月3=日
     */
    @JsonProperty("sCucle")
    private Long sCucle;

    /**
     * 耗水量/万立方米
     */
    private BigDecimal consumptionWater;

    /**
     * 耗电量/万千瓦时
     */
    private BigDecimal consumptionWire;

    /**
     * 耗煤量/万吨
     */
    private BigDecimal consumptionCoal;

    /**
     * 耗气量/万立方米
     */
    private BigDecimal consumptionGas;

    /**
     * 耗热量/万吨
     */
    private BigDecimal consumptionHeat;

    /**
     * 能耗(标煤)/ 万吨
     */
    private BigDecimal consumptionEc;

    /**
     * 中水回用率(%)
     */
    private BigDecimal consumptionRwater;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
