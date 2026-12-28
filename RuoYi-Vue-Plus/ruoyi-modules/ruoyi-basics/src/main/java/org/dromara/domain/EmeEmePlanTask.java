package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 预案节点任务对象 eme_eme_plan_task
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_plan_task")
public class EmeEmePlanTask extends TenantEntity {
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
     * 预案ID
     */
    private Long planId;

    /**
     * 任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止
     */
    private Long taskType;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径
     */
    private Long type;

    /**
     * 关联id，根据type不同，关联不同
     */
    private Long relationId;

    /**
     * 数量
     */
    private Long goodsNum;

    /**
     * 主要责任
     */
    private String duty;

    /**
     * 备注
     */
    private String remark;

    /**
     * 调度人[暂时不用]
     */
    private Long dispatchId;

    /**
     * 任务接收人
     */
    private Long issueId;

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
