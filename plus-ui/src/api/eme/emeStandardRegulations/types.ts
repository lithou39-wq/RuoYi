export interface EmeStandardRegulationsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 规章制度名称
   */
  name: string;

  /**
   * 发布部门
   */
  publishDepartment: string;

  /**
   * 发布日期
   */
  publishDate: string;

  /**
   * 法律文件
   */
  file: string;

}

export interface EmeStandardRegulationsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 规章制度名称
   */
  name?: string;

  /**
   * 规章制度编号
   */
  no?: string;

  /**
   * 发布部门
   */
  publishDepartment?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 启用日期
   */
  executeDate?: string;

  /**
   * 现行法规 0:即将施行 1:现行 2:废除
   */
  currentLaw?: number;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 正文
   */
  content?: string;

  /**
   * 评审人
   */
  checkPerson?: string;

  /**
   * 评审意见
   */
  comment?: string;

  /**
   * 评审日期
   */
  checkDate?: string;

  /**
   * 法律文件
   */
  file?: string;

}

export interface EmeStandardRegulationsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * 规章制度名称
   */
  name?: string;
}
