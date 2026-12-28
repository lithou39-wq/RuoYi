package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 第三方单位项目人员对象 third_units_project_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_project_person")
public class ThirdUnitsProjectPerson extends TenantEntity {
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
     * 第三方单位
     */
    private Long thirdUnitId;

    /**
     * 第三方单位项目
     */
    private Long thirdUnitProjectId;

    /**
     * 第三方单位人员
     */
    private Long thirdUnitPersonId;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
