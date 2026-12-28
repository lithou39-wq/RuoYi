export interface StatisticsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 汇总时间
   */
  statisticsDate: string;

  /**
   * 汇总编号
   */
  consumptionCode: string;

  /**
   * 周期1=年2=月3=日
   */
  sCucle: number;

  /**
   * 耗水量/万立方米
   */
  consumptionWater: number;

  /**
   * 耗电量/万千瓦时
   */
  consumptionWire: number;

  /**
   * 耗煤量/万吨
   */
  consumptionCoal: number;

  /**
   * 耗气量/万立方米
   */
  consumptionGas: number;

  /**
   * 耗热量/万吨
   */
  consumptionHeat: number;

  /**
   * 能耗(标煤)/ 万吨
   */
  consumptionEc: number;

  /**
   * 中水回用率(%)
   */
  consumptionRwater: number;

}

export interface StatisticsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 汇总时间
   */
  statisticsDate?: string;

  /**
   * 汇总编号
   */
  consumptionCode?: string;

  /**
   * 周期1=年2=月3=日
   */
  sCucle?: number;

  /**
   * 耗水量/万立方米
   */
  consumptionWater?: number;

  /**
   * 耗电量/万千瓦时
   */
  consumptionWire?: number;

  /**
   * 耗煤量/万吨
   */
  consumptionCoal?: number;

  /**
   * 耗气量/万立方米
   */
  consumptionGas?: number;

  /**
   * 耗热量/万吨
   */
  consumptionHeat?: number;

  /**
   * 能耗(标煤)/ 万吨
   */
  consumptionEc?: number;

  /**
   * 中水回用率(%)
   */
  consumptionRwater?: number;

}

export interface StatisticsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 汇总编号
   */
  consumptionCode?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
