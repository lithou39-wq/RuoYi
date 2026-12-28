package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 三卡信息-应知卡对象 prev_know_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_know_card")
public class PrevKnowCard extends TenantEntity {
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
     * 风险分析对象ID
     */
    private Long riskObjectId;

    /**
     * 应知卡名称
     */
    private String knowName;

    /**
     * 承诺人
     */
    private String knower;

    /**
     * 所属岗位
     */
    private String position;

    /**
     * 制卡时间
     */
    private Date knowDate;

    /**
     * 主要危险有害因素
     */
    private String hazardous;

    /**
     * 易导致事故风险
     */
    private String accidentRisk;

    /**
     * 应知卡附件
     */
    private String file;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    private Long riskLevel;

    /**
     * 风险管控措施
     */
    private String riskMeasure;

    /**
     * 应急处置对策
     */
    private String emergencyMeasures;

    /**
     * 安全警示标示1=指示标志；2=警示作业安全警示标志；3=逃生避难警示标志；4=风向警示标志
     */
    private Long safetyWarningSign;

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
