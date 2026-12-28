package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 专项检查隐患信息对象 prev_gov_danger_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_gov_danger_trouble")
public class PrevGovDangerTrouble extends TenantEntity {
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
     * 隐患id
     */
    private Long troubleId;

    /**
     * 隐患名称
     */
    private String troubleName;

    /**
     * 专项检查任务ID
     */
    private String govTaskId;

    /**
     * 专项检查任务
     */
    private String govTaskName;

    /**
     * 专项检查项ID
     */
    private String govCheckItemId;

    /**
     * 专项检查项
     */
    private String govCheckItemName;

    /**
     * 检查项评分细ID
     */
    private String govCheckScoreId;

    /**
     * 专项检查项评分细
     */
    private String govCheckScore;

    /**
     * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
     */
    private Long checkType;

    /**
     * 检查时间
     */
    private Date checkDate;

    /**
     * 罚款金额，单位:元
     */
    private Long checkPay;

    /**
     * 危害类型1 = 事故隐患；2 = 火灾隐患
     */
    private String harmType;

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
