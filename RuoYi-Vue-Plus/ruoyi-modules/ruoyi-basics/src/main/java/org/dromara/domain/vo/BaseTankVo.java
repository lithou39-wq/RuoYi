package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseTank;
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
 * 储罐视图对象 base_tank
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseTank.class)
public class BaseTankVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 储罐名称
     */
    @ExcelProperty(value = "储罐名称")
    private String tankName;

    /**
     * 储罐编码
     */
    @ExcelProperty(value = "储罐编码")
    private String tankCode;


    /**
     * 所属罐区
     */
    private Long tankAreaId;

    @ExcelProperty(value = "所属罐区")
    private String tankAreaName;
    /**
     * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
     */
    @ExcelProperty(value = "储罐类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_tank_type")
    private Long tankType;

    /**
     * 储罐位置分类：1=地上储罐2=地下储罐3=其他
     */
    @ExcelProperty(value = "储罐位置分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_tank_location_category")
    private Long tankLocationCategory;

    /**
     * 工作温度区间
     */
    @ExcelProperty(value = "工作温度区间")
    private String workingTemperatureRange;

    /**
     * 所属重大危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;
    /**
     * 进出料方式
     */
    @ExcelProperty(value = "进出料方式")
    private String loadingUnloadingMethod;

    /**
     * 有无围堰:1=是0=否
     */
    @ExcelProperty(value = "有无围堰", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private Long containmentWallPresent;

    /**
     * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
     */
    @ExcelProperty(value = "物质类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_material_category")
    private Long materialCategory;

    /**
     * 介质形态：1=液态2=气态
     */
    @ExcelProperty(value = "介质形态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_medium_status")
    private Long mediumStatus;

    /**
     * 储罐形式：1=立式储罐2=卧式储罐3=其他
     */
    @ExcelProperty(value = "储罐形式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_tank_form")
    private Long tankForm;

    /**
     * 储罐容积(m³)
     */
    @ExcelProperty(value = "储罐容积(m³)")
    private Long tankCapacity;

    /**
     * 设计储量(t/m³)
     */
    @ExcelProperty(value = "设计储量(t/m³)")
    private Long reserves;

    /**
     * 操作温度上限
     */
    @ExcelProperty(value = "操作温度上限（℃）")
    private Long temperatureMax;

    /**
     * 操作压力上限（kPa）
     */
    @ExcelProperty(value = "操作压力上限（kPa）")
    private Long pressureMax;

    /**
     * 设计压力（kPa）
     */
    @ExcelProperty(value = "设计压力（kPa）")
    private Long pressureDesign;

    /**
     * 设计液位高度（m）
     */
    @ExcelProperty(value = "设计液位高度（m）")
    private Long liquidLevel;

    /**
     * 液位最高值（m）
     */
    @ExcelProperty(value = "液位最高值（m）")
    private Long liquidMaxLevel;

    /**
     * 储量(t/m³)
     */
    @ExcelProperty(value = "储量(t/m³)")
    private Long reservesNow;

    /**
     * 最高工作压力（kPa）
     */
    @ExcelProperty(value = "最高工作压力（kPa）")
    private Long pressureDesignMax;

    /**
     * 设计温度高限（℃）
     */
    @ExcelProperty(value = "设计温度高限℃=")
    private Long designTemperatureMandatory;

    /**
     * 设计温度低限（℃）
     */
    @ExcelProperty(value = "设计温度低限（℃）")
    private Long temperatureMin;

    /**
     * 围堰所围面积
     */
    @ExcelProperty(value = "围堰所围面积")
    private Long containmentWallArea;

    /**
     * 实际操作温度（℃）
     */
    @ExcelProperty(value = "实际操作温度（℃）")
    private Long actualOperatingTemperature;

    /**
     * 实际操作压力（kPa）
     */
    @ExcelProperty(value = "实际操作压力（kPa）")
    private Long actualOperatingPressure;

    /**
     * 建造日期
     */
    @ExcelProperty(value = "建造日期")
    private Date buildDate;

    /**
     * 投用日期
     */
    @ExcelProperty(value = "投用日期")
    private Date useDate;

    /**
     * 最近检维修日期
     */
    @ExcelProperty(value = "最近检维修日期")
    private Date maintenanceDate;

    /**
     * 温度类型：1=常温罐2=低温罐
     */
    @ExcelProperty(value = "温度类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_temperature_type")
    private Long temperatureType;

    /**
     * 压力类型：1=常压罐2=低压罐3=高压罐
     */
    @ExcelProperty(value = "压力类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_pressure_type")
    private Long pressureType;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 运行状态：0=停用1=在用
     */
    @ExcelProperty(value = "运行状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_equip_status")
    private Long equipStatus;

    /**
     * 部门id
     */
    private Long deptId;

    @ExcelProperty(value = "部门名称")
    private String deptName;

    /**
     * sdsId
     */
    private String sdsId;
    /**
     * sds名称
     */
    private String sdsName;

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
