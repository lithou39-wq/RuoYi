export interface UnitsProjectPersonVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId: string | number;

  /**
   * 第三方单位人员
   */
  thirdUnitPersonId: string | number;

}

export interface UnitsProjectPersonForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 第三方单位人员
   */
  thirdUnitPersonId?: string | number;

}

export interface UnitsProjectPersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 第三方单位人员
   */
  thirdUnitPersonId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
