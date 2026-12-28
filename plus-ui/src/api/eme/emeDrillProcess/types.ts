export interface EmeDrillProcessVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 记录编码
   */
  recordCode: string;

  /**
   * 演练计划ID
   */
  drillId: string | number;

  /**
   * 演练开始时间
   */
  drillStart: string;

  /**
   * 演练结束时间
   */
  drillEnd: string;

  /**
   * 参与人数
   */
  particNum: number;

}

export interface EmeDrillProcessForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 记录编码
   */
  recordCode?: string;

  /**
   * 演练计划ID
   */
  drillId?: string | number;

  /**
   * 演练开始时间
   */
  drillStart?: string;

  /**
   * 演练结束时间
   */
  drillEnd?: string;

  /**
   * 参与人数
   */
  particNum?: number;

  /**
   * 演练过程
   */
  drillProcess?: string;

  /**
   * 演练效果评估
   */
  drillEstimate?: string;

  /**
   * 存在问题
   */
  problem?: string;

  /**
   * 改进措施
   */
  improveMeansure?: string;

  /**
   * 演练方案附件
   */
  drillPlan?: string;

  /**
   * 演练评估报告附件
   */
  drillAssementReport?: string;

  /**
   * 演练脚本附件
   */
  drillScript?: string;

}

export interface EmeDrillProcessQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 记录编码
   */
  recordCode?: string;

  /**
   * 演练计划ID
   */
  drillId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
