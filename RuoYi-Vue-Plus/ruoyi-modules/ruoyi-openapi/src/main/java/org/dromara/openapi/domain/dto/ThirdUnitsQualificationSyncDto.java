package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位资质 同步DTO
 */
@Data
public class ThirdUnitsQualificationSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 第三方单位ID
     */
    @NotNull(message = "第三方单位ID不能为空")
    private Long thirdUnitId;

    /**
     * 资质名称
     */
    @NotBlank(message = "资质名称不能为空")
    private String certificateName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空")
    private String certificateNo;

    /**
     * 资质等级
     */
    @NotBlank(message = "资质等级不能为空")
    private String qualificationGrade;

    /**
     * 有效期起
     */
    @NotNull(message = "有效期起不能为空")
    private Date startingFromValidity;

    /**
     * 有效期止
     */
    @NotNull(message = "有效期止不能为空")
    private Date expiryDate;

    /**
     * 证书附件
     */
    @NotBlank(message = "证书附件不能为空")
    private String certificateFile;

    /**
     * 部门ID
     */
    private Long deptId;

}
