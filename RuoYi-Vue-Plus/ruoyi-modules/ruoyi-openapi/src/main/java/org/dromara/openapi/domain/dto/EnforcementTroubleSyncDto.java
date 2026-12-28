package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 执法检查隐患 同步DTO
 */
@Data
public class EnforcementTroubleSyncDto {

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
     * 关联执法检查计划编号
     */
    @NotNull(message = "关联执法检查计划编号不能为空")
    private Long enforcementId;

    /**
     * 隐患等级0=一般隐患1=重大隐患
     */
    @NotNull(message = "隐患等级不能为空")
    private Long troubleLevel;

    /**
     * 隐患状态0=未整改1=整改中2=已整改
     */
    @NotNull(message = "隐患状态不能为空")
    private Long troubleStatus;

    /**
     * 隐患类型0=事故隐患;1=火灾隐患
     */
    @NotNull(message = "隐患类型不能为空")
    private Long troubleType;

    /**
     * 隐患描述
     */
    private String troubleContent;

    /**
     * 检查日期
     */
    @NotNull(message = "检查日期不能为空")
    private Date checkDate;

    /**
     * 整改时间
     */
    private Date dealTime;

    /**
     * 整改措施
     */
    private String dealContent;

    /**
     * 罚款金额
     */
    private BigDecimal pay;

    /**
     * 部门ID
     */
    private Long deptId;

}
