package org.dromara.domain.vo;

import org.dromara.domain.PrevRiskDistributionMap;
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
 * 风险分布图视图对象 prev_risk_distribution_map
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskDistributionMap.class)
public class PrevRiskDistributionMapVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     *
     */
    @ExcelProperty(value = "")
    private String distributionMapName;

    /**
     *
     */
    @ExcelProperty(value = "")
    private String distributionMapPic;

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
