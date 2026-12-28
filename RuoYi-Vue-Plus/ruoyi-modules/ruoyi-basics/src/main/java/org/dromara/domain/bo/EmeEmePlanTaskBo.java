package org.dromara.domain.bo;

import org.dromara.domain.EmeEmePlanTask;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 预案节点任务业务对象 eme_eme_plan_task
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmePlanTask.class, reverseConvertGenerate = false)
public class EmeEmePlanTaskBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 预案ID
     */
    @NotNull(message = "预案ID不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long type;

    /**
     * 关联id，根据type不同，关联不同
     */
    @NotNull(message = "关联id，根据type不同，关联不同不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 任务接收人
     */
    private Long issueId;



    /**
     * 租户编号
     */
    private String tenantId;
}
