package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 值班记录对象 base_duty_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_duty_record")
public class BaseDutyRecord extends TenantEntity {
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
     * 值班记录ID
     */
    private Long dutyId;

    /**
     * 在岗状态1=计划值班2=已下班3=请假
     */
    private Long workerStatus;

    /**
     * 值班记录
     */
    private String workRecord;

    /**
     * 交接内容
     */
    private String handoverContent;

    /**
     * 注意事项
     */
    private String precautions;

    /**
     * 领导指示
     */
    private String leaderInstructions;

    /**
     * 重要事项
     */
    private String importantItems;

    /**
     * 工作内容
     */
    private String workContent;

    /**
     * 值班附件
     */
    private String dutyAttachment;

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
