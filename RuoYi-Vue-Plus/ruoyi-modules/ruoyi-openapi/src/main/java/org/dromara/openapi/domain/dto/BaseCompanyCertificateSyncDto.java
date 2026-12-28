package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseCompanyCertificate 同步DTO
 */
@Data
public class BaseCompanyCertificateSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,
     * 10=工商营业执照扫描件,11=安全生产许可证
     */
    @NotNull(message = "证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,10=工商营业执照扫描件,11=安全生产许可证不能为空")
    private Long certType;

    /**
     * 证照名称
     */
    @NotBlank(message = "证照名称不能为空")
    private String certName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空")
    private String certCode;

    /**
     * 证书等级
     */
    private String certLevel;

    /**
     * 发证机构
     */
    @NotBlank(message = "发证机构不能为空")
    private String issuingAuthority;

    /**
     * 发放日期
     */
    @NotNull(message = "发放日期不能为空")
    private Date sendTime;

    /**
     * 有效日期
     */
    @NotNull(message = "有效日期不能为空")
    private Date overTime;

    /**
     * 是否有效:有效=1,无效=0
     */
    @NotNull(message = "是否有效:有效=1,无效=0不能为空")
    private Long isValid;

    /**
     * 下次审核时间
     */
    @NotNull(message = "下次审核时间不能为空")
    private Date nextChecktime;

    /**
     * 证书文件id
     */
    private Long ssoId;

}
