export interface EmeStandardLawsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 标题
   */
  title: string;

  /**
   * 类别地方法规1=国家法律法规2=地方法规3=其他
   */
  type: string;

  /**
   * 发布机关
   */
  office: string;

  /**
   * 发布日期
   */
  publishDate: string;

  /**
   * 施行日期
   */
  executeDate: string;

  /**
   * 强制程度 0:强制性 1:推荐性
   */
  coerceDegree: number;

}

export interface EmeStandardLawsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 标题
   */
  title?: string;

  /**
   * 编号
   */
  code?: string;

  /**
   * 类别地方法规1=国家法律法规2=地方法规3=其他
   */
  type?: string;

  /**
   * 摘要
   */
  summary?: string;

  /**
   * 发布机关
   */
  office?: string;

  /**
   * 发布文号
   */
  publishNo?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 施行日期
   */
  executeDate?: string;

  /**
   * 强制程度 0:强制性 1:推荐性
   */
  coerceDegree?: number;

  /**
   * 现行法规 0:即将施行 1:现行 2:废除
   */
  currentLaw?: number;

  /**
   * 废止日期
   */
  abolishDate?: string;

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
  note?: string;

  /**
   * 正文
   */
  content?: string;

  /**
   * 法律文件
   */
  file?: string;

}

export interface EmeStandardLawsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 标题
   */
  title?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
