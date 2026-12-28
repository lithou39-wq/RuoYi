package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePublicPipeframe 同步DTO
 */
@Data
public class BasePublicPipeframeSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 所属管廊
     */
    @NotNull(message = "所属管廊不能为空")
    private Long pipeId;

    /**
     * 管架编号
     */
    @NotBlank(message = "管架编号不能为空")
    private String pipeframeCode;

    /**
     * 管架名称
     */
    @NotBlank(message = "管架名称不能为空")
    private String pipeframeName;

    /**
     * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
     */
    @NotNull(message = "管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他不能为空")
    private Long pipeframeType;

    /**
     * 投用日期
     */
    @NotNull(message = "投用日期不能为空")
    private Date pipeframeUdate;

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
