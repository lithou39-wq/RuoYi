package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsViolationRecords;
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
 * 第三方违规记录登记视图对象 third_units_violation_records
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsViolationRecords.class)
public class ThirdUnitsViolationRecordsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方单位
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 地点
     */
    @ExcelProperty(value = "地点")
    private String place;

    /**
     * 违规描述
     */
    @ExcelProperty(value = "违规描述")
    private String violentDescribe;

    /**
     * 处理过程
     */
    @ExcelProperty(value = "处理过程")
    private String disposeProcess;

    /**
     * 发生时间
     */
    @ExcelProperty(value = "发生时间")
    private Date startTime;

    /**
     * 提交人
     */
    @ExcelProperty(value = "提交人")
    private String submiter;

    /**
     * 分析原因
     */
    @ExcelProperty(value = "分析原因")
    private String analyzeCause;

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
