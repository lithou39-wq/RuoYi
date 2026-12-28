package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseCompanyProjectRecord 同步DTO
 */
@Data
public class BaseCompanyProjectRecordSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 项目名称
     */
    @NotBlank(message = "项目名称不能为空")
    private String projectName;

    /**
     * 项目类型:0=新建1=改建2= 扩建
     */
    @NotNull(message = "项目类型:0=新建1=改建2= 扩建不能为空")
    private Long projectType;

    /**
     * 装置编码
     */
    private String deviceCode;

    /**
     * 装置名称
     */
    private String deviceName;

    /**
     * 项目总投资(万元)
     */
    @NotNull(message = "项目总投资(万元)不能为空")
    private BigDecimal projectTotalInvestment;

    /**
     * 项目建设地点
     */
    @NotBlank(message = "项目建设地点不能为空")
    private String projectBuildAddress;

    /**
     * 项目施工单位
     */
    @NotBlank(message = "项目施工单位不能为空")
    private String projectBuildUnit;

    /**
     * 项目开始日期
     */
    @NotNull(message = "项目开始日期不能为空")
    private Date projectBeginDate;

    /**
     * 项目结束日期
     */
    @NotNull(message = "项目结束日期不能为空")
    private Date projectEndDate;

    /**
     * 项目描述
     */
    @NotBlank(message = "项目描述不能为空")
    private String projectDesc;

    /**
     * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
     */
    @NotNull(message = "项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过不能为空")
    private Long projectStatus;

    /**
     * 立项申请日期
     */
    private Date approvalApplyDate;

    /**
     * 立项通过日期
     */
    private Date approvalPassDate;

    /**
     * 立项批复附件
     */
    private String approvlFile;

    /**
     * 设计开始日期
     */
    private Date designBeginDate;

    /**
     * 设计结束日期
     */
    private Date designEndDate;

    /**
     * 设计方案附件
     */
    private String designFile;

    /**
     * 建设施工开始日期
     */
    private Date buildBeginDate;

    /**
     * 建设施工结束日期
     */
    private Date buildEndDate;

    /**
     * 建设施工过程报告附件
     */
    private String buildFile;

    /**
     * 试生产开始日期
     */
    private Date testProductionBeginDate;

    /**
     * 试生产结束日期
     */
    private Date testProductionEndDate;

    /**
     * 试生产阶段报告
     */
    private String testProductionFile;

    /**
     * 验收开始日期
     */
    private Date acceptanceBeginDate;

    /**
     * 验收结束日期
     */
    private Date acceptanceEndDate;

    /**
     * 验收评价报告附件
     */
    private String acceptanceFile;

    /**
     * 立项审批状态:0=待审批1=已审批
     */
    private Long approvalStatus;

    /**
     * 设计审批状态:0=待审批1=已审批
     */
    private Long designStatus;

    /**
     * 建设施工审批状态:0=待审批1=已审批
     */
    private Long buildStatus;

    /**
     * 试生产审核状态:0=待审批1=已审批
     */
    private Long testProductionStatus;

    /**
     * 验收审核状态:0=待审批1=已审批
     */
    private Long acceptanceStatus;

}
