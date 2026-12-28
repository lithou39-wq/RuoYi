package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 风险分布图 同步DTO
 */
@Data
public class PrevRiskDistributionMapSyncDto {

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
     * 风险分布图名称
     */
    @NotBlank(message = "风险分布图名称不能为空")
    private String distributionMapName;

    /**
     * 风险分布图图片
     */
    @NotBlank(message = "风险分布图图片不能为空")
    private String distributionMapPic;

    /**
     * 部门ID
     */
    private Long deptId;

}
