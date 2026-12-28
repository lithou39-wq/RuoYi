export interface EmeAccidenttResubmitVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 事故id
   */
  accidentId: string | number;

  /**
   * 事故最新情况
   */
  accidentLastSituation: string | number;

  /**
   * 影响半径(米)
   */
  radiusInfluence: number;

  /**
   * 经济损失(万元)
   */
  lossEconomic: number;

  /**
   * 损失程度描述
   */
  lossDegreeDesc: string;

}

export interface EmeAccidenttResubmitForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 事故id
   */
  accidentId?: string | number;

  /**
   * 事故现场图片
   */
  accidentPic?: string | number;

  /**
   * 事故最新情况
   */
  accidentLastSituation?: string | number;

  /**
   * 死亡人数
   */
  deathToll?: number;

  /**
   * 重伤人数
   */
  seriouslyInjuredNumber?: number;

  /**
   * 轻伤人数
   */
  minorInjuriesNumber?: number;

  /**
   * 失踪人数
   */
  missingNumber?: number;

  /**
   * 受困人数
   */
  trappedNumber?: number;

  /**
   * 影响半径(米)
   */
  radiusInfluence?: number;

  /**
   * 经济损失(万元)
   */
  lossEconomic?: number;

  /**
   * 损失程度描述
   */
  lossDegreeDesc?: string;

}

export interface EmeAccidenttResubmitQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 事故id
   */
  accidentId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
