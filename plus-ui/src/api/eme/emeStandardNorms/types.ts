export interface EmeStandardNormsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 标准名称
   */
  name: string;

  /**
   * 标准号
   */
  no: string;

  /**
   * 修制定 0:制定 1:修订
   */
  isRevise: number;

  /**
   * 标准类别
   */
  type: string;

  /**
   * 强制程度 0:强制 1:推荐
   */
  coerceDegree: number;

}

export interface EmeStandardNormsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 标准名称
   */
  name?: string;

  /**
   * 标准号
   */
  no?: string;

  /**
   * 修制定 0:制定 1:修订
   */
  isRevise?: number;

  /**
   * 标准类别
   */
  type?: string;

  /**
   * 强制程度 0:强制 1:推荐
   */
  coerceDegree?: number;

  /**
   * 批准发布部门
   */
  office?: string;

  /**
   * 技术归口
   */
  techDept?: string;

  /**
   * 中国标准分类号
   */
  chinaClassifyNo?: string;

  /**
   * 国际标准分类号
   */
  internationClassifyNo?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 实施日期
   */
  executeDate?: string;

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
   * 现行法规 0:即将施行 1:现行 2:废除
   */
  currentLaw?: number;

  /**
   * 起草单位
   */
  draftOrg?: string;

  /**
   * 起草人
   */
  draftPerson?: string;

  /**
   * 备案号
   */
  recordNo?: string;

  /**
   * 备案日期
   */
  recordDate?: string;

  /**
   * 备案公告名称
   */
  noticeName?: string;

  /**
   * 备案公告地址
   */
  noticeAddr?: string;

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

export interface EmeStandardNormsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 标准名称
   */
  name?: string;

  /**
   * 强制程度 0:强制 1:推荐
   */
  coerceDegree?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
