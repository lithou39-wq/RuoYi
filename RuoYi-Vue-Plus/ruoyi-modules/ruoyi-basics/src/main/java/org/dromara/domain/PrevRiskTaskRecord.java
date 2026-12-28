package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 隐患排查记录对象 prev_risk_task_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_task_record")
public class PrevRiskTaskRecord extends TenantEntity {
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
     * 隐患排查任务 ID
     */
    private Long checkTaskId;

    /**
     * 排查人
     */
    private Long checkPersonId;

    /**
     * 排查人名称
     */
    private String checkPersonName;

    /**
     * 排查人电话
     */
    private String checkPersonTel;

    /**
     * 排查时间
     */
    private Date checkTime;

    /**
     * 手机识别码 IMEI
     */
    private String mobileMe;

    /**
     * 是否包保责任人任务标识：1=是0=否
     */
    private Long isDefend;

    /**
     * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
     */
    private Long checkStatus;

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
