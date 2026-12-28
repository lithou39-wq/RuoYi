export interface TroubleVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId: string | number;

  /**
   * 隐患等级0=一般隐患1=重大隐患
   */
  troubleLevel: number;

  /**
   * 隐患状态0=未整改1=整改中2=已整改
   */
  troubleStatus: number;

  /**
   * 隐患类型0=事故隐患;1=火灾隐患
   */
  troubleType: number;

  /**
   * 隐患描述
   */
  troubleContent: string;

  /**
   * 检查日期
   */
  checkDate: string;

}

export interface TroubleForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId?: string | number;

  /**
   * 隐患等级0=一般隐患1=重大隐患
   */
  troubleLevel?: number;

  /**
   * 隐患状态0=未整改1=整改中2=已整改
   */
  troubleStatus?: number;

  /**
   * 隐患类型0=事故隐患;1=火灾隐患
   */
  troubleType?: number;

  /**
   * 隐患描述
   */
  troubleContent?: string;

  /**
   * 检查日期
   */
  checkDate?: string;

  /**
   * 整改时间
   */
  dealTime?: string;

  /**
   * 整改措施
   */
  dealContent?: string;

  /**
   * 罚款金额
   */
  pay?: number;

}

export interface TroubleQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId?: string | number;

  /**
   * 隐患等级0=一般隐患1=重大隐患
   */
  troubleLevel?: number;

  /**
   * 隐患状态0=未整改1=整改中2=已整改
   */
  troubleStatus?: number;

  /**
   * 隐患类型0=事故隐患;1=火灾隐患
   */
  troubleType?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
