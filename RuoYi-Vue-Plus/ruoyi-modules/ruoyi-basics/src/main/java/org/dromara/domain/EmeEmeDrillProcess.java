package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急演练实施过程记录信息对象 eme_eme_drill_process
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_drill_process")
public class EmeEmeDrillProcess extends TenantEntity {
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
     * 记录编码
     */
    private String recordCode;

    /**
     * 演练计划ID
     */
    private Long drillId;

    /**
     * 演练开始时间
     */
    private Date drillStart;

    /**
     * 演练结束时间
     */
    private Date drillEnd;

    /**
     * 参与人数
     */
    private Long particNum;

    /**
     * 演练过程
     */
    private String drillProcess;

    /**
     * 演练效果评估
     */
    private String drillEstimate;

    /**
     * 存在问题
     */
    private String problem;

    /**
     * 改进措施
     */
    private String improveMeansure;

    /**
     * 演练方案附件
     */
    private String drillPlan;

    /**
     * 演练评估报告附件
     */
    private String drillAssementReport;

    /**
     * 演练脚本附件
     */
    private String drillScript;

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
