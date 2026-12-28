package org.dromara.domain.bo;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.domain.BaseWarehouse;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 仓库业务对象 base_warehouse
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseWarehouse.class, reverseConvertGenerate = false)
public class BaseWarehouseBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseName;

    /**
     * 仓库编号
     */
    @NotBlank(message = "仓库编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseNo;

    /**
     * 所属库区
     */
    @NotNull(message = "所属库区不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseAreaId;

    /**
     * 所属危险源ID
     */
    private Long dangerId;

    /**
     * 仓库的建设日期
     */
    @NotNull(message = "仓库的建设日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date buildDate;

    /**
     * 仓库的投产日期
     */
    private Date startDate;

    /**
     * 设计储量(m³)
     */
    private BigDecimal designCapacity;

    /**
     * 占地面积(㎡)
     */
    private BigDecimal storageArea;

    /**
     * 运行状态：0=停用，1=运行
     */
    @NotNull(message = "运行状态：0=停用，1=运行不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long runningStatus;

    /**
     * 有无防火墙：0=无，1=有
     */
    @NotNull(message = "有无防火墙：0=无，1=有不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long firewallStatus;

    /**
     * 层数
     */
    private Long floorNum;

    /**
     * 仓库形式:1=普通仓储型2=物流中转型3=冷链仓储型4=危化品专用型5=保税仓储型6=立体智能型7=堆场露天型8=储罐区型9=原料筒仓型10=综合仓储型
     */
    @NotNull(message = "仓库形式:1=普通仓储型2=物流中转型3=冷链仓储型4=危化品专用型5=保税仓储型6=立体智能型7=堆场露天型8=储罐区型9=原料筒仓型10=综合仓储型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseForm;

    /**
     * 仓库结构:1=砖混结构2=框架结构3=排架结构4=钢结构5=钢混结构（型钢混凝土）6=砖木结构7=简易结构（彩钢棚 / 轻钢结构）8=拱式结构9=壳体结构10=储罐 / 构筑物（罐区专用）
     */
    @NotNull(message = "仓库结构:1=砖混结构2=框架结构3=排架结构4=钢结构5=钢混结构（型钢混凝土）6=砖木结构7=简易结构（彩钢棚 / 轻钢结构）8=拱式结构9=壳体结构10=储罐 / 构筑物（罐区专用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseStructure;

    /**
     * 仓库用途
     */
    private String useType;

    /**
     * 仓库管理员
     */
    @NotBlank(message = "仓库管理员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String manager;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contact;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 所在位置
     */
    private String location;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * sdsId
     */
    private String sdsId;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    private Long fireRisk;

    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
