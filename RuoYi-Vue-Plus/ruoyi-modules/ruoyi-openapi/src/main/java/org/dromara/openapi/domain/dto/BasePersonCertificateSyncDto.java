package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BasePersonCertificate 同步DTO
 */
@Data
public class BasePersonCertificateSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 人员id
     */
    @NotNull(message = "人员id不能为空")
    private Long personId;

    /**
     * 证书名称
     */
    @NotBlank(message = "证书名称不能为空")
    private String certificateName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空")
    private String certificateCode;

    /**
     * 发证机构
     */
    @NotBlank(message = "发证机构不能为空")
    private String issuingAuthority;

    /**
     * 发证时间
     */
    @NotNull(message = "发证时间不能为空")
    private Date issuingDate;

    /**
     * 有效时间
     */
    @NotNull(message = "有效时间不能为空")
    private Date effectiveStartDate;

    /**
     * 过期时间
     */
    @NotNull(message = "过期时间不能为空")
    private Date effectiveEndDate;

    /**
     * 复审日期
     */
    private Date reviewExpirationDate;

    /**
     * 证书附件
     */
    @NotBlank(message = "证书附件不能为空")
    private String attachments;

    /**
     * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
     */
    @NotNull(message = "证书类型不能为空")
    private Long certificateType;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
