package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 传感器基础对象 base_sensor
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_sensor")
public class BaseSensor extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 点位名称
     */
    private String name;

    /**
     * 工艺位号
     */
    private String num;

    /**
     * 系统位号
     */
    private String sysNum;

    /**
     * 危险源id
     */
    private Long dangerId;

    /**
     * 设备设施id
     */
    private Long poiId;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    private Long poiType;

    /**
     * 设备名称
     */
    private String poiName;

    /**
     * 传感器类别1=可燃气体2=有毒有害气体3=生产工艺
     */
    private Long sensorType;

    /**
     * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
     */
    private Long indicatorType;

    /**
     * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
     */
    private Long indicatorUnit;

    /**
     * 运行状态 0=离线1=在线
     */
    private Long runningStatus;

    /**
     * 量程上限
     */
    private BigDecimal rangeTop;

    /**
     * 量程下限
     */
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
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;



    private String geo;
}
