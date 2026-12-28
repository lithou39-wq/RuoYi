export interface UnitsProjectScheduleVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId: string | number;

  /**
   * 项目时间
   */
  projectDate: string;

  /**
   * 进展内容
   */
  processContent: string;

  /**
   * 备注
   */
  remark: string;

}

export interface UnitsProjectScheduleForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 项目时间
   */
  projectDate?: string;

  /**
   * 进展内容
   */
  processContent?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface UnitsProjectScheduleQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
