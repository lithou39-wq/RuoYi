export interface BasicInfoVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 基础资料/标题名称
   */
  basicDataTitleName: string;

  /**
   * 园区概况内容
   */
  parkOverviewContent: string;

  /**
   * 基础资料/附件【5个】
   */
  basicDataAttachment: string;

  /**
   * 园区规划/标题名称
   */
  parkPlanningTitleName: string;

  /**
   * 园区规划内容
   */
  parkPlanningContent: string;

  /**
   * 园区规划/附件【5个】
   */
  parkPlanningAttachment: string;

  /**
   * 安全风险防控/园区名称
   */
  parkName: string;

  /**
   * 安全风险防控/所在地区
   */
  location: string;

  /**
   * 安全风险防控/认定公布时间
   */
  recognitionAnnouncementTime: string;

  /**
   * 安全风险防控/安全评估风险等级：1=A级；2=B级；2=C级；4=D级
   */
  safetyAssessmentRiskLevel: number;

  /**
   * 安全风险防控/聚集区安全管理机构
   */
  clusterSafetyManagementAgency: string;

  /**
   * 安全风险防控/园区联系人
   */
  parkContactPerson: string;

  /**
   * 安全风险防控/电话
   */
  phoneNumber: string;

  /**
   * 安全风险防控/联系人手机号
   */
  contactMobileNumber: number;

  /**
   * 安全风险防控/E-mail
   */
  email: string;

  /**
   * 安全风险防控/附件【5个】
   */
  attachment: string;

  /**
   * 产业产值信息/产值规模(亿元)
   */
  outputValueScale: number;

  /**
   * 产业产值信息/化工企业数量
   */
  chemicalEnterpriseCount: number;

  /**
   * 产业产值信息/拟建在建化工项目数量
   */
  chemicalProjectCount: number;

  /**
   * 产业产值信息/重大危险源数量
   */
  majorHazardCount: number;

  /**
   * 产业产值信息/近三年平均产值增速
   */
  avgOutputGrowth: number;

  /**
   * 规划及管理信息/是否已制定总体规划：1=是0=否
   */
  hasMasterPlan: number;

  /**
   * 规划及管理信息/是否已制定产业规划：1=是0=否
   */
  hasIndustryPlan: number;

  /**
   * 规划及管理信息/是否已制定项目安全准入条件：1=是0=否
   */
  safetyEntryCriteria: number;

  /**
   * 规划及管理信息/'四至'范围是否清晰：1=是0=否
   */
  fourBoundaries: number;

  /**
   * 规划及管理信息/是否有明确的管理机构：1=是0=否
   */
  managementAgency: number;

  /**
   * 规划及管理信息/专业安全监管人员数量及是否符合要求：1=是0=否
   */
  safetySupervisorsCount: number;

  /**
   * 安全风险管控数字化智能化建设现状/是否建有安全风险管控数字化平台：1=是0=否
   */
  digitalSafetyPlatform: number;

  /**
   * 安全风险管控数字化智能化建设现状/企业与园区之间是否建有专线：1=是0=否
   */
  dedicatedLine: number;

  /**
   * 安全风险管控数字化智能化建设现状/是否建有专用机房：1=是0=否
   */
  dedicatedServerRoom: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否已实现封闭化：1=是0=否
   */
  closedManagement: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否建立管理系统：1=是0=否
   */
  managementSystem: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否实现物料、人员、车辆全过程监管：1=是0=否
   */
  fullProcessSupervision: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区内企业安全风险管控数字化智能化建设情况
   */
  digitalSmartConstruction: string;

  /**
   * 建设计划/拟投入资金(万元)
   */
  plannedInvestment: number;

  /**
   * 建设计划/资金来源
   */
  fundingSource: string;

  /**
   * 建设计划/建设计划
   */
  constructionPlan: string;

  /**
   * 各级意见/园区意见
   */
  parkOpinion: string;

  /**
   * 各级意见/市级部门意见
   */
  cityDepartmentOpinion: string;

  /**
   * 各级意见/省级部门意见
   */
  provincialDepartmentOpinion: string;

  /**
   * 坐标
   */
  geo: string;
}

