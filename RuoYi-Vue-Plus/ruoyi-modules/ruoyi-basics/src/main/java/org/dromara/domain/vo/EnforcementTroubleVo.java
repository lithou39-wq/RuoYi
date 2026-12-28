package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EnforcementTrouble;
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
 * 执法检查隐患视图对象 enforcement_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EnforcementTrouble.class)
public class EnforcementTroubleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 关联执法检查计划编号
     */
    private Long enforcementId;
    @ExcelProperty(value = "执法检查计划编号")
    private String enforcementCode;
    /**
     * 隐患等级0=一般隐患1=重大隐患
     */
    @ExcelProperty(value = "隐患等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "enforcement_trouble_trouble_level")
    private Long troubleLevel;

    /**
     * 隐患状态0=未整改1=整改中2=已整改
     */
    @ExcelProperty(value = "隐患状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "enforcement_trouble_trouble_status")
    private Long troubleStatus;

    /**
     * 隐患类型0=事故隐患;1=火灾隐患
     */
    @ExcelProperty(value = "隐患类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "enforcement_trouble_trouble_type")
    private Long troubleType;

    /**
     * 隐患描述
     */
    @ExcelProperty(value = "隐患描述")
    private String troubleContent;

    /**
     * 检查日期
     */
    @ExcelProperty(value = "检查日期")
    private Date checkDate;

    /**
     * 整改时间
     */
    @ExcelProperty(value = "整改时间")
    private Date dealTime;

    /**
     * 整改措施
     */
    @ExcelProperty(value = "整改措施")
    private String dealContent;

    /**
     * 罚款金额
     */
    @ExcelProperty(value = "罚款金额")
    private BigDecimal pay;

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
