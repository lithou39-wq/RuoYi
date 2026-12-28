package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 第三方单位项目基本信息 同步DTO
 */
@Data
public class ThirdUnitsProjectInfoSyncDto {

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
     * 项目编号
     */
    @NotBlank(message = "项目编号不能为空")
    private String projectCode;

    /**
     * 项目名称
     */
    @NotBlank(message = "项目名称不能为空")
    private String projectName;

    /**
     * 第三方单位id
     */
    @NotNull(message = "第三方单位id不能为空")
    private Long thirdUnitId;

    /**
     * 项目负责人
     */
    @NotBlank(message = "项目负责人不能为空")
    private String owner;

    /**
     * 负责人联系方式
     */
    @NotBlank(message = "负责人联系方式不能为空")
    private String ownerTel;

    /**
     * 项目状态：1=立项2=施工3=结束
     */
    @NotNull(message = "项目状态不能为空")
    private Long projectStatus;

    /**
     * 备案机关
     */
    private String filingAuthority;

    /**
     * 项目开始时间
     */
    @NotNull(message = "项目开始时间不能为空")
    private Date startTime;

    /**
     * 项目结束时间
     */
    @NotNull(message = "项目结束时间不能为空")
    private Date endTime;

    /**
     * 项目投资总额（万元）
     */
    private String projectMoney;

    /**
     * 项目地址
     */
    private String projectAddress;

    /**
     * 项目规模及内容
     */
    private String projectContent;

    /**
     * 部门ID
     */
    private Long deptId;

}
