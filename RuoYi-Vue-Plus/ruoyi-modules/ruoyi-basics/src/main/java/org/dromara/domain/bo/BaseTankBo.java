package org.dromara.domain.bo;

import org.dromara.domain.BaseTank;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 储罐业务对象 base_tank
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseTank.class, reverseConvertGenerate = false)
public class BaseTankBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;


    /**
     * 储罐名称
     */
    @NotBlank(message = "储罐名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tankName;

    /**
     * 储罐编码
     */
    @NotBlank(message = "储罐编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tankCode;

    /**
     * 所属罐区
     */
    @NotNull(message = "所属罐区不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tankAreaId;

    /**
     * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
     */
    @NotNull(message = "储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tankType;

    /**
     * 储罐位置分类：1=地上储罐2=地下储罐3=其他
     */
    @NotNull(message = "储罐位置分类：1=地上储罐2=地下储罐3=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tankLocationCategory;

    /**
     * 工作温度区间
     */
    @NotBlank(message = "工作温度区间不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workingTemperatureRange;

    /**
     * 所属重大危险源编码
     */
    private Long dangerId;

    /**
     * 进出料方式
     */
    @NotBlank(message = "进出料方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String loadingUnloadingMethod;

    /**
     * 有无围堰:1=是0=否
     */
    @NotNull(message = "有无围堰:1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long containmentWallPresent;

    /**
     * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
     */
    private Long materialCategory;

    /**
     * 介质形态：1=液态2=气态
     */
    @NotNull(message = "介质形态：1=液态2=气态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long mediumStatus;

    /**
     * 储罐形式：1=立式储罐2=卧式储罐3=其他
     */
    @NotNull(message = "储罐形式：1=立式储罐2=卧式储罐3=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tankForm;

    /**
     * 储罐容积(m³)
     */
    @NotNull(message = "储罐容积(m³)不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "建造日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date buildDate;

    /**
     * 投用日期
     */
    @NotNull(message = "投用日期不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "坐标不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 运行状态：0=停用1=在用
     */
    private Long equipStatus;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;

    /**
     * sdsId
     */
    private String sdsId;

    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
