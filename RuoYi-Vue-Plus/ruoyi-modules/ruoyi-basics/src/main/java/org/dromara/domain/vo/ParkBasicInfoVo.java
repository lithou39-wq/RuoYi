package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ParkBasicInfo;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 园区基础信息视图对象 park_basic_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ParkBasicInfo.class)
public class ParkBasicInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 基础资料/标题名称
     */
    @ExcelProperty(value = "基础资料/标题名称")
    private String basicDataTitleName;

    /**
     * 园区概况内容
     */
    @ExcelProperty(value = "园区概况内容")
    private String parkOverviewContent;

    /**
     * 基础资料/附件【5个】
     */
    private String basicDataAttachment;

    /**
     * 园区规划/标题名称
     */
    @ExcelProperty(value = "园区规划/标题名称")
    private String parkPlanningTitleName;

    /**
     * 园区规划内容
     */
    @ExcelProperty(value = "园区规划内容")
    private String parkPlanningContent;

    /**
     * 园区规划/附件【5个】
     */
    @ExcelProperty(value = "园区规划/附件【5个】")
    private String parkPlanningAttachment;

    /**
     * 安全风险防控/园区名称
     */
    @ExcelProperty(value = "安全风险防控/园区名称")
    private String parkName;

    /**
     * 安全风险防控/所在地区
     */
    @ExcelProperty(value = "安全风险防控/所在地区")
    private String location;

    /**
     * 安全风险防控/认定公布时间
     */
    @ExcelProperty(value = "安全风险防控/认定公布时间")
    private Date recognitionAnnouncementTime;

    /**
     * 安全风险防控/安全评估风险等级：1=A级；2=B级；2=C级；4=D级
     */
    @ExcelProperty(value = "安全风险防控/安全评估风险等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "park_basic_info_safety_assessment_risk_level")
    private Long safetyAssessmentRiskLevel;

    /**
     * 安全风险防控/聚集区安全管理机构
     */
    @ExcelProperty(value = "安全风险防控/聚集区安全管理机构")
    private String clusterSafetyManagementAgency;

    /**
     * 安全风险防控/园区联系人
     */
    @ExcelProperty(value = "安全风险防控/园区联系人")
    private String parkContactPerson;

    /**
     * 安全风险防控/电话
     */
    @ExcelProperty(value = "安全风险防控/电话")
    private String phoneNumber;

    /**
     * 安全风险防控/联系人手机号
     */
    @ExcelProperty(value = "安全风险防控/联系人手机号")
    private Long contactMobileNumber;

    /**
     * 安全风险防控/E-mail
     */
    @ExcelProperty(value = "安全风险防控/E-mail")
    private String email;

    /**
     * 安全风险防控/附件【5个】
     */
    private String attachment;

    /**
     * 产业产值信息/产值规模(亿元)
     */
    @ExcelProperty(value = "产业产值信息/产值规模(亿元)")
    private BigDecimal outputValueScale;

    /**
     * 产业产值信息/化工企业数量
     */
    @ExcelProperty(value = "产业产值信息/化工企业数量")
    private Long chemicalEnterpriseCount;

    /**
     * 产业产值信息/拟建在建化工项目数量
     */
    @ExcelProperty(value = "产业产值信息/拟建在建化工项目数量")
    private Long chemicalProjectCount;

    /**
     * 产业产值信息/重大危险源数量
     */
    @ExcelProperty(value = "产业产值信息/重大危险源数量")
    private Long majorHazardCount;

    /**
     * 产业产值信息/近三年平均产值增速
     */
    @ExcelProperty(value = "产业产值信息/近三年平均产值增速")
    private BigDecimal avgOutputGrowth;

    /**
     * 规划及管理信息/是否已制定总体规划：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/是否已制定总体规划", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long hasMasterPlan;

    /**
     * 规划及管理信息/是否已制定产业规划：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/是否已制定产业规划", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long hasIndustryPlan;

    /**
     * 规划及管理信息/是否已制定项目安全准入条件：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/是否已制定项目安全准入条件", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long safetyEntryCriteria;

    /**
     * 规划及管理信息/'四至'范围是否清晰：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/'四至'范围是否清晰", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long fourBoundaries;

    /**
     * 规划及管理信息/是否有明确的管理机构：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/是否有明确的管理机构", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long managementAgency;

    /**
     * 规划及管理信息/专业安全监管人员数量及是否符合要求：1=是0=否
     */
    @ExcelProperty(value = "规划及管理信息/专业安全监管人员数量及是否符合要求", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long safetySupervisorsCount;

    /**
     * 安全风险管控数字化智能化建设现状/是否建有安全风险管控数字化平台：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/是否建有安全风险管控数字化平台", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long digitalSafetyPlatform;

    /**
     * 安全风险管控数字化智能化建设现状/企业与园区之间是否建有专线：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/企业与园区之间是否建有专线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long dedicatedLine;

    /**
     * 安全风险管控数字化智能化建设现状/是否建有专用机房：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/是否建有专用机房", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long dedicatedServerRoom;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否已实现封闭化：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/园区是否已实现封闭化", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long closedManagement;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否建立管理系统：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/园区是否建立管理系统", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long managementSystem;

    /**
     * 安全风险管控数字化智能化建设现状/园区是否实现物料、人员、车辆全过程监管：1=是0=否
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/园区是否实现物料、人员、车辆全过程监管", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long fullProcessSupervision;

    /**
     * 安全风险管控数字化智能化建设现状/园区内企业安全风险管控数字化智能化建设情况
     */
    @ExcelProperty(value = "安全风险管控数字化智能化建设现状/园区内企业安全风险管控数字化智能化建设情况")
    private String digitalSmartConstruction;

    /**
     * 建设计划/拟投入资金(万元)
     */
    @ExcelProperty(value = "建设计划/拟投入资金(万元)")
    private BigDecimal plannedInvestment;

    /**
     * 建设计划/资金来源
     */
    @ExcelProperty(value = "建设计划/资金来源")
    private String fundingSource;

    /**
     * 建设计划/建设计划
     */
    @ExcelProperty(value = "建设计划/建设计划")
    private String constructionPlan;

    /**
     * 各级意见/园区意见
     */
    @ExcelProperty(value = "各级意见/园区意见")
    private String parkOpinion;

    /**
     * 各级意见/市级部门意见
     */
    @ExcelProperty(value = "各级意见/市级部门意见")
    private String cityDepartmentOpinion;

    /**
     * 各级意见/省级部门意见
     */
    @ExcelProperty(value = "各级意见/省级部门意见")
    private String provincialDepartmentOpinion;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 坐标面
     */
    private String geo;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
