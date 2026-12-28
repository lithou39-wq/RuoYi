package org.dromara.domain.bo;

import org.dromara.domain.ClosedCarBlack;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 车辆黑名单信息业务对象 closed_car_black
 *
 * @author Lion Li
 * @date 2026-06-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ClosedCarBlack.class, reverseConvertGenerate = false)
public class ClosedCarBlackBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属车辆
     */
    @NotNull(message = "所属车辆", groups = { AddGroup.class, EditGroup.class })
    private Long carId;

    /**
     * 生效时间
     */
    @NotNull(message = "生效时间", groups = { AddGroup.class, EditGroup.class })
    private Date startDate;

    /**
     * 结束时间
     */
    @NotNull(message = "结束时间", groups = { AddGroup.class, EditGroup.class })
    private Date endDate;

    /**
     * 加入黑名单原因
     */
    @NotBlank(message = "加入黑名单原因", groups = { AddGroup.class, EditGroup.class })
    private String reason;

    /**
     * 部门id
     */
    private Long deptId;

    private String tenantId;

}
