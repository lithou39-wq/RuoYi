package org.dromara.domain.bo;

import org.dromara.domain.PrevPromiseCard;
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
 * 三卡信息-承诺卡业务对象 prev_promise_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevPromiseCard.class, reverseConvertGenerate = false)
public class PrevPromiseCardBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskObjectId;

    /**
     * 承诺卡名称
     */
    @NotBlank(message = "承诺卡名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String promiseName;

    /**
     * 承诺人
     */
    @NotBlank(message = "承诺人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String promiser;

    /**
     * 主管领导
     */
    @NotBlank(message = "主管领导不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leader;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String position;

    /**
     * 承诺时间
     */
    @NotNull(message = "承诺时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date promiseDate;

    /**
     * 承诺事项
     */
    private String commitments;

    /**
     * 承诺内容
     */
    @NotBlank(message = "承诺内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String content;

    /**
     * 承诺卡附件
     */
    private String file;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
