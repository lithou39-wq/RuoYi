package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 园区安全管理体系对象 park_safety_system
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("park_safety_system")
public class ParkSafetySystem extends TenantEntity {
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
     * 小组名称
     */
    private String groupName;

    /**
     * 层级：1=政府；2=企业
     */
    private Long level;

    /**
     * 编号
     */
    private Long serialNumber;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 附件【5个,pdf】
     */
    private String attachment;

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
