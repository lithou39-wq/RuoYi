export interface TiktSafeMeasureVO {
  /**
   * 主键
   */
  id?: string | number;
}

export interface TiktSafeMeasureForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 安全措施编码
   */
  safeMeasureCode?: number;

  /**
   * 安全措施内容
   */
  safeMeasureContent?: string;

  /**
   * 是否涉及：1=是0=否
   */
  isInvolve?: number;

  /**
   * 确认人
   */
  confirmer?: string;

  /**
   * 确认人签字
   */
  confirmerSign?: string;

}

export interface TiktSafeMeasureQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
