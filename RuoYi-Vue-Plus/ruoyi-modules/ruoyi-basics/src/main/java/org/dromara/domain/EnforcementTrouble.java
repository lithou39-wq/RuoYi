package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 执法检查隐患对象 enforcement_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("enforcement_trouble")
public class EnforcementTrouble extends TenantEntity {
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
     * 隐患等级0=一般隐患1=重大隐患
     */
    private Long troubleLevel;

    /**
     * 隐患状态0=未整改1=整改中2=已整改
     */
    private Long troubleStatus;

    /**
     * 隐患类型0=事故隐患;1=火灾隐患
     */
    private Long troubleType;

    /**
     * 隐患描述
     */
    private String troubleContent;

    /**
     * 检查日期
     */
    private Date checkDate;

    /**
     * 整改时间
     */
    private Date dealTime;

    /**
     * 整改措施
     */
    private String dealContent;

    /**
     * 罚款金额
     */
    private BigDecimal pay;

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
