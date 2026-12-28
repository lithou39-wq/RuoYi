package org.dromara.domain.bo;

import org.dromara.domain.BasePublicPipeInspection;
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
 * 公共管廊巡检记录业务对象 base_public_pipe_inspection
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BasePublicPipeInspection.class, reverseConvertGenerate = false)
public class BasePublicPipeInspectionBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 巡检管廊ID
     */
    @NotNull(message = "巡检管廊ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pipeId;

    /**
     * 巡检开始时间
     */
    @NotNull(message = "巡检开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date inspectionStartTime;

    /**
     * 巡检结束时间
     */
    @NotNull(message = "巡检结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date inspectionEndTime;

    /**
     * 巡检人
     */
    @NotBlank(message = "巡检人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inspectionPerson;

    /**
     * 巡检单位
     */
    @NotBlank(message = "巡检单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inspectionOrg;

    /**
     * 巡检结果
     */
    @NotBlank(message = "巡检结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inspectionResult;

    /**
     * 巡检记录附件
     */
    private String inspectionRecord;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
