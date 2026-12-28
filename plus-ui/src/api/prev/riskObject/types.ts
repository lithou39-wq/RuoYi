export interface RiskObjectVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析对象名称
   */
  riskObjectName: string;

  /**
   * 是否重大危险源
   */
  isDanger: number;

  /**
   * 重大危险源ID
   */
  dangerId: string | number;

  /**
   * 重大危险源编码
   */
  hazardCode: string;

  /**
   * 责任人
   */
  hazardLiablePerson: number;

  /**
   * 危险源责任部门
   */
  hazardDept: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
   */
  riskLevel: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface RiskObjectForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析对象名称
   */
  riskObjectName?: string;

  /**
   * 是否重大危险源
   */
  isDanger?: number;

  /**
   * 重大危险源ID
   */
  dangerId?: string | number;

  /**
   * 重大危险源编码
   */
  hazardCode?: string;

  /**
   * 责任人
   */
  hazardLiablePerson?: number;

  /**
   * 危险源责任部门
   */
  hazardDept?: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
   */
  riskLevel?: number;

  /**
   * 坐标面
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface RiskObjectQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析对象名称
   */
  riskObjectName?: string;

  /**
   * 是否重大危险源
   */
  isDanger?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
