package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDutyRecord 同步DTO
 */
@Data
public class BaseDutyRecordSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 值班记录ID
     */
    @NotNull(message = "值班记录ID不能为空")
    private Long dutyId;

    /**
     * 在岗状态1=计划值班2=已下班3=请假
     */
    @NotNull(message = "在岗状态1=计划值班2=已下班3=请假不能为空")
    private Long workerStatus;

    /**
     * 值班记录
     */
    @NotBlank(message = "值班记录不能为空")
    private String workRecord;

    /**
     * 交接内容
     */
    private String handoverContent;

    /**
     * 注意事项
     */
    @NotBlank(message = "注意事项不能为空")
    private String precautions;

    /**
     * 领导指示
     */
    private String leaderInstructions;

    /**
     * 重要事项
     */
    private String importantItems;

    /**
     * 工作内容
     */
    private String workContent;

    /**
     * 值班附件
     */
    private String dutyAttachment;

    /**
     * 部门id
     */
    private Long deptId;

}
