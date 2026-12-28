package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 风险分析单元 同步DTO
 */
@Data
public class PrevRiskUnitSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空")
    private Long riskObjectId;

    /**
     * 风险分析单元名称
     */
    @NotBlank(message = "风险分析单元名称不能为空")
    private String riskUnitName;

    /**
     * 风险点类型编码1=作业活动2=设备设施
     */
    @NotNull(message = "风险点类型编码不能为空")
    private Long pointType;

    /**
     * 判定方式1=ls;2=lec
     */
    @NotNull(message = "判定方式不能为空")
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
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
