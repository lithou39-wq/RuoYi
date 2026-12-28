export interface RiskDistributionMapVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 
   */
  distributionMapName: string;

  /**
   * 
   */
  distributionMapPic: string;

}

export interface RiskDistributionMapForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 
   */
  distributionMapName?: string;

  /**
   * 
   */
  distributionMapPic?: string;

}

export interface RiskDistributionMapQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
