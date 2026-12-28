package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 风险管控措施数据对象 prev_risk_event_measures
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_event_measures")
public class PrevRiskEventMeasures extends TenantEntity {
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
     * 风险事件 ID
     */
    private Long riskEventId;

    /**
     * 管控方式：1 = 自动化监控；2 = 隐患排查;
     */
    private Long dataSrc;

    /**
     * 管控措施描述
     */
    private String riskMeasureDesc;

    /**
     * 隐患排查内容
     */
    private String troubleshootContent;

    /**
     * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
     */
    private Long classify1;

    /**
     * 管控措施分类 2：1-1 = 工艺控制；1-2 = 关键设备 / 部件；1-3 = 安全附件；1-4 = 安全仪表；1-5 = 其它；2-1 = 动设备；2-2 = 静设备；2-3 = 其它；3-1 = 人员资质；3-2 = 操作记录；3-3 = 交接班；3-4 = 其它；4-1 = 应急设施；4-2 = 个体防护；4-3 = 消防设施；4-4 = 应急预案；4-5 = 其它
     */
    private String classify2;

    /**
     * 管控措施分类 3
     */
    private String classify3;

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
