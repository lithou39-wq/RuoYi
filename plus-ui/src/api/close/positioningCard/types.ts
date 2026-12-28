export interface PositioningCardVO {
  /**
   *
   */
  id: string | number;

  /**
   * 定位卡名称
   */
  cardName: string;

  /**
   * 定位卡编码
   */
  cardCode: string;

  /**
   * 定位卡电量
   */
  power: number;

  /**
   * 在线状态
   */
  onlineStatus: number;

  /**
   * 定位卡状态:0=未绑卡1=已绑卡【默认:未绑卡】
   */
  bindStatus: number;

  /**
   * 坐标点
   */
  geo: string;

  /**
   * 部门id
   */
  deptId: string | number;
}

export interface PositioningCardForm extends BaseEntity {
  /**
   *
   */
  id?: string | number;

  /**
   * 定位卡名称
   */
  cardName?: string;

  /**
   * 定位卡编码
   */
  cardCode?: string;

  /**
   * 定位卡电量
   */
  power?: number;

  /**
   * 在线状态
   */
  onlineStatus?: number;

  /**
   * 定位卡状态:0=未绑卡1=已绑卡【默认:未绑卡】
   */
  bindStatus?: number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;
}

export interface PositioningCardQuery extends PageQuery {
  /**
   * 定位卡名称
   */
  cardName?: string;

  /**
   * 定位卡编码
   */
  cardCode?: string;

  /**
   * 定位卡电量
   */
  power?: number;

  /**
   * 在线状态
   */
  onlineStatus?: number;

  /**
   * 定位卡状态:0=未绑卡1=已绑卡【默认:未绑卡】
   */
  bindStatus?: number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
