package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.domain.UtilitiesStatistics;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 公用工程汇总统计数据视图对象 utilities_statistics
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UtilitiesStatistics.class)
public class UtilitiesStatisticsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 汇总时间
     */
    @ExcelProperty(value = "汇总时间")
    private Date statisticsDate;

    /**
     * 汇总编号
     */
    @ExcelProperty(value = "汇总编号")
    private String consumptionCode;

    /**
     * 周期1=年2=月3=日
     */

    @JsonProperty("sCucle")
    private Long sCucle;
    @ExcelProperty(value = "周期")
    private String sCucleName;

    /**
     * 耗水量/万立方米
     */
    @ExcelProperty(value = "耗水量/万立方米")
    private BigDecimal consumptionWater;

    /**
     * 耗电量/万千瓦时
     */
    @ExcelProperty(value = "耗电量/万千瓦时")
    private BigDecimal consumptionWire;

    /**
     * 耗煤量/万吨
     */
    @ExcelProperty(value = "耗煤量/万吨")
    private BigDecimal consumptionCoal;

    /**
     * 耗气量/万立方米
     */
    @ExcelProperty(value = "耗气量/万立方米")
    private BigDecimal consumptionGas;

    /**
     * 耗热量/万吨
     */
    @ExcelProperty(value = "耗热量/万吨")
    private BigDecimal consumptionHeat;

    /**
     * 能耗(标煤)/ 万吨
     */
    @ExcelProperty(value = "能耗(标煤)/ 万吨")
    private BigDecimal consumptionEc;

    /**
     * 中水回用率(%)
     */
    @ExcelProperty(value = "中水回用率(%)")
    private BigDecimal consumptionRwater;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
