package org.dromara.domain.bo;

import org.dromara.domain.BaseTankArea;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * 罐区业务对象 base_tank_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseTankArea.class, reverseConvertGenerate = false)
public class BaseTankAreaBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属危险源
     */
    private Long dangerId;

    /**
     * 储罐区编码
     */
    @NotBlank(message = "储罐区编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tankAreaCode;

    /**
     * 储罐区名称
     */
    @NotBlank(message = "储罐区名称不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long loadingUnloadingMethod;

    /**
     * 有无消防通道:1=是0=否
     */
    @NotNull(message = "有无消防通道:1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fireAccessPathPresent;

    /**
     * 有无围堰:1=是0=否
     */
    @NotNull(message = "有无围堰:1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long containmentWallPresent;

    /**
     * 储罐个数
     */
    @NotNull(message = "储罐个数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long storageAreaNum;

    /**
     * 储罐区总容积
     */
    @NotNull(message = "储罐区总容积不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalTankCapacity;

    /**
     * 储罐区面积
     */
    @NotNull(message = "储罐区面积不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal storageAreaSize;

    /**
     * 常规储存量
     */
    private BigDecimal regularStorageAmount;

    /**
     * 两罐间最小间距
     */
    @NotNull(message = "两罐间最小间距不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @NotNull(message = "风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskLevel;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
