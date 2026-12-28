package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePublicPipe 同步DTO
 */
@Data
public class BasePublicPipeSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 管理单位
     */
    @NotBlank(message = "管理单位不能为空")
    private String manageOrgName;

    /**
     * 管廊编号
     */
    @NotBlank(message = "管廊编号不能为空")
    private String pipeCode;

    /**
     * 管廊名称
     */
    @NotBlank(message = "管廊名称不能为空")
    private String pipeName;

    /**
     * 管廊负责人
     */
    private String leader;

    /**
     * 负责人电话
     */
    private String leaderTel;

    /**
     * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
     */
    @NotNull(message = "管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他不能为空")
    private Long pipeType;

    /**
     * 空间位置：0=地上;1=地下;2=半地下
     */
    @NotNull(message = "空间位置：0=地上;1=地下;2=半地下不能为空")
    private Long pipeSpaceaddress;

    /**
     * 管廊层数
     */
    @NotNull(message = "管廊层数不能为空")
    private Long pipePcs;

    /**
     * 管廊宽度（m）
     */
    @NotNull(message = "管廊宽度（m）不能为空")
    private BigDecimal pipeWidth;

    /**
     * 管廊长度（m）
     */
    @NotNull(message = "管廊长度（m）不能为空")
    private BigDecimal pipeLength;

    /**
     * 管控距离（m）
     */
    @NotNull(message = "管控距离（m）不能为空")
    private BigDecimal pipeDistance;

    /**
     * 建设单位
     */
    @NotBlank(message = "建设单位不能为空")
    private String pipeJunit;

    /**
     * 投用日期
     */
    @NotNull(message = "投用日期不能为空")
    private Date pipeUdate;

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

    /**
     * 坐标线
     */
    @NotBlank(message = "坐标线不能为空")
    private String geo;

}
