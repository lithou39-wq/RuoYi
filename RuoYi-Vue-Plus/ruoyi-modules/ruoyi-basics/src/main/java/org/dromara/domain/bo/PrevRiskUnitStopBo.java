package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskUnitStop;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 停用/检修记录业务对象 prev_risk_unit_stop
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskUnitStop.class, reverseConvertGenerate = false)
public class PrevRiskUnitStopBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 所属风险单元ID
     */
    @NotNull(message = "所属风险单元ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskUnitId;

    /**
     * 装置停用或者检维修开始时间
     */
    @NotNull(message = "装置停用或者检维修开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date stopStartTime;

    /**
     * 装置停用或者检维修结束时间
     */
    @NotNull(message = "装置停用或者检维修结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date stopEndTime;

    /**
     * 描述停用原因
     */
    @NotBlank(message = "描述停用原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String stopReason;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
