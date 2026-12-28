package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeAccidenttResubmit;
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
 * 事故续报记录视图对象 eme_eme_accidentt_resubmit
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeAccidenttResubmit.class)
public class EmeEmeAccidenttResubmitVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 事故id
     */
    private Long accidentId;
    /**
     * 事故现场图片
     */
    private String accidentPic;

    /**
     * 事故最新情况
     */
    @ExcelProperty(value = "事故最新情况")
    private String accidentLastSituation;

    /**
     * 死亡人数
     */
    @ExcelProperty(value = "死亡人数")
    private Long deathToll;

    /**
     * 重伤人数
     */
    @ExcelProperty(value = "重伤人数")
    private Long seriouslyInjuredNumber;

    /**
     * 轻伤人数
     */
    @ExcelProperty(value = "轻伤人数")
    private Long minorInjuriesNumber;

    /**
     * 失踪人数
     */
    @ExcelProperty(value = "失踪人数")
    private Long missingNumber;

    /**
     * 受困人数
     */
    @ExcelProperty(value = "受困人数")
    private Long trappedNumber;

    /**
     * 影响半径(米)
     */
    @ExcelProperty(value = "影响半径(米)")
    private Long radiusInfluence;

    /**
     * 经济损失(万元)
     */
    @ExcelProperty(value = "经济损失(万元)")
    private Long lossEconomic;

    /**
     * 损失程度描述
     */
    @ExcelProperty(value = "损失程度描述")
    private String lossDegreeDesc;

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
