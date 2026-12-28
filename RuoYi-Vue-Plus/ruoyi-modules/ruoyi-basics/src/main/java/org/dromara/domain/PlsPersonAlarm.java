package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员报警数据对象 pls_person_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pls_person_alarm")
public class PlsPersonAlarm extends TenantEntity {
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
     * 区域id
     */
    private Long zoneId;

    /**
     * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
     */
    private Long alarmType;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    private Long personType;

    /**
     * 人员ID
     */
    private Long personId;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 报警时间
     */
    private Date alarmTime;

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
     * 坐标面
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
