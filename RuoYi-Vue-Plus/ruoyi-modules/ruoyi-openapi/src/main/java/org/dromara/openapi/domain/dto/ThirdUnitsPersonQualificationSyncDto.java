package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方人员资质 同步DTO
 */
@Data
public class ThirdUnitsPersonQualificationSyncDto {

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
     * 第三方人员id
     */
    @NotNull(message = "第三方人员id不能为空")
    private Long thirdUnitsPersonId;

    /**
     * 证书类型
     */
    @NotNull(message = "证书类型不能为空")
    private Long qualificationType;

    /**
     * 证书名称
     */
    @NotBlank(message = "证书名称不能为空")
    private String certificateName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空")
    private String certificateNo;

    /**
     * 发证机关
     */
    @NotBlank(message = "发证机关不能为空")
    private String licenceIssuingAuthority;

    /**
     * 初领时间
     */
    @NotNull(message = "初领时间不能为空")
    private Date initialCollectionTime;

    /**
     * 下次复审日期
     */
    @NotNull(message = "下次复审日期不能为空")
    private Date nextReviewDate;

    /**
     * 证书有效期起
     */
    @NotNull(message = "证书有效期起不能为空")
    private Date fromCertificateValidity;

    /**
     * 证书有效期止
     */
    @NotNull(message = "证书有效期止不能为空")
    private Date endValidityCertificate;

    /**
     * 资质等级
     */
    @NotBlank(message = "资质等级不能为空")
    private String qualificationGrade;

    /**
     * 证书文件
     */
    private String certFile;

    /**
     * 部门ID
     */
    private Long deptId;

}
