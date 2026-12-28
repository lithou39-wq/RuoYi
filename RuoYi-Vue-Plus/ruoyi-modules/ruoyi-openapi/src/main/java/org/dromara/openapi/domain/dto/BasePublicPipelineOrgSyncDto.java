package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePublicPipelineOrg 同步DTO
 */
@Data
public class BasePublicPipelineOrgSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 所属管线
     */
    @NotNull(message = "所属管线不能为空")
    private Long pipelineId;

    /**
     * 管线使用单位编号
     */
    @NotBlank(message = "管线使用单位编号不能为空")
    private String useCode;

    /**
     * 所属单位编号
     */
    @NotBlank(message = "所属单位编号不能为空")
    private String companyCode;

    /**
     * 所属单位
     */
    @NotBlank(message = "所属单位不能为空")
    private String companyName;

    /**
     * 使用类型1=生产2=耗能3=其他
     */
    @NotBlank(message = "使用类型1=生产2=耗能3=其他不能为空")
    private String useType;

}
