package org.dromara.domain.bo;

import org.dromara.domain.PrevGovDangerTrouble;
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
 * 专项检查隐患信息业务对象 prev_gov_danger_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevGovDangerTrouble.class, reverseConvertGenerate = false)
public class PrevGovDangerTroubleBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 隐患id
     */
    @NotNull(message = "隐患id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long troubleId;

    /**
     * 隐患名称
     */
    @NotBlank(message = "隐患名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String troubleName;

    /**
     * 专项检查任务ID
     */
    @NotBlank(message = "专项检查任务ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govTaskId;

    /**
     * 专项检查任务
     */
    @NotBlank(message = "专项检查任务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govTaskName;

    /**
     * 专项检查项ID
     */
    @NotBlank(message = "专项检查项ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govCheckItemId;

    /**
     * 专项检查项
     */
    @NotBlank(message = "专项检查项不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govCheckItemName;

    /**
     * 检查项评分细ID
     */
    @NotBlank(message = "检查项评分细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govCheckScoreId;

    /**
     * 专项检查项评分细
     */
    @NotBlank(message = "专项检查项评分细不能为空", groups = { AddGroup.class, EditGroup.class })
    private String govCheckScore;

    /**
     * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
     */
    @NotNull(message = "检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkType;

    /**
     * 检查时间
     */
    @NotNull(message = "检查时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date checkDate;

    /**
     * 罚款金额，单位:元
     */
    private Long checkPay;

    /**
     * 危害类型1 = 事故隐患；2 = 火灾隐患
     */
    private String harmType;



    /**
     * 租户编号
     */
    private String tenantId;
}
