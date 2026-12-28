package org.dromara.domain.bo;

import org.dromara.domain.BasePublicPipeline;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公共管线基础信息业务对象 base_public_pipeline
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BasePublicPipeline.class, reverseConvertGenerate = false)
public class BasePublicPipelineBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属管廊
     */
    @NotNull(message = "所属管廊不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipeId;

    /**
     * 管线编号
     */
    @NotBlank(message = "管线编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipelineCode;

    /**
     * 管线名称
     */
    @NotBlank(message = "管线名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipelineName;

    /**
     * 所在层数
     */
    @NotNull(message = "所在层数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipelineCs;

    /**
     * 管位
     */
    @NotBlank(message = "管位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipelinePosition;

    /**
     * 涉及危化品【知识库】
     */
    @NotBlank(message = "涉及危化品【知识库】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sdsIds;

    /**
     * 介质名称
     */
    @NotBlank(message = "介质名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipelineMedianame;

    /**
     * 状态1=启用;0=停用
     */
    @NotNull(message = "状态1=启用;0=停用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipeState;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipeRemarks;

    /**
     * 资料附件
     */
    @NotBlank(message = "资料附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipeInfomation;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
