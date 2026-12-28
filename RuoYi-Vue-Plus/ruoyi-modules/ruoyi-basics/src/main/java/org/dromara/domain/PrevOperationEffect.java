package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import java.io.Serial;

/**
 * 双重预防机制运行效果得分对象 prev_operation_effect
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_operation_effect")
public class PrevOperationEffect extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 排查任务得分
     */
    private Double scoreA;

    /**
     * 隐患治理得分
     */
    private Double scoreB;

    /**
     * 否决因子
     */
    private Integer alpha;

    /**
     * 总分
     */
    private Double scoreE;

    /**
     * 评级
     */
    private String evaluateLevel;

    /**
     * 风险分析完结率
     */
    private Double riskAnalysisRate;

    /**
     * 排查任务完成率
     */
    private Double taskCompletionRate;

    /**
     * 隐患整改率
     */
    private Double dangerRectificationRate;

    /**
     * 包保责任人排查完成率 (总体)
     */
    private Double dutyPersonCompletionRate;

    /**
     * 主要负责人排查完成率
     */
    private Double dutyMainRate;

    /**
     * 技术负责人排查完成率
     */
    private Double dutyTechRate;

    /**
     * 操作负责人排查完成率
     */
    private Double dutyOpRate;

    /**
     * 包保责任人各类排查完成详情 (按危险源对象划分的JSON)
     */
    private String dutyPersonDetails;

    /**
     * 扣分分析A (排查任务)
     */
    private String deductionAnalysisA;

    /**
     * 整改措施A (排查任务)
     */
    private String rectificationMeasuresA;

    /**
     * 扣分分析B (隐患治理)
     */
    private String deductionAnalysisB;

    /**
     * 整改措施B (隐患治理)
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
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
