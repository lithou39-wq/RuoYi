package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 风险分布图对象 prev_risk_distribution_map
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_distribution_map")
public class PrevRiskDistributionMap extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     *
     */
    private String distributionMapName;

    /**
     *
     */
    private String distributionMapPic;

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
