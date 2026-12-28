package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 三卡信息-应急卡对象 prev_emergency_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_emergency_card")
public class PrevEmergencyCard extends TenantEntity {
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
     * 风险分析对象ID
     */
    private Long riskObjectId;

    /**
     * 应急卡名称
     */
    private String emergencyName;

    /**
     * 应急卡编号
     */
    private String emergencyCode;

    /**
     * 制卡人
     */
    private String emergencyer;

    /**
     * 主要责任人
     */
    private String leader;

    /**
     * 所属岗位
     */
    private String position;

    /**
     * 制卡时间
     */
    private Date emergencyDate;

    /**
     * 事故风险
     */
    private String accidentRisk;

    /**
     * 发生场所
     */
    private String place;

    /**
     * 应急卡附件
     */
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
    private String hazardDesc;

    /**
     * 步骤说明
     */
    private String stepInstructions;

    /**
     * 处置措施
     */
    private String disposalMeasures;

    /**
     * 注意事项
     */
    private String precautions;

    /**
     * 内部应急电话
     */
    private String inEmergencyPhone;

    /**
     * 外部应急电话
     */
    private String outEmergencyPhone;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
