package org.dromara.domain.bo;

import org.dromara.domain.ParkSafetySystem;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 园区安全管理体系业务对象 park_safety_system
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ParkSafetySystem.class, reverseConvertGenerate = false)
public class ParkSafetySystemBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 小组名称
     */
    @NotBlank(message = "小组名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String groupName;

    /**
     * 层级：1=政府；2=企业
     */
    @NotNull(message = "层级：1=政府；2=企业不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 租户编号
     */
    private String tenantId;
}
