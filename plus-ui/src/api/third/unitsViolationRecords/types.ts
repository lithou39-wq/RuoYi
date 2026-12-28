export interface UnitsViolationRecordsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位ID
   */
  thirdUnitId: string | number;

  /**
   * 第三方单位名称
   */
  thirdUnitName: string;

  /**
   * 违规描述
   */
  violentDescribe: string;

  /**
   * 发生时间
   */
  startTime: string;

  /**
   * 提交人
   */
  submiter: string;

}

export interface UnitsViolationRecordsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 地点
   */
  place?: string;

  /**
   * 违规描述
   */
  violentDescribe?: string;

  /**
   * 处理过程
   */
  disposeProcess?: string;

  /**
   * 发生时间
   */
  startTime?: string;

  /**
   * 提交人
   */
  submiter?: string;

  /**
   * 分析原因
   */
  analyzeCause?: string;

}

export interface UnitsViolationRecordsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
