export interface RiskTaskRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 隐患排查任务 ID
   */
  checkTaskId: string | number;

  /**
   * 排查人
   */
  checkPersonId: string | number;

  /**
   * 排查人名称
   */
  checkPersonName: string;

  /**
   * 排查人电话
   */
  checkPersonTel: string;

  /**
   * 排查时间
   */
  checkTime: string;

  /**
   * 手机识别码 IMEI
   */
  mobileMe: string;

  /**
   * 是否包保责任人任务标识：1=是0=否
   */
  isDefend: number;

  /**
   * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
   */
  checkStatus: number;

  /**
   * 管控措施ID
   */
  riskMeasureId: string | number;

}

export interface RiskTaskRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 隐患排查任务 ID
   */
  checkTaskId?: string | number;

  /**
   * 排查人
   */
  checkPersonId?: string | number;

  /**
   * 排查人名称
   */
  checkPersonName?: string;

  /**
   * 排查人电话
   */
  checkPersonTel?: string;

  /**
   * 排查时间
   */
  checkTime?: string;

  /**
   * 手机识别码 IMEI
   */
  mobileMe?: string;

  /**
   * 是否包保责任人任务标识：1=是0=否
   */
  isDefend?: number;

  /**
   * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
   */
  checkStatus?: number;

}

export interface RiskTaskRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 隐患排查任务 ID
   */
  checkTaskId?: string | number;

  /**
   * 排查结果0=正常;1=存在隐患;3=未排查;3=其他
   */
  checkStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
