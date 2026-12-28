package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 专项检查记录 同步DTO
 */
@Data
public class PrevGovCheckRecordSyncDto {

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
     * 危险源编码
     */
    @NotBlank(message = "危险源编码不能为空")
    private String hazardCode;

    /**
     * 检查任务ID[省厅下发]
     */
    @NotBlank(message = "检查任务ID[省厅下发]不能为空")
    private String govTaskId;

    /**
     * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
     */
    @NotNull(message = "检查类型不能为空")
    private Long checkType;

    /**
     * 检查任务名称
     */
    @NotBlank(message = "检查任务名称不能为空")
    private String govTaskName;

    /**
     * 检查日期
     */
    @NotNull(message = "检查日期不能为空")
    private Date checkDate;

    /**
     * 是否停产整顿0=正常1=停产整顿
     */
    @NotNull(message = "是否停产整顿不能为空")
    private Long resultStatus;

    /**
     * 部门ID
     */
    private Long deptId;

}
