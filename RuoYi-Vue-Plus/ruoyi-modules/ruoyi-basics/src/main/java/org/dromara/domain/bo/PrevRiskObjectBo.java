package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskObject;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 风险分析对象业务对象 prev_risk_object
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskObject.class, reverseConvertGenerate = false)
public class PrevRiskObjectBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险分析对象名称
     */
    @NotBlank(message = "风险分析对象名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskObjectName;

    /**
     * 是否重大危险源
     */
    @NotNull(message = "是否重大危险源不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isDanger;

    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 责任人
     */
    @NotNull(message = "责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardLiablePerson;

    /**
     * 危险源责任部门
     */
    @NotNull(message = "危险源责任部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardDept;

    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @NotNull(message = "风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskLevel;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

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
