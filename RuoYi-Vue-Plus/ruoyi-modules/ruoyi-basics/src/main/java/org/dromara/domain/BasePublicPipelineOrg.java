package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公共管线使用单位管理对象 base_public_pipeline_org
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipeline_org")
public class BasePublicPipelineOrg extends TenantEntity {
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
     * 所属管线
     */
    private Long pipelineId;

    /**
     * 管线使用单位编号
     */
    private String useCode;

    /**
     * 所属单位编号
     */
    private String companyCode;

    /**
     * 所属单位
     */
    private String companyName;

    /**
     * 使用类型1=生产2=耗能3=其他
     */
    private String useType;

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
