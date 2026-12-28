package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsQualification;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 第三方单位资质业务对象 third_units_qualification
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsQualification.class, reverseConvertGenerate = false)
public class ThirdUnitsQualificationBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位ID
     */
    @NotNull(message = "第三方单位ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 资质名称
     */
    @NotBlank(message = "资质名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certificateName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certificateNo;

    /**
     * 资质等级
     */
    @NotBlank(message = "资质等级不能为空", groups = { AddGroup.class, EditGroup.class })
    private String qualificationGrade;

    /**
     * 有效期起
     */
    @NotNull(message = "有效期起不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startingFromValidity;

    /**
     * 有效期止
     */
    @NotNull(message = "有效期止不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date expiryDate;

    /**
     * 证书附件
     */
    @NotBlank(message = "证书附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certificateFile;



    /**
     * 租户编号
     */
    private String tenantId;
}
