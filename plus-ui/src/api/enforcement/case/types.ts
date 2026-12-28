export interface CaseVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId: string | number;

  /**
   * 案件名称
   */
  caseName: string;

  /**
   * 案件编号
   */
  caseCode: string;

  /**
   * 执法部门
   */
  lawEnforcementDepartment: string;

  /**
   * 执法人员ID
   */
  inspectionPersonId: string | number;

  /**
   * 立案时间
   */
  ilingTime: string;

  /**
   * 整改时间
   */
  closingTime: string;

}

export interface CaseForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId?: string | number;

  /**
   * 案件名称
   */
  caseName?: string;

  /**
   * 案件编号
   */
  caseCode?: string;

  /**
   * 执法部门
   */
  lawEnforcementDepartment?: string;

  /**
   * 执法人员ID
   */
  inspectionPersonId?: string | number;

  /**
   * 立案时间
   */
  ilingTime?: string;

  /**
   * 整改时间
   */
  closingTime?: string;

  /**
   * 执法文书附件
   */
  enforceDoc?: string;

}

export interface CaseQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 关联执法检查计划编号
   */
  enforcementId?: string | number;

  /**
   * 案件名称
   */
  caseName?: string;

  /**
   * 执法人员ID
   */
  inspectionPersonId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
