package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 三录入-检查项评分细则信息 同步DTO
 */
@Data
public class ThreeInputTaskCheckScoreSyncDto {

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
     * 省厅下发专项检查项细分ID
     */
    private String scoreId;

    /**
     * 任务ID
     */
    @NotNull(message = "任务ID不能为空")
    private Long taskId;

    /**
     * 排查项ID
     */
    @NotNull(message = "排查项ID不能为空")
    private Long checkItemId;

    /**
     * 是否为否决项1=是0=否
     */
    @NotNull(message = "是否为否决项不能为空")
    private Long isReject;

    /**
     * 扣分分值
     */
    @NotNull(message = "扣分分值不能为空")
    private Long deductPoint;

    /**
     * 扣分说明
     */
    @NotBlank(message = "扣分说明不能为空")
    private String deductiIlustrate;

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
