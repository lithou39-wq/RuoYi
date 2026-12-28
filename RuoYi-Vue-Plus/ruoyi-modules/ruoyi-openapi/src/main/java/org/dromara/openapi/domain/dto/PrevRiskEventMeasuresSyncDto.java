package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 风险管控措施数据 同步DTO
 */
@Data
public class PrevRiskEventMeasuresSyncDto {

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
     * 风险事件 ID
     */
    @NotNull(message = "风险事件ID不能为空")
    private Long riskEventId;

    /**
     * 管控方式：1 = 自动化监控；2 = 隐患排查;
     */
    @NotNull(message = "管控方式不能为空")
    private Long dataSrc;

    /**
     * 管控措施描述
     */
    @NotBlank(message = "管控措施描述不能为空")
    private String riskMeasureDesc;

    /**
     * 隐患排查内容
     */
    @NotBlank(message = "隐患排查内容不能为空")
    private String troubleshootContent;

    /**
     * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
     */
    @NotNull(message = "管控措施分类1不能为空")
    private Long classify1;

    /**
     * 管控措施分类 2：1-1 = 工艺控制...等
     */
    @NotBlank(message = "管控措施分类2不能为空")
    private String classify2;

    /**
     * 管控措施分类 3
     */
    private String classify3;

    /**
     * 部门ID
     */
    private Long deptId;

}
