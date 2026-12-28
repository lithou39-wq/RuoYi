package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员资质信息对象 base_person_certificate
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_person_certificate")
public class BasePersonCertificate extends TenantEntity {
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
     * 人员id
     */
    private Long personId;

    /**
     * 证书名称
     */
    private String certificateName;

    /**
     * 证书编号
     */
    private String certificateCode;

    /**
     * 发证机构
     */
    private String issuingAuthority;

    /**
     * 发证时间
     */
    private Date issuingDate;

    /**
     * 有效时间
     */
    private Date effectiveStartDate;

    /**
     * 过期时间
     */
    private Date effectiveEndDate;

    /**
     * 复审日期
     */
    private Date reviewExpirationDate;

    /**
     * 证书附件
     */
    private String attachments;

    /**
     * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
     */
    private Long certificateType;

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
