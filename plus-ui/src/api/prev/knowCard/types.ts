export interface KnowCardVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId: string | number;

  /**
   * 应知卡名称
   */
  knowName: string;

  /**
   * 承诺人
   */
  knower: string;

  /**
   * 所属岗位
   */
  position: string;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
   */
  riskLevel: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface KnowCardForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 应知卡名称
   */
  knowName?: string;

  /**
   * 承诺人
   */
  knower?: string;

  /**
   * 所属岗位
   */
  position?: string;

  /**
   * 制卡时间
   */
  knowDate?: string;

  /**
   * 主要危险有害因素
   */
  hazardous?: string;

  /**
   * 易导致事故风险
   */
  accidentRisk?: string | number;

  /**
   * 应知卡附件
   */
  file?: string;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
   */
  riskLevel?: number;

  /**
   * 风险管控措施
   */
  riskMeasure?: string;

  /**
   * 应急处置对策
   */
  emergencyMeasures?: string;

  /**
   * 安全警示标示1=指示标志；2=警示作业安全警示标志；3=逃生避难警示标志；4=风向警示标志
   */
  safetyWarningSign?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface KnowCardQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 应知卡名称
   */
  knowName?: string;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
   */
  riskLevel?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
