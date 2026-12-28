export interface UnitsProjectContractVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId: string | number;

  /**
   * 合同名称
   */
  contractName: string;

  /**
   * 合同时间
   */
  sginDate: string;

  /**
   * 合同附件
   */
  contractFile: string;

}

export interface UnitsProjectContractForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 合同名称
   */
  contractName?: string;

  /**
   * 合同时间
   */
  sginDate?: string;

  /**
   * 合同附件
   */
  contractFile?: string;

}

export interface UnitsProjectContractQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 合同名称
   */
  contractName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
