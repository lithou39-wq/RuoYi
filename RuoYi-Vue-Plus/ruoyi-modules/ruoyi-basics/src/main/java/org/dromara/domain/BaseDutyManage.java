package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 值班管理对象 base_duty_manage
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_duty_manage")
public class BaseDutyManage extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
    private Long id;

    /**
     * 值班时间
     */
    private Date dutyDate;

    /**
     * 值班班次1=班次一;2=班次二；3=班次三
     */
    private Long dutyNum;

    /**
     * 上岗时间
     */
    private Date startTime;

    /**
     * 离岗时间
     */
    private Date endTime;

    /**
     * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
     */
    private Long week;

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
