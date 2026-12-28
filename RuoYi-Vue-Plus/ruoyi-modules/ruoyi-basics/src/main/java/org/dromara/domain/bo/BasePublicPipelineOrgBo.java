package org.dromara.domain.bo;

import org.dromara.domain.BasePublicPipelineOrg;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公共管线使用单位管理业务对象 base_public_pipeline_org
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BasePublicPipelineOrg.class, reverseConvertGenerate = false)
public class BasePublicPipelineOrgBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属管线
     */
    @NotNull(message = "所属管线不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipelineId;

    /**
     * 管线使用单位编号
     */
    @NotBlank(message = "管线使用单位编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String useCode;

    /**
     * 所属单位编号
     */
    @NotBlank(message = "所属单位编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyCode;

    /**
     * 所属单位
     */
    @NotBlank(message = "所属单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 使用类型1=生产2=耗能3=其他
     */
    @NotBlank(message = "使用类型1=生产2=耗能3=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private String useType;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
