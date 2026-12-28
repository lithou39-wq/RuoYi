export interface DangerEvaluationVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 报告名称
   */
  reportName: string;

  /**
   * 重大危险源id
   */
  dangerId: string | number;

  /**
   * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
   */
  certificateType: number;

  /**
   * 报告生效日期
   */
  regtime: string;

  /**
   * 有效时间
   */
  endtime: string;

  /**
   * 评价/评估机构名称
   */
  organizationName: string;

  /**
   * 经办人
   */
  agentName: string;

  /**
   * 联系方式
   */
  contactPhone: string;

}

export interface DangerEvaluationForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 报告名称
   */
  reportName?: string;

  /**
   * 重大危险源id
   */
  dangerId?: string | number;

  /**
   * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
   */
  certificateType?: number;

  /**
   * 报告生效日期
   */
  regtime?: string;

  /**
   * 有效时间
   */
  endtime?: string;

  /**
   * 评价/评估机构名称
   */
  organizationName?: string;

  /**
   * 经办人
   */
  agentName?: string;

  /**
   * 联系方式
   */
  contactPhone?: string;

  /**
   * 报告附件
   */
  attachment?: string;

}

export interface DangerEvaluationQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 报告名称
   */
  reportName?: string;

  /**
   * 重大危险源id
   */
  dangerId?: string | number;

  /**
   * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
   */
  certificateType?: number;

  /**
   * 评价机构
   */
  organizationName?: string;

  /**
   * 经办人
   */
  agentName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
