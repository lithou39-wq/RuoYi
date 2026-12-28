package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 执法人员对象 enforcement_personnel
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("enforcement_personnel")
public class EnforcementPersonnel extends TenantEntity {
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
     * 人员名称
     */
    private String personnelName;

    /**
     * 性别:0=男,1=女
     */
    private Long gender;

    /**
     * 执法期限
     */
    private Date enforcementYears;

    /**
     * 所属单位
     */
    private String affiliatedUnit;

    /**
     * 上级机关
     */
    private String superiorAuthority;

    /**
     * 执法检查部门
     */
    private String enforcementInspectionDept;

    /**
     * 办公室电话
     */
    private String officePhone;

    /**
     * 联系方式
     */
    private String contactInfo;

    /**
     * 所辖案件名称
     */
    private String jurisdictionCaseName;

    /**
     * 执法证件/附件
     */
    private String attachment;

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
