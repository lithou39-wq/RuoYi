package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 专项检查记录对象 prev_gov_check_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_gov_check_record")
public class PrevGovCheckRecord extends TenantEntity {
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
     * 危险源编码
     */
    private String hazardCode;

    /**
     * 检查任务ID[省厅下发]
     */
    private String govTaskId;

    /**
     * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
     */
    private Long checkType;

    /**
     * 检查任务名称
     */
    private String govTaskName;

    /**
     * 检查日期
     */
    private Date checkDate;

    /**
     * 是否停产整顿0=正常1=停产整顿
     */
    private Long resultStatus;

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
