package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevOperationEffect;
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
 * 双重预防机制运行效果得分视图对象 prev_operation_effect
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevOperationEffect.class)
public class PrevOperationEffectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 排查任务得分
     */
    @ExcelProperty(value = "排查任务得分")
    private BigDecimal scoreA;

    /**
     * 隐患治理得分
     */
    @ExcelProperty(value = "隐患治理得分")
    private BigDecimal scoreB;

    /**
     * 否决因子
     */
    @ExcelProperty(value = "否决因子")
    private Long alpha;

    /**
     * 总分
     */
    @ExcelProperty(value = "总分")
    private BigDecimal scoreE;

    /**
     * 评级
     */
    @ExcelProperty(value = "评级")
    private String evaluateLevel;

    /**
     * 风险分析完结率
     */
    @ExcelProperty(value = "风险分析完结率")
    private BigDecimal riskAnalysisRate;

    /**
     * 排查任务完成率
     */
    @ExcelProperty(value = "排查任务完成率")
    private BigDecimal taskCompletionRate;

    /**
     * 隐患整改率
     */
    @ExcelProperty(value = "隐患整改率")
    private BigDecimal dangerRectificationRate;

    /**
     * 包保责任人完成率
     */
    @ExcelProperty(value = "包保责任人完成率")
    private BigDecimal dutyPersonCompletionRate;

    /**
     * 主要负责人排查完成率
     */
    @ExcelProperty(value = "主要负责人排查完成率")
    private BigDecimal dutyMainRate;

    /**
     * 技术负责人排查完成率
     */
    @ExcelProperty(value = "技术负责人排查完成率")
    private BigDecimal dutyTechRate;

    /**
     * 操作负责人排查完成率
     */
    @ExcelProperty(value = "操作负责人排查完成率")
    private BigDecimal dutyOpRate;

    /**
     * 包保详情报表(JSON)
     */
    @ExcelProperty(value = "包保详情报表(JSON)")
    private String dutyPersonDetails;

    /**
     * A项扣分分析
     */
    @ExcelProperty(value = "A项扣分分析")
    private String deductionAnalysisA;

    /**
     * A项整改措施
     */
    @ExcelProperty(value = "A项整改措施")
    private String rectificationMeasuresA;

    /**
     * B项扣分分析
     */
    @ExcelProperty(value = "B项扣分分析")
    private String deductionAnalysisB;

    /**
     * B项整改措施
     */
    @ExcelProperty(value = "B项整改措施")
    private String rectificationMeasuresB;

    /**
     * 否决项原因
     */
    @ExcelProperty(value = "否决项原因")
    private String vetoReason;

    /**
     * 统计开始时间
     */
    @ExcelProperty(value = "统计开始时间")
    private Date statStartTime;

    /**
     * 统计结束时间
     */
    @ExcelProperty(value = "统计结束时间")
    private Date statEndTime;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
