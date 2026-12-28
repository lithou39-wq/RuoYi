export interface SensorPushConfigVO {
  /**
   * 配置ID
   */
  id: string | number;

  /**
   * 报警级别 1一级 2二级 3三级
   */
  alarmLevel: number;

  /**
   * 人员类型（后端逗号分隔字符串）
   */
  personnelType: string;

  /**
   * 站内消息开关 0关闭 1开启
   */
  pushAppMsg: number;

  /**
   * 短信开关 0关闭 1开启
   */
  pushSms: number;

  /**
   * 重复提醒次数（0=不重复）
   */
  retryTimes: number;

  /**
   * 重复提醒间隔（分钟）
   */
  retryInterval: number;

  /**
   * 响应时限（分钟）
   */
  responseTime: number;
}

export interface SensorPushConfigForm {
  /**
   * 配置ID
   */
  id?: string | number;

  /**
   * 报警级别 1一级 2二级 3三级
   */
  alarmLevel?: number;

  /**
   * 人员类型（前端数组，多选）
   */
  personnelType?: string[];

  /**
   * 站内消息开关 0关闭 1开启
   */
  pushAppMsg?: number;

  /**
   * 短信开关 0关闭 1开启
   */
  pushSms?: number;

  /**
   * 重复提醒次数（0=不重复）
   */
  retryTimes?: number;

  /**
   * 重复提醒间隔（分钟）
   */
  retryInterval?: number;

  /**
   * 响应时限（分钟）
   */
  responseTime?: number;
}

export interface SensorPushConfigQuery extends PageQuery {
  /**
   * 报警级别
   */
  alarmLevel?: number;

  /**
   * 人员类型
   */
  personnelType?: string;

  /**
   * 站内消息开关
   */
  pushAppMsg?: number;

  /**
   * 短信开关
   */
  pushSms?: number;
}
