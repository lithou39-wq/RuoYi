export interface UnitsBlacklistVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitId: string | number;

  /**
   * 黑名单开始日期
   */
  blackListStart: string;

  /**
   * 黑名单结束日期
   */
  blackListEnd: string;

  /**
   * 黑名单状态：1=正常2=已拉黑
   */
  blackStatus: number;

}

export interface UnitsBlacklistForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitId?: string | number;

  /**
   * 第三方单位编码
   */
  thirdUnitCode?: string;

  /**
   * 拉黑原因
   */
  blackCause?: string;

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

export interface UnitsBlacklistQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitId?: string | number;

  /**
   * 黑名单状态：1=正常2=已拉黑
   */
  blackStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
