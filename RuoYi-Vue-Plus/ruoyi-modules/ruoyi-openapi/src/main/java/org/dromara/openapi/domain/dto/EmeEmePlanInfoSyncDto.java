package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 应急预案管理 同步DTO
 */
@Data
public class EmeEmePlanInfoSyncDto {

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
     * 预案编码
     */
    @NotBlank(message = "预案编码不能为空")
    private String planCode;

    /**
     * 预案名称
     */
    @NotBlank(message = "预案名称不能为空")
    private String planName;

    /**
     * 行政区划
     */
    @NotBlank(message = "行政区划不能为空")
    private String areaCode;

    /**
     * 编制单位
     */
    @NotBlank(message = "编制单位不能为空")
    private String preparationOrg;

    /**
     * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
     */
    @NotNull(message = "预案类别不能为空")
    private Long planType;

    /**
     * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
     */
    @NotNull(message = "预案等级不能为空")
    private Long planLevel;

    /**
     * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    @NotNull(message = "响应等级不能为空")
    private Long responseLevel;

    /**
     * 事故类型[多选]
     */
    @NotBlank(message = "事故类型不能为空")
    private String accidentType;

    /**
     * 风险是否告知周边单位：1=是;0=否
     */
    @NotNull(message = "风险是否告知周边单位不能为空")
    private Long riskHasToldYesOrNo;

    /**
     * 风险告知周边的其他单位资料附件
     */
    private String riskHasToldMaterial;

    /**
     * 备注
     */
    private String remark;

    /**
     * 预案评审人签字
     */
    @NotBlank(message = "预案评审人签字不能为空")
    private String planReviewerSign;

    /**
     * 预案评审日期
     */
    @NotNull(message = "预案评审日期不能为空")
    private Date planReviewDate;

    /**
     * 预案评审意见
     */
    @NotBlank(message = "预案评审意见不能为空")
    private String planReviewComments;

    /**
     * 初次发布日期
     */
    private Date publishedFirstTimeDate;

    /**
     * 初次备案日期
     */
    private Date recordFirstTimeDate;

    /**
     * 备案部门
     */
    @NotBlank(message = "备案部门不能为空")
    private String recordDepart;

    /**
     * 备案部门性质1=应急;2=交通运输;99=其他
     */
    @NotNull(message = "备案部门性质不能为空")
    private Long recordDepartNature;

    /**
     * 预案备案登记资料附件
     */
    @NotBlank(message = "预案备案登记资料附件不能为空")
    private String planToRecordMaterial;

    /**
     * 最近发布日期
     */
    @NotNull(message = "最近发布日期不能为空")
    private Date publishedRecentlyDate;

    /**
     * 最近定期评估日期
     */
    @NotNull(message = "最近定期评估日期不能为空")
    private Date reviewedRecentlyDate;

    /**
     * 最近备案日期
     */
    @NotNull(message = "最近备案日期不能为空")
    private Date recordedRecentlyDate;

    /**
     * 定期评估周期【月】
     */
    @NotNull(message = "定期评估周期不能为空")
    private Long reviewedRecentlyCycle;

    /**
     * 预案评估状态1=有效期;2=超期
     */
    @NotNull(message = "预案评估状态不能为空")
    private Long planReviewedState;

    /**
     * 评估意见1=需要修订;2=不需要修订
     */
    @NotNull(message = "评估意见不能为空")
    private Long planReviewedComments;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
