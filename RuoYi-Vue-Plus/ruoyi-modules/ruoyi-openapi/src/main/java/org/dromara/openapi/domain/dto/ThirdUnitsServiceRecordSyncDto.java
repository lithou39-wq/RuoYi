package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位服务记录登记 同步DTO
 */
@Data
public class ThirdUnitsServiceRecordSyncDto {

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
     * 第三方项目
     */
    @NotNull(message = "第三方项目不能为空")
    private Long thirdUnitProjectId;

    /**
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空")
    private Long thirdUnitId;

    /**
     * 服务名称
     */
    @NotBlank(message = "服务名称不能为空")
    private String serviceName;

    /**
     * 服务内容
     */
    @NotBlank(message = "服务内容不能为空")
    private String serviceContent;

    /**
     * 服务开始时间
     */
    @NotNull(message = "服务开始时间不能为空")
    private Date serviceStartDate;

    /**
     * 服务结束时间
     */
    private Date serviceEndDate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 服务附件
     */
    private String attachment;

    /**
     * 部门ID
     */
    private Long deptId;

}
