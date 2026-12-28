package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 生产装置对象 base_production_facility
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_production_facility")
public class BaseProductionFacility extends TenantEntity {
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
     * 生产装置名称
     */
    private String productionFacilityName;

    /**
     * 生产装置编码
     */
    private String productionFacilityCode;

    /**
     * 涉及重大危险源
     */
    private Long dangerId;

    /**
     * 投用时间
     */
    private Date useDate;

    /**
     * 运行状态:0=停用1=在用
     */
    private Long runningStatus;

    /**
     * 是否关键装置:0=否1=是
     */
    private Long isKeyImport;

    /**
     * 生产能力
     */
    private String productionCapacity;

    /**
     * 位置信息
     */
    private String location;

    /**
     * 涉及危化品
     */
    private Long sdsId;

    /**
     * 涉及重点工艺
     */
    private Long processId;

    /**
     * 自动化控制方式
     */
    private String autoControlMethod;

    /**
     * 安全仪表系统投用状态的指标编码
     */
    private String mainSwitchStatusTargetCode;

    /**
     * 安全仪表联锁回路旁路数的指标编码
     */
    private String bypassSwitchTotalTargetCode;

    /**
     * 装置功能
     */
    @TableField("`function`")
    private String function;

    /**
     * 安全仪表联锁回路总数
     */
    private Long interlockingCount;

    /**
     * 关联设备
     */
    private Long equipmentId;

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
