package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseDeviceMaintenanceInfo;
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
 * 装置大检修备案信息视图对象 base_device_maintenance_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDeviceMaintenanceInfo.class)
public class BaseDeviceMaintenanceInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 装置id
     */
    private Long productionFacilityId;

    /**
     * 装置编号
     */
    @ExcelProperty(value = "装置编号")
    private String productionFacilityCode;

    /**
     * 装置名称
     */
    @ExcelProperty(value = "装置名称")
    private String productionFacilityName;

    /**
     * 重大危险源编码
     */
    @ExcelProperty(value = "重大危险源编码")
    private String hazardCode;

    /**
     * 装置责任人
     */
    @ExcelProperty(value = "装置责任人")
    private String deviceOwner;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String deviceOwnerTelephone;

    /**
     * 检修名称
     */
    @ExcelProperty(value = "检修名称")
    private String maintenanceName;

    /**
     * 检修内容
     */
    @ExcelProperty(value = "检修内容")
    private String maintenanceContent;

    /**
     * 大检修开始时间
     */
    @ExcelProperty(value = "大检修开始时间")
    private Date maintenanceStartTime;

    /**
     * 大检修计划结束时间
     */
    @ExcelProperty(value = "大检修计划结束时间")
    private Date maintenanceExpireTime;

    /**
     * 大检修实际结束时间
     */
    @ExcelProperty(value = "大检修实际结束时间")
    private Date maintenanceEndTime;

    /**
     * 大检修责任人
     */
    @ExcelProperty(value = "大检修责任人")
    private String maintenanceResponsiblePerson;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String contactInformation;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @ExcelProperty(value = "是否摘除联锁", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long whetherRemove;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @ExcelProperty(value = "当前状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_device_maintenance_info_operation_status")
    private Long operationStatus;

    /**
     * 应急预案文件
     */
    private String emergencyFile;

    /**
     * 大检修方案
     */
    private String planFile;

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
