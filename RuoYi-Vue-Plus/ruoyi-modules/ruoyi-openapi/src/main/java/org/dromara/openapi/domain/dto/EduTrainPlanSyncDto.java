package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Date;

/**
 * 安全教育培训同步DTO
 */
@Data
public class EduTrainPlanSyncDto {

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
     * 培训名称
     */
    @NotBlank(message = "培训名称不能为空")
    private String trainName;

    /**
     * 培训类型 1=入司培训 2=转岗培训 3=复岗培训 4=日常培训 5=新工艺培训 6=新技术培训 7=新设备培训
     */
    @NotNull(message = "培训类型不能为空")
    private Long trainType;

    /**
     * 培训方式 1=脱产 2=业余
     */
    @NotNull(message = "培训方式 1=脱产 2=业余不能为空")
    private Long trainWay;

    /**
     * 培训途径 1=线上 2=线下
     */
    @NotNull(message = "培训途径 1=线上 2=线下不能为空")
    private Long trainApproach;

    /**
     * 培训学时
     */
    @NotNull(message = "培训学时不能为空")
    private Long trainStudyHour;

    /**
     * 培训开始日期
     */
    @NotNull(message = "培训开始日期不能为空")
    private Date trainDateStart;

    /**
     * 培训结束日期
     */
    @NotNull(message = "培训结束日期不能为空")
    private Date trainDateEnd;

    /**
     * 培训级别 1=厂级 2=车间工段 3=班组
     */
    @NotNull(message = "培训级别 1=厂级 2=车间工段 3=班组不能为空")
    private Long trainLevel;

    /**
     * 培训组织单位
     */
    @NotBlank(message = "培训组织单位不能为空")
    private String trainOrgnizeDepart;

    /**
     * 培训地点
     */
    @NotBlank(message = "培训地点不能为空")
    private String trainLocate;

    /**
     * 参加人数
     */
    @NotNull(message = "参加人数不能为空")
    private Long participantNum;

    /**
     * 培训合格人数
     */
    @NotNull(message = "培训合格人数不能为空")
    private Long qualifyTrainNum;

    /**
     * 培训不合格人数
     */
    @NotNull(message = "培训不合格人数不能为空")
    private Long unqualifyTrainNum;

    /**
     * 培训资料附
     */
    private String trainMaterialDocument;

    /**
     * 考核结果 1=优秀 2=良好 3=合格 4=不合格
     */
    private Long exameResult;

    /**
     * 考核人
     */
    @NotBlank(message = "考核人不能为空")
    private String assessor;

    /**
     * 考核日期
     */
    @NotNull(message = "考核日期不能为空")
    private Date exameDate;

}
