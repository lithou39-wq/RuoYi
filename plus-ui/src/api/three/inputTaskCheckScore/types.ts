export interface InputTaskCheckScoreVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 省厅下发专项检查项细分ID
   */
  scoreId: string | number;

  /**
   * 任务ID 
   */
  taskId: string | number;

  /**
   * 排查项ID
   */
  checkItemId: string | number;

  /**
   * 是否为否决项1=是0=否
   */
  isReject: number;

  /**
   * 扣分分值
   */
  deductPoint: number;

  /**
   * 扣分说明
   */
  deductiIlustrate: string;

  /**
   * 检查依据
   */
  checkBasis: string;

  /**
   * 适用场所
   */
  applicablePlace: string;

}

export interface InputTaskCheckScoreForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 省厅下发专项检查项细分ID
   */
  scoreId?: string | number;

  /**
   * 任务ID 
   */
  taskId?: string | number;

  /**
   * 排查项ID
   */
  checkItemId?: string | number;

  /**
   * 是否为否决项1=是0=否
   */
  isReject?: number;

  /**
   * 扣分分值
   */
  deductPoint?: number;

  /**
   * 扣分说明
   */
  deductiIlustrate?: string;

  /**
   * 检查依据
   */
  checkBasis?: string;

  /**
   * 适用场所
   */
  applicablePlace?: string;

}

export interface InputTaskCheckScoreQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
