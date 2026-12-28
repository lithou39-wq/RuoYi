export interface CarBlackVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 所属车辆
   */
  carId: string | number;

  /**
   * 生效时间
   */
  startDate: string;

  /**
   * 结束时间
   */
  endDate: string;

  /**
   * 加入黑名单原因
   */
  reason: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface CarBlackForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 所属车辆
   */
  carId?: string | number;

  /**
   * 生效时间
   */
  startDate?: string;

  /**
   * 结束时间
   */
  endDate?: string;

  /**
   * 加入黑名单原因
   */
  reason?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface CarBlackQuery extends PageQuery {

  /**
   * 所属车辆
   */
  carId?: string | number;

  /**
   * 生效时间
   */
  startDate?: string;

  /**
   * 结束时间
   */
  endDate?: string;

  /**
   * 加入黑名单原因
   */
  reason?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
