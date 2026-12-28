package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeConsumptionFacility;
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
 * 应急消防设施业务对象 eme_eme_consumption_facility
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeConsumptionFacility.class, reverseConvertGenerate = false)
public class EmeEmeConsumptionFacilityBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 设施编码
     */
    @NotBlank(message = "设施编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String facilityCode;

    /**
     * 设施名称
     */
    @NotBlank(message = "设施名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String facilityName;

    /**
     * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=其他灭火系统5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
     */
    @NotNull(message = "设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=其他灭火系统5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long facilityType;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long number;

    /**
     * 单位1=个2=袋3=包4=件5=套6=公斤7=其他
     */
    @NotNull(message = "单位1=个2=袋3=包4=件5=套6=公斤7=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unit;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderTel;

    /**
     * 出厂日期
     */
    private Date manufacturingDate;

    /**
     * 使用期限
     */
    private Date validityDate;

    /**
     * 生产厂家
     */
    private String manufacturer;

    /**
     * 详细地址
     */
    @NotBlank(message = "详细地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
