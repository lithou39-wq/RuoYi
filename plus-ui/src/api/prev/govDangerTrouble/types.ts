export interface GovDangerTroubleVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 隐患id
   */
  troubleId: string | number;

  /**
   * 隐患名称
   */
  troubleName: string;

  /**
   * 专项检查任务ID
   */
  govTaskId: string | number;

  /**
   * 专项检查任务
   */
  govTaskName: string;

  /**
   * 专项检查项ID
   */
  govCheckItemId: string | number;

  /**
   * 专项检查项
   */
  govCheckItemName: string;

  /**
   * 检查项评分细ID
   */
  govCheckScoreId: string | number;

  /**
   * 专项检查项评分细
   */
  govCheckScore: string;

  /**
   * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
   */
  checkType: number;

  /**
   * 检查时间
   */
  checkDate: string;

  /**
   * 罚款金额，单位:元
   */
  checkPay: number;

  /**
   * 危害类型1 = 事故隐患；2 = 火灾隐患
   */
  harmType: string;

}

export interface GovDangerTroubleForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 隐患id
   */
  troubleId?: string | number;

  /**
   * 隐患名称
   */
  troubleName?: string;

  /**
   * 专项检查任务ID
   */
  govTaskId?: string | number;

  /**
   * 专项检查任务
   */
  govTaskName?: string;

  /**
   * 专项检查项ID
   */
  govCheckItemId?: string | number;

  /**
   * 专项检查项
   */
  govCheckItemName?: string;

  /**
   * 检查项评分细ID
   */
  govCheckScoreId?: string | number;

  /**
   * 专项检查项评分细
   */
  govCheckScore?: string;

  /**
   * 检查类型1 = 企业自查；2 = 市级及以下检查；3 = 省级检查4 = 部级检查
   */
  checkType?: number;

  /**
   * 检查时间
   */
  checkDate?: string;

  /**
   * 罚款金额，单位:元
   */
  checkPay?: number;

  /**
   * 危害类型1 = 事故隐患；2 = 火灾隐患
   */
  harmType?: string;

}

export interface GovDangerTroubleQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 隐患id
   */
  troubleId?: string | number;

  /**
   * 专项检查任务ID
   */
  govTaskId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
