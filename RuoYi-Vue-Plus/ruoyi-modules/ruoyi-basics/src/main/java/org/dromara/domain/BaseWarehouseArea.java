package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 库区对象 base_warehouse_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_warehouse_area")
public class BaseWarehouseArea extends TenantEntity {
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
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 相邻库房最小间距（米）
     */
    private BigDecimal minDistance;

    /**
     * 库房个数
     */
    private Long warehouseHouseCount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 坐标面
     */
    private String geo;

    /**
     * 库区面积
     */
    private BigDecimal warehouseAreaSize;

    /**
     * 库区名称
     */
    private String warehouseAreaName;

    /**
     * 所处环境功能区
     */
    private String warehouseAreaFunctional;

    /**
     * 库区编码
     */
    private Long warehouseAreaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    private Long riskLevel;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
