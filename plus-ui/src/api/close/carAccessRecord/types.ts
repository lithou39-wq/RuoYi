export interface CarAccessRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 卡口名称
   */
  barriergateName: string;

  /**
   * 车辆名称
   */
  carNo: string;

  /**
   * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
   */
  carType: number;

  /**
   * 车辆颜色
   */
  carColor: string;

  /**
   * 进出类型1=进2出
   */
  inOrOut: number;

  /**
   * 进出时间
   */
  time: string;

}

export interface CarAccessRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 卡口名称
   */
  barriergateName?: string;

  /**
   * 车辆名称
   */
  carNo?: string;

  /**
   * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
   */
  carType?: number;

  /**
   * 车辆颜色
   */
  carColor?: string;

  /**
   * 进出类型1=进2出
   */
  inOrOut?: number;

  /**
   * 进出时间
   */
  time?: string;

  /**
   * 进出图片
   */
  pic?: string;

}

export interface CarAccessRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 卡口名称
   */
  barriergateName?: string;

  /**
   * 车辆名称
   */
  carNo?: string;

  /**
   * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
   */
  carType?: number;

  /**
   * 进出类型1=进2出
   */
  inOrOut?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
