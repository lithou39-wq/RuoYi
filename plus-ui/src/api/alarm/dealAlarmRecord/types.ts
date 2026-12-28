export interface DealAlarmRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 处理类型1:传感器报警2:视频报警
   */
  alarmType: number;

  /**
   * 报警ID
   */
  alarmId: string | number;

  /**
   * 处理人
   */
  dealPerson: string;

  /**
   * 处理人电话
   */
  dealTel: string;

  /**
   * 处理意见
   */
  dealOption: string;

  /**
   * 处理时间
   */
  dealTime: string;

  /**
   * 处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警
   */
  dealResult: number;

}

export interface DealAlarmRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 处理类型1:传感器报警2:视频报警
   */
  alarmType?: number;

  /**
   * 报警ID
   */
  alarmId?: string | number;

  /**
   * 处理人
   */
  dealPerson?: string;

  /**
   * 处理人电话
   */
  dealTel?: string;

  /**
   * 处理意见
   */
  dealOption?: string;

  /**
   * 处理时间
   */
  dealTime?: string;

  /**
   * 现场图片
   */
  dealSituation?: string;

  /**
   * 处理结果:1: 系统误报，2: 生产工艺反应，3: 违规操作，4: 正常作业，5: 现场已整改，6: 现场劝导制止，7: 限期整改，8: 下达隐患通知书，9: 暂停作业管控，10: 上报上级部门，11: 安排专人值守，12: 加强巡查频次，13: 设备故障导致，14: 自然环境因素，15: 人员临时作业，16: 培训教育警示，17: 考核追责处理，18: 联动应急处置，19: 无关人员闯入，20: 设施异常预警
   */
  dealResult?: number;

}

export interface DealAlarmRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 处理类型1:传感器报警2:视频报警
   */
  alarmType?: number;

  /**
   * 报警ID
   */
  alarmId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
