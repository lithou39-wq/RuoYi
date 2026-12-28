package org.dromara.domain.bo;

import org.dromara.domain.BaseDangerEvaluation;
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
 * 重大危险源评价/评估报告业务对象 base_danger_evaluation
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDangerEvaluation.class, reverseConvertGenerate = false)
public class BaseDangerEvaluationBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 报告名称
     */
    @NotBlank(message = "报告名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reportName;

    /**
     * 重大危险源id
     */
    @NotNull(message = "重大危险源id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerId;

    /**
     * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
     */
    @NotNull(message = "资质证书分类:1=安全评价报告2=SIL 等级评估报告不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long certificateType;

    /**
     * 报告生效日期
     */
    @NotNull(message = "报告生效日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date regtime;

    /**
     * 有效时间
     */
    @NotNull(message = "有效时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endtime;

    /**
     * 评价/评估机构名称
     */
    @NotBlank(message = "评价/评估机构名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String organizationName;

    /**
     * 经办人
     */
    @NotBlank(message = "经办人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String agentName;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactPhone;

    /**
     * 报告附件
     */
    @NotBlank(message = "报告附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attachment;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
