package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 停用/检修记录对象 prev_risk_unit_stop
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_unit_stop")
public class PrevRiskUnitStop extends TenantEntity {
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
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 所属风险单元ID
     */
    private Long riskUnitId;

    /**
     * 装置停用或者检维修开始时间
     */
    private Date stopStartTime;

    /**
     * 装置停用或者检维修结束时间
     */
    private Date stopEndTime;

    /**
     * 描述停用原因
     */
    private String stopReason;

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
