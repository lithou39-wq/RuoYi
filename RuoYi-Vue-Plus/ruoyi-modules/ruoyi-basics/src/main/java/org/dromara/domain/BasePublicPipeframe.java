package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公共管架基础信息对象 base_public_pipeframe
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipeframe")
public class BasePublicPipeframe extends TenantEntity {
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
     * 所属管廊
     */
    private Long pipeId;

    /**
     * 管架编号
     */
    private String pipeframeCode;

    /**
     * 管架名称
     */
    private String pipeframeName;

    /**
     * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
     */
    private Long pipeframeType;

    /**
     * 投用日期
     */
    private Date pipeframeUdate;

    /**
     * 状态1=启用;0=停用
     */
    private Long pipeState;

    /**
     * 备注
     */
    private String pipeRemarks;

    /**
     * 资料附件
     */
    private String pipeInfomation;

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
