package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 医疗机构资源 同步DTO
 */
@Data
public class EmeEmeMedicalOrgSyncDto {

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
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空")
    private String hospitalName;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空")
    private String areaCode;

    /**
     * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
     */
    @NotNull(message = "机构类别不能为空")
    private Long hospitalType;

    /**
     * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
     */
    @NotNull(message = "机构等级不能为空")
    private Long institutionLevel;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String leaderTel;

    /**
     * 固定电话
     */
    @NotBlank(message = "固定电话不能为空")
    private String landline;

    /**
     * 床位数
     */
    private Long bedsNum;

    /**
     * 救护车数量
     */
    private Long ambulancesNum;

    /**
     * 医院简介
     */
    private String introduction;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空")
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
