package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsViolationRecords;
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
 * 第三方违规记录登记业务对象 third_units_violation_records
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsViolationRecords.class, reverseConvertGenerate = false)
public class ThirdUnitsViolationRecordsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 地点
     */
    @NotBlank(message = "地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String place;

    /**
     * 违规描述
     */
    @NotBlank(message = "违规描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String violentDescribe;

    /**
     * 处理过程
     */
    @NotBlank(message = "处理过程不能为空", groups = { AddGroup.class, EditGroup.class })
    private String disposeProcess;

    /**
     * 发生时间
     */
    @NotNull(message = "发生时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 提交人
     */
    @NotBlank(message = "提交人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String submiter;

    /**
     * 分析原因
     */
    @NotBlank(message = "分析原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String analyzeCause;



    /**
     * 租户编号
     */
    private String tenantId;
}
