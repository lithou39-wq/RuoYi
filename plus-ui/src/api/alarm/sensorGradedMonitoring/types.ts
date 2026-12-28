export interface AlarmSensorVO {
  id: number;
  /** 报警等级 */
  alarmLeve: number;
  /** 公司名称 */
  companyName: string;
  /** 传感器id */
  indicatorId: number;
  /** 传感器名称 */
  num: string;
  /** 设备类型 */
  poiType: number;
  /** 设备名称 */
  poiName: string;
  /** 传感器值 */
  indicatorValue: number;
  /** 传感器值单位 */
  indicatorUnit: number;
  /** 报警类型 */
  alarmType: number;
  /** 报警开始时间 */
  alarmStartTime: string;
  /** 状态 */
  alarmState: number;
}

export interface CompanyAlarmVO {
  /** 企业id */
  id: number;
  /** 企业名称 */
  companyName: string;
  /** 报警数量 */
  alarmCount: number;
}

export interface AlarmSensorPushCountVO {
  /** 一级报警 */
  count1: number;
  /** 一级报警百分比 */
  count1Percentage: number;
  /** 二级报警 */
  count2: number;
  /** 二级报警百分比 */
  count2Percentage: number;
  /** 三级报警 */
  count3: number;
  /** 三级报警百分比 */
  count3Percentage: number;
  /** 企业报警top3 */
  top3Company: CompanyAlarmVO[];
  /** 具体报警信息 */
  listAlarmSensor: AlarmSensorVO[];
}
