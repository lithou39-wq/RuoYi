package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeRescuePath;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应急救援路径业务对象 eme_eme_rescue_path
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeRescuePath.class, reverseConvertGenerate = false)
public class EmeEmeRescuePathBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 标绘名称
     */
    @NotBlank(message = "标绘名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 标绘编码
     */
    @NotBlank(message = "标绘编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String plotNo;

    /**
     * 标绘类型1=救援路径2=疏散路径
     */
    @NotNull(message = "标绘类型1=救援路径2=疏散路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long plotType;

    /**
     * 通行类型1=人员通行2=车辆通行
     */
    @NotNull(message = "通行类型1=人员通行2=车辆通行不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long passType;

    /**
     * 救援路径附件
     */
    @NotBlank(message = "救援路径附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rescueFile;



    /**
     * 租户编号
     */
    private String tenantId;
}
