package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 重大危险源抽查记录对象 base_danger_check_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_danger_check_record")
public class BaseDangerCheckRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 企业名称
     */
    private String enterpriseName;

    /**
     * 抽查日期
     */
    private Date spotCheckDate;

    /**
     * 检查人
     */
    private String inspector;

    /**
     * 是否发现隐患：1=是0=否
     */
    private Long hasHazards;

    /**
     * 隐患排查ID[多选]
     */
    private String dangerInvestigationIds;

    /**
     * 监测指标是否全部在线：1=是0=否
     */
    private Long metricsOnline;

    /**
     * 视频监控是否全部在线：1=是0=否
     */
    private Long videoOnline;

    /**
     * 值班值守人员是否在岗：1=是0=否
     */
    private Long dutyPersonnel;

    /**
     * 安全承诺是否按时提交：1=是0=否
     */
    private Long safetyCommitment;

    /**
     * 包保责任是否全部落实：1=是0=否
     */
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

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
