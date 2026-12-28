package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 黑名单管理 同步DTO
 */
@Data
public class ThirdUnitsBlacklistSyncDto {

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
     * 第三方单位id
     */
    @NotNull(message = "第三方单位id不能为空")
    private Long thirdUnitId;

    /**
     * 第三方单位编码
     */
    @NotBlank(message = "第三方单位编码不能为空")
    private String thirdUnitCode;

    /**
     * 拉黑原因
     */
    @NotBlank(message = "拉黑原因不能为空")
    private String blackCause;

    /**
     * 黑名单开始日期
     */
    @NotNull(message = "黑名单开始日期不能为空")
    private Date blackListStart;

    /**
     * 黑名单结束日期
     */
    @NotNull(message = "黑名单结束日期不能为空")
    private Date blackListEnd;

    /**
     * 黑名单状态：1=正常2=已拉黑
     */
    private Long blackStatus;

    /**
     * 到期恢复
     */
    private String expirationRecovery;

    /**
     * 部门ID
     */
    private Long deptId;

}
