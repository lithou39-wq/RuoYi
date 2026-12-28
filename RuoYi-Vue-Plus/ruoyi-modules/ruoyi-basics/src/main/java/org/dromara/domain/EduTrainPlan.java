package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 安全教育培训对象 edu_train_plan
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("edu_train_plan")
public class EduTrainPlan extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 培训名称
     */
    private String trainName;

    /**
     * 培训类型1=入司培训2=转岗培训3=复岗培训4=日常培训5=新工艺培训6=新技术培训7=新设 备培训
     */
    private Long trainType;

    /**
     * 培训方式1=脱产2=业余
     */
    private Long trainWay;

    /**
     * 培训途径1=线上2=线下
     */
    private Long trainApproach;

    /**
     * 培训学时
     */
    private Long trainStudyHour;

    /**
     * 培训开始日期
     */
    private Date trainDateStart;

    /**
     * 培训结束日期
     */
    private Date trainDateEnd;

    /**
     * 培训级别1=厂级2=车间工段3=班组
     */
    private Long trainLevel;

    /**
     * 培训组织单位
     */
    private String trainOrgnizeDepart;

    /**
     * 培训地点
     */
    private String trainLocate;

    /**
     * 参加人数
     */
    private Long participantNum;

    /**
     * 培训合格人数
     */
    private Long qualifyTrainNum;

    /**
     * 培训不合格人数
     */
    private Long unqualifyTrainNum;

    /**
     * 培训资料附
     */
    private String trainMaterialDocument;

    /**
     * 考核结果1=优秀2=良好3=合格4=不合格
     */
    private Long exameResult;

    /**
     * 考核人
     */
    private String assessor;

    /**
     * 考核日期
     */
    private Date exameDate;

    /**
     * 部门id
     */
    private Long deptId;


}
