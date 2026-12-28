package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应急物资仓库对象 eme_eme_warehouse
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_warehouse")
public class EmeEmeWarehouse extends TenantEntity {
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
     * 物资仓库编码
     */
    private String warehouseCode;

    /**
     * 物资仓库名称
     */
    private String warehouseName;

    /**
     * 所属行政区划
     */
    private String areaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    private Long fireRisk;

    /**
     * 储量(m³)
     */
    private Long capacity;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系方式
     */
    private String leaderTel;

    /**
     * 地址
     */
    private String address;

    /**
     * 坐标点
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
