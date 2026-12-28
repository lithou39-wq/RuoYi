package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 三录入-检查项信息对象 three_input_task_check_item
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("three_input_task_check_item")
public class ThreeInputTaskCheckItem extends TenantEntity {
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
     * 省厅下发专项检测项ID
     */
    private String govCheckId;

    /**
     * 任务ID 
     */
    private Long taskId;

    /**
     * 检查序号,与专项检查细则一致
     */
    private String checkName;

    /**
     * 检查内容
     */
    private String checkContent;

    /**
     * 检查方式
     */
    private String checkWay;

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
