package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevGovDangerTrouble;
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
 * 专项检查隐患信息视图对象 prev_gov_danger_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevGovDangerTrouble.class)
public class PrevGovDangerTroubleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 隐患id
     */
    private Long troubleId;

    /**
     * 隐患名称
     */
    @ExcelProperty(value = "隐患名称")
    private String troubleName;

    /**
     * 专项检查任务ID
     */
    @ExcelProperty(value = "专项检查任务ID")
    private String govTaskId;

    /**
     * 专项检查任务
     */
    @ExcelProperty(value = "专项检查任务")
    private String govTaskName;

    /**
     * 专项检查项ID
     */
    @ExcelProperty(value = "专项检查项ID")
    private String govCheckItemId;

    /**
     * 专项检查项
     */
    @ExcelProperty(value = "专项检查项")
    private String govCheckItemName;

    /**
     * 检查项评分细ID
     */
    @ExcelProperty(value = "检查项评分细ID")
    private String govCheckScoreId;

    /**
     * 专项检查项评分细
     */
    @ExcelProperty(value = "专项检查项评分细")
    private String govCheckScore;

    /**
     * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
     */
    @ExcelProperty(value = "检查类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_gov_check_record_check_type")
    private Long checkType;

    /**
     * 检查时间
     */
    @ExcelProperty(value = "检查时间")
    private Date checkDate;

    /**
     * 罚款金额，单位:元
     */
    @ExcelProperty(value = "罚款金额，单位:元")
    private Long checkPay;

    /**
     * 危害类型1 = 事故隐患；2 = 火灾隐患
     */
    @ExcelProperty(value = "危害类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_hazard_danger_type")
    private String harmType;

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
