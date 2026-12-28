export interface UnitsBlacklistPersonVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 拉黑原因
   */
  blackCause: string;

  /**
   * 第三方单位ID
   */
  thirdUnitId: string | number;

  /**
   * 第三方单位人员ID
   */
  thirdUnitPersonId: string | number;

  /**
   * 黑名单状态：1=正常2=已拉黑
   */
  blackStatus: number;

}

export interface UnitsBlacklistPersonForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 拉黑原因
   */
  blackCause?: string;

  /**
   * 第三方单位ID
   */
  thirdUnitId?: string | number;

  /**
   * 第三方单位编码
   */
  thirdUnitCode?: string;

  /**
   * 第三方单位人员ID
   */
  thirdUnitPersonId?: string | number;

  /**
   * 黑名单开始日期
   */
  blackListStart?: string;

  /**
   * 黑名单结束日期
   */
  blackListEnd?: string;

  /**
   * 黑名单状态：1=正常2=已拉黑
   */
  blackStatus?: number;

  /**
   * 到期恢复
   */
  expirationRecovery?: string;

}

export interface UnitsBlacklistPersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位ID
   */
  thirdUnitId?: string | number;

  /**
   * 第三方单位人员ID
   */
  thirdUnitPersonId?: string | number;

  /**
   * 黑名单状态：1=正常2=已拉黑
   */
  blackStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
