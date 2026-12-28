package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位 同步DTO
 */
@Data
public class ThirdUnitsSyncDto {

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
     * 第三方单位编码
     */
    @NotBlank(message = "第三方单位编码不能为空")
    private String unitCode;

    /**
     * 第三方单位名称
     */
    @NotBlank(message = "第三方单位名称不能为空")
    private String unitName;

    /**
     * 统一社会信用代码
     */
    @NotBlank(message = "统一社会信用代码不能为空")
    private String reportUnitCreditIdentifier;

    /**
     * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
     */
    @NotNull(message = "第三方单位类型不能为空")
    private Long unitType;

    /**
     * 第三方单位负责人
     */
    @NotBlank(message = "第三方单位负责人不能为空")
    private String thirdPartyUnitLeader;

    /**
     * 单位负责人联系方式
     */
    @NotBlank(message = "单位负责人联系方式不能为空")
    private String thirdPartyUnitLeaderTel;

    /**
     * 第三方单位地址
     */
    @NotBlank(message = "第三方单位地址不能为空")
    private String unitAddress;

    /**
     * 状态：0=正常3=已拉黑
     */
    @NotNull(message = "状态不能为空")
    private Long unitStatus;

    /**
     * 行政区划编码
     */
    @NotBlank(message = "行政区划编码不能为空")
    private String administrativeDivisionCode;

    /**
     * 黑名单原因
     */
    private String blacklistReason;

    /**
     * 服务期限起
     */
    @NotNull(message = "服务期限起不能为空")
    private Date startingServicePeriod;

    /**
     * 服务期限止
     */
    @NotNull(message = "服务期限止不能为空")
    private Date servicePeriodLimit;

    /**
     * 法人
     */
    @NotBlank(message = "法人不能为空")
    private String legalPerson;

    /**
     * 所属部门
     */
    @NotNull(message = "所属部门不能为空")
    private Long deptId;

}
