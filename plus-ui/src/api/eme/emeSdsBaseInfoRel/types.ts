export interface EmeSdsBaseInfoRelVO {
  /**
   * id
   */
  id: string | number;

  /**
   * sds_id
   */
  sdsId: string | number;

}

export interface EmeSdsBaseInfoRelForm extends BaseEntity {
  /**
   * id
   */
  id?: string | number;

  /**
   * sds_id
   */
  sdsId?: string | number;

  /**
   * 英文名
   */
  englishName?: string;

  /**
   * 分子式
   */
  molecularFormula?: string;

  /**
   * 相对分子质量
   */
  relativeMolecularMass?: string;

  /**
   * 化学品推荐和限制
   */
  recommendedRestricted?: string;

  /**
   * 是否重点监管 0：否，1：是
   */
  supervisionStatus?: number;

  /**
   * 是否特别管控 0：否，1：是
   */
  controlStatus?: number;

  /**
   * 是否易制毒 0：否，1：是
   */
  poisonStatus?: number;

  /**
   * 是否剧毒 0：否，1：是
   */
  toxicStatus?: number;

  /**
   * 是否易制爆 0：否，1：是
   */
  blastingStatus?: number;

  /**
   * 危险情况概述
   */
  dangerDesc?: string;

  /**
   * ghs危险类别
   */
  ghsDangerType?: string;

  /**
   * 补充危险类别
   */
  replenishDangerType?: string;

  /**
   * 物理化学危险
   */
  physicalChemicalDanger?: string;

  /**
   * 健康危险
   */
  healthDanger?: string;

  /**
   * 环境危害
   */
  environmentalHazards?: string;

  /**
   * 是否混合物 0：否，1：是
   */
  mixtureStatus?: number;

  /**
   * 组成物质
   */
  constituentSubstance?: string;

}

export interface EmeSdsBaseInfoRelQuery extends PageQuery {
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
