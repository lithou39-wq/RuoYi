package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 双重预防机制运行效果得分 同步DTO
 */
@Data
public class PrevOperationEffectSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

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
     * 包保责任人完成率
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
     * 部门ID
     */
    private Long deptId;

}
