export interface DangerCheckRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 企业名称
   */
  enterpriseName: string;

  /**
   * 抽查日期
   */
  spotCheckDate: string;

  /**
   * 检查人
   */
  inspector: string;

  /**
   * 是否发现隐患：1=是0=否
   */
  hasHazards: number;

  /**
   * 监测指标是否全部在线：1=是0=否
   */
  metricsOnline: number;

  /**
   * 视频监控是否全部在线：1=是0=否
   */
  videoOnline: string | number;

  /**
   * 值班值守人员是否在岗：1=是0=否
   */
  dutyPersonnel: number;

  /**
   * 安全承诺是否按时提交：1=是0=否
   */
  safetyCommitment: number;

  /**
   * 包保责任是否全部落实：1=是0=否
   */
  contractedResponsibility: number;

}

export interface DangerCheckRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 企业名称
   */
  enterpriseName?: string;

  /**
   * 抽查日期
   */
  spotCheckDate?: string;

  /**
   * 检查人
   */
  inspector?: string;

  /**
   * 是否发现隐患：1=是0=否
   */
  hasHazards?: number;

  /**
   * 隐患排查ID[多选]
   */
  dangerInvestigationIds?: Array<string | number> | string | number;

  /**
   * 监测指标是否全部在线：1=是0=否
   */
  metricsOnline?: number;

  /**
   * 视频监控是否全部在线：1=是0=否
   */
  videoOnline?: string | number;

  /**
   * 值班值守人员是否在岗：1=是0=否
   */
  dutyPersonnel?: number;

  /**
   * 安全承诺是否按时提交：1=是0=否
   */
  safetyCommitment?: number;

  /**
   * 包保责任是否全部落实：1=是0=否
   */
  contractedResponsibility?: number;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 附件【5个】
   */
  attachment?: string;

}

export interface DangerCheckRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 企业名称
   */
  enterpriseName?: string;

  /**
   * 检查人
   */
  inspector?: string;

  /**
   * 是否发现隐患：1=是0=否
   */
  hasHazards?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
