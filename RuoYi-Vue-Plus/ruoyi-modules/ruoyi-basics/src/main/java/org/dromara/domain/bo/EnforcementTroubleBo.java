package org.dromara.domain.bo;

import org.dromara.domain.EnforcementTrouble;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 执法检查隐患业务对象 enforcement_trouble
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EnforcementTrouble.class, reverseConvertGenerate = false)
public class EnforcementTroubleBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 关联执法检查计划编号
     */
    @NotNull(message = "关联执法检查计划编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enforcementId;

    /**
     * 隐患等级0=一般隐患1=重大隐患
     */
    @NotNull(message = "隐患等级0=一般隐患1=重大隐患不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long troubleLevel;

    /**
     * 隐患状态0=未整改1=整改中2=已整改
     */
    @NotNull(message = "隐患状态0=未整改1=整改中2=已整改不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long troubleStatus;

    /**
     * 隐患类型0=事故隐患;1=火灾隐患
     */
    @NotNull(message = "隐患类型0=事故隐患;1=火灾隐患不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long troubleType;

    /**
     * 隐患描述
     */
    private String troubleContent;

    /**
     * 检查日期
     */
    @NotNull(message = "检查日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date checkDate;

    /**
     * 整改时间
     */
    private Date dealTime;

    /**
     * 整改措施
     */
    private String dealContent;

    /**
     * 罚款金额
     */
    private BigDecimal pay;



    /**
     * 租户编号
     */
    private String tenantId;
}
