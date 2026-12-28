export interface BanVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 产品名称
   */
  productName: string;

  /**
   * 产品别名
   */
  productAlias: string;

  /**
   * 产品类型：1=化学品；2=工艺；3=装置；4=其他
   */
  productType: number;

  /**
   * 目录类型：1=禁止；2=限控
   */
  catalogType: string;

  /**
   * 描述
   */
  description: string;

  /**
   * 备注
   */
  remark: string;

}

export interface BanForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 产品名称
   */
  productName?: string;

  /**
   * 产品别名
   */
  productAlias?: string;

  /**
   * 产品类型：1=化学品；2=工艺；3=装置；4=其他
   */
  productType?: number;

  /**
   * 目录类型：1=禁止；2=限控
   */
  catalogType?: string;

  /**
   * 描述
   */
  description?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface BanQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 产品名称
   */
  productName?: string;

  /**
   * 产品类型：1=化学品；2=工艺；3=装置；4=其他
   */
  productType?: number;

  /**
   * 目录类型：1=禁止；2=限控
   */
  catalogType?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
