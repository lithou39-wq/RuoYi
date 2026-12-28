export interface InstrumentDataVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 设备编号
   */
  equipmentCode: string;

  /**
   * 仪表编号
   */
  instrumentCode: string;

  /**
   * 抄表时间
   */
  instrumentDate: string;

  /**
   * 表值
   */
  clock: string;

}

export interface InstrumentDataForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 设备编号
   */
  equipmentCode?: string;

  /**
   * 仪表编号
   */
  instrumentCode?: string;

  /**
   * 抄表时间
   */
  instrumentDate?: string;

  /**
   * 表值
   */
  clock?: string;

}

export interface InstrumentDataQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 设备编号
   */
  equipmentCode?: string;

  /**
   * 仪表编号
   */
  instrumentCode?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
