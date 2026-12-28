package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseProductionFacility;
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
 * 生产装置视图对象 base_production_facility
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseProductionFacility.class)
public class BaseProductionFacilityVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 生产装置名称
     */
    @ExcelProperty(value = "生产装置名称")
    private String productionFacilityName;

    /**
     * 生产装置编码
     */
    @ExcelProperty(value = "生产装置编码")
    private String productionFacilityCode;

    /**
     * 涉及重大危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;
    private String hazardCode;
    /**
     * 投用时间
     */
    @ExcelProperty(value = "投用时间")
    private Date useDate;

    /**
     * 运行状态:0=停用1=在用
     */
    @ExcelProperty(value = "运行状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_equip_status")
    private Long runningStatus;

    /**
     * 是否关键装置:0=否1=是
     */
    @ExcelProperty(value = "是否关键装置", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isKeyImport;

    /**
     * 生产能力
     */
    @ExcelProperty(value = "生产能力")
    private String productionCapacity;

    /**
     * 位置信息
     */
    @ExcelProperty(value = "位置信息")
    private String location;

    /**
     * 涉及危化品
     */
    private Long sdsId;
    @ExcelProperty(value = "涉及危化品")
    private String sdsName;
    /**
     * 涉及重点工艺
     */
    private Long processId;
    @ExcelProperty(value = "涉及重点工艺")
    private String processName;
    /**
     * 自动化控制方式
     */
    @ExcelProperty(value = "自动化控制方式")
    private String autoControlMethod;

    /**
     * 安全仪表系统投用状态的指标编码
     */
    @ExcelProperty(value = "安全仪表系统投用状态的指标编码")
    private String mainSwitchStatusTargetCode;

    /**
     * 安全仪表联锁回路旁路数的指标编码
     */
    @ExcelProperty(value = "安全仪表联锁回路旁路数的指标编码")
    private String bypassSwitchTotalTargetCode;

    /**
     * 装置功能
     */
    @ExcelProperty(value = "装置功能")
    private String function;

    /**
     * 安全仪表联锁回路总数
     */
    @ExcelProperty(value = "安全仪表联锁回路总数")
    private Long interlockingCount;

    /**
     * 关联设备
     */
    private Long equipmentId;
    @ExcelProperty(value = "关联设备")
    private String equipmentName;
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
