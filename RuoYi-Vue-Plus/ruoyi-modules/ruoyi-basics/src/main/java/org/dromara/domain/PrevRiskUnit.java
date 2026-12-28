package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 风险分析单元对象 prev_risk_unit
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prev_risk_unit")
public class PrevRiskUnit extends TenantEntity {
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
     * 风险分析单元名称
     */
    private String riskUnitName;

    /**
     * 风险点类型编码1=作业活动2=设备设施
     */
    private Long pointType;

    /**
     * 判定方式1=ls;2=lec
     */
    private Long judgmentMethod;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编码
     */
    private String deviceCode;

    /**
     * 作业类型1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业【多选逗号隔开】
     */
    private String specialWorkType;

    /**
     * 作业内容
     */
    private String specialWorkContent;

    /**
     * 计划复评时间
     */
    private Date reviewDate;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 单元状态1=正常0=停用
     */
    private Long status;
}
