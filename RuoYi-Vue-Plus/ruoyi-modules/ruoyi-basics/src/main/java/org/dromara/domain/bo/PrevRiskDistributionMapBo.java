package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskDistributionMap;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 风险分布图业务对象 prev_risk_distribution_map
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskDistributionMap.class, reverseConvertGenerate = false)
public class PrevRiskDistributionMapBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String distributionMapName;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String distributionMapPic;



    /**
     * 租户编号
     */
    private String tenantId;
}
