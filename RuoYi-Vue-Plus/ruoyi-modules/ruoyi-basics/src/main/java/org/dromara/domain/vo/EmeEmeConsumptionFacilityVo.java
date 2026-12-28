package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeConsumptionFacility;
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
 * 应急消防设施视图对象 eme_eme_consumption_facility
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeConsumptionFacility.class)
public class EmeEmeConsumptionFacilityVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 设施编码
     */
    @ExcelProperty(value = "设施编码")
    private String facilityCode;

    /**
     * 设施名称
     */
    @ExcelProperty(value = "设施名称")
    private String facilityName;

    /**
     * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=其他灭火系统5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
     */
    @ExcelProperty(value = "设施类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_consumption_facility_facility_type")
    private Long facilityType;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    private Long number;

    /**
     * 单位1=个2=袋3=包4=件5=套6=公斤7=其他
     */
    @ExcelProperty(value = "单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_consumption_facility_unit")
    private Long unit;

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
     * 出厂日期
     */
    @ExcelProperty(value = "出厂日期")
    private Date manufacturingDate;

    /**
     * 使用期限
     */
    @ExcelProperty(value = "使用期限")
    private Date validityDate;

    /**
     * 生产厂家
     */
    @ExcelProperty(value = "生产厂家")
    private String manufacturer;

    /**
     * 详细地址
     */
    @ExcelProperty(value = "详细地址")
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
