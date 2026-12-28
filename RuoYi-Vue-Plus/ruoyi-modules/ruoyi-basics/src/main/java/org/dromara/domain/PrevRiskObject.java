package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 风险分析对象对象 prev_risk_object
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_object")
public class PrevRiskObject extends TenantEntity {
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
     * 风险分析对象名称
     */
    private String riskObjectName;

    /**
     * 是否重大危险源
     */
    private Long isDanger;

    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 责任人
     */
    private Long hazardLiablePerson;

    /**
     * 危险源责任部门
     */
    private Long hazardDept;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    private Long riskLevel;

    /**
     * 坐标面
     */
    private String geo;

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
