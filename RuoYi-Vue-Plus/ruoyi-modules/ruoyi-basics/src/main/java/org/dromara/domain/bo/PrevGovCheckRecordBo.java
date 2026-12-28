package org.dromara.domain.bo;

import org.dromara.domain.PrevGovCheckRecord;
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
 * 专项检查记录业务对象 prev_gov_check_record
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevGovCheckRecord.class, reverseConvertGenerate = false)
public class PrevGovCheckRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 危险源编码
     */
    @NotBlank(message = "危险源编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hazardCode;

    /**
     * 检查任务ID[省厅下发]
     */
    @NotBlank(message = "检查任务ID[省厅下发]不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govTaskId;

    /**
     * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
     */
    @NotNull(message = "检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkType;

    /**
     * 检查任务名称
     */
    @NotBlank(message = "检查任务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govTaskName;

    /**
     * 检查日期
     */
    @NotNull(message = "检查日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date checkDate;

    /**
     * 是否停产整顿0=正常1=停产整顿
     */
    @NotNull(message = "是否停产整顿0=正常1=停产整顿不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long resultStatus;



    /**
     * 租户编号
     */
    private String tenantId;
}
