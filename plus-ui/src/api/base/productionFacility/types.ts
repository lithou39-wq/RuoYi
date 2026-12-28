export interface ProductionFacilityVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 生产装置名称
   */
  productionFacilityName: string;

  /**
   * 生产装置编码
   */
  productionFacilityCode: string;

  /**
   * 运行状态
   */
  runningStatus: number;

  /**
   * 涉及重大危险源
   */
  dangerId: string | number;

  /**
   * 是否关键装置
   */
  isKeyImport: number;

  /**
   * 涉及危化品
   */
  sdsId: string | number;

  /**
   * 涉及重点工艺
   */
  processId: string | number;

  /**
   * 关联设备
   */
  equipmentId: string | number;

}

export interface ProductionFacilityForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 生产装置名称
   */
  productionFacilityName?: string;

  /**
   * 生产装置编码
   */
  productionFacilityCode?: string;

  /**
   * 涉及重大危险源
   */
  dangerId?: string | number;

  /**
   * 投用时间
   */
  useDate?: string;

  /**
   * 运行状态:0=停用1=在用
   */
  runningStatus?: number;

  /**
   * 是否关键装置:0=否1=是
   */
  isKeyImport?: number;

  /**
   * 生产能力
   */
  productionCapacity?: string;

  /**
   * 位置信息
   */
  location?: string;

  /**
   * 涉及危化品
   */
  sdsId?: string | number;

  /**
   * 涉及重点工艺
   */
  processId?: string | number;

  /**
   * 自动化控制方式
   */
  autoControlMethod?: string;

  /**
   * 总控开关状态指标编码
   */
  mainSwitchStatusTargetCode?: string;

  /**
   * 旁路总开关指标编码
   */
  bypassSwitchTotalTargetCode?: string;

  /**
   * 装置功能
   */
  function?: string;

  /**
   * 联锁数量
   */
  interlockingCount?: number;

  /**
   * 关联设备
   */
  equipmentId?: string | number;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface ProductionFacilityQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 生产装置名称
   */
  productionFacilityName?: string;

  /**
   * 生产装置编码
   */
  productionFacilityCode?: string;

  /**
   * 涉及重大危险源
   */
  dangerId?: string | number;

  /**
   * 运行状态:0=停用1=在用
   */
  runningStatus?: number;

  /**
   * 是否关键装置:0=否1=是
   */
  isKeyImport?: number;

  /**
   * 涉及危化品
   */
  sdsId?: string | number;

  /**
   * 涉及重点工艺
   */
  processId?: string | number;

  /**
   * 关联设备
   */
  equipmentId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
