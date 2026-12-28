package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 区域边界信息对象 pls_zone_info
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pls_zone_info")
public class PlsZoneInfo extends TenantEntity {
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
     * 区域名称
     */
    private String zoneName;

    /**
     * 区域类型0=临时区域1=固定区域
     */
    private Long zoneType;

    /**
     * 区域负责人
     */
    private String leader;

    /**
     * 区域负责人电话
     */
    private String leaderTel;

    /**
     * 坐标面
     */
    private String geo;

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
