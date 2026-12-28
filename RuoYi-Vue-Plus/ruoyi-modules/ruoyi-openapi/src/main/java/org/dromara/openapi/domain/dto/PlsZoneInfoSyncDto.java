package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 区域边界信息 同步DTO
 */
@Data
public class PlsZoneInfoSyncDto {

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
     * 区域名称
     */
    @NotBlank(message = "区域名称不能为空")
    private String zoneName;

    /**
     * 区域类型0=临时区域1=固定区域
     */
    @NotNull(message = "区域类型不能为空")
    private Long zoneType;

    /**
     * 区域负责人
     */
    private String leader;

    /**
     * 区域负责人电话
     */
    private String leaderTel;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
