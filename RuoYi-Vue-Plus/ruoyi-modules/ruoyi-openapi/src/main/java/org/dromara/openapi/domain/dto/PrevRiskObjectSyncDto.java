package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 风险分析对象 同步DTO
 */
@Data
public class PrevRiskObjectSyncDto {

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
     * 风险分析对象名称
     */
    @NotBlank(message = "风险分析对象名称不能为空")
    private String riskObjectName;

    /**
     * 是否重大危险源
     */
    @NotNull(message = "是否重大危险源不能为空")
    private Long isDanger;

    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 责任人
     */
    @NotNull(message = "责任人不能为空")
    private Long hazardLiablePerson;

    /**
     * 危险源责任部门
     */
    @NotNull(message = "危险源责任部门不能为空")
    private Long hazardDept;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @NotNull(message = "风险等级不能为空")
    private Long riskLevel;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
