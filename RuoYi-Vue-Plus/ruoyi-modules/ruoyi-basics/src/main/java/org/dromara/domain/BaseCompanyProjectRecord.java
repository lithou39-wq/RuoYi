package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 三同时对象 base_company_project_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_company_project_record")
public class BaseCompanyProjectRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目类型:0=新建1=改建2= 扩建
     */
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
    private BigDecimal projectTotalInvestment;

    /**
     * 项目建设地点
     */
    private String projectBuildAddress;

    /**
     * 项目施工单位
     */
    private String projectBuildUnit;

    /**
     * 项目开始日期
     */
    private Date projectBeginDate;

    /**
     * 项目结束日期
     */
    private Date projectEndDate;

    /**
     * 项目描述
     */
    private String projectDesc;

    /**
     * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
     */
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
     *
试生产阶段报告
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

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
