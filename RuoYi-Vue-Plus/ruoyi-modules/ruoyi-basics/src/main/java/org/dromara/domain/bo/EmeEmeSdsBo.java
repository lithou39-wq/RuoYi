package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeSds;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应急危化品库业务对象 eme_eme_sds
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeSds.class, reverseConvertGenerate = false)
public class EmeEmeSdsBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 化学品名称
     */
    @NotBlank(message = "化学品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sdsName;

    /**
     * cas号
     */
    @NotBlank(message = "cas号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String casNo;

    /**
     * 别名
     */
    private String aliasName;



    /**
     * 租户编号
     */
    private String tenantId;
}
