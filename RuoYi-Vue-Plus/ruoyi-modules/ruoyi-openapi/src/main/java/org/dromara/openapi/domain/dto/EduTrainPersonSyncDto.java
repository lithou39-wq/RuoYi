package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 安全培训人员考试记录同步DTO
 */
@Data
public class EduTrainPersonSyncDto {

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
     * 培训计划id
     */
    @NotNull(message = "培训计划id不能为空")
    private Long trainId;

    /**
     * 培训人员
     */
    @NotBlank(message = "培训人员不能为空")
    private String personName;

    /**
     * 培训考试时间
     */
    @NotNull(message = "培训考试时间不能为空")
    private Date examDate;

    /**
     * 考核结果1=优秀2=良好3=合格4=不合格
     */
    @NotNull(message = "考核结果1=优秀2=良好3=合格4=不合格不能为空")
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

}
