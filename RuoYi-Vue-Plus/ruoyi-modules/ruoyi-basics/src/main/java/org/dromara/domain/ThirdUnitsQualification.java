package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方单位资质对象 third_units_qualification
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_qualification")
public class ThirdUnitsQualification extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 第三方单位ID
     */
    private Long thirdUnitId;

    /**
     * 资质名称
     */
    private String certificateName;

    /**
     * 证书编号
     */
    private String certificateNo;

    /**
     * 资质等级
     */
    private String qualificationGrade;

    /**
     * 有效期起
     */
    private Date startingFromValidity;

    /**
     * 有效期止
     */
    private Date expiryDate;

    /**
     * 证书附件
     */
    private String certificateFile;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
