package org.dromara.domain.bo;

import org.dromara.domain.BasePublicPipeSensor;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公共管廊检测指标业务对象 base_public_pipe_sensor
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BasePublicPipeSensor.class, reverseConvertGenerate = false)
public class BasePublicPipeSensorBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 指标编码
     */
    @NotBlank(message = "指标编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String indicatorCode;

    /**
     * 指标名称
     */
    @NotBlank(message = "指标名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String indicatorName;

    /**
     * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
     */
    @NotNull(message = "关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long relatedDeviceCategory;

    /**
     * 位号
     */
    private Long tagNumber;

    /**
     * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
     */
    private Long indicatorType;

    /**
     * 计量单位
     */
    private String unitOfMeasurement;

    /**
     * 指标描述
     */
    private String indicatorDescription;

    /**
     * 一级阈值上限
     */
    private String firstLevelThresholdUpper;

    /**
     * 二级阈值上限
     */
    private String secondLevelThresholdUpper;

    /**
     * 一级阈值下限
     */
    private String firstLevelThresholdLower;

    /**
     * 二级阈值下限
     */
    private String secondLevelThresholdLower;

    /**
     * 量程上限
     */
    private String rangeUpperLimit;

    /**
     * 量程下限
     */
    private String rangeLowerLimit;

    /**
     * 所属管廊
     */
    @NotNull(message = "所属管廊不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipeId;

    /**
     * 所属管线
     */
    @NotNull(message = "所属管线不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipelineId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
