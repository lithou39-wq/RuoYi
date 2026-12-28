export interface RecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 关联执法检查计划ID
   */
  enforcementId: string | number;

  /**
   * 执法检查人员ID
   */
  lawEnforcementOfficalsId: string | number;

  /**
   * 执法检查日期
   */
  lawEnforcementDate: string;

  /**
   * 执法检查情况描述
   */
  lawEnforcementContent: string;

  /**
   * 是否执法1=是0=否
   */
  isLawEnforcement: number;

  /**
   * 是否责令停产整顿1=是0=否
   */
  isSuspendReorganization: number;

  /**
   * 是否提请关闭1=是0=否
   */
  isRequestClose: number;

  /**
   * 是否给予经济处罚1=是0=否
   */
  isEconomicPenalty: number;

}

export interface RecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 关联执法检查计划ID
   */
  enforcementId?: string | number;

  /**
   * 执法检查人员ID
   */
  lawEnforcementOfficalsId?: string | number;

  /**
   * 执法检查日期
   */
  lawEnforcementDate?: string;

  /**
   * 执法检查情况描述
   */
  lawEnforcementContent?: string;

  /**
   * 是否执法1=是0=否
   */
  isLawEnforcement?: number;

  /**
   * 是否责令停产整顿1=是0=否
   */
  isSuspendReorganization?: number;

  /**
   * 是否提请关闭1=是0=否
   */
  isRequestClose?: number;

  /**
   * 是否给予经济处罚1=是0=否
   */
  isEconomicPenalty?: number;

  /**
   * 是否立案1=是0=否
   */
  register?: string;

  /**
   * 罚款金额（元）
   */
  fineAmount?: number;

  /**
   * 查封扣押决定书（附件）
   */
  sealConfiscationDecision?: string;

  /**
   * 调查询问笔录（附件）
   */
  inquiryRecord?: string;

  /**
   * 行政当场处罚决定书（附件）
   */
  administrativeOnsitePenaltyDecision?: string;

  /**
   * 执法检查现场照片
   */
  enforcePic?: string;

}

export interface RecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 关联执法检查计划ID
   */
  enforcementId?: string | number;

  /**
   * 执法检查人员ID
   */
  lawEnforcementOfficalsId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
