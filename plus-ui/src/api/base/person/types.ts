export interface PersonVO {
  /**
   * 
   */
  id: string | number;
  /**
   * 人员名称
   */
  name: string;

  /**
   * 工号
   */
  jobCode: string;

  /**
   * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
   */
  personType: number;

  /**
   * 手机号码
   */
  mobile: string;

  /**
   * 性别:0=男,1=女
   */
  gender: number;

  /**
   * 所学专业:1=化工类,2=安全工程类,3=其他
   */
  majorType: number;

  /**
   * 职务
   */
  duties: string;

  /**
   * 入职时间
   */
  entryDate: string;

  /**
   * 是否具备化工学历背景:0=是,1=否
   */
  chemicalDiploma: number;

  /**
   * 是否专职安全人员:0= 否,1=是
   */
  isSafetyProduceManagePeople: number;

  /**
   * 是否特种作业人员:0= 否,1=是
   */
  isSecurityBuilderPeople: number;

  /**
   * 是否注册安全工程师:0=否,1=是
   */
  isRegisterSecurityPeople: number;

  /**
   * 注册安全工程师资格类型:1=煤矿安全2=金属非金属矿山安全3=化工安全4=金属冶炼安全5建筑施工安全6=道路运输安全7=其他安全
   */
  securityQualicationType: number;

  /**
   * 人员状态:1=禁用,2= 正常,3=冻结,4=离职
   */
  status: number;

  /**
   * 所属部门ID
   */
  deptId: string | number;

  /**
   * 部门名称
   */
  deptName: string;

  /**
   * 岗位ID
   */
  positionId?: string | number;

  /**
   * 岗位名称
   */
  positionName?: string;

}

export interface PersonForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 人员名称
   */
  name?: string;

  /**
   * 工号
   */
  jobCode?: string;

  /**
   * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
   */
  personType?: number;

  /**
   * 出生日期
   */
  birthDate?: string;

  /**
   * 证件类型1=居民身份证2=士官证3=学生证4-驾驶证5=护照
   */
  idType?: string | number;

  /**
   * 证件号码
   */
  idCard?: string | number;

  /**
   * 手机号码
   */
  mobile?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 所属岗位
   */
  positionId?: string | number;

  /**
   * 最后毕业院校
   */
  lastGradCollege?: string;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科
学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  education?: number;

  /**
   * 所学专业:1=化工类,2=安全工程类,3=其他
   */
  majorType?: number;

  /**
   * 专业名称
   */
  majorName?: string;

  /**
   * 职务
   */
  duties?: string;

  /**
   * 入职时间
   */
  entryDate?: string;

  /**
   * 是否具备化工学历背景:0=是,1=否
   */
  chemicalDiploma?: number;

  /**
   * 是否专职安全人员:0= 否,1=是
   */
  isSafetyProduceManagePeople?: number;

  /**
   * 是否特种作业人员:0= 否,1=是
   */
  isSecurityBuilderPeople?: number;

  /**
   * 是否注册安全工程师:0=否,1=是
   */
  isRegisterSecurityPeople?: number;

  /**
   * 注册安全工程师资格类型:1=煤矿安全2=金属非金属矿山安全3=化工安全4=金属冶炼安全5建筑施工安全6=道路运输安全7=其他安全
   */
  securityQualicationType?: number;

  /**
   * 注册安全工程师证书名称
   */
  securityCertiName?: string;

  /**
   * 注册安全工程师证书编号
   */
  securityCertiNum?: string;

  /**
   * 注册安全工程师初领时间
   */
  securityFirstIssuDate?: string;

  /**
   * 注册安全工程师证书有效期起
   */
  securityEffStime?: string;

  /**
   * 注册安全工程师证书有效期止
   */
  securityEffEtime?: string;

  /**
   * 人员状态:1=禁用,2= 正常,3=冻结,4=离职
   */
  status?: number;

}

export interface PersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 人员名称
   */
  name?: string;

  /**
   * 工号
   */
  jobCode?: string;

  /**
   * 人员类型:1=分管领导2=带班领导3=安全总监4=安全管理部门负责人5=车间主任6=安全管理人员7=特种作业人员9=主要负责人10=技术负责人11=操作负责人12=企业从业人员13.其他
   */
  personType?: number;

  /**
   * 手机号码
   */
  mobile?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 职务
   */
  duties?: string;

  /**
   * 是否具备化工学历背景:0=是,1=否
   */
  chemicalDiploma?: number;

  /**
   * 是否专职安全人员:0= 否,1=是
   */
  isSafetyProduceManagePeople?: number;

  /**
   * 是否特种作业人员:0= 否,1=是
   */
  isSecurityBuilderPeople?: number;

  /**
   * 是否注册安全工程师:0=否,1=是
   */
  isRegisterSecurityPeople?: number;

  /**
   * 注册安全工程师资格类型:1=煤矿安全2=金属非金属矿山安全3=化工安全4=金属冶炼安全5建筑施工安全6=道路运输安全7=其他安全
   */
  securityQualicationType?: number;

  /**
   * 人员状态:1=禁用,2= 正常,3=冻结,4=离职
   */
  status?: number;

  /**
   * 部门ID
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
