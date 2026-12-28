package org.dromara.domain.bo;

import org.dromara.domain.PrevOperationEffect;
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
 * 双重预防机制运行效果得分业务对象 prev_operation_effect
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevOperationEffect.class, reverseConvertGenerate = false)
public class PrevOperationEffectBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 排查任务得分
     */
    private BigDecimal scoreA;

    /**
     * 隐患治理得分
     */
    private BigDecimal scoreB;

    /**
     * 否决因子
     */
    private Long alpha;

    /**
     * 总分
     */
    private BigDecimal scoreE;

    /**
     * 评级
     */
    private String evaluateLevel;

    /**
     * 风险分析完结率
     */
    private BigDecimal riskAnalysisRate;

    /**
     * 排查任务完成率
     */
    private BigDecimal taskCompletionRate;

    /**
     * 隐患整改率
     */
    private BigDecimal dangerRectificationRate;

    /**
     * 包保责任人完成率
     */
    private BigDecimal dutyPersonCompletionRate;

    /**
     * 主要负责人排查完成率
     */
    private BigDecimal dutyMainRate;

    /**
     * 技术负责人排查完成率
     */
    private BigDecimal dutyTechRate;

    /**
     * 操作负责人排查完成率
     */
    private BigDecimal dutyOpRate;

    /**
     * 包保详情报表(JSON)
     */
    private String dutyPersonDetails;

    /**
     * A项扣分分析
     */
    private String deductionAnalysisA;

    /**
     * A项整改措施
     */
    private String rectificationMeasuresA;

    /**
     * B项扣分分析
     */
    private String deductionAnalysisB;

    /**
     * B项整改措施
     */
    private String rectificationMeasuresB;

    /**
     * 否决项原因
     */
    private String vetoReason;

    /**
     * 统计开始时间
     */
    private Date statStartTime;

    /**
     * 统计结束时间
     */
    private Date statEndTime;


    /**
     * 租户编号
     */
    private String tenantId;
}
