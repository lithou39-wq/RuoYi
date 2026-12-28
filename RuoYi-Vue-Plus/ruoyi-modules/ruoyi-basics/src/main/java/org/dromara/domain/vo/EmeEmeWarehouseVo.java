package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeWarehouse;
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
 * 应急物资仓库视图对象 eme_eme_warehouse
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeWarehouse.class)
public class EmeEmeWarehouseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 物资仓库编码
     */
    @ExcelProperty(value = "物资仓库编码")
    private String warehouseCode;

    /**
     * 物资仓库名称
     */
    @ExcelProperty(value = "物资仓库名称")
    private String warehouseName;

    /**
     * 所属行政区划
     */
    @ExcelProperty(value = "所属行政区划")
    private String areaCode;

    /**
     * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
     */
    @ExcelProperty(value = "火灾危险性", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_warehouse_fire_risk")
    private Long fireRisk;

    /**
     * 储量(m³)
     */
    @ExcelProperty(value = "储量(m³)")
    private Long capacity;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String leader;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String leaderTel;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

    /**
     * 坐标点
     */
    private String geo;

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
