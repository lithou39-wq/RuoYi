package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 聚集报警人员对象 pls_gather_alarm_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pls_gather_alarm_person")
public class PlsGatherAlarmPerson extends TenantEntity {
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
     * 人员ID
     */
    private Long personId;

    /**
     * 聚集报警ID
     */
    private Long gatherAlarmId;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    private Long personType;

    /**
     * 坐标点
     */
    private String geo;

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
