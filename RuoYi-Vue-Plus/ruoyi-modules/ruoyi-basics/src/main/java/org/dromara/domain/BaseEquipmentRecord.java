package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 设备台账管理对象 base_equipment_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_equipment_record")
public class BaseEquipmentRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 设备名称
     */
    private String name;

    /**
     * 设备位号
     */
    private String machineNo;

    /**
     * 设备类型:1-静设备2-动设备
     */
    private Long type;

    /**
     * 设备主次:1-主设备；2-附属设备；3-其他
     */
    private Long relation;

    /**
     * 是否特种设备:0=否1=是
     */
    private Long isSpecialEquipment;

    /**
     * 特种设备类型1=锅炉2=压力容器3=压力管道4=起重机械5=场（厂）内专用机动车辆6=电梯
     */
    private Long specialCategory;

    /**
     * 是否安全附件:0=否1=是
     */
    private Long isSafetyAccessory;

    /**
     * 安全附件类型1=安全阀2=爆破片装置3=紧急切断阀4=压力表5=液位计6=温度计7=减压阀8=止回阀9=阻火器10=呼吸阀11=紧急泄放装置12=联锁保护装置13=防雷防静电装置14=可燃 / 有毒气体检测报警器15=火焰探测器16=其他安全附件
     */
    private Long safetyCategory;

    /**
     * 设备等级:3-核心设备，2-关键设备，1-一般设备
     */
    private Long level;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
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
    private String dutyPerson;

    /**
     * 责任人联系方式
     */
    private String dutyPersonTel;

    /**
     * 坐标点
     */
    private String geo;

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
