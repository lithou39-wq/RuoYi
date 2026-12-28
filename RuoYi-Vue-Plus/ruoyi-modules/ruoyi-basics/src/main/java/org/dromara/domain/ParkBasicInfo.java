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
 * 园区基础信息对象 park_basic_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("park_basic_info")
public class ParkBasicInfo extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 基础资料/标题名称
     */
    private String basicDataTitleName;

    /**
     * 园区概况内容
     */
    private String parkOverviewContent;

    /**
     * 基础资料/附件【5个】
     */
    private String basicDataAttachment;

    /**
     * 园区规划/标题名称
     */
    private String parkPlanningTitleName;

    /**
     * 园区规划内容
     */
    private String parkPlanningContent;

    /**
     * 园区规划/附件【5个】
     */
    private String parkPlanningAttachment;

    /**
     * 安全风险防控/园区名称
     */
    private String parkName;

    /**
     * 安全风险防控/所在地区
     */
    private String location;

    /**
     * 安全风险防控/认定公布时间
     */
    private Date recognitionAnnouncementTime;

    /**
     * 安全风险防控/安全评估风险等级：1=A级；2=B级；2=C级；4=D级
     */
    private Long safetyAssessmentRiskLevel;

    /**
     * 安全风险防控/聚集区安全管理机构
     */
    private String clusterSafetyManagementAgency;

    /**
     * 安全风险防控/园区联系人
     */
    private String parkContactPerson;

    /**
     * 安全风险防控/电话
     */
    private String phoneNumber;

    /**
     * 安全风险防控/联系人手机号
     */
    private Long contactMobileNumber;

    /**
     * 安全风险防控/E-mail
     */
    private String email;

    /**
     * 安全风险防控/附件【5个】
     */
    private String attachment;

    /**
     * 产业产值信息/产值规模(亿元)
     */
    private BigDecimal outputValueScale;

    /**
     * 产业产值信息/化工企业数量
     */
    private Long chemicalEnterpriseCount;

    /**
     * 产业产值信息/拟建在建化工项目数量
     */
    private Long chemicalProjectCount;

    /**
     * 产业产值信息/重大危险源数量
     */
    private Long majorHazardCount;

    /**
     * 产业产值信息/近三年平均产值增速
     */
    private BigDecimal avgOutputGrowth;

    /**
     * 规划及管理信息/是否已制定总体规划：1=是0=否
     */
    private Long hasMasterPlan;

    /**
     * 规划及管理信息/是否已制定产业规划：1=是0=否
     */
    private Long hasIndustryPlan;

    /**
     * 规划及管理信息/是否已制定项目安全准入条件：1=是0=否
     */
    private Long safetyEntryCriteria;

    /**
     * 规划及管理信息/'四至'范围是否清晰：1=是0=否
     */
    private Long fourBoundaries;

    /**
     * 规划及管理信息/是否有明确的管理机构：1=是0=否
     */
    private Long managementAgency;

    /**
     * 规划及管理信息/专业安全监管人员数量及是否符合要求：1=是0=否
     */
    private Long safetySupervisorsCount;

    /**
     * 安全风险管控数字化智能化建设现状/是否建有安全风险管控数字化平台：1=是0=否
     */
    private Long digitalSafetyPlatform;

    /**
     * 安全风险管控数字化智能化建设现状/企业与园区之间是否建有专线：1=是0=否
     */
    private Long dedicatedLine;

    /**
     * 安全风险管控数字化智能化建设现状/是否建有专用机房：1=是0=否
     */
    private Long dedicatedServerRoom;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否已实现封闭化：1=是0=否
     */
    private Long closedManagement;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否建立管理系统：1=是0=否
     */
    private Long managementSystem;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否实现物料、人员、车辆全过程监管：1=是0=否
     */
    private Long fullProcessSupervision;

    /**
     * 安全风险管控数字化智能化建设现状/园区内企业安全风险管控数字化智能化建设情况
     */
    private String digitalSmartConstruction;

    /**
     * 建设计划/拟投入资金(万元)
     */
    private BigDecimal plannedInvestment;

    /**
     * 建设计划/资金来源
     */
    private String fundingSource;

    /**
     * 建设计划/建设计划
     */
    private String constructionPlan;

    /**
     * 各级意见/园区意见
     */
    private String parkOpinion;

    /**
     * 各级意见/市级部门意见
     */
    private String cityDepartmentOpinion;

    /**
     * 各级意见/省级部门意见
     */
    private String provincialDepartmentOpinion;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 坐标面
     */
    private String geo;
}
