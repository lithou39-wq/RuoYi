export interface InstrumentVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 设备编号
   */
  equipmentCode: string;

  /**
   * 仪表名称
   */
  instrumentName: string;

  /**
   * 仪表编号
   */
  instrumentCode: string;

  /**
   * 安装时间
   */
  instrumentDate: string;

  /**
   * 仪表状态1=启用0=停用
   */
  instrumentStatus: number;

}

export interface InstrumentForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 设备编号
   */
  equipmentCode?: string;

  /**
   * 仪表名称
   */
  instrumentName?: string;

  /**
   * 仪表编号
   */
  instrumentCode?: string;

  /**
   * 仪表位置
   */
  instrumentLocation?: string;

  /**
   * 安装时间
   */
  instrumentDate?: string;

  /**
   * 仪表状态1=启用0=停用
   */
  instrumentStatus?: number;

  /**
   * 仪表品牌
   */
  instrumentBrand?: string;

  /**
   * 仪表型号
   */
  instrumentModel?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface InstrumentQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 设备编号
   */
  equipmentCode?: string;

  /**
   * 仪表名称
   */
  instrumentName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
