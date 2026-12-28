export interface SensorAlarmRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 传感器名称
   */
  indicatorName: string;

  /**
   * 工艺位号
   */
  num: string;

  /**
   * 传感器id
   */
  indicatorId: string | number;

  /**
   * 报警触发值
   */
  indicatorValue: number;

  /**
   * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
   */
  indicatorUnit: number;

  /**
   * 采集器ID
   */
  collectorId: string | number;

  /**
   * 报警类型:1低报警2低低报警3正常4高报警5高高报警
   */
  alarmType: number;

  /**
   * 报警开始时间
   */
  alarmStartTime: string;

  /**
   * 报警结束时间
   */
  alarmEndTime: string;

  /**
   * 报警状态0:正在报警1:报警结束
   */
  alarmState: number;

  /**
   * 处置状态0未处理1已处理
   */
  dealStatus: number;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 关联设备ID
   */
  poiId?: string | number;

  /**
   * 关联设备名称
   */
  poiName?: string;

  /**
   * 关联设备类型
   */
  poiType?: string | number;

}

export interface SensorAlarmRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 传感器名称
   */
  indicatorName?: string;

  /**
   * 工艺位号
   */
  num?: string;

  /**
   * 传感器id
   */
  indicatorId?: string | number;

  /**
   * 报警触发值
   */
  indicatorValue?: number;

  /**
   * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
   */
  indicatorUnit?: number;

  /**
   * 采集器ID
   */
  collectorId?: string | number;

  /**
   * 报警类型:1低报警2低低报警3正常4高报警5高高报警
   */
  alarmType?: number;

  /**
   * 报警开始时间
   */
  alarmStartTime?: string;

  /**
   * 报警结束时间
   */
  alarmEndTime?: string;

  /**
   * 报警状态0:正在报警1:报警结束
   */
  alarmState?: number;

  /**
   * 处置状态0未处理1已处理
   */
  dealStatus?: number;

  /**
   * 报警结束值
   */
  indicatorLastValue?: number;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 关联设备ID
   */
  poiId?: string | number;

  /**
   * 关联设备名称
   */
  poiName?: string;

  /**
   * 关联设备类型
   */
  poiType?: string | number;

}

export interface SensorAlarmRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 传感器名称
   */
  indicatorName?: string;

  /**
   * 传感器id
   */
  indicatorId?: string | number;

  /**
   * 报警状态
   */
  alarmState?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
