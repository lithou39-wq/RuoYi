package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDutyPerson 同步DTO
 */
@Data
public class BaseDutyPersonSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 值班记录ID
     */
    @NotNull(message = "值班记录ID不能为空")
    private Long dutyId;

    /**
     * 人员类型:1=带班领导2=值班领导3=值班员
     */
    @NotNull(message = "人员类型:1=带班领导2=值班领导3=值班员不能为空")
    private Long personType;

    /**
     * 值班人员
     */
    @NotNull(message = "值班人员不能为空")
    private Long personId;

    /**
     * 人员姓名
     */
    @NotBlank(message = "人员姓名不能为空")
    private String personName;

    /**
     * 人员电话
     */
    @NotBlank(message = "人员电话不能为空")
    private String personTel;

    /**
     * 人员部门
     */
    @NotBlank(message = "人员部门不能为空")
    private String personDept;

    /**
     * 人员岗位
     */
    @NotBlank(message = "人员岗位不能为空")
    private String personPost;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
