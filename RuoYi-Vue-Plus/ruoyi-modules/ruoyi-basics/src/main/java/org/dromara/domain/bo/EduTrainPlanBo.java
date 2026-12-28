package org.dromara.domain.bo;

import org.dromara.domain.EduTrainPlan;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 安全教育培训业务对象 edu_train_plan
 *
 * @author Lion Li
 * @date 2026-04-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EduTrainPlan.class, reverseConvertGenerate = false)
public class EduTrainPlanBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 培训名称
     */
    @NotBlank(message = "培训名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainName;

    /**
     * 培训类型 1=入司培训 2=转岗培训 3=复岗培训 4=日常培训 5=新工艺培训 6=新技术培训 7=新设 备培训
     */
    @NotNull(message = "培训类型 1=入司培训 2=转岗培训 3=复岗培 训 4=日常培训 5=新工艺培训 6=新技术 培训 7=新设备培训不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainType;

    /**
     * 培训方式 1=脱产 2=业余
     */
    @NotNull(message = "培训方式 1=脱产 2=业余不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainWay;

    /**
     * 培训途径 1=线上 2=线下
     */
    @NotNull(message = "培训途径 1=线上 2=线下不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainApproach;

    /**
     * 培训学时
     */
    @NotNull(message = "培训学时不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainStudyHour;

    /**
     * 培训开始日期
     */
    @NotNull(message = "培训开始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date trainDateStart;

    /**
     * 培训结束日期
     */
    @NotNull(message = "培训结束日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date trainDateEnd;

    /**
     * 培训级别 1=厂级 2=车间工段 3=班组
     */
    @NotNull(message = "培训级别 1=厂级 2=车间工段 3=班组不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainLevel;

    /**
     * 培训组织单位
     */
    @NotBlank(message = "培训组织单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainOrgnizeDepart;

    /**
     * 培训地点
     */
    @NotBlank(message = "培训地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trainLocate;

    /**
     * 参加人数
     */
    @NotNull(message = "参加人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long participantNum;

    /**
     * 培训合格人数
     */
    @NotNull(message = "培训合格人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long qualifyTrainNum;

    /**
     * 培训不合格人数
     */
    @NotNull(message = "培训不合格人数不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "考核人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assessor;

    /**
     * 考核日期
     */
    @NotNull(message = "考核日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date exameDate;



    /**
     * 租户编号
     */
    private String tenantId;
}
