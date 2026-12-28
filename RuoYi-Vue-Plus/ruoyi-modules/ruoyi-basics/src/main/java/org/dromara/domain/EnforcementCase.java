package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 执法案件管理对象 enforcement_case
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("enforcement_case")
public class EnforcementCase extends TenantEntity {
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
     * 关联执法检查计划编号
     */
    private Long enforcementId;

    /**
     * 案件名称
     */
    private String caseName;

    /**
     * 案件编号
     */
    private String caseCode;

    /**
     * 执法部门
     */
    private String lawEnforcementDepartment;

    /**
     * 执法人员ID
     */
    private Long inspectionPersonId;

    /**
     * 立案时间
     */
    private Date ilingTime;

    /**
     * 整改时间
     */
    private Date closingTime;

    /**
     * 执法文书附件
     */
    private String enforceDoc;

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
