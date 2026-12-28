package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseDeviceStartStopInfo;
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
 * 装置开停车管理视图对象 base_device_start_stop_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDeviceStartStopInfo.class)
public class BaseDeviceStartStopInfoVo implements Serializable {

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
     * 开停车类型：0=停车1=开车
     */
    @ExcelProperty(value = "开停车类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_device_start_stop_info_start_stop_type")
    private Long startStopType;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @ExcelProperty(value = "当前状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_device_maintenance_info_operation_status")
    private Long operationStatus;

    /**
     * 开始时间
     */
    @ExcelProperty(value = "开始时间")
    private Date startTime;

    /**
     * 计划完成时间
     */
    @ExcelProperty(value = "计划完成时间")
    private Date expireTime;

    /**
     * 实际完成时间
     */
    @ExcelProperty(value = "实际完成时间")
    private Date endTime;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @ExcelProperty(value = "是否摘除联锁", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long whetherRemove;

    /**
     * 责任人
     */
    @ExcelProperty(value = "责任人")
    private String responsiblePerson;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String contactInformation;

    /**
     * 绑定应急预案[附件]
     */
    private String emergencyFile;

    /**
     * 备案资料[附件]
     */
    private String recordName;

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
