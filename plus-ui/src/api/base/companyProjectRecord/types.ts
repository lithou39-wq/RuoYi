export interface CompanyProjectRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 项目名称
   */
  projectName: string;

  /**
   * 项目类型:0=新建1=改建2= 扩建
   */
  projectType: number;

  /**
   * 装置编码
   */
  deviceCode: string;

  /**
   * 装置名称
   */
  deviceName: string;

  /**
   * 项目开始日期
   */
  projectBeginDate: string;

  /**
   * 项目结束日期
   */
  projectEndDate: string;

  /**
   * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
   */
  projectStatus: number;

}

export interface CompanyProjectRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 项目类型:0=新建1=改建2= 扩建
   */
  projectType?: number;

  /**
   * 装置编码
   */
  deviceCode?: string;

  /**
   * 装置名称
   */
  deviceName?: string;

  /**
   * 项目总投资(万元)
   */
  projectTotalInvestment?: number;

  /**
   * 项目建设地点
   */
  projectBuildAddress?: string;

  /**
   * 项目施工单位
   */
  projectBuildUnit?: string;

  /**
   * 项目开始日期
   */
  projectBeginDate?: string;

  /**
   * 项目结束日期
   */
  projectEndDate?: string;

  /**
   * 项目描述
   */
  projectDesc?: string;

  /**
   * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
   */
  projectStatus?: number;

  /**
   * 立项申请日期
   */
  approvalApplyDate?: string;

  /**
   * 立项通过日期
   */
  approvalPassDate?: string;

  /**
   * 立项批复附件
   */
  approvlFile?: string;

  /**
   * 设计开始日期
   */
  designBeginDate?: string;

  /**
   * 设计结束日期
   */
  designEndDate?: string;

  /**
   * 设计方案附件
   */
  designFile?: string;

  /**
   * 建设施工开始日期
   */
  buildBeginDate?: string;

  /**
   * 建设施工结束日期
   */
  buildEndDate?: string;

  /**
   * 建设施工过程报告附件
   */
  buildFile?: string;

  /**
   * 试生产开始日期
   */
  testProductionBeginDate?: string;

  /**
   * 试生产结束日期
   */
  testProductionEndDate?: string;

  /**
   * 
试生产阶段报告
   */
  testProductionFile?: string;

  /**
   * 验收开始日期
   */
  acceptanceBeginDate?: string;

  /**
   * 验收结束日期
   */
  acceptanceEndDate?: string;

  /**
   * 验收评价报告附件
   */
  acceptanceFile?: string;

  /**
   * 立项审批状态:0=待审批1=已审批
   */
  approvalStatus?: number;

  /**
   * 设计审批状态:0=待审批1=已审批
   */
  designStatus?: number;

  /**
   * 建设施工审批状态:0=待审批1=已审批
   */
  buildStatus?: number;

  /**
   * 试生产审核状态:0=待审批1=已审批
   */
  testProductionStatus?: number;

  /**
   * 验收审核状态:0=待审批1=已审批
   */
  acceptanceStatus?: number;

}

export interface CompanyProjectRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 项目类型:0=新建1=改建2= 扩建
   */
  projectType?: number;

  /**
   * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
   */
  projectStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
