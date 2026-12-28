package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 三录入-检查项评分细则信息对象 three_input_task_check_score
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("three_input_task_check_score")
public class ThreeInputTaskCheckScore extends TenantEntity {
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
     * 省厅下发专项检查项细分ID
     */
    private String scoreId;

    /**
     * 任务ID 
     */
    private Long taskId;

    /**
     * 排查项ID
     */
    private Long checkItemId;

    /**
     * 是否为否决项1=是0=否
     */
    private Long isReject;

    /**
     * 扣分分值
     */
    private Long deductPoint;

    /**
     * 扣分说明
     */
    private String deductiIlustrate;

    /**
     * 检查依据
     */
    private String checkBasis;

    /**
     * 适用场所
     */
    private String applicablePlace;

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
