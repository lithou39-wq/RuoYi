export interface UnitsVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方单位名称
   */
  unitName: string;

  /**
   * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
   */
  unitType: number;

  /**
   * 第三方单位负责人
   */
  thirdPartyUnitLeader: string;

  /**
   * 单位负责人联系方式
   */
  thirdPartyUnitLeaderTel: string;

  /**
   * 状态：0=正常3=已拉黑
   */
  unitStatus: number;

  /**
   * 服务期限起
   */
  startingServicePeriod: string;

  /**
   * 服务期限止
   */
  servicePeriodLimit: string;

  /**
   * 所属部门
   */
  deptId: string | number;

}

export interface UnitsForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位编码
   */
  unitCode?: string;

  /**
   * 第三方单位名称
   */
  unitName?: string;

  /**
   * 统一社会信用代码
   */
  reportUnitCreditIdentifier?: string | number;

  /**
   * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
   */
  unitType?: number;

  /**
   * 第三方单位负责人
   */
  thirdPartyUnitLeader?: string;

  /**
   * 单位负责人联系方式
   */
  thirdPartyUnitLeaderTel?: string;

  /**
   * 第三方单位地址
   */
  unitAddress?: string;

  /**
   * 状态：0=正常3=已拉黑
   */
  unitStatus?: number;

  /**
   * 行政区划编码
   */
  administrativeDivisionCode?: string;

  /**
   * 黑名单原因
   */
  blacklistReason?: string;

  /**
   * 服务期限起
   */
  startingServicePeriod?: string;

  /**
   * 服务期限止
   */
  servicePeriodLimit?: string;

  /**
   * 法人
   */
  legalPerson?: string;

  /**
   * 所属部门
   */
  deptId?: string | number;

}

export interface UnitsQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位名称
   */
  unitName?: string;

  /**
   * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
   */
  unitType?: number;

  /**
   * 状态：0=正常3=已拉黑
   */
  unitStatus?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
