package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公共管廊巡检记录对象 base_public_pipe_inspection
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipe_inspection")
public class BasePublicPipeInspection extends TenantEntity {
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
     * 巡检管廊ID
     */
    private Long pipeId;

    /**
     * 巡检开始时间
     */
    private Date inspectionStartTime;

    /**
     * 巡检结束时间
     */
    private Date inspectionEndTime;

    /**
     * 巡检人
     */
    private String inspectionPerson;

    /**
     * 巡检单位
     */
    private String inspectionOrg;

    /**
     * 巡检结果
     */
    private String inspectionResult;

    /**
     * 巡检记录附件
     */
    private String inspectionRecord;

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
