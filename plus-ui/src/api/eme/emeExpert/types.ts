export interface EmeExpertVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 专家编码
   */
  expertCode: string;

  /**
   * 专家姓名
   */
  expertName: string;

  /**
   * 专家所在行政区域
   */
  areaCode: string;

  /**
   * 性别:0=男,1=女
   */
  gender: number;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  degree: number;

  /**
   * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
   */
  expertType: number;

  /**
   * 专家级别1=国家级2=省级3=市级4=县级5=企业
   */
  exportLevel: number;

  /**
   * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
   */
  goodAccidentType: string | number;

  /**
   * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
   */
  goodWorkType: number;

  /**
   * 专业
   */
  major: string;

  /**
   * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
   */
  title: number;

  /**
   * 联系方式
   */
  phone: string;

  /**
   * 电子邮箱
   */
  email: string;

}

export interface EmeExpertForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 专家编码
   */
  expertCode?: string;

  /**
   * 专家姓名
   */
  expertName?: string;

  /**
   * 专家所在行政区域
   */
  areaCode?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 身份证号
   */
  idCard?: string | number;

  /**
   * 出生年月
   */
  birthDate?: string;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  degree?: number;

  /**
   * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
   */
  expertType?: number;

  /**
   * 专家级别1=国家级2=省级3=市级4=县级5=企业
   */
  exportLevel?: number;

  /**
   * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
   */
  goodAccidentType?: string | number;

  /**
   * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
   */
  goodWorkType?: number;

  /**
   * 专业
   */
  major?: string;

  /**
   * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
   */
  title?: number;

  /**
   * 联系方式
   */
  phone?: string;

  /**
   * 电子邮箱
   */
  email?: string;

  /**
   * 工作经验
   */
  experience?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeExpertQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 专家姓名
   */
  expertName?: string;

  /**
   * 性别:0=男,1=女
   */
  gender?: number;

  /**
   * 学历:1=硕士研究生及以上学历,2=大学本科学历,3=大专学历[含职业教育],4=中专学历[含职业教育),5=高中学历,6=初中及以下学历
   */
  degree?: number;

  /**
   * 专家类型1=安全生产专家2=应急救援专家3=其他类型专家
   */
  expertType?: number;

  /**
   * 专家级别1=国家级2=省级3=市级4=县级5=企业
   */
  exportLevel?: number;

  /**
   * 擅长事故类型1=爆炸事故2=中毒和窒息事故3=火灾事故4=灼烫事故5=特种设备事故6=有限空间事故7=大范围停电事故8=其他事故
   */
  goodAccidentType?: string | number;

  /**
   * 擅长工作类型1=安全监测与隐患排查2=事故调查与事故技术分析3=事故抢险与应急救援4=评审评估审查论证5=技术咨询服务6=政策标准制修订7=科研学术研究8=其他
   */
  goodWorkType?: number;

  /**
   * 职称 1.正高级；2.副高级3.中级4.中级以下5.未评职称
   */
  title?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
