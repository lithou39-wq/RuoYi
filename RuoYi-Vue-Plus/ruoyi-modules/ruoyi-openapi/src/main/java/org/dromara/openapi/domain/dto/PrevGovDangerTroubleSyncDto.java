package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 专项检查隐患信息 同步DTO
 */
@Data
public class PrevGovDangerTroubleSyncDto {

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
     * 隐患id
     */
    @NotNull(message = "隐患id不能为空")
    private Long troubleId;

    /**
     * 隐患名称
     */
    @NotBlank(message = "隐患名称不能为空")
    private String troubleName;

    /**
     * 专项检查任务ID
     */
    @NotBlank(message = "专项检查任务ID不能为空")
    private String govTaskId;

    /**
     * 专项检查任务
     */
    @NotBlank(message = "专项检查任务不能为空")
    private String govTaskName;

    /**
     * 专项检查项ID
     */
    @NotBlank(message = "专项检查项ID不能为空")
    private String govCheckItemId;

    /**
     * 专项检查项
     */
    @NotBlank(message = "专项检查项不能为空")
    private String govCheckItemName;

    /**
     * 检查项评分细ID
     */
    @NotBlank(message = "检查项评分细ID不能为空")
    private String govCheckScoreId;

    /**
     * 专项检查项评分细
     */
    @NotBlank(message = "专项检查项评分细不能为空")
    private String govCheckScore;

    /**
     * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
     */
    @NotNull(message = "检查类型不能为空")
    private Long checkType;

    /**
     * 检查时间
     */
    @NotNull(message = "检查时间不能为空")
    private Date checkDate;

    /**
     * 罚款金额，单位:元
     */
    private Long checkPay;

    /**
     * 危害类型1 = 事故隐患；2 = 火灾隐患
     */
    private String harmType;

    /**
     * 部门ID
     */
    private Long deptId;

}
