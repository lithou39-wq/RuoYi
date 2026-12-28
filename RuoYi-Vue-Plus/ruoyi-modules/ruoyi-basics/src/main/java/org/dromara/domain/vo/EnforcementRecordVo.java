package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EnforcementRecord;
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
 * 执法检查记录内容视图对象 enforcement_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EnforcementRecord.class)
public class EnforcementRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 关联执法检查计划ID
     */
    private Long enforcementId;
    @ExcelProperty(value = "执法检查计划")
    private String enforcementCode;
    /**
     * 执法检查人员ID
     */
    private Long lawEnforcementOfficalsId;
    @ExcelProperty(value = "执法检查人员")
    private String lawEnforcementOfficalsName;
    /**
     * 执法检查日期
     */
    @ExcelProperty(value = "执法检查日期")
    private Date lawEnforcementDate;

    /**
     * 执法检查情况描述
     */
    @ExcelProperty(value = "执法检查情况描述")
    private String lawEnforcementContent;

    /**
     * 是否执法1=是0=否
     */
    @ExcelProperty(value = "是否执法", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isLawEnforcement;

    /**
     * 是否责令停产整顿1=是0=否
     */
    @ExcelProperty(value = "是否责令停产整顿", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isSuspendReorganization;

    /**
     * 是否提请关闭1=是0=否
     */
    @ExcelProperty(value = "是否提请关闭", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isRequestClose;

    /**
     * 是否给予经济处罚1=是0=否
     */
    @ExcelProperty(value = "是否给予经济处罚", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isEconomicPenalty;

    /**
     * 是否立案1=是0=否
     */
    @ExcelProperty(value = "是否立案", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private String register;

    /**
     * 罚款金额（元）
     */
    @ExcelProperty(value = "罚款金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private BigDecimal fineAmount;

    /**
     * 查封扣押决定书（附件）
     */
    private String sealConfiscationDecision;

    /**
     * 调查询问笔录（附件）
     */
    private String inquiryRecord;

    /**
     * 行政当场处罚决定书（附件）
     */
    private String administrativeOnsitePenaltyDecision;

    /**
     * 执法检查现场照片
     */
    private String enforcePic;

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
