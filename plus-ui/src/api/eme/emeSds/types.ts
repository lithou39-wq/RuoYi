export interface EmeSdsVO {
  /**
   * id
   */
  id: string | number;

  /**
   * 化学品名称
   */
  sdsName: string;

  /**
   * cas号
   */
  casNo: string;

  /**
   * 别名
   */
  aliasName: string;

}

export interface EmeSdsForm extends BaseEntity {
  /**
   * id
   */
  id?: string | number;

  /**
   * 化学品名称
   */
  sdsName?: string;

  /**
   * cas号
   */
  casNo?: string;

  /**
   * 别名
   */
  aliasName?: string;

}

export interface EmeSdsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 化学品名称
   */
  sdsName?: string;

  /**
   * cas号
   */
  casNo?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
