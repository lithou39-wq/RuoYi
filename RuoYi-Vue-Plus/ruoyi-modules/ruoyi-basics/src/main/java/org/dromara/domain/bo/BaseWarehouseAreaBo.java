package org.dromara.domain.bo;

import org.dromara.domain.BaseWarehouseArea;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 库区业务对象 base_warehouse_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseWarehouseArea.class, reverseConvertGenerate = false)
public class BaseWarehouseAreaBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 相邻库房最小间距（米）
     */
    @NotNull(message = "相邻库房最小间距（米）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal minDistance;

    /**
     * 库房个数
     */
    @NotNull(message = "库房个数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseHouseCount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 库区面积
     */
    private BigDecimal warehouseAreaSize;

    /**
     * 库区名称
     */
    @NotBlank(message = "库区名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseAreaName;

    /**
     * 所处环境功能区
     */
    private String warehouseAreaFunctional;

    /**
     * 库区编码
     */
    @NotNull(message = "库区编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseAreaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    @NotNull(message = "火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @NotNull(message = "风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskLevel;

    /**
     * 所属部门
     */
    @NotNull(message = "所属部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
