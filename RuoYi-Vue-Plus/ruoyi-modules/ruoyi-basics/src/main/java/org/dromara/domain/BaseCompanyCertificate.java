package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 企业资质信息对象 base_company_certificate
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_company_certificate")
public class BaseCompanyCertificate extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,10=工商营业执照扫描件,11=安全生产许可证
     */
    private Long certType;

    /**
     * 证照名称
     */
    private String certName;

    /**
     * 证书编号
     */
    private String certCode;

    /**
     * 证书等级
     */
    private String certLevel;

    /**
     * 发证机构
     */
    private String issuingAuthority;

    /**
     * 发放日期
     */
    private Date sendTime;

    /**
     * 有效日期
     */
    private Date overTime;

    /**
     * 是否有效:有效=1,无效=0
     */
    private Long isValid;

    /**
     * 下次审核时间
     */
    private Date nextChecktime;

    /**
     * 证书文件id
     */
    private Long ssoId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
