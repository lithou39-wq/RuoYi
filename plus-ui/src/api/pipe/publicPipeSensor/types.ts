export interface PublicPipeSensorVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 指标编码
   */
  indicatorCode: string;

  /**
   * 指标名称
   */
  indicatorName: string;

  /**
   * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
   */
  relatedDeviceCategory: number;

  /**
   * 所属管廊
   */
  pipeId: string | number;

  /**
   * 所属管线
   */
  pipelineId: string | number;

}

export interface PublicPipeSensorForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 指标编码
   */
  indicatorCode?: string;

  /**
   * 指标名称
   */
  indicatorName?: string;

  /**
   * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
   */
  relatedDeviceCategory?: number;

  /**
   * 位号
   */
  tagNumber?: number;

  /**
   * 监测项1=温度2=压力3=有毒气体4=可燃气体5=比例6=液位7=浓度8=速度9=压差10=电流11=电压12=流量13=pH 值14=含量15=溢油监测16=静电监测17=储量18=湿度19=易燃易爆有毒气体20=易燃易爆可燃气体21=公共管廊有毒气体22=公共管廊可燃气体23=公共管廊压力24=公共管廊沉降25=污水处理厂有毒气体26=污水处理厂可燃气体27=污水处理厂风量28=污水处理厂水位29=能源耗水30=能源耗电31=能源耗煤32=能源耗气33=能源耗热
   */
  indicatorType?: number;

  /**
   * 计量单位
   */
  unitOfMeasurement?: string;

  /**
   * 指标描述
   */
  indicatorDescription?: string;

  /**
   * 一级阈值上限
   */
  firstLevelThresholdUpper?: string;

  /**
   * 二级阈值上限
   */
  secondLevelThresholdUpper?: string;

  /**
   * 一级阈值下限
   */
  firstLevelThresholdLower?: string;

  /**
   * 二级阈值下限
   */
  secondLevelThresholdLower?: string;

  /**
   * 量程上限
   */
  rangeUpperLimit?: string;

  /**
   * 量程下限
   */
  rangeLowerLimit?: string;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 所属管线
   */
  pipelineId?: string | number;

}

export interface PublicPipeSensorQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 指标名称
   */
  indicatorName?: string;

  /**
   * 关联设备类别1=监测设备2=易燃易爆气体检测3=公共管廊4=公共工程5=其他
   */
  relatedDeviceCategory?: number;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 所属管线
   */
  pipelineId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
