package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskTaskRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 隐患排查记录业务对象 prev_risk_task_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskTaskRecord.class, reverseConvertGenerate = false)
public class PrevRiskTaskRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 隐患排查任务 ID
     */
    @NotNull(message = "隐患排查任务 ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkTaskId;

    /**
     * 排查人
     */
    @NotNull(message = "排查人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkPersonId;

    /**
     * 排查人名称
     */
    @NotBlank(message = "排查人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkPersonName;

    /**
     * 排查人电话
     */
    @NotBlank(message = "排查人电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkPersonTel;

    /**
     * 排查时间
     */
    @NotNull(message = "排查时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date checkTime;

    /**
     * 手机识别码 IMEI
     */
    @NotBlank(message = "手机识别码 IMEI不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobileMe;

    /**
     * 是否包保责任人任务标识：1=是0=否
     */
    @NotNull(message = "是否包保责任人任务标识：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isDefend;

    /**
     * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
     */
    @NotNull(message = "排查结果0=正常;1=存在隐患;3=未排查;3=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkStatus;



    /**
     * 风险事件ID
     */
    private Long riskEventId;

    /**
     * 风险分析单元ID
     */
    private Long riskUnitId;

    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;

    /**
     * 租户编号
     */
    private String tenantId;
}
