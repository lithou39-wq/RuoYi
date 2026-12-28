export interface SdsVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 化学品名称【唯一】
   */
  sdsName: string;

  /**
   * CAS号【唯一】
   */
  casNo: string;

  /**
   * 别名
   */
  alias: string;

  /**
   * 是否重点监管 0：否1：是
   */
  keySupervisionStatus: number;

}

export interface SdsForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 化学品名称【唯一】
   */
  sdsName?: string;

  /**
   * CAS号【唯一】
   */
  casNo?: string;

  /**
   * 别名
   */
  alias?: string;

  /**
   * 英文名
   */
  englishName?: string;

  /**
   * 是否重点监管 0：否1：是
   */
  keySupervisionStatus?: number;

  /**
   * 是否易制毒 0：否1：是
   */
  makePoisonStatus?: number;

  /**
   * 是否剧毒 0：否1：是
   */
  hypertoxicStatus?: number;

  /**
   * 是否易制爆 0：否1：是
   */
  explosiveStatus?: number;

  /**
   * 化学品类型1:产品、2:中间产品、3:进口化学品、4:原料;
   */
  chemicalType?: number;

  /**
   * 化学品状态1：固态、2：液态、3：气态
   */
  chemicalStatus?: number;

  /**
   * 作用1:原料、2:中间产品、3:产品、4:副产品;
   */
  chemicalFunction?: number;

  /**
   * 最大储存量(顿/方)
   */
  reserve?: number;

  /**
   * 产品生产能力(顿/方)
   */
  capacity?: number;

  /**
   * 产品最大储量(顿/方)
   */
  annualMaxCapacity?: number;

  /**
   * 实际存储量(顿/方)
   */
  actualCapacity?: number;

}

export interface SdsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 化学品名称【唯一】
   */
  sdsName?: string;

  /**
   * CAS号【唯一】
   */
  casNo?: string;

  /**
   * 别名
   */
  alias?: string;

  /**
   * 是否重点监管 0：否1：是
   */
  keySupervisionStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
