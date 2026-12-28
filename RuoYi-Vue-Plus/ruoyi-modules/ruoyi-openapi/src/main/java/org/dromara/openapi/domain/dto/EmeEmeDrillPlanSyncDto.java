package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 应急演练计划信息 同步DTO
 */
@Data
public class EmeEmeDrillPlanSyncDto {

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
     * 演练计划编码
     */
    @NotBlank(message = "演练计划编码不能为空")
    private String drillCode;

    /**
     * 演练计划名称
     */
    @NotBlank(message = "演练计划名称不能为空")
    private String drillName;

    /**
     * 演练类型：1=桌面演练;2=实战演练
     */
    @NotNull(message = "演练类型不能为空")
    private Long drillType;

    /**
     * 预案ID
     */
    @NotNull(message = "预案ID不能为空")
    private Long planId;

    /**
     * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
     */
    @NotNull(message = "演练级别不能为空")
    private Long drillLevel;

    /**
     * 演练场景
     */
    @NotBlank(message = "演练场景不能为空")
    private String drillScene;

    /**
     * 演练地点
     */
    private String drillPlace;

    /**
     * 预计完成日期
     */
    @NotNull(message = "预计完成日期不能为空")
    private Date finishDate;

    /**
     * 参与人数
     */
    private Long particNum;

    /**
     * 附件
     */
    private String attach;

    /**
     * 计划状态：1=已发布;2=已废止
     */
    @NotNull(message = "计划状态不能为空")
    private Long planState;

    /**
     * 编制人
     */
    @NotBlank(message = "编制人不能为空")
    private String writerByName;

    /**
     * 审核人
     */
    @NotBlank(message = "审核人不能为空")
    private String checkByName;

    /**
     * 批准时间
     */
    @NotNull(message = "批准时间不能为空")
    private Date authorizeTime;

    /**
     * 部门ID
     */
    private Long deptId;

}
