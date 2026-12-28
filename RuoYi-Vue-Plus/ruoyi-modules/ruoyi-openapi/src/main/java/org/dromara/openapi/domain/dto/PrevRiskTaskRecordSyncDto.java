package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 隐患排查记录 同步DTO
 */
@Data
public class PrevRiskTaskRecordSyncDto {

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
     * 隐患排查任务 ID
     */
    @NotNull(message = "隐患排查任务 ID不能为空")
    private Long checkTaskId;

    /**
     * 排查人
     */
    @NotNull(message = "排查人不能为空")
    private Long checkPersonId;

    /**
     * 排查人名称
     */
    @NotBlank(message = "排查人名称不能为空")
    private String checkPersonName;

    /**
     * 排查人电话
     */
    @NotBlank(message = "排查人电话不能为空")
    private String checkPersonTel;

    /**
     * 排查时间
     */
    @NotNull(message = "排查时间不能为空")
    private Date checkTime;

    /**
     * 手机识别码 IMEI
     */
    @NotBlank(message = "手机识别码 IMEI不能为空")
    private String mobileMe;

    /**
     * 是否包保责任人任务标识：1=是0=否
     */
    @NotNull(message = "是否包保责任人任务标识：1=是0=否不能为空")
    private Long isDefend;

    /**
     * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
     */
    @NotNull(message = "排查结果0=正常;1=存在隐患;3=未排查;3=其他不能为空")
    private Long checkStatus;

    /**
     * 部门ID
     */
    private Long deptId;

}
