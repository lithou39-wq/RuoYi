package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公共管廊检测指标对象 base_public_pipe_sensor
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipe_sensor")
public class BasePublicPipeSensor extends TenantEntity {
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
     * 指标编码
     */
    private String indicatorCode;

    /**
     * 指标名称
     */
    private String indicatorName;

    /**
     * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
     */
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
    private Long pipeId;

    /**
     * 所属管线
     */
    private Long pipelineId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
