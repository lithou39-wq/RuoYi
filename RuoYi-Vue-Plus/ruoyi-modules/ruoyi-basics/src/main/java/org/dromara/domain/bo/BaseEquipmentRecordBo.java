package org.dromara.domain.bo;

import org.dromara.domain.BaseEquipmentRecord;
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
 * 设备台账管理业务对象 base_equipment_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseEquipmentRecord.class, reverseConvertGenerate = false)
public class BaseEquipmentRecordBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 设备名称
     */
    @NotBlank(message = "设备名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 设备位号
     */
    @NotBlank(message = "设备位号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String machineNo;

    /**
     * 设备类型:1-静设备2-动设备
     */
    @NotNull(message = "设备类型:1-静设备2-动设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long type;

    /**
     * 设备主次:1-主设备；2-附属设备；3-其他
     */
    @NotNull(message = "设备主次:1-主设备；2-附属设备；3-其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long relation;

    /**
     * 是否特种设备:0=否1=是
     */
    @NotNull(message = "是否特种设备:0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isSpecialEquipment;

    /**
     * 特种设备类型1=锅炉2=压力容器3=压力管道4=起重机械5=场（厂）内专用机动车辆6=电梯
     */
    private Long specialCategory;

    /**
     * 是否安全附件:0=否1=是
     */
    @NotNull(message = "是否安全附件:0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isSafetyAccessory;

    /**
     * 安全附件类型1=安全阀2=爆破片装置3=紧急切断阀4=压力表5=液位计6=温度计7=减压阀8=止回阀9=阻火器10=呼吸阀11=紧急泄放装置12=联锁保护装置13=防雷防静电装置14=可燃 / 有毒气体检测报警器15=火焰探测器16=其他安全附件
     */
    private Long safetyCategory;

    /**
     * 设备等级:3-核心设备，2-关键设备，1-一般设备
     */
    @NotNull(message = "设备等级:3-核心设备，2-关键设备，1-一般设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long level;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
    @NotNull(message = "设备状态 1-运行、2-停用、3-备用、4-维修、5-待修不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentStatus;

    /**
     * 规格型号
     */
    private String model;

    /**
     * 生产日期
     */
    private Date produceDate;

    /**
     * 生产厂家
     */
    private String produceManufacturers;

    /**
     * 出厂编号
     */
    private String manufacturesNum;

    /**
     * 设备重量(顿)
     */
    private String weight;

    /**
     * 使用年限(年)
     */
    @NotNull(message = "使用年限(年)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long useYear;

    /**
     * 固定资产编号
     */
    private String fixedAssetsNum;

    /**
     * 安装日期
     */
    private Date installDate;

    /**
     * 安装单位
     */
    private String installManufactures;

    /**
     * 安装位置
     */
    private String location;

    /**
     * 启用日期
     */
    @NotNull(message = "启用日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date useDate;

    /**
     * 是否报废 0:否  1:是
     */
    private Long scrap;

    /**
     * 材质
     */
    private String texture;

    /**
     * 责任人
     */
    @NotBlank(message = "责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dutyPerson;

    /**
     * 责任人联系方式
     */
    @NotBlank(message = "责任人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dutyPersonTel;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
