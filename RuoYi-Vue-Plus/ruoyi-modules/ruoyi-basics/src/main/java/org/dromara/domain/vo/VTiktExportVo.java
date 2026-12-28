package org.dromara.domain.vo;

import cn.idev.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 特殊作业票统计导出对象
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
public class VTiktExportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty("序号")
    private Integer serialNumber;

    @ExcelProperty("作业类型")
    private String ticketTypeName;

    @ExcelProperty("票号")
    private String ticketNo;

    @ExcelProperty("申请单位")
    private String applicantDeptName;

    @ExcelProperty("作业者")
    private String workerName;

    @ExcelProperty("作业内容")
    private String workContent;

    @ExcelProperty("作业地点")
    private String workLocation;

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
