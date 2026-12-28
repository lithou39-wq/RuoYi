package org.dromara.domain.bo;

import org.dromara.domain.BaseSensor;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 传感器基础业务对象 base_sensor
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseSensor.class, reverseConvertGenerate = false)
public class BaseSensorBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 点位名称
     */
    @NotBlank(message = "点位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 工艺位号
     */
    @NotBlank(message = "工艺位号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String num;

    /**
     * 系统位号
     */
    @NotBlank(message = "系统位号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sysNum;

    /**
     * 危险源id
     */
    @NotNull(message = "危险源id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerId;

    /**
     * 设备设施id
     */
    @NotNull(message = "设备设施id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long poiId;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    @NotNull(message = "设备类型1=储罐2=仓库3=生产装置4=设备设施不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long poiType;

    /**
     * 设备名称
     */
    private String poiName;

    /**
     * 传感器类别1=可燃气体2=有毒有害气体3=生产工艺
     */
    @NotNull(message = "传感器类别1=可燃气体2=有毒有害气体3=生产工艺", groups = { AddGroup.class, EditGroup.class })
    private Long sensorType;

    /**
     * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
     */
    @NotNull(message = "监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long indicatorType;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    @NotNull(message = "参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long indicatorUnit;

    /**
     * 运行状态 0=离线1=在线
     */
    @NotNull(message = "运行状态 0=离线1=在线不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long runningStatus;

    /**
     * 量程上限
     */
    @NotNull(message = "量程上限不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rangeTop;

    /**
     * 量程下限
     */
    @NotNull(message = "量程下限不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rangeBottom;

    /**
     * 规格型号
     */
    private String norms;

    /**
     * 采集器编码
     */
    private String collectorId;

    /**
     * 厂家
     */
    private String manufacturer;

    /**
     * 信号类型1=模拟量0=开关量
     */
    @NotNull(message = "信号类型1=模拟量0=开关量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long signalType;

    /**
     * 阈值高高
     */
    private BigDecimal highHigh;

    /**
     * 阈值高
     */
    private BigDecimal high;

    /**
     * 阈值低
     */
    private BigDecimal low;

    /**
     * 阈值低低
     */
    private BigDecimal lowLow;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编码
     */
    private String tenantId;

    private String geo;
    /** 外部ID */
    private String externalId;
}
