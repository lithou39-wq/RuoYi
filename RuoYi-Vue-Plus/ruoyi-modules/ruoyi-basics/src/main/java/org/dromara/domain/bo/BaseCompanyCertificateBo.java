package org.dromara.domain.bo;

import org.dromara.domain.BaseCompanyCertificate;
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
 * 企业资质信息业务对象 base_company_certificate
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseCompanyCertificate.class, reverseConvertGenerate = false)
public class BaseCompanyCertificateBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,
10=工商营业执照扫描件,11=安全生产许可证
     */
    @NotNull(message = "证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,10=工商营业执照扫描件,11=安全生产许可证不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long certType;

    /**
     * 证照名称
     */
    @NotBlank(message = "证照名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certCode;

    /**
     * 证书等级
     */
    private String certLevel;

    /**
     * 发证机构
     */
    @NotBlank(message = "发证机构不能为空", groups = { AddGroup.class, EditGroup.class })
    private String issuingAuthority;

    /**
     * 发放日期
     */
    @NotNull(message = "发放日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sendTime;

    /**
     * 有效日期
     */
    @NotNull(message = "有效日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date overTime;

    /**
     * 是否有效:有效=1,无效=0
     */
    @NotNull(message = "是否有效:有效=1,无效=0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isValid;

    /**
     * 下次审核时间
     */
    @NotNull(message = "下次审核时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date nextChecktime;

    /**
     * 证书文件id
     */
    @NotNull(message = "证书文件id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ssoId;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;

    private Integer expireType;
    /** 外部ID */
    private String externalId;
}
