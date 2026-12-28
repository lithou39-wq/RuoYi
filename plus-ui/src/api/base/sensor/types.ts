export interface SensorVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 点位名称
   */
  name: string;

  /**
   * 工艺位号
   */
  num: string;

  /**
   * 系统位号
   */
  sysNum: string;

  /**
   * 设备设施id
   */
  poiId: string | number;

  /**
   * 设备类型1=储罐2=仓库3=生产装置4=设备设施
   */
  poiType: number;

  /**
   * 设备名称
   */
  poiName: string;

  /**
   * 传感器类别1=可燃气体2=可燃气体
   */
  sensorType: number;

  /**
   * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气
体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
   */
  indicatorType: number;

  /**
   * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
   */
  indicatorUnit: number;

  /**
   * 运行状态 0=离线1=在线
   */
  runningStatus: number;

  /**
   * 量程上限
   */
  rangeTop: number;

  /**
   * 量程下限
   */
  rangeBottom: number;

  /**
   * 信号类型1=模拟量0=开关量
   */
  signalType: number;

  /**
   * 部门id
   */
  deptId: string | number;

  /**
   * 采集器id
   */
  collectorId: string | number;

}

export interface SensorForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 点位名称
   */
  name?: string;

  /**
   * 工艺位号
   */
  num?: string;

  /**
   * 系统位号
   */
  sysNum?: string;

  /**
   * 设备设施id
   */
  poiId?: string | number;

  /**
   * 设备类型1=储罐2=仓库3=生产装置4=设备设施
   */
  poiType?: number;

  /**
   * 设备名称
   */
  poiName?: string;

  /**
   * 传感器类别1=可燃气体2=可燃气体
   */
  sensorType?: number;

  /**
   * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气
体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
   */
  indicatorType?: number;

  /**
   * 参数单位1=℃;2=MPa;3=mm;4=%;5=ppm6=%LEL7=m
   */
  indicatorUnit?: number;

  /**
   * 运行状态 0=离线1=在线
   */
  runningStatus?: number;

  /**
   * 量程上限
   */
  rangeTop?: number;

  /**
   * 量程下限
   */
  rangeBottom?: number;

  /**
   * 规格型号
   */
  norms?: string;

  /**
   * 采集器编码
   */
  collectorId?: string | number;

  /**
   * 厂家
   */
  manufacturer?: string;

  /**
   * 信号类型1=模拟量0=开关量
   */
  signalType?: number;

  /**
   * 阈值高高
   */
  highHigh?: number;

  /**
   * 阈值高
   */
  high?: number;

  /**
   * 阈值低
   */
  low?: number;

  /**
   * 阈值低低
   */
  lowLow?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 危险等级id
   */
  dangerId?: string | number;

  /**
   * 传感器坐标
   */
  geo?: string;

}

export interface SensorQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 点位名称
   */
  name?: string;

  /**
   * 工艺位号
   */
  num?: string;

  /**
   * 系统位号
   */
  sysNum?: string;

  /**
   * 运行状态 0=离线1=在线
   */
  runningStatus?: number;

  /**
   * 信号类型1=模拟量0=开关量
   */
  signalType?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
