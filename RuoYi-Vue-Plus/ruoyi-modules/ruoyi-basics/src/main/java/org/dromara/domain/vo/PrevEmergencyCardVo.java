package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevEmergencyCard;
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
 * 三卡信息-应急卡视图对象 prev_emergency_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevEmergencyCard.class)
public class PrevEmergencyCardVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;
    @ExcelProperty(value = "风险分析对象")
    private String riskObjectName;
    /**
     * 应急卡名称
     */
    @ExcelProperty(value = "应急卡名称")
    private String emergencyName;

    /**
     * 应急卡编号
     */
    @ExcelProperty(value = "应急卡编号")
    private String emergencyCode;

    /**
     * 制卡人
     */
    @ExcelProperty(value = "制卡人")
    private String emergencyer;

    /**
     * 主要责任人
     */
    @ExcelProperty(value = "主要责任人")
    private String leader;

    /**
     * 所属岗位
     */
    @ExcelProperty(value = "所属岗位")
    private String position;

    /**
     * 制卡时间
     */
    @ExcelProperty(value = "制卡时间")
    private Date emergencyDate;

    /**
     * 事故风险
     */
    @ExcelProperty(value = "事故风险")
    private String accidentRisk;

    /**
     * 发生场所
     */
    @ExcelProperty(value = "发生场所")
    private String place;

    /**
     * 应急卡附件
     */
    private String file;

    /**
     * 工艺说明
     */
    @ExcelProperty(value = "工艺说明")
    private String processDesc;

    /**
     * 事故特征
     */
    @ExcelProperty(value = "事故特征")
    private String accidentFeature;

    /**
     * 危害描述
     */
    @ExcelProperty(value = "危害描述")
    private String hazardDesc;

    /**
     * 步骤说明
     */
    @ExcelProperty(value = "步骤说明")
    private String stepInstructions;

    /**
     * 处置措施
     */
    @ExcelProperty(value = "处置措施")
    private String disposalMeasures;

    /**
     * 注意事项
     */
    @ExcelProperty(value = "注意事项")
    private String precautions;

    /**
     * 内部应急电话
     */
    @ExcelProperty(value = "内部应急电话")
    private String inEmergencyPhone;

    /**
     * 外部应急电话
     */
    @ExcelProperty(value = "外部应急电话")
    private String outEmergencyPhone;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
    private String deptName;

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
