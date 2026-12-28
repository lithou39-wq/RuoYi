package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 三卡信息-承诺卡对象 prev_promise_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_promise_card")
public class PrevPromiseCard extends TenantEntity {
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
     * 风险分析对象ID
     */
    private Long riskObjectId;

    /**
     * 承诺卡名称
     */
    private String promiseName;

    /**
     * 承诺人
     */
    private String promiser;

    /**
     * 主管领导
     */
    private String leader;

    /**
     * 所属岗位
     */
    private String position;

    /**
     * 承诺时间
     */
    private Date promiseDate;

    /**
     * 承诺事项
     */
    private String commitments;

    /**
     * 承诺内容
     */
    private String content;

    /**
     * 承诺卡附件
     */
    private String file;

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
