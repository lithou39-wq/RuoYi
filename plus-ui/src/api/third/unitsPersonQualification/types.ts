export interface UnitsPersonQualificationVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方人员id
   */
  thirdUnitsPersonId: string | number;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  qualificationType: number;

  /**
   * 证书名称
   */
  certificateName: string;

  /**
   * 证书编号
   */
  certificateNo: string;

  /**
   * 下次复审日期
   */
  nextReviewDate: string;

  /**
   * 证书有效期起
   */
  fromCertificateValidity: string | number;

  /**
   * 证书有效期止
   */
  endValidityCertificate: string | number;

  /**
   * 资质等级
   */
  qualificationGrade: string;

}

export interface UnitsPersonQualificationForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方人员id
   */
  thirdUnitsPersonId?: string | number;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  qualificationType?: number;

  /**
   * 证书名称
   */
  certificateName?: string;

  /**
   * 证书编号
   */
  certificateNo?: string;

  /**
   * 发证机关
   */
  licenceIssuingAuthority?: string;

  /**
   * 初领时间
   */
  initialCollectionTime?: string;

  /**
   * 下次复审日期
   */
  nextReviewDate?: string;

  /**
   * 证书有效期起
   */
  fromCertificateValidity?: string | number;

  /**
   * 证书有效期止
   */
  endValidityCertificate?: string | number;

  /**
   * 资质等级
   */
  qualificationGrade?: string;

  /**
   * 证书文件
   */
  certFile?: string;

}

export interface UnitsPersonQualificationQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方人员id
   */
  thirdUnitsPersonId?: string | number;

  /**
   * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
   */
  qualificationType?: number;

  /**
   * 证书名称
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
