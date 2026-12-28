export interface PersonLocationVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 人员ID
   */
  personId: string | number;

  /**
   * 人员名称
   */
  personName: string;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType: number;

  /**
   * 采集时间
   */
  time: string;

  /**
   * 楼层
   */
  floorNo: number;

  /**
   * 海拔(米)
   */
  altitude: number;

  /**
   * 速度(m/s)
   */
  speed: number;

  /**
   * 方向,正北 0,正东 90,正南180,正西270,范围
   */
  direction: string;

}

export interface PersonLocationForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 人员ID
   */
  personId?: string | number;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 采集时间
   */
  time?: string;

  /**
   * 楼层
   */
  floorNo?: number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 海拔(米)
   */
  altitude?: number;

  /**
   * 速度(m/s)
   */
  speed?: number;

  /**
   * 方向,正北 0,正东 90,正南180,正西270,范围
   */
  direction?: string;

}

export interface PersonLocationQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
