package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 区域报警数据对象 pls_zone_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pls_zone_alarm")
public class PlsZoneAlarm extends TenantEntity {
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
     * 区域ID
     */
    private String zoneId;

    /**
     * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
     */
    private Long alarmType;

    /**
     * 报警时间
     */
    private Date time;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 销警时间
     */
    private Date dispelTime;

    /**
     * 报警描述
     */
    @TableField("`describe`")
    private String describe;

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
