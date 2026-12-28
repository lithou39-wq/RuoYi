package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公共管线基础信息对象 base_public_pipeline
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipeline")
public class BasePublicPipeline extends TenantEntity {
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
     * 管线编号
     */
    private String pipelineCode;

    /**
     * 管线名称
     */
    private String pipelineName;

    /**
     * 所在层数
     */
    private Long pipelineCs;

    /**
     * 管位
     */
    private String pipelinePosition;

    /**
     * 涉及危化品【知识库】
     */
    private String sdsIds;

    /**
     * 介质名称
     */
    private String pipelineMedianame;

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
