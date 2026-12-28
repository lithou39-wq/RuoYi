package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 罐区对象 base_tank_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_tank_area")
public class BaseTankArea extends TenantEntity {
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
     * 所属危险源
     */
    private Long dangerId;

    /**
     * 储罐区编码
     */
    private String tankAreaCode;

    /**
     * 储罐区名称
     */
    private String tankAreaName;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 所处环境功能区
     */
    private String environmentFunctionZone;

    /**
     * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
     */
    private Long loadingUnloadingMethod;

    /**
     * 有无消防通道:1=是0=否
     */
    private Long fireAccessPathPresent;

    /**
     * 有无围堰:1=是0=否
     */
    private Long containmentWallPresent;

    /**
     * 储罐个数
     */
    private Long storageAreaNum;

    /**
     * 储罐区总容积
     */
    private BigDecimal totalTankCapacity;

    /**
     * 储罐区面积
     */
    private BigDecimal storageAreaSize;

    /**
     * 常规储存量
     */
    private BigDecimal regularStorageAmount;

    /**
     * 两罐间最小间距
     */
    private BigDecimal minimumTankSpacing;

    /**
     * 围堰所围面积
     */
    private BigDecimal containmentWallArea;

    /**
     * 围堰长度
     */
    private BigDecimal containmentWallLength;

    /**
     * 围堰高度
     */
    private BigDecimal containmentWallHeight;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    private Long riskLevel;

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
