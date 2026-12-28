package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevGovCheckRecord;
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
 * 专项检查记录视图对象 prev_gov_check_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevGovCheckRecord.class)
public class PrevGovCheckRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 危险源编码
     */
    @ExcelProperty(value = "危险源编码")
    private String hazardCode;

    /**
     * 检查任务ID[省厅下发]
     */
    @ExcelProperty(value = "检查任务ID[省厅下发]")
    private String govTaskId;

    /**
     * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
     */
    @ExcelProperty(value = "检查类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_gov_check_record_check_type")
    private Long checkType;

    /**
     * 检查任务名称
     */
    @ExcelProperty(value = "检查任务名称")
    private String govTaskName;

    /**
     * 检查日期
     */
    @ExcelProperty(value = "检查日期")
    private Date checkDate;

    /**
     * 是否停产整顿0=正常1=停产整顿
     */
    @ExcelProperty(value = "是否停产整顿", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_gov_check_record_result_status")
    private Long resultStatus;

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
