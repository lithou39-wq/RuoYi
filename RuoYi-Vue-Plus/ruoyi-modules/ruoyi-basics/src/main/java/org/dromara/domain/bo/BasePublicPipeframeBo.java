package org.dromara.domain.bo;

import org.dromara.domain.BasePublicPipeframe;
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
 * 公共管架基础信息业务对象 base_public_pipeframe
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BasePublicPipeframe.class, reverseConvertGenerate = false)
public class BasePublicPipeframeBo extends BaseEntity {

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
     * 管架编号
     */
    @NotBlank(message = "管架编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipeframeCode;

    /**
     * 管架名称
     */
    @NotBlank(message = "管架名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipeframeName;

    /**
     * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
     */
    @NotNull(message = "管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipeframeType;

    /**
     * 投用日期
     */
    @NotNull(message = "投用日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date pipeframeUdate;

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
