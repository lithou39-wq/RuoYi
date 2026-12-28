package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseEquipmentRecord;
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
 * 设备台账管理视图对象 base_equipment_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseEquipmentRecord.class)
public class BaseEquipmentRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String name;

    /**
     * 设备位号
     */
    @ExcelProperty(value = "设备位号")
    private String machineNo;

    /**
     * 设备类型:1-静设备2-动设备
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_type")
    private Long type;

    /**
     * 设备主次:1-主设备；2-附属设备；3-其他
     */
    @ExcelProperty(value = "设备主次", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_relation")
    private Long relation;

    /**
     * 是否特种设备:0=否1=是
     */
    @ExcelProperty(value = "是否特种设备", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isSpecialEquipment;

    /**
     * 特种设备类型1=锅炉2=压力容器3=压力管道4=起重机械5=场（厂）内专用机动车辆6=电梯
     */
    @ExcelProperty(value = "特种设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_special_category")
    private Long specialCategory;

    /**
     * 是否安全附件:0=否1=是
     */
    @ExcelProperty(value = "是否安全附件", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isSafetyAccessory;

    /**
     * 安全附件类型1=安全阀2=爆破片装置3=紧急切断阀4=压力表5=液位计6=温度计7=减压阀8=止回阀9=阻火器10=呼吸阀11=紧急泄放装置12=联锁保护装置13=防雷防静电装置14=可燃 / 有毒气体检测报警器15=火焰探测器16=其他安全附件
     */
    @ExcelProperty(value = "安全附件类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_safety_category")
    private Long safetyCategory;

    /**
     * 设备等级:3-核心设备，2-关键设备，1-一般设备
     */
    @ExcelProperty(value = "设备等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_level")
    private Long level;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
    @ExcelProperty(value = "设备状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_equipment_status")
    private Long equipmentStatus;

    /**
     * 规格型号
     */
    @ExcelProperty(value = "规格型号")
    private String model;

    /**
     * 生产日期
     */
    @ExcelProperty(value = "生产日期")
    private Date produceDate;

    /**
     * 生产厂家
     */
    @ExcelProperty(value = "生产厂家")
    private String produceManufacturers;

    /**
     * 出厂编号
     */
    @ExcelProperty(value = "出厂编号")
    private String manufacturesNum;

    /**
     * 设备重量(顿)
     */
    @ExcelProperty(value = "设备重量(顿)")
    private String weight;

    /**
     * 使用年限(年)
     */
    @ExcelProperty(value = "使用年限(年)")
    private Long useYear;

    /**
     * 固定资产编号
     */
    @ExcelProperty(value = "固定资产编号")
    private String fixedAssetsNum;

    /**
     * 安装日期
     */
    @ExcelProperty(value = "安装日期")
    private Date installDate;

    /**
     * 安装单位
     */
    @ExcelProperty(value = "安装单位")
    private String installManufactures;

    /**
     * 安装位置
     */
    @ExcelProperty(value = "安装位置")
    private String location;

    /**
     * 启用日期
     */
    @ExcelProperty(value = "启用日期")
    private Date useDate;

    /**
     * 是否报废 0:否  1:是
     */
    @ExcelProperty(value = "是否报废", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long scrap;

    /**
     * 材质
     */
    @ExcelProperty(value = "材质")
    private String texture;

    /**
     * 责任人
     */
    @ExcelProperty(value = "责任人")
    private String dutyPerson;

    /**
     * 责任人联系方式
     */
    @ExcelProperty(value = "责任人联系方式")
    private String dutyPersonTel;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
    private String deptName;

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
