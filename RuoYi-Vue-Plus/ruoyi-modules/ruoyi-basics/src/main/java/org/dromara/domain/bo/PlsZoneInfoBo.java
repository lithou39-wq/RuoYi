package org.dromara.domain.bo;

import org.dromara.domain.PlsZoneInfo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 区域边界信息业务对象 pls_zone_info
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsZoneInfo.class, reverseConvertGenerate = false)
public class PlsZoneInfoBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 区域名称
     */
    @NotBlank(message = "区域名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zoneName;

    /**
     * 区域类型0=临时区域1=固定区域
     */
    @NotNull(message = "区域类型0=临时区域1=固定区域不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long zoneType;

    /**
     * 区域负责人
     */
    private String leader;

    /**
     * 区域负责人电话
     */
    private String leaderTel;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
