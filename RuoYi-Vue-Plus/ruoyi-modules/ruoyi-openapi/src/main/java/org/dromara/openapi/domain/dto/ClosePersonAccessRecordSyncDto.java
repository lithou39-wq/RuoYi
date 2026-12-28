package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * ClosePersonAccessRecord 同步DTO
 */
@Data
public class ClosePersonAccessRecordSyncDto {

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
     * 卡口名称
     */
    @NotBlank(message = "卡口名称不能为空")
    private String barriergateName;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空")
    private String personName;

    /**
     * 工作单位
     */
    @NotBlank(message = "工作单位不能为空")
    private String workOrg;

    /**
     * 进出类型1=进2出
     */
    @NotNull(message = "进出类型不能为空")
    private Long inOrOut;

    /**
     * 进出时间
     */
    @NotNull(message = "进出时间不能为空")
    private Date time;

    /**
     * 进出图片
     */
    @NotBlank(message = "进出图片不能为空")
    private String pic;

}
