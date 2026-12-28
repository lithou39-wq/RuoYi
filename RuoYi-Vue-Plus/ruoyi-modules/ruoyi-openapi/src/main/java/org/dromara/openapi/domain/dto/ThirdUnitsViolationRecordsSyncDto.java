package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方违规记录登记 同步DTO
 */
@Data
public class ThirdUnitsViolationRecordsSyncDto {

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
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空")
    private Long thirdUnitId;

    /**
     * 地点
     */
    @NotBlank(message = "地点不能为空")
    private String place;

    /**
     * 违规描述
     */
    @NotBlank(message = "违规描述不能为空")
    private String violentDescribe;

    /**
     * 处理过程
     */
    @NotBlank(message = "处理过程不能为空")
    private String disposeProcess;

    /**
     * 发生时间
     */
    @NotNull(message = "发生时间不能为空")
    private Date startTime;

    /**
     * 提交人
     */
    @NotBlank(message = "提交人不能为空")
    private String submiter;

    /**
     * 分析原因
     */
    @NotBlank(message = "分析原因不能为空")
    private String analyzeCause;

    /**
     * 部门ID
     */
    private Long deptId;

}
