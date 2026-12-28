package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsServiceRecord;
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
 * 第三方单位服务记录登记视图对象 third_units_service_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsServiceRecord.class)
public class ThirdUnitsServiceRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方项目
     */
    private Long thirdUnitProjectId;
    @ExcelProperty(value = "第三方项目")
    private String thirdUnitProjectName;
    /**
     * 第三方单位
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 服务名称
     */
    @ExcelProperty(value = "服务名称")
    private String serviceName;

    /**
     * 服务内容
     */
    @ExcelProperty(value = "服务内容")
    private String serviceContent;

    /**
     * 服务开始时间
     */
    @ExcelProperty(value = "服务开始时间")
    private Date serviceStartDate;

    /**
     * 服务结束时间
     */
    @ExcelProperty(value = "服务结束时间")
    private Date serviceEndDate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 服务附件
     */
    private String attachment;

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
