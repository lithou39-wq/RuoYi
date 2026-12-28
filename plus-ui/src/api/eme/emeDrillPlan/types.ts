export interface EmeDrillPlanVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 演练计划编码
   */
  drillCode: string;

  /**
   * 演练计划名称
   */
  drillName: string;

  /**
   * 演练类型：1=桌面演练;2=实战演练
   */
  drillType: number;

  /**
   * 预案ID
   */
  planId: string | number;

  /**
   * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
   */
  drillLevel: number;

  /**
   * 计划状态：1=已发布;2=已废止
   */
  planState: number;

}

export interface EmeDrillPlanForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 演练计划编码
   */
  drillCode?: string;

  /**
   * 演练计划名称
   */
  drillName?: string;

  /**
   * 演练类型：1=桌面演练;2=实战演练
   */
  drillType?: number;

  /**
   * 预案ID
   */
  planId?: string | number;

  /**
   * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
   */
  drillLevel?: number;

  /**
   * 演练场景
   */
  drillScene?: string;

  /**
   * 演练地点
   */
  drillPlace?: string;

  /**
   * 预计完成日期
   */
  finishDate?: string;

  /**
   * 参与人数
   */
  particNum?: number;

  /**
   * 附件
   */
  attach?: string;

  /**
   * 计划状态：1=已发布;2=已废止
   */
  planState?: number;

  /**
   * 编制人
   */
  writerByName?: string;

  /**
   * 审核人
   */
  checkByName?: string;

  /**
   * 批准时间
   */
  authorizeTime?: string;

}

export interface EmeDrillPlanQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 演练计划名称
   */
  drillName?: string;

  /**
   * 演练类型：1=桌面演练;2=实战演练
   */
  drillType?: number;

  /**
   * 预案ID
   */
  planId?: string | number;

  /**
   * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
   */
  drillLevel?: number;

  /**
   * 计划状态：1=已发布;2=已废止
   */
  planState?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
