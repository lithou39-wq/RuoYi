export interface CompanyCertificateVO {
  /**
   * 
   */
  id: string | number;
  /**
   * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,
10=工商营业执照扫描件,11=安全生产许可证
   */
  certType: number;

  /**
   * 证照名称
   */
  certName: string;

  /**
   * 证书编号
   */
  certCode: string;

  /**
   * 证书等级
   */
  certLevel: string;

  /**
   * 发证机构
   */
  issuingAuthority: string;

  /**
   * 发放日期
   */
  sendTime: string;

  /**
   * 有效日期
   */
  overTime: string;

  /**
   * 是否有效:有效=1,无效=0
   */
  isValid: string | number;

  /**
   * 下次审核时间
   */
  nextChecktime: string;

  /**
   * 证书文件id
   */
  ssoId: string | number;

}

export interface CompanyCertificateForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,
10=工商营业执照扫描件,11=安全生产许可证
   */
  certType?: number;

  /**
   * 证照名称
   */
  certName?: string;

  /**
   * 证书编号
   */
  certCode?: string;

  /**
   * 证书等级
   */
  certLevel?: string;

  /**
   * 发证机构
   */
  issuingAuthority?: string;

  /**
   * 发放日期
   */
  sendTime?: string;

  /**
   * 有效日期
   */
  overTime?: string;

  /**
   * 是否有效:有效=1,无效=0
   */
  isValid?: string | number;

  /**
   * 下次审核时间
   */
  nextChecktime?: string;

  /**
   * 证书文件id
   */
  ssoId?: string | number;

}

export interface CompanyCertificateQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,
10=工商营业执照扫描件,11=安全生产许可证
   */
  certType?: number;

  /**
   * 证照名称
   */
  certName?: string;

  /**
   * 是否有效:有效=1,无效=0
   */
  isValid?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
