export interface EmeSdsOtherInfoRelVO {
  /**
   * id
   */
  id: string | number;

  /**
   * sds_id
   */
  sdsId: string | number;

}

export interface EmeSdsOtherInfoRelForm extends BaseEntity {
  /**
   * id
   */
  id?: string | number;

  /**
   * sds_id
   */
  sdsId?: string | number;

  /**
   * 废弃化学品处置
   */
  disposalWasteChemicals?: string;

  /**
   * 污染包装物处置
   */
  disposalContaminatedPackaging?: string;

  /**
   * 废弃注意事项
   */
  abandonmentPrecautions?: string;

  /**
   * 联合国危险货物编号
   */
  unDangerGoodsNumber?: string;

  /**
   * 联合国运输名称
   */
  unShippingName?: string;

  /**
   * 联合国危险性分类
   */
  unHazardClassification?: string;

  /**
   * 包装类别
   */
  packingCategory?: string;

  /**
   * 包装方法
   */
  packagingMethod?: string;

  /**
   * 海洋污染物 0：否，1：是
   */
  marinePollutantStatus?: number;

  /**
   * 运输注意事项
   */
  precautionsTransportation?: string;

  /**
   * 法规信息
   */
  regulatoryInformation?: string;

  /**
   * 缩略语注释
   */
  abbreviationNotes?: string;

  /**
   * 其他信息
   */
  otherInformation?: string;

}

export interface EmeSdsOtherInfoRelQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * sds_id
   */
  sdsId?: string | number;
}
