package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位安全教育培训记录 同步DTO
 */
@Data
public class ThirdUnitsSafetyTrainingSyncDto {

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
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空")
    private Long thirdUnitId;

    /**
     * 第三方人员
     */
    @NotNull(message = "第三方人员不能为空")
    private Long thirdPersonId;

    /**
     * 培训类型：1=入场培训2=车间培训3=班组培训
     */
    @NotNull(message = "培训类型不能为空")
    private Long trainType;

    /**
     * 培训名称
     */
    @NotBlank(message = "培训名称不能为空")
    private String trainName;

    /**
     * 培训内容
     */
    private String trainContent;

    /**
     * 培训时间
     */
    @NotNull(message = "培训时间不能为空")
    private Date trainTimed;

    /**
     * 培训成绩
     */
    @NotNull(message = "培训成绩不能为空")
    private Long trainScore;

    /**
     * 是否合格：1=是0=否
     */
    @NotNull(message = "是否合格不能为空")
    private Long whetherValid;

    /**
     * 部门ID
     */
    private Long deptId;

}
