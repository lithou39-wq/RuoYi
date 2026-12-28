package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 储罐对象 base_tank
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_tank")
public class BaseTank extends TenantEntity {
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
     * 储罐名称
     */
    private String tankName;

    /**
     * 储罐编码
     */
    private String tankCode;

    /**
     * 所属罐区
     */
    private Long tankAreaId;

    /**
     * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
     */
    private Long tankType;

    /**
     * 储罐位置分类：1=地上储罐2=地下储罐3=其他
     */
    private Long tankLocationCategory;

    /**
     * 工作温度区间
     */
    private String workingTemperatureRange;

    /**
     * 所属重大危险源id
     */
    private Long dangerId;

    /**
     * 进出料方式
     */
    private String loadingUnloadingMethod;

    /**
     * 有无围堰:1=是0=否
     */
    private Long containmentWallPresent;

    /**
     * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
     */
    private Long materialCategory;

    /**
     * 介质形态：1=液态2=气态
     */
    private Long mediumStatus;

    /**
     * 储罐形式：1=立式储罐2=卧式储罐3=其他
     */
    private Long tankForm;

    /**
     * 储罐容积(m³)
     */
    private Long tankCapacity;

    /**
     * 设计储量(t/m³)
     */
    private Long reserves;

    /**
     * 操作温度上限（℃）
     */
    private Long temperatureMax;

    /**
     * 操作压力上限（kPa）
     */
    private Long pressureMax;

    /**
     * 设计压力（kPa）
     */
    private Long pressureDesign;

    /**
     * 设计液位高度（m）
     */
    private Long liquidLevel;

    /**
     * 液位最高值（m）
     */
    private Long liquidMaxLevel;

    /**
     * 储量(t/m³)
     */
    private Long reservesNow;

    /**
     * 最高工作压力（kPa）
     */
    private Long pressureDesignMax;

    /**
     * 设计温度高限（℃）
     */
    private Long designTemperatureMandatory;

    /**
     * 设计温度低限（℃）
     */
    private Long temperatureMin;

    /**
     * 围堰所围面积
     */
    private Long containmentWallArea;

    /**
     * 实际操作温度（℃）
     */
    private Long actualOperatingTemperature;

    /**
     * 实际操作压力（kPa）
     */
    private Long actualOperatingPressure;

    /**
     * 建造日期
     */
    private Date buildDate;

    /**
     * 投用日期
     */
    private Date useDate;

    /**
     * 最近检维修日期
     */
    private Date maintenanceDate;

    /**
     * 温度类型：1=常温罐2=低温罐
     */
    private Long temperatureType;

    /**
     * 压力类型：1=常压罐2=低压罐3=高压罐
     */
    private Long pressureType;

    /**
     * 坐标
     */
    private String geo;

    /**
     * 运行状态：0=停用1=在用
     */
    private Long equipStatus;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * sdsId
     */
    private String sdsId;
}
