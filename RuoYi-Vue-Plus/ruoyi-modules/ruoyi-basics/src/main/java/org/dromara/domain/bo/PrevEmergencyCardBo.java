package org.dromara.domain.bo;

import org.dromara.domain.PrevEmergencyCard;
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
 * 三卡信息-应急卡业务对象 prev_emergency_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevEmergencyCard.class, reverseConvertGenerate = false)
public class PrevEmergencyCardBo extends BaseEntity {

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
     * 应急卡名称
     */
    @NotBlank(message = "应急卡名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String emergencyName;

    /**
     * 应急卡编号
     */
    @NotBlank(message = "应急卡编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String emergencyCode;

    /**
     * 制卡人
     */
    @NotBlank(message = "制卡人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String emergencyer;

    /**
     * 主要责任人
     */
    @NotBlank(message = "主要责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leader;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String position;

    /**
     * 制卡时间
     */
    @NotNull(message = "制卡时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date emergencyDate;

    /**
     * 事故风险
     */
    @NotBlank(message = "事故风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentRisk;

    /**
     * 发生场所
     */
    @NotBlank(message = "发生场所不能为空", groups = { AddGroup.class, EditGroup.class })
    private String place;

    /**
     * 应急卡附件
     */
    @NotBlank(message = "应急卡附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String file;

    /**
     * 工艺说明
     */
    private String processDesc;

    /**
     * 事故特征
     */
    private String accidentFeature;

    /**
     * 危害描述
     */
    @NotBlank(message = "危害描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hazardDesc;

    /**
     * 步骤说明
     */
    private String stepInstructions;

    /**
     * 处置措施
     */
    @NotBlank(message = "处置措施不能为空", groups = { AddGroup.class, EditGroup.class })
    private String disposalMeasures;

    /**
     * 注意事项
     */
    private String precautions;

    /**
     * 内部应急电话
     */
    @NotBlank(message = "内部应急电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inEmergencyPhone;

    /**
     * 外部应急电话
     */
    @NotBlank(message = "外部应急电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String outEmergencyPhone;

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
