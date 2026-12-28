package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方违规记录登记对象 third_units_violation_records
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_violation_records")
public class ThirdUnitsViolationRecords extends TenantEntity {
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
     * 第三方单位
     */
    private Long thirdUnitId;

    /**
     * 地点
     */
    private String place;

    /**
     * 违规描述
     */
    private String violentDescribe;

    /**
     * 处理过程
     */
    private String disposeProcess;

    /**
     * 发生时间
     */
    private Date startTime;

    /**
     * 提交人
     */
    private String submiter;

    /**
     * 分析原因
     */
    private String analyzeCause;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
