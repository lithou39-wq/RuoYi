export interface TiktSpaceEquipmentRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketid: string | number;

  /**
   * 工器具进入时间
   */
  enterTime: string;

  /**
   * 工器具出来时间
   */
  outTime: string;

  /**
   * 工器具名称
   */
  toolsName: string;

  /**
   * 工器具数量
   */
  number: number;

  /**
   * 确认人签字
   */
  confirmerSign: string;

}

export interface TiktSpaceEquipmentRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketid?: string | number;

  /**
   * 工器具进入时间
   */
  enterTime?: string;

  /**
   * 工器具出来时间
   */
  outTime?: string;

  /**
   * 工器具名称
   */
  toolsName?: string;

  /**
   * 工器具数量
   */
  number?: number;

  /**
   * 确认人签字
   */
  confirmerSign?: string;

}

export interface TiktSpaceEquipmentRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketid?: string | number;

  /**
   * 工器具进入时间
   */
  enterTime?: string;

  /**
   * 工器具出来时间
   */
  outTime?: string;

  /**
   * 工器具名称
   */
  toolsName?: string;

  /**
   * 工器具数量
   */
  number?: number;

  /**
   * 确认人签字
   */
  confirmerSign?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
