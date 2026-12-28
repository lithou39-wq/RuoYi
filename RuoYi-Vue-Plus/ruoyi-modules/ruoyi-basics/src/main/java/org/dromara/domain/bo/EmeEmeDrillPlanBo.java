package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeDrillPlan;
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
 * 应急演练计划信息业务对象 eme_eme_drill_plan
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeDrillPlan.class, reverseConvertGenerate = false)
public class EmeEmeDrillPlanBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 演练计划编码
     */
    @NotBlank(message = "演练计划编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillCode;

    /**
     * 演练计划名称
     */
    @NotBlank(message = "演练计划名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillName;

    /**
     * 演练类型：1=桌面演练;2=实战演练
     */
    @NotNull(message = "演练类型：1=桌面演练;2=实战演练不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long drillType;

    /**
     * 预案ID
     */
    @NotNull(message = "预案ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planId;

    /**
     * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
     */
    @NotNull(message = "演练级别：1=市级;2=园区级;3=公司级;4=车间级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long drillLevel;

    /**
     * 演练场景
     */
    @NotBlank(message = "演练场景不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drillScene;

    /**
     * 演练地点
     */
    private String drillPlace;

    /**
     * 预计完成日期
     */
    @NotNull(message = "预计完成日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date finishDate;

    /**
     * 参与人数
     */
    private Long particNum;

    /**
     * 附件
     */
    private String attach;

    /**
     * 计划状态：1=已发布;2=已废止
     */
    @NotNull(message = "计划状态：1=已发布;2=已废止不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planState;

    /**
     * 编制人
     */
    @NotBlank(message = "编制人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String writerByName;

    /**
     * 审核人
     */
    @NotBlank(message = "审核人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkByName;

    /**
     * 批准时间
     */
    @NotNull(message = "批准时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date authorizeTime;



    /**
     * 租户编号
     */
    private String tenantId;
}
