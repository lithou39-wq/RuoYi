package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktApprovalRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.Date;

/**
 * 审批流转记录业务对象 tikt_tikt_approval_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktApprovalRecord.class, reverseConvertGenerate = false)
public class TiktTiktApprovalRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    @NotNull(message = "关联的特殊作业基础信息id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketId;

    /**
     * 审核节点编码
     */
    @NotNull(message = "审核节点编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long nodeNo;

    /**
     * 审核节点名称
     */
    @NotBlank(message = "审核节点名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nodeName;

    /**
     * 火种残留情况1=无残留2=有残留
     */
    private Long hzwclqk;

    /**
     * 确认人
     */
    @NotBlank(message = "确认人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reviewer;

    /**
     * 确认人签字
     */
    @NotBlank(message = "确认人签字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reviewSign;

    /**
     * 签字日期
     */
    private Date reviewSignTime;

    /**
     * 处理意见
     */
    @NotBlank(message = "处理意见不能为空", groups = { AddGroup.class, EditGroup.class })
    private String opinion;



    /**
     * 租户编号
     */
    private String tenantId;
}
