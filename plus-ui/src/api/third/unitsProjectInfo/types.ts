export interface UnitsProjectInfoVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 项目编号
   */
  projectCode: string;

  /**
   * 项目名称
   */
  projectName: string;

  /**
   * 第三方单位id
   */
  thirdUnitId: string | number;

  /**
   * 项目负责人
   */
  owner: string;

  /**
   * 负责人联系方式
   */
  ownerTel: string;

  /**
   * 项目状态：1=立项2=施工3=结束
   */
  projectStatus: number;

}

export interface UnitsProjectInfoForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 项目编号
   */
  projectCode?: string;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 第三方单位id
   */
  thirdUnitId?: string | number;

  /**
   * 项目负责人
   */
  owner?: string;

  /**
   * 负责人联系方式
   */
  ownerTel?: string;

  /**
   * 项目状态：1=立项2=施工3=结束
   */
  projectStatus?: number;

  /**
   * 备案机关
   */
  filingAuthority?: string;

  /**
   * 项目开始时间
   */
  startTime?: string;

  /**
   * 项目结束时间
   */
  endTime?: string;

  /**
   * 项目投资总额（万元）
   */
  projectMoney?: string;

  /**
   * 项目地址
   */
  projectAddress?: string;

  /**
   * 项目规模及内容
   */
  projectContent?: string;

}

export interface UnitsProjectInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 第三方单位id
   */
  thirdUnitId?: string | number;

  /**
   * 项目状态：1=立项2=施工3=结束
   */
  projectStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