export interface BasicInfoForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 基础资料/标题名称
   */
  basicDataTitleName?: string;

  /**
   * 园区概况内容
   */
  parkOverviewContent?: string;

  /**
   * 基础资料/附件【5个】
   */
  basicDataAttachment?: string;

  /**
   * 园区规划/标题名称
   */
  parkPlanningTitleName?: string;

  /**
   * 园区规划内容
   */
  parkPlanningContent?: string;

  /**
   * 园区规划/附件【5个】
   */
  parkPlanningAttachment?: string;

  /**
   * 安全风险防控/园区名称
   */
  parkName?: string;

  /**
   * 安全风险防控/所在地区
   */
  location?: string;

  /**
   * 安全风险防控/认定公布时间
   */
  recognitionAnnouncementTime?: string;

  /**
   * 安全风险防控/安全评估风险等级：1=A级；2=B级；2=C级；4=D级
   */
  safetyAssessmentRiskLevel?: number;

  /**
   * 安全风险防控/聚集区安全管理机构
   */
  clusterSafetyManagementAgency?: string;

  /**
   * 安全风险防控/园区联系人
   */
  parkContactPerson?: string;

  /**
   * 安全风险防控/电话
   */
  phoneNumber?: string;

  /**
   * 安全风险防控/联系人手机号
   */
  contactMobileNumber?: number;

  /**
   * 安全风险防控/E-mail
   */
  email?: string;

  /**
   * 安全风险防控/附件【5个】
   */
  attachment?: string;

  /**
   * 产业产值信息/产值规模(亿元)
   */
  outputValueScale?: number;

  /**
   * 产业产值信息/化工企业数量
   */
  chemicalEnterpriseCount?: number;

  /**
   * 产业产值信息/拟建在建化工项目数量
   */
  chemicalProjectCount?: number;

  /**
   * 产业产值信息/重大危险源数量
   */
  majorHazardCount?: number;

  /**
   * 产业产值信息/近三年平均产值增速
   */
  avgOutputGrowth?: number;

  /**
   * 规划及管理信息/是否已制定总体规划：1=是0=否
   */
  hasMasterPlan?: number;

  /**
   * 规划及管理信息/是否已制定产业规划：1=是0=否
   */
  hasIndustryPlan?: number;

  /**
   * 规划及管理信息/是否已制定项目安全准入条件：1=是0=否
   */
  safetyEntryCriteria?: number;

  /**
   * 规划及管理信息/'四至'范围是否清晰：1=是0=否
   */
  fourBoundaries?: number;

  /**
   * 规划及管理信息/是否有明确的管理机构：1=是0=否
   */
  managementAgency?: number;

  /**
   * 规划及管理信息/专业安全监管人员数量及是否符合要求：1=是0=否
   */
  safetySupervisorsCount?: number;

  /**
   * 安全风险管控数字化智能化建设现状/是否建有安全风险管控数字化平台：1=是0=否
   */
  digitalSafetyPlatform?: number;

  /**
   * 安全风险管控数字化智能化建设现状/企业与园区之间是否建有专线：1=是0=否
   */
  dedicatedLine?: number;

  /**
   * 安全风险管控数字化智能化建设现状/是否建有专用机房：1=是0=否
   */
  dedicatedServerRoom?: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否已实现封闭化：1=是0=否
   */
  closedManagement?: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否建立管理系统：1=是0=否
   */
  managementSystem?: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区是否实现物料、人员、车辆全过程监管：1=是0=否
   */
  fullProcessSupervision?: number;

  /**
   * 安全风险管控数字化智能化建设现状/园区内企业安全风险管控数字化智能化建设情况
   */
  digitalSmartConstruction?: string;

  /**
   * 建设计划/拟投入资金(万元)
   */
  plannedInvestment?: number;

  /**
   * 建设计划/资金来源
   */
  fundingSource?: string;

  /**
   * 建设计划/建设计划
   */
  constructionPlan?: string;

  /**
   * 各级意见/园区意见
   */
  parkOpinion?: string;

  /**
   * 各级意见/市级部门意见
   */
  cityDepartmentOpinion?: string;

  /**
   * 各级意见/省级部门意见
   */
  provincialDepartmentOpinion?: string;

  /**
   * 坐标
   */
  geo?: string;

}

export interface BasicInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
