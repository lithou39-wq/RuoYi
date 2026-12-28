export interface PromiseCardVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId: string | number;

  /**
   * 承诺卡名称
   */
  promiseName: string;

  /**
   * 承诺人
   */
  promiser: string;

  /**
   * 主管领导
   */
  leader: string;

  /**
   * 所属岗位
   */
  position: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface PromiseCardForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 承诺卡名称
   */
  promiseName?: string;

  /**
   * 承诺人
   */
  promiser?: string;

  /**
   * 主管领导
   */
  leader?: string;

  /**
   * 所属岗位
   */
  position?: string;

  /**
   * 承诺时间
   */
  promiseDate?: string;

  /**
   * 承诺事项
   */
  commitments?: string;

  /**
   * 承诺内容
   */
  content?: string;

  /**
   * 承诺卡附件
   */
  file?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface PromiseCardQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 承诺卡名称
   */
  promiseName?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
