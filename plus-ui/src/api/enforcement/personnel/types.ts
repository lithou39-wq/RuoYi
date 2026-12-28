export interface PersonnelVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 人员名称
   */
  personnelName: string;

  /**
   * 性别:0=男,1=女
   */
  gender: number;

  /**
   * 执法期限
   */
  enforcementYears: string;

  /**
   * 所属单位
   */
  affiliatedUnit: string;

  /**
   * 上级机关
   */
  superiorAuthority: string;

  /**
   * 执法检查部门
   */
  enforcementInspectionDept: string;

  /**
   * 办公室电话
   */
  officePhone: string;

  /**
   * 联系方式
   */
  contactInfo: string;

  /**
   * 所辖案件名称
   */
  jurisdictionCaseName: string;

}

export interface PersonnelForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 人员名称
   */
  personnelName?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 执法期限
   */
  enforcementYears?: string;

  /**
   * 所属单位
   */
  affiliatedUnit?: string;

  /**
   * 上级机关
   */
  superiorAuthority?: string;

  /**
   * 执法检查部门
   */
  enforcementInspectionDept?: string;

  /**
   * 办公室电话
   */
  officePhone?: string;

  /**
   * 联系方式
   */
  contactInfo?: string;

  /**
   * 所辖案件名称
   */
  jurisdictionCaseName?: string;

  /**
   * 执法证件/附件
   */
  attachment?: string;

}

export interface PersonnelQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 人员名称
   */
  personnelName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
