package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 审批流转记录对象 tikt_tikt_approval_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tikt_tikt_approval_record")
public class TiktTiktApprovalRecord extends TenantEntity {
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
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 审核节点编码
     */
    private Long nodeNo;

    /**
     * 审核节点名称
     */
    private String nodeName;

    /**
     * 火种残留情况1=无残留2=有残留
     */
    private Long hzwclqk;

    /**
     * 确认人
     */
    private String reviewer;

    /**
     * 确认人签字
     */
    private String reviewSign;

    /**
     * 签字日期
     */
    private Date reviewSignTime;

    /**
     * 处理意见
     */
    private String opinion;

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
