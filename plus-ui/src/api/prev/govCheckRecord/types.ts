export interface GovCheckRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 危险源编码
   */
  hazardCode: string;

  /**
   * 检查任务ID[省厅下发]
   */
  govTaskId: string | number;

  /**
   * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
   */
  checkType: number;

  /**
   * 检查任务名称
   */
  govTaskName: string;

  /**
   * 检查日期
   */
  checkDate: string;

  /**
   * 是否停产整顿0=正常1=停产整顿
   */
  resultStatus: number;

}

export interface GovCheckRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 危险源编码
   */
  hazardCode?: string;

  /**
   * 检查任务ID[省厅下发]
   */
  govTaskId?: string | number;

  /**
   * 检查类型1 = 企业自查2 = 市级及以下检查3 = 省级检查4 = 部级检查
   */
  checkType?: number;

  /**
   * 检查任务名称
   */
  govTaskName?: string;

  /**
   * 检查日期
   */
  checkDate?: string;

  /**
   * 是否停产整顿0=正常1=停产整顿
   */
  resultStatus?: number;

}

export interface GovCheckRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 危险源编码
   */
  hazardCode?: string;

  /**
   * 检查任务ID[省厅下发]
   */
  govTaskId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
