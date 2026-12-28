export interface EmeStandardPolicyVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 标题
   */
  name: string;

  /**
   * 主题分类1=国务院组织机构2=综合政务3=国民经济管理、国有资产监管4=财政、金融、审计5=国土资源、能源6=农业、林业、水利7=工业、交通8=商贸、海关、旅游9=市场监管、安全生产监管10=城乡建设、环境保护11=科技、教育12=文化、广电、新闻出版13=卫生、体育15=人口与计划生育、妇女儿童工作16=劳动、人事、监察17=公安、安全、司法18=民政、扶贫、救灾19=民族、宗教20=对外事务21=港澳台侨工作22=国防23=其他
   */
  theme: number;

  /**
   * 发布机关
   */
  publishOffice: string;

}

export interface EmeStandardPolicyForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 标题
   */
  name?: string;

  /**
   * 主题分类1=国务院组织机构2=综合政务3=国民经济管理、国有资产监管4=财政、金融、审计5=国土资源、能源6=农业、林业、水利7=工业、交通8=商贸、海关、旅游9=市场监管、安全生产监管10=城乡建设、环境保护11=科技、教育12=文化、广电、新闻出版13=卫生、体育15=人口与计划生育、妇女儿童工作16=劳动、人事、监察17=公安、安全、司法18=民政、扶贫、救灾19=民族、宗教20=对外事务21=港澳台侨工作22=国防23=其他
   */
  theme?: number;

  /**
   * 现行法规 0:即将施行 1:现行 2:废除
   */
  currentLaw?: number;

  /**
   * 发布机关
   */
  publishOffice?: string;

  /**
   * 发布文号
   */
  publishNo?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 辨识日期
   */
  identifyDate?: string | number;

  /**
   * 复查日期
   */
  reviewDate?: string;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 正文
   */
  content?: string;

  /**
   * 法律文件
   */
  file?: string;

}

export interface EmeStandardPolicyQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 标题
   */
  name?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
