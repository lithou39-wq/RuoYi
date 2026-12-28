export interface EmeRescuePathVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 标绘名称
   */
  name: string;

  /**
   * 标绘编码
   */
  plotNo: string;

  /**
   * 标绘类型1=救援路径2=疏散路径
   */
  plotType: number;

  /**
   * 通行类型1=人员通行2=车辆通行
   */
  passType: number;

}

export interface EmeRescuePathForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 标绘名称
   */
  name?: string;

  /**
   * 标绘编码
   */
  plotNo?: string;

  /**
   * 标绘类型1=救援路径2=疏散路径
   */
  plotType?: number;

  /**
   * 通行类型1=人员通行2=车辆通行
   */
  passType?: number;

  /**
   * 救援路径附件
   */
  rescueFile?: string;

}

export interface EmeRescuePathQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 标绘名称
   */
  name?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
