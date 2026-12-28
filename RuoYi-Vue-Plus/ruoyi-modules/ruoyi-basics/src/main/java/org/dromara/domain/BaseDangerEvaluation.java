package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 重大危险源评价/评估报告对象 base_danger_evaluation
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_danger_evaluation")
public class BaseDangerEvaluation extends TenantEntity {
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
     * 报告名称
     */
    private String reportName;

    /**
     * 重大危险源id
     */
    private Long dangerId;

    /**
     * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
     */
    private Long certificateType;

    /**
     * 报告生效日期
     */
    private Date regtime;

    /**
     * 有效时间
     */
    private Date endtime;

    /**
     * 评价/评估机构名称
     */
    private String organizationName;

    /**
     * 经办人
     */
    private String agentName;

    /**
     * 联系方式
     */
    private String contactPhone;

    /**
     * 报告附件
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
