package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeDrillProcess;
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
 * 应急演练实施过程记录信息业务对象 eme_eme_drill_process
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeDrillProcess.class, reverseConvertGenerate = false)
public class EmeEmeDrillProcessBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 记录编码
     */
    @NotBlank(message = "记录编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordCode;

    /**
     * 演练计划ID
     */
    @NotNull(message = "演练计划ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long drillId;

    /**
     * 演练开始时间
     */
    @NotNull(message = "演练开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date drillStart;

    /**
     * 演练结束时间
     */
    @NotNull(message = "演练结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date drillEnd;

    /**
     * 参与人数
     */
    @NotNull(message = "参与人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long particNum;

    /**
     * 演练过程
     */
    @NotBlank(message = "演练过程不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillProcess;

    /**
     * 演练效果评估
     */
    @NotBlank(message = "演练效果评估不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillEstimate;

    /**
     * 存在问题
     */
    @NotBlank(message = "存在问题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String problem;

    /**
     * 改进措施
     */
    @NotBlank(message = "改进措施不能为空", groups = { AddGroup.class, EditGroup.class })
    private String improveMeansure;

    /**
     * 演练方案附件
     */
    private String drillPlan;

    /**
     * 演练评估报告附件
     */
    private String drillAssementReport;

    /**
     * 演练脚本附件
     */
    @NotBlank(message = "演练脚本附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillScript;



    /**
     * 租户编号
     */
    private String tenantId;
}
