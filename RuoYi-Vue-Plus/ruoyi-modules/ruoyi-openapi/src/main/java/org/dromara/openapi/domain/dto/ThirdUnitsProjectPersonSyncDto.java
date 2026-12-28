package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 第三方单位项目人员 同步DTO
 */
@Data
public class ThirdUnitsProjectPersonSyncDto {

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
     * 第三方单位项目
     */
    @NotNull(message = "第三方单位项目不能为空")
    private Long thirdUnitProjectId;

    /**
     * 第三方单位人员
     */
    @NotNull(message = "第三方单位人员不能为空")
    private Long thirdUnitPersonId;

    /**
     * 部门ID
     */
    private Long deptId;

}
