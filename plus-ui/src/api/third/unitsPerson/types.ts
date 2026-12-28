export interface UnitsPersonVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitsId: string | number;

  /**
   * 姓名
   */
  personName: string;

  /**
   * 性别:0=男,1=女
   */
  gender: number;

  /**
   * 状态 0=正常，3=已拉黑
   */
  status: number;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  education: number;

  /**
   * 联系电话
   */
  mobilePhone: string;

  /**
   * 是否高风险岗位 0=否 1=是
   */
  whetherRisk: number;

  /**
   * 是否特种作业人员0=否1=是
   */
  isSecurityBuilderPeople: number;

  /**
   * 是否注册安全工程师0=否1=是
   */
  isRegisterSecurityPeople: number;

  /**
   * 是否专职安全人员0=否1=是
   */
  isSafetyProduceManagePeople: number;

}

export interface UnitsPersonForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitsId?: string | number;

  /**
   * 姓名
   */
  personName?: string;

  /**
   * 人员编码
   */
  personCode?: string;

  /**
   * 身份证号 
   */
  idCode?: string | number;

  /**
   * 年龄
   */
  ages?: number;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 入园原因
   */
  reason?: string;

  /**
   * 状态 0=正常，3=已拉黑
   */
  status?: number;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  education?: number;

  /**
   * 籍贯
   */
  nativePlace?: string;

  /**
   * 民族
   */
  nation?: string;

  /**
   * 黑名单拉原因。上传状态为黑， 该字段必填
   */
  reasonForBlacklist?: string;

  /**
   * 联系电话
   */
  mobilePhone?: string;

  /**
   * 岗位名称
   */
  jobPosition?: string;

  /**
   * 是否高风险岗位 0=否 1=是
   */
  whetherRisk?: number;

  /**
   * 是否特种作业人员0=否1=是
   */
  isSecurityBuilderPeople?: number;

  /**
   * 是否注册安全工程师0=否1=是
   */
  isRegisterSecurityPeople?: number;

  /**
   * 是否专职安全人员0=否1=是
   */
  isSafetyProduceManagePeople?: number;

}

export interface UnitsPersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位id
   */
  thirdUnitsId?: string | number;

  /**
   * 姓名
   */
  personName?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  education?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
