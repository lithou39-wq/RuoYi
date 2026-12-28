package org.dromara.domain.vo;

import org.dromara.domain.UtilitiesEquipment;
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
 * 公用工程设备信息视图对象 utilities_equipment
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UtilitiesEquipment.class)
public class UtilitiesEquipmentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 设备编号
     */
    @ExcelProperty(value = "设备编号")
    private String equipmentCode;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String equipmentName;

    /**
     * 设备类型1=锅炉设备2=制冷冷水设备3=冷却循环设备4=空压及气体设备5=给排水水泵设备6=纯水 / 水处理设备7=变配电电气设备8=通风除尘设备9=环保废气污水设备10=消防公用设备11=采暖换热设备12=其他设备
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "utilities_equipment_equipment_type")
    private Long equipmentType;

    /**
     * 设备位置
     */
    @ExcelProperty(value = "设备位置")
    private String equipmentLocation;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
    @ExcelProperty(value = "设备状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "utilities_equipment_equipment_status")
    private Long equipmentStatus;

    /**
     * 设备厂家
     */
    @ExcelProperty(value = "设备厂家")
    private String equipmentFactory;

    /**
     * 设备型号
     */
    @ExcelProperty(value = "设备型号")
    private String equipmentModel;

    /**
     * 责任人
     */
    @ExcelProperty(value = "责任人")
    private String leaderPerson;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String leaderTel;

    /**
     * 坐标点
     */
    private String geo;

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
