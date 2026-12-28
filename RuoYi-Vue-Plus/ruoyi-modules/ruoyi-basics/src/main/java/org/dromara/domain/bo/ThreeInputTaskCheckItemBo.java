package org.dromara.domain.bo;

import org.dromara.domain.ThreeInputTaskCheckItem;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 三录入-检查项信息业务对象 three_input_task_check_item
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThreeInputTaskCheckItem.class, reverseConvertGenerate = false)
public class ThreeInputTaskCheckItemBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 省厅下发专项检测项ID
     */
    private String govCheckId;

    /**
     * 任务ID 
     */
    @NotNull(message = "任务ID 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 检查序号,与专项检查细则一致
     */
    @NotBlank(message = "检查序号,与专项检查细则一致不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkName;

    /**
     * 检查内容
     */
    @NotBlank(message = "检查内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkContent;

    /**
     * 检查方式
     */
    @NotBlank(message = "检查方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkWay;

    /**
     * 检查依据
     */
    @NotBlank(message = "检查依据不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkBasis;

    /**
     * 适用场所
     */
    @NotBlank(message = "适用场所不能为空", groups = { AddGroup.class, EditGroup.class })
    private String applicablePlace;



    /**
     * 租户编号
     */
    private String tenantId;
}
