package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 三录入-检查项信息 同步DTO
 */
@Data
public class ThreeInputTaskCheckItemSyncDto {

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
     * 省厅下发专项检测项ID
     */
    private String govCheckId;

    /**
     * 任务ID
     */
    @NotNull(message = "任务ID不能为空")
    private Long taskId;

    /**
     * 检查序号,与专项检查细则一致
     */
    @NotBlank(message = "检查序号,与专项检查细则一致不能为空")
    private String checkName;

    /**
     * 检查内容
     */
    @NotBlank(message = "检查内容不能为空")
    private String checkContent;

    /**
     * 检查方式
     */
    @NotBlank(message = "检查方式不能为空")
    private String checkWay;

    /**
     * 检查依据
     */
    @NotBlank(message = "检查依据不能为空")
    private String checkBasis;

    /**
     * 适用场所
     */
    @NotBlank(message = "适用场所不能为空")
    private String applicablePlace;

    /**
     * 部门ID
     */
    private Long deptId;

}
