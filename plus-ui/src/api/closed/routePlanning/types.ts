export interface RoutePlanningVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 路线名称
   */
  name: string;

  /**
   * 车辆时速限制(km/h)
   */
  speedLimit: number;

  /**
   * 路线颜色
   */
  color: string;

  /**
   * 是否开启路线偏移
   */
  isRouteOffset: number;

  /**
   * 路线偏移时间(分钟)
   */
  offsetTime: number;

  /**
   * 坐标面
   */
  geo: string;

  /**
   * 路线状态
   */
  status: number;

}

export interface RoutePlanningForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 路线名称
   */
  name?: string;

  /**
   * 车辆时速限制(km/h)
   */
  speedLimit?: number;

  /**
   * 路线颜色
   */
  color?: string;

  /**
   * 是否开启路线偏移
   */
  isRouteOffset?: number;

  /**
   * 路线偏移时间(分钟)
   */
  offsetTime?: number;

  /**
   * 坐标面
   */
  geo?: string;

  /**
   * 路线状态
   */
  status?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface RoutePlanningQuery extends PageQuery {

  /**
   * 路线名称
   */
  name?: string;

  /**
   * 车辆时速限制(km/h)
   */
  speedLimit?: number;

  /**
   * 路线颜色
   */
  color?: string;

  /**
   * 是否开启路线偏移
   */
  isRouteOffset?: number;

  /**
   * 路线偏移时间(分钟)
   */
  offsetTime?: number;

  /**
   * 路线状态
   */
  status?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
