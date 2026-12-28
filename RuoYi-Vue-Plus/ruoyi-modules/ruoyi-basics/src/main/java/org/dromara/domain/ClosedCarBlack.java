package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;

import java.io.Serial;

/**
 * 车辆黑名单信息对象 closed_car_black
 *
 * @author Lion Li
 * @date 2026-06-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("closed_car_black")
public class ClosedCarBlack extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 所属车辆
     */
    private Long carId;

    /**
     * 生效时间
     */
    private Date startDate;

    /**
     * 结束时间
     */
    private Date endDate;

    /**
     * 加入黑名单原因
     */
    private String reason;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 部门id
     */
    private Long deptId;

}
