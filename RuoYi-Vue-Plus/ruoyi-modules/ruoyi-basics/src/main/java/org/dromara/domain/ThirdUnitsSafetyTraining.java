package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方单位安全教育培训记录对象 third_units_safety_training
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_safety_training")
public class ThirdUnitsSafetyTraining extends TenantEntity {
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
     * 第三方单位
     */
    private Long thirdUnitId;

    /**
     * 第三方人员
     */
    private Long thirdPersonId;

    /**
     * 培训类型：1=入场培训2=车间培训3=班组培训
     */
    private Long trainType;

    /**
     * 培训名称
     */
    private String trainName;

    /**
     * 培训内容
     */
    private String trainContent;

    /**
     * 培训时间
     */
    private Date trainTimed;

    /**
     * 培训成绩
     */
    private Long trainScore;

    /**
     * 是否合格：1=是0=否
     */
    private Long whetherValid;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
