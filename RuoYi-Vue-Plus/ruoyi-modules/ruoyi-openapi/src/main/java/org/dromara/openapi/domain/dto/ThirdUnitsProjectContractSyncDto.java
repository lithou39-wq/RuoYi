package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位项目合同 同步DTO
 */
@Data
public class ThirdUnitsProjectContractSyncDto {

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
     * 合同名称
     */
    @NotBlank(message = "合同名称不能为空")
    private String contractName;

    /**
     * 合同时间
     */
    @NotNull(message = "合同时间不能为空")
    private Date sginDate;

    /**
     * 合同附件
     */
    @NotBlank(message = "合同附件不能为空")
    private String contractFile;

    /**
     * 部门ID
     */
    private Long deptId;

}
