package org.dromara.domain.bo;

import org.dromara.domain.ThreeInputTaskCheckScore;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 三录入-检查项评分细则信息业务对象 three_input_task_check_score
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThreeInputTaskCheckScore.class, reverseConvertGenerate = false)
public class ThreeInputTaskCheckScoreBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 省厅下发专项检查项细分ID
     */
    private String scoreId;

    /**
     * 任务ID 
     */
    @NotNull(message = "任务ID 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 排查项ID
     */
    @NotNull(message = "排查项ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkItemId;

    /**
     * 是否为否决项1=是0=否
     */
    @NotNull(message = "是否为否决项1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isReject;

    /**
     * 扣分分值
     */
    @NotNull(message = "扣分分值不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deductPoint;

    /**
     * 扣分说明
     */
    @NotBlank(message = "扣分说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deductiIlustrate;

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
