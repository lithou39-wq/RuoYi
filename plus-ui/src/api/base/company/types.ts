export interface CompanyVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 企业名称
   */
  companyName: string;

  /**
   * 企业编码
   */
  companyCode: string;

  /**
   * 是否在化工园区:1=是0=否
   */
  isInpark: number;

  /**
   * 所属化工园区名称
   */
  parkAme: string;

  /**
   * 生产地址
   */
  produceAddress: string;

  /**
   * 工商注册地址
   */
  registeredAddress: string;

  /**
   * 企业法人
   */
  legalPersonName: string;

  /**
   * 企业法人电话
   */
  legalPersonTel: string;

  /**
   * 企业负责人
   */
  leaderPersonName: string;

  /**
   * 企业负责人电话
   */
  leaderPersonTel: string;

  /**
   * 安全生产负责人
   */
  safetyResponsiblePersonName: string;

  /**
   * 安全生产负责人电话
   */
  safetyResponsiblePersonTel: string;

  /**
   * 安全生产值班电话
   */
  safeDutyPhone: string;

  /**
   * 统一社会信用代码
   */
  creditCode: string;

  /**
   * 企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产
   */
  enterpriseStatus: number;

  /**
   * 企业风险等级:1= 红,2=橙,3=黄,4= 蓝
   */
  riskLevel: number;

  /**
   * 企业坐标
   */
  geo?: string;

}

export interface CompanyForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 企业名称
   */
  companyName?: string;

  /**
   * 企业简称
   */
  companyShortName?: string;

  /**
   * 企业编码
   */
  companyCode?: string;

  /**
   * 是否在化工园区:1=是0=否
   */
  isInpark?: number;

  /**
   * 所属化工园区名称
   */
  parkAme?: string;

  /**
   * 行政区域编码
   */
  areaCode?: string;

  /**
   * 生产地址
   */
  produceAddress?: string;

  /**
   * 工商注册地址
   */
  registeredAddress?: string;

  /**
   * 注册时间
   */
  registerTime?: string;

  /**
   * 注册资本（万元）
   */
  registerCapital?: number;

  /**
   * 企业法人
   */
  legalPersonName?: string;

  /**
   * 企业法人电话
   */
  legalPersonTel?: string;

  /**
   * 企业负责人
   */
  leaderPersonName?: string;

  /**
   * 企业负责人电话
   */
  leaderPersonTel?: string;

  /**
   * 安全生产负责人
   */
  safetyResponsiblePersonName?: string;

  /**
   * 安全生产负责人电话
   */
  safetyResponsiblePersonTel?: string;

  /**
   * 安全生产值班电话
   */
  safeDutyPhone?: string;

  /**
   * 邮政编码
   */
  postalCode?: string;

  /**
   * 企业网址
   */
  webSite?: string;

  /**
   * 企业规模:1= 大,2=中,3=小,4= 微
   */
  companyScale?: number;

  /**
   * 企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他
   */
  companyType?: number;

  /**
   * 经营二级分类:1= 仓储经营,2=带储存设施经营（不限是否重大危险源）,3=不带储存设施经营（贸易经营）,4=加油站,5= 管道企业,6=不带储存设施经营（门店经营
   */
  businessTwoType?: number;

  /**
   * 涉及进口:1=是0=否
   */
  isImport?: number;

  /**
   * 进口二级分类:1= 贸易经营性进口,2=使用型进口
   */
  importType?: number;

  /**
   * 统一社会信用代码
   */
  creditCode?: string;

  /**
   * 营业执照经营范围
   */
  businessScope?: string;

  /**
   * 经济类型。参照国标GB/T12402-2000,保留两级
   */
  economicType?: string;

  /**
   * 所属行业门类。参照国标 GB/T4754—2017
   */
  industryCaegory?: string;

  /**
   * 所属行业大类。参照国标GB/T4754—2017
   */
  industryClass?: string;

  /**
   * 职工人数
   */
  employeeNum?: number;

  /**
   * 从业人员人数
   */
  practitionerNum?: number;

  /**
   * 剧毒化学品作剧毒化学品作业人员人数
   */
  highToxicOperatornNum?: number;

  /**
   * 危险化学品作业人员人数
   */
  hazardousOperatorNum?: number;

  /**
   * 特种作业人员人数
   */
  specialOperaterNum?: number;

  /**
   * 企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产
   */
  enterpriseStatus?: number;

  /**
   * 厂区面积
   */
  factoryArea?: number;

  /**
   * 企业风险等级:1= 红,2=橙,3=黄,4= 蓝
   */
  riskLevel?: number;

  /**
   * 企业坐标
   */
  geo?: string;

}

export interface CompanyQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 企业名称
   */
  companyName?: string;

  /**
   * 企业规模:1= 大,2=中,3=小,4= 微
   */
  companyScale?: number;

  /**
   * 企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他
   */
  companyType?: number;

  /**
   * 企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产
   */
  enterpriseStatus?: number;

  /**
   * 企业风险等级:1= 红,2=橙,3=黄,4= 蓝
   */
  riskLevel?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
