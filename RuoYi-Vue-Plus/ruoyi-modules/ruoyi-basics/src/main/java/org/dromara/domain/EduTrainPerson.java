package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 安全培训人员考试记录对象 edu_train_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("edu_train_person")
public class EduTrainPerson extends TenantEntity {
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
     * 培训计划id
     */
    private Long trainId;

    /**
     * 培训人员
     */
    private String personName;

    /**
     * 培训考试时间
     */
    private Date examDate;

    /**
     * 考核结果1=优秀2=良好3=合格4=不合格
     */
    private Long exameResult;

    /**
     * 考试总分
     */
    private Long totalScore;

    /**
     * 及格分数
     */
    private Long passScore;

    /**
     * 考试得分
     */
    private Long exameScore;

    /**
     * 部门id
     */
    private Long deptId;


}
