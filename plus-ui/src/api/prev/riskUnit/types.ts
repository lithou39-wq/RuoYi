export interface RiskUnitVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId: string | number;

  /**
   * 风险分析单元名称
   */
  riskUnitName: string;

  /**
   * 风险点类型编码1=作业活动2=设备设施
   */
  pointType: number;

  /**
   * 设备名称
   */
  deviceName: string;

  /**
   * 判定方式1=ls;2=lec
   */
  judgmentMethod?: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface RiskUnitForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 风险分析单元名称
   */
  riskUnitName?: string;

  /**
   * 风险点类型编码1=作业活动2=设备设施
   */
  pointType?: number;

  /**
   * 判定方式1=ls;2=lec
   */
  judgmentMethod?: number;

  /**
   * 设备名称
   */
  deviceName?: string;

  /**
   * 设备编码
   */
  deviceCode?: string;

  /**
   * 作业类型1= 动火作业2=受限空间作业3=盲板抽堵作业4=高处作业5=吊装作业6=临时用电作业7=动土作业=断路作业【多选逗号隔开】
   */
  specialWorkType?: string;

  /**
   * 作业内容
   */
  specialWorkContent?: string;

  /**
   * 计划复评时间
   */
  reviewDate?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface RiskUnitQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 风险分析单元名称
   */
  riskUnitName?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
