export interface PersonCertificateVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 人员id
   */
  personId: string | number;

  /**
   * 证书名称
   */
  certificateName: string;

  /**
   * 证书编号
   */
  certificateCode: string;

  /**
   * 发证机构
   */
  issuingAuthority: string;

  /**
   * 有效时间
   */
  effectiveStartDate: string;

  /**
   * 过期时间
   */
  effectiveEndDate: string;

  /**
   * 复审日期
   */
  reviewExpirationDate: string;

  /**
   * 证书附件
   */
  attachments: string;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  certificateType: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface PersonCertificateForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 人员id
   */
  personId?: string | number;

  /**
   * 证书名称
   */
  certificateName?: string;

  /**
   * 证书编号
   */
  certificateCode?: string;

  /**
   * 发证机构
   */
  issuingAuthority?: string;

  /**
   * 发证时间
   */
  issuingDate?: string;

  /**
   * 有效时间
   */
  effectiveStartDate?: string;

  /**
   * 过期时间
   */
  effectiveEndDate?: string;

  /**
   * 复审日期
   */
  reviewExpirationDate?: string;

  /**
   * 证书附件
   */
  attachments?: string;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  certificateType?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface PersonCertificateQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 人员id
   */
  personId?: string | number;

  /**
   * 证书名称
   */
  certificateName?: string;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  certificateType?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * 有效期状态:1=有效期已过,2=复审期已过
   */
  expireStatus?: number;
}
