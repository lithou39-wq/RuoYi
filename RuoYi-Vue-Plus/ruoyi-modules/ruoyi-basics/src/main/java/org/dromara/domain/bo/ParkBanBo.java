package org.dromara.domain.bo;

import org.dromara.domain.ParkBan;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 禁限控目录业务对象 park_ban
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ParkBan.class, reverseConvertGenerate = false)
public class ParkBanBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 产品名称
     */
    @NotBlank(message = "产品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productName;

    /**
     * 产品别名
     */
    @NotBlank(message = "产品别名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productAlias;

    /**
     * 产品类型：1=化学品；2=工艺；3=装置；4=其他
     */
    @NotNull(message = "产品类型：1=化学品；2=工艺；3=装置；4=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long productType;

    /**
     * 目录类型：1=禁止；2=限控
     */
    @NotBlank(message = "目录类型：1=禁止；2=限控不能为空", groups = { AddGroup.class, EditGroup.class })
    private String catalogType;

    /**
     * 描述
     */
    @NotBlank(message = "描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;

    /**
     * 备注
     */
    private String remark;

    /**
     * 附件【5个】
     */
    private String attachment;



    /**
     * 租户编号
     */
    private String tenantId;
}
