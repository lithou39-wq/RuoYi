package org.dromara.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.domain.UtilitiesStatistics;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 公用工程汇总统计数据业务对象 utilities_statistics
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UtilitiesStatistics.class, reverseConvertGenerate = false)
public class UtilitiesStatisticsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 汇总时间
     */
    @NotNull(message = "汇总时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date statisticsDate;

    /**
     * 汇总编号
     */
    @NotBlank(message = "汇总编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String consumptionCode;

    /**
     * 周期1=年2=月3=日
     */
    @NotNull(message = "周期1=年2=月3=日不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonProperty("sCucle")
    private Long sCucle;

    /**
     * 耗水量/万立方米
     */
    @NotNull(message = "耗水量/万立方米不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionWater;

    /**
     * 耗电量/万千瓦时
     */
    @NotNull(message = "耗电量/万千瓦时不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionWire;

    /**
     * 耗煤量/万吨
     */
    @NotNull(message = "耗煤量/万吨不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionCoal;

    /**
     * 耗气量/万立方米
     */
    @NotNull(message = "耗气量/万立方米不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionGas;

    /**
     * 耗热量/万吨
     */
    @NotNull(message = "耗热量/万吨不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionHeat;

    /**
     * 能耗(标煤)/ 万吨
     */
    @NotNull(message = "能耗(标煤)/ 万吨不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal consumptionEc;

    /**
     * 中水回用率(%)
     */
    private BigDecimal consumptionRwater;



    /**
     * 租户编号
     */
    private String tenantId;
}
