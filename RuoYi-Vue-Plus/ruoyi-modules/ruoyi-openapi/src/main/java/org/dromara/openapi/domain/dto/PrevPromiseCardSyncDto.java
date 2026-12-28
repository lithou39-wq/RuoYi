package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 三卡信息-承诺卡 同步DTO
 */
@Data
public class PrevPromiseCardSyncDto {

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
     * 承诺卡名称
     */
    @NotBlank(message = "承诺卡名称不能为空")
    private String promiseName;

    /**
     * 承诺人
     */
    @NotBlank(message = "承诺人不能为空")
    private String promiser;

    /**
     * 主管领导
     */
    @NotBlank(message = "主管领导不能为空")
    private String leader;

    /**
     * 所属岗位
     */
    @NotBlank(message = "所属岗位不能为空")
    private String position;

    /**
     * 承诺时间
     */
    @NotNull(message = "承诺时间不能为空")
    private Date promiseDate;

    /**
     * 承诺事项
     */
    private String commitments;

    /**
     * 承诺内容
     */
    @NotBlank(message = "承诺内容不能为空")
    private String content;

    /**
     * 承诺卡附件
     */
    private String file;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
