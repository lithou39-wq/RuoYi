package org.dromara.domain.vo;

import org.dromara.domain.BasePublicPipeSensor;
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
 * 公共管廊检测指标视图对象 base_public_pipe_sensor
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipeSensor.class)
public class BasePublicPipeSensorVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 指标编码
     */
    @ExcelProperty(value = "指标编码")
    private String indicatorCode;

    /**
     * 指标名称
     */
    @ExcelProperty(value = "指标名称")
    private String indicatorName;

    /**
     * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
     */
    @ExcelProperty(value = "关联设备类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipe_sensor_related_device_category")
    private Long relatedDeviceCategory;

    /**
     * 位号
     */
    @ExcelProperty(value = "位号")
    private Long tagNumber;

    /**
     * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
     */
    @ExcelProperty(value = "监测项", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipe_sensor_indicator_type")
    private Long indicatorType;

    /**
     * 计量单位
     */
    @ExcelProperty(value = "计量单位")
    private String unitOfMeasurement;

    /**
     * 指标描述
     */
    @ExcelProperty(value = "指标描述")
    private String indicatorDescription;

    /**
     * 一级阈值上限
     */
    @ExcelProperty(value = "一级阈值上限")
    private String firstLevelThresholdUpper;

    /**
     * 二级阈值上限
     */
    @ExcelProperty(value = "二级阈值上限")
    private String secondLevelThresholdUpper;

    /**
     * 一级阈值下限
     */
    @ExcelProperty(value = "一级阈值下限")
    private String firstLevelThresholdLower;

    /**
     * 二级阈值下限
     */
    @ExcelProperty(value = "二级阈值下限")
    private String secondLevelThresholdLower;

    /**
     * 量程上限
     */
    @ExcelProperty(value = "量程上限")
    private String rangeUpperLimit;

    /**
     * 量程下限
     */
    @ExcelProperty(value = "量程下限")
    private String rangeLowerLimit;

    /**
     * 所属管廊
     */
    private Long pipeId;
    @ExcelProperty(value = "所属管廊")
    private String pipeName;
    /**
     * 所属管线
     */
    private Long pipelineId;
    @ExcelProperty(value = "所属管线")
    private String pipelineName;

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
