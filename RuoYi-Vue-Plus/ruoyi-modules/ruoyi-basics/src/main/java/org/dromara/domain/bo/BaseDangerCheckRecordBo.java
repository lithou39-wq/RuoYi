package org.dromara.domain.bo;

import org.dromara.domain.BaseDangerCheckRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 重大危险源抽查记录业务对象 base_danger_check_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDangerCheckRecord.class, reverseConvertGenerate = false)
public class BaseDangerCheckRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 企业名称
     */
    @NotBlank(message = "企业名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enterpriseName;

    /**
     * 抽查日期
     */
    @NotNull(message = "抽查日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date spotCheckDate;

    /**
     * 检查人
     */
    @NotBlank(message = "检查人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inspector;

    /**
     * 是否发现隐患：1=是0=否
     */
    @NotNull(message = "是否发现隐患：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hasHazards;

    /**
     * 隐患排查ID[多选]
     */
    private String dangerInvestigationIds;

    /**
     * 监测指标是否全部在线：1=是0=否
     */
    @NotNull(message = "监测指标是否全部在线：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long metricsOnline;

    /**
     * 视频监控是否全部在线：1=是0=否
     */
    @NotNull(message = "视频监控是否全部在线：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long videoOnline;

    /**
     * 值班值守人员是否在岗：1=是0=否
     */
    @NotNull(message = "值班值守人员是否在岗：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dutyPersonnel;

    /**
     * 安全承诺是否按时提交：1=是0=否
     */
    @NotNull(message = "安全承诺是否按时提交：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long safetyCommitment;

    /**
     * 包保责任是否全部落实：1=是0=否
     */
    @NotNull(message = "包保责任是否全部落实：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
