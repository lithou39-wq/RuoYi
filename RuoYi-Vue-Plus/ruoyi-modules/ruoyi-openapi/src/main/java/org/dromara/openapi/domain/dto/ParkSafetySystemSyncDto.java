package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 园区安全管理体系 同步DTO
 */
@Data
public class ParkSafetySystemSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 小组名称
     */
    @NotBlank(message = "小组名称不能为空")
    private String groupName;

    /**
     * 层级：1=政府；2=企业
     */
    @NotNull(message = "层级：1=政府；2=企业不能为空")
    private Long level;

    /**
     * 编号
     */
    private Long serialNumber;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 附件【5个,pdf】
     */
    private String attachment;

    /**
     * 部门ID
     */
    private Long deptId;

}
