package org.dromara.domain.vo;

import org.dromara.domain.BaseTankArea;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;



/**
 * 罐区视图对象 base_tank_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseTankArea.class)
public class BaseTankAreaVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 所属危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 储罐区编码
     */
    @ExcelProperty(value = "储罐区编码")
    private String tankAreaCode;

    /**
     * 储罐区名称
     */
    @ExcelProperty(value = "储罐区名称")
    private String tankAreaName;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 所处环境功能区
     */
    @ExcelProperty(value = "所处环境功能区")
    private String environmentFunctionZone;

    /**
     * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
     */
    @ExcelProperty(value = "装卸方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_area_loading_unloading_method")
    private Long loadingUnloadingMethod;

    /**
     * 有无消防通道:1=是0=否
     */
    @ExcelProperty(value = "有无消防通道", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long fireAccessPathPresent;

    /**
     * 有无围堰:1=是0=否
     */
    @ExcelProperty(value = "有无围堰", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long containmentWallPresent;

    /**
     * 储罐个数
     */
    @ExcelProperty(value = "储罐个数")
    private Long storageAreaNum;

    /**
     * 储罐区总容积
     */
    @ExcelProperty(value = "储罐区总容积")
    private BigDecimal totalTankCapacity;

    /**
     * 储罐区面积
     */
    @ExcelProperty(value = "储罐区面积")
    private BigDecimal storageAreaSize;

    /**
     * 常规储存量
     */
    @ExcelProperty(value = "常规储存量")
    private BigDecimal regularStorageAmount;

    /**
     * 两罐间最小间距
     */
    @ExcelProperty(value = "两罐间最小间距")
    private BigDecimal minimumTankSpacing;

    /**
     * 围堰所围面积
     */
    @ExcelProperty(value = "围堰所围面积")
    private BigDecimal containmentWallArea;

    /**
     * 围堰长度
     */
    @ExcelProperty(value = "围堰长度")
    private BigDecimal containmentWallLength;

    /**
     * 围堰高度
     */
    @ExcelProperty(value = "围堰高度")
    private BigDecimal containmentWallHeight;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    @ExcelProperty(value = "火灾危险性", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_area_fire_risk")
    private Long fireRisk;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @ExcelProperty(value = "风险等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_area_risk_level")
    private Long riskLevel;

    /**
     * 部门id
     */
    private Long deptId;

    @ExcelProperty(value = "部门名称")
    private String deptName;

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
