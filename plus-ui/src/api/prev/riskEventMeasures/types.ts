export interface RiskEventMeasuresVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险事件 ID
   */
  riskEventId: string | number;

  /**
   * 管控方式：1 = 自动化监控；2 = 隐患排查;
   */
  dataSrc: number;

  /**
   * 管控措施描述
   */
  riskMeasureDesc: string;

  /**
   * 隐患排查内容
   */
  troubleshootContent: string;

  /**
   * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
   */
  classify1: number;

  /**
   * 管控措施分类 2：1-1 = 工艺控制；1-2 = 关键设备 / 部件；1-3 = 安全附件；1-4 = 安全仪表；1-5 = 其它；2-1 = 动设备；2-2 = 静设备；2-3 = 其它；3-1 = 人员资质；3-2 = 操作记录；3-3 = 交接班；3-4 = 其它；4-1 = 应急设施；4-2 = 个体防护；4-3 = 消防设施；4-4 = 应急预案；4-5 = 其它









   */
  classify2: string;

  /**
   * 管控措施分类 3
   */
  classify3: string;

}

export interface RiskEventMeasuresForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险事件 ID
   */
  riskEventId?: string | number;

  /**
   * 管控方式：1 = 自动化监控；2 = 隐患排查;
   */
  dataSrc?: number;

  /**
   * 管控措施描述
   */
  riskMeasureDesc?: string;

  /**
   * 隐患排查内容
   */
  troubleshootContent?: string;

  /**
   * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
   */
  classify1?: number;

  /**
   * 管控措施分类 2：1-1 = 工艺控制；1-2 = 关键设备 / 部件；1-3 = 安全附件；1-4 = 安全仪表；1-5 = 其它；2-1 = 动设备；2-2 = 静设备；2-3 = 其它；3-1 = 人员资质；3-2 = 操作记录；3-3 = 交接班；3-4 = 其它；4-1 = 应急设施；4-2 = 个体防护；4-3 = 消防设施；4-4 = 应急预案；4-5 = 其它









   */
  classify2?: string;

  /**
   * 管控措施分类 3
   */
  classify3?: string;

}

export interface RiskEventMeasuresQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险事件 ID
   */
  riskEventId?: string | number;

  /**
   * 管控方式：1 = 自动化监控；2 = 隐患排查;
   */
  dataSrc?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
