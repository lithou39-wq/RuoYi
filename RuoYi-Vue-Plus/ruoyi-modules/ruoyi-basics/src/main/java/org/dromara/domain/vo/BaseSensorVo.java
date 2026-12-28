package org.dromara.domain.vo;

import java.math.BigDecimal;
import org.dromara.domain.BaseSensor;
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
 * 传感器基础视图对象 base_sensor
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseSensor.class)
public class BaseSensorVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 点位名称
     */
    @ExcelProperty(value = "点位名称")
    private String name;

    /**
     * 工艺位号
     */
    @ExcelProperty(value = "工艺位号")
    private String num;

    /**
     * 系统位号
     */
    @ExcelProperty(value = "系统位号")
    private String sysNum;

    /**
     * 危险源id
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 设备设施id
     */
    private Long poiId;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_poi_type")
    private Long poiType;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String poiName;

    /**
     * 传感器类别1=可燃气体2=有毒有害气体3=生产工艺
     */
    @ExcelProperty(value = "传感器类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_sensor_type")
    private Long sensorType;

    /**
     * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
     */
    @ExcelProperty(value = "监测项", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_indicator_type")
    private Long indicatorType;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    @ExcelProperty(value = "参数单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_indicator_unit")
    private Long indicatorUnit;

    /**
     * 运行状态 0=离线1=在线
     */
    @ExcelProperty(value = "运行状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_running_status")
    private Long runningStatus;

    /**
     * 量程上限
     */
    @ExcelProperty(value = "量程上限")
    private BigDecimal rangeTop;

    /**
     * 量程下限
     */
    @ExcelProperty(value = "量程下限")
    private BigDecimal rangeBottom;

    /**
     * 规格型号
     */
    @ExcelProperty(value = "规格型号")
    private String norms;

    /**
     * 采集器编码
     */
    @ExcelProperty(value = "采集器编码")
    private String collectorId;

    /**
     * 厂家
     */
    @ExcelProperty(value = "厂家")
    private String manufacturer;

    /**
     * 信号类型1=模拟量0=开关量
     */
    @ExcelProperty(value = "信号类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_signal_type")
    private Long signalType;

    /**
     * 阈值高高
     */
    @ExcelProperty(value = "阈值高高")
    private BigDecimal highHigh;

    /**
     * 阈值高
     */
    @ExcelProperty(value = "阈值高")
    private BigDecimal high;

    /**
     * 阈值低
     */
    @ExcelProperty(value = "阈值低")
    private BigDecimal low;

    /**
     * 阈值低低
     */
    @ExcelProperty(value = "阈值低低")
    private BigDecimal lowLow;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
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

    /**
     * 坐标信息
     */
    private String geo;

}
