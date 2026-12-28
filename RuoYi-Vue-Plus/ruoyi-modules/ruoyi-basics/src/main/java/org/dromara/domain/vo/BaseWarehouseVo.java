package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseWarehouse;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 仓库视图对象 base_warehouse
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseWarehouse.class)
public class BaseWarehouseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    /**
     * 仓库编号
     */
    @ExcelProperty(value = "仓库编号")
    private String warehouseNo;

    /**
     * 所属库区
     */
    private Long warehouseAreaId;
    @ExcelProperty(value = "所属库区")
    private String warehouseAreaName;

    /**
     * 所属危险源ID
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;
    /**
     * 仓库的建设日期
     */
    @ExcelProperty(value = "仓库的建设日期")
    private Date buildDate;

    /**
     * 仓库的投产日期
     */
    @ExcelProperty(value = "仓库的投产日期")
    private Date startDate;

    /**
     * 设计储量(m³)
     */
    @ExcelProperty(value = "设计储量(m³)")
    private BigDecimal designCapacity;

    /**
     * 占地面积(㎡)
     */
    @ExcelProperty(value = "占地面积(㎡)")
    private BigDecimal storageArea;

    /**
     * 运行状态：0=停用，1=运行
     */
    @ExcelProperty(value = "运行状态")
    @ExcelDictFormat(dictType = "base_tank_equip_status")
    private Long runningStatus;

    /**
     * 有无防火墙：0=无，1=有
     */
    @ExcelProperty(value = "有无防火墙")
    @ExcelDictFormat(dictType = "base_warehouse_firewall_status")
    private Long firewallStatus;

    /**
     * 层数
     */
    @ExcelProperty(value = "层数")
    private Long floorNum;

    /**
     * 仓库形式:1=普通仓储型2=物流中转型3=冷链仓储型4=危化品专用型5=保税仓储型6=立体智能型7=堆场露天型8=储罐区型9=原料筒仓型10=综合仓储型
     */
    @ExcelProperty(value = "仓库形式")
    @ExcelDictFormat(dictType = "base_warehouse_warehouse_form")
    private Long warehouseForm;

    /**
     * 仓库结构:1=砖混结构2=框架结构3=排架结构4=钢结构5=钢混结构（型钢混凝土）6=砖木结构7=简易结构（彩钢棚 / 轻钢结构）8=拱式结构9=壳体结构10=储罐 / 构筑物（罐区专用）
     */
    @ExcelProperty(value = "仓库结构", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_warehouse_warehouse_structure")
    private Long warehouseStructure;

    /**
     * 仓库用途
     */
    @ExcelProperty(value = "仓库用途")
    private String useType;

    /**
     * 仓库管理员
     */
    @ExcelProperty(value = "仓库管理员")
    private String manager;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String contact;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 所在位置
     */
    @ExcelProperty(value = "所在位置")
    private String location;

    /**
     * 所属部门
     */
    private Long deptId;
    @ExcelProperty(value = "所属部门")
    private String deptName;

    /**
     * sdsId
     */
    private String sdsId;
    /**
     * sds名称
     */
    private String sdsName;

    @ExcelProperty(value = "火灾危险性", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_warehouse_fire_risk")
    private Long fireRisk;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
