package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 应急救援队伍 同步DTO
 */
@Data
public class EmeEmeTeamSyncDto {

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
     * 队伍所属行政区划
     */
    @NotBlank(message = "队伍所属行政区划不能为空")
    private String areaCode;

    /**
     * 队伍编码
     */
    @NotBlank(message = "队伍编码不能为空")
    private String unitCode;

    /**
     * 队伍名称
     */
    @NotBlank(message = "队伍名称不能为空")
    private String unitName;

    /**
     * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
     */
    @NotNull(message = "队伍分类不能为空")
    private Long unitType;

    /**
     * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
     */
    @NotNull(message = "队伍建制不能为空")
    private Long unitSize;

    /**
     * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
     */
    @NotNull(message = "擅长事故不能为空")
    private Long goodAccidentType;

    /**
     * 标准化等级1=一级2=二级3=三级4=特级5=其他
     */
    @NotNull(message = "标准化等级不能为空")
    private Long standardLevel;

    /**
     * 成立日期
     */
    @NotNull(message = "成立日期不能为空")
    private Date establishDate;

    /**
     * 值班室电话
     */
    @NotBlank(message = "值班室电话不能为空")
    private String dutyTel;

    /**
     * 总人数
     */
    @NotNull(message = "总人数不能为空")
    private Long total;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 负责人手机号
     */
    @NotBlank(message = "负责人手机号不能为空")
    private String leaderTel;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空")
    private String address;

    /**
     * 主要装备描述
     */
    private String mainEquipment;

    /**
     * 专长描述
     */
    private String specialtyDescription;

    /**
     * 救援经历
     */
    private String rescueExperience;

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
