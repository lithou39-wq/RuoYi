package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位项目进度 同步DTO
 */
@Data
public class ThirdUnitsProjectScheduleSyncDto {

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
     * 第三方单位项目
     */
    @NotNull(message = "第三方单位项目不能为空")
    private Long thirdUnitProjectId;

    /**
     * 项目时间
     */
    @NotNull(message = "项目时间不能为空")
    private Date projectDate;

    /**
     * 进展内容
     */
    @NotBlank(message = "进展内容不能为空")
    private String processContent;

    /**
     * 备注
     */
    private String remark;

    /**
     * 部门ID
     */
    private Long deptId;

}
