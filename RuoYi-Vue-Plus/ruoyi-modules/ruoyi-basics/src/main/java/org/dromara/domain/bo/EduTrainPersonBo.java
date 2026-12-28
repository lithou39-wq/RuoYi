package org.dromara.domain.bo;

import org.dromara.domain.EduTrainPerson;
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
 * 安全培训人员考试记录业务对象 edu_train_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EduTrainPerson.class, reverseConvertGenerate = false)
public class EduTrainPersonBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 培训计划id
     */
    @NotNull(message = "培训计划id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trainId;

    /**
     * 培训人员
     */
    @NotBlank(message = "培训人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 培训考试时间
     */
    @NotNull(message = "培训考试时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date examDate;

    /**
     * 考核结果1=优秀2=良好3=合格4=不合格
     */
    @NotNull(message = "考核结果1=优秀2=良好3=合格4=不合格不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 租户编号
     */
    private String tenantId;
}
