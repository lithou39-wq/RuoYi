export interface VideoAlarmRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 摄像头id
   */
  videoId: string | number;

  /**
   * 摄像头编码
   */
  videoCode: string | number;

  /**
   * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
   */
  alarmType: number;

  /**
   * 报警状态 0正在报警 1报警结束
   */
  alarmStatus: number;

  /**
   * 处置状态0未处理1已处理
   */
  dealStatus: number;

  /**
   * 报警开始时间
   */
  alarmStartTime: string;

  /**
   * 报警结束时间
   */
  alarmEndTime: string;

}

export interface VideoAlarmRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 摄像头id
   */
  videoId?: string | number;

  /**
   * 摄像头编码
   */
  videoCode?: string | number;

  /**
   * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
   */
  alarmType?: number;

  /**
   * 报警状态 0正在报警 1报警结束
   */
  alarmStatus?: number;

  /**
   * 处置状态0未处理1已处理
   */
  dealStatus?: number;

  /**
   * 报警开始时间
   */
  alarmStartTime?: string;

  /**
   * 报警结束时间
   */
  alarmEndTime?: string;

  /**
   * 原始报警图片
   */
  alarmImg?: string;

  /**
   * 标记报警图片
   */
  signImg?: string;

}

export interface VideoAlarmRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 摄像头id
   */
  videoId?: string | number;

  /**
   * 摄像头编码
   */
  videoCode?: string | number;

  /**
   * 报警类型1: 区域入侵，2: 越界翻越，3: 人员聚集，4: 长时间逗留，5: 人员倒地，6: 攀爬围栏，7: 打架斗殴，8: 违规奔跑，9: 睡岗，10: 离岗，11: 未戴安全帽，12: 未穿反光衣，13: 未佩戴口罩，14: 明火检测，15: 烟雾报警，16: 消防通道占用，17: 消防设施遮挡，18: 车辆逆行，19: 违规停车，20: 车辆超时滞留，21: 高空抛物，22: 物品遗留，23: 画面遮挡，24: 摄像头异常，25: 危险区域闯入，26: 夜间异常徘徊
   */
  alarmType?: number;

  /**
   * 报警状态 0正在报警 1报警结束
   */
  alarmStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
