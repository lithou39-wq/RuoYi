package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 应急卡 同步DTO
 */
@Data
public class PrevEmergencyCardSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空")
    private Long riskObjectId;

    /**
     * 应急卡名称
     */
    @NotBlank(message = "应急卡名称不能为空")
    private String emergencyName;

    /**
     * 应急卡编号
     */
    @NotBlank(message = "应急卡编号不能为空")
    private String emergencyCode;

    /**
     * 制卡人
     */
    @NotBlank(message = "制卡人不能为空")
    private String emergencyer;

    /**
     * 主要责任人
     */
    @NotBlank(message = "主要责任人不能为空")
    private String leader;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空")
    private String position;

    /**
     * 制卡时间
     */
    @NotNull(message = "制卡时间不能为空")
    private Date emergencyDate;

    /**
     * 事故风险
     */
    @NotBlank(message = "事故风险不能为空")
    private String accidentRisk;

    /**
     * 发生场所
     */
    @NotBlank(message = "发生场所不能为空")
    private String place;

    /**
     * 应急卡附件
     */
    @NotBlank(message = "应急卡附件不能为空")
    private String file;

    /**
     * 工艺说明
     */
    private String processDesc;

    /**
     * 事故特征
     */
    private String accidentFeature;

    /**
     * 危害描述
     */
    @NotBlank(message = "危害描述不能为空")
    private String hazardDesc;

    /**
     * 步骤说明
     */
    private String stepInstructions;

    /**
     * 处置措施
     */
    @NotBlank(message = "处置措施不能为空")
    private String disposalMeasures;

    /**
     * 注意事项
     */
    private String precautions;

    /**
     * 内部应急电话
     */
    @NotBlank(message = "内部应急电话不能为空")
    private String inEmergencyPhone;

    /**
     * 外部应急电话
     */
    @NotBlank(message = "外部应急电话不能为空")
    private String outEmergencyPhone;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
