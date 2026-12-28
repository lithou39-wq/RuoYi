package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePublicPipeline 同步DTO
 */
@Data
public class BasePublicPipelineSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 所属管廊
     */
    @NotNull(message = "所属管廊不能为空")
    private Long pipeId;

    /**
     * 管线编号
     */
    @NotBlank(message = "管线编号不能为空")
    private String pipelineCode;

    /**
     * 管线名称
     */
    @NotBlank(message = "管线名称不能为空")
    private String pipelineName;

    /**
     * 所在层数
     */
    @NotNull(message = "所在层数不能为空")
    private Long pipelineCs;

    /**
     * 管位
     */
    @NotBlank(message = "管位不能为空")
    private String pipelinePosition;

    /**
     * 涉及危化品【知识库】
     */
    @NotBlank(message = "涉及危化品【知识库】不能为空")
    private String sdsIds;

    /**
     * 介质名称
     */
    @NotBlank(message = "介质名称不能为空")
    private String pipelineMedianame;

    /**
     * 状态1=启用;0=停用
     */
    @NotNull(message = "状态1=启用;0=停用不能为空")
    private Long pipeState;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空")
    private String pipeRemarks;

    /**
     * 资料附件
     */
    @NotBlank(message = "资料附件不能为空")
    private String pipeInfomation;

}
