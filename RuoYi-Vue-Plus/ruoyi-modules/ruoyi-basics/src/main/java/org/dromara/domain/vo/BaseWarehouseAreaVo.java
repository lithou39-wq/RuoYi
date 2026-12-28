package org.dromara.domain.vo;

import java.math.BigDecimal;
import org.dromara.domain.BaseWarehouseArea;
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
 * 库区视图对象 base_warehouse_area
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseWarehouseArea.class)
public class BaseWarehouseAreaVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 所属重大危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 相邻库房最小间距（米）
     */
    @ExcelProperty(value = "相邻库房最小间距（米）")
    private BigDecimal minDistance;

    /**
     * 库房个数
     */
    @ExcelProperty(value = "库房个数")
    private Long warehouseHouseCount;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 坐标面
     */
    @ExcelProperty(value = "坐标面")
    private String geo;

    /**
     * 库区面积
     */
    @ExcelProperty(value = "库区面积")
    private BigDecimal warehouseAreaSize;

    /**
     * 库区名称
     */
    @ExcelProperty(value = "库区名称")
    private String warehouseAreaName;

    /**
     * 所处环境功能区
     */
    @ExcelProperty(value = "所处环境功能区")
    private String warehouseAreaFunctional;

    /**
     * 库区编码
     */
    @ExcelProperty(value = "库区编码")
    private Long warehouseAreaCode;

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
     * 所属部门
     */
    private Long deptId;
    @ExcelProperty(value = "所属部门")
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
