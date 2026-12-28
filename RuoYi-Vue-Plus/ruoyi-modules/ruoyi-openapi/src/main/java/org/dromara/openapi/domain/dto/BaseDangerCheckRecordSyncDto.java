package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDangerCheckRecord 同步DTO
 */
@Data
public class BaseDangerCheckRecordSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 企业名称
     */
    @NotBlank(message = "企业名称不能为空")
    private String enterpriseName;

    /**
     * 抽查日期
     */
    @NotNull(message = "抽查日期不能为空")
    private Date spotCheckDate;

    /**
     * 检查人
     */
    @NotBlank(message = "检查人不能为空")
    private String inspector;

    /**
     * 是否发现隐患：1=是0=否
     */
    @NotNull(message = "是否发现隐患：1=是0=否不能为空")
    private Long hasHazards;

    /**
     * 隐患排查ID[多选]
     */
    private String dangerInvestigationIds;

    /**
     * 监测指标是否全部在线：1=是0=否
     */
    @NotNull(message = "监测指标是否全部在线：1=是0=否不能为空")
    private Long metricsOnline;

    /**
     * 视频监控是否全部在线：1=是0=否
     */
    @NotNull(message = "视频监控是否全部在线：1=是0=否不能为空")
    private Long videoOnline;

    /**
     * 值班值守人员是否在岗：1=是0=否
     */
    @NotNull(message = "值班值守人员是否在岗：1=是0=否不能为空")
    private Long dutyPersonnel;

    /**
     * 安全承诺是否按时提交：1=是0=否
     */
    @NotNull(message = "安全承诺是否按时提交：1=是0=否不能为空")
    private Long safetyCommitment;

    /**
     * 包保责任是否全部落实：1=是0=否
     */
    @NotNull(message = "包保责任是否全部落实：1=是0=否不能为空")
    private Long contractedResponsibility;

    /**
     * 备注
     */
    private String remark;

    /**
     * 附件【5个】
     */
    private String attachment;

    /**
     * 部门id
     */
    private Long deptId;

}
