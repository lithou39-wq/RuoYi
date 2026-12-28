export interface UnitsQualificationVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位ID
   */
  thirdUnitId: string | number;

  /**
   * 资质名称
   */
  certificateName: string;

  /**
   * 证书编号
   */
  certificateNo: string;

  /**
   * 资质等级
   */
  qualificationGrade: string;

  /**
   * 有效期起
   */
  startingFromValidity: string | number;

  /**
   * 有效期止
   */
  expiryDate: string;

}

export interface UnitsQualificationForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位ID
   */
  thirdUnitId?: string | number;

  /**
   * 资质名称
   */
  certificateName?: string;

  /**
   * 证书编号
   */
  certificateNo?: string;

  /**
   * 资质等级
   */
  qualificationGrade?: string;

  /**
   * 有效期起
   */
  startingFromValidity?: string | number;

  /**
   * 有效期止
   */
  expiryDate?: string;

  /**
   * 证书附件
   */
  certificateFile?: string;

}

export interface UnitsQualificationQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位ID
   */
  thirdUnitId?: string | number;

  /**
   * 资质名称
   */
  certificateName?: string;

  /**
   * 资质等级
   */
  qualificationGrade?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
