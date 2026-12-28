export interface TankAreaVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 所属危险源
   */
  dangerId: string | number;

  /**
   * 所属部门
   */
  deptId: string | number;

  /**
   * 储罐区编码
   */
  tankAreaCode: string;

  /**
   * 储罐区名称
   */
  tankAreaName: string;

  /**
   * 所处环境功能区
   */
  environmentFunctionZone: string;

  /**
   * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
   */
  loadingUnloadingMethod: number;

  /**
   * 有无消防通道:1=是0=否
   */
  fireAccessPathPresent: number;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent: number;

  /**
   * 储罐区总容积
   */
  totalTankCapacity: number;

  /**
   * 储罐区面积
   */
  storageAreaSize: number;

  /**
   * 常规储存量
   */
  regularStorageAmount: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel: number;

}

export interface TankAreaForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 所属危险源
   */
  dangerId?: string | number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 储罐区编码
   */
  tankAreaCode?: string;

  /**
   * 储罐区名称
   */
  tankAreaName?: string;

  /**
   * 坐标
   */
  geo?: string;

  /**
   * 所处环境功能区
   */
  environmentFunctionZone?: string;

  /**
   * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
   */
  loadingUnloadingMethod?: number;

  /**
   * 有无消防通道:1=是0=否
   */
  fireAccessPathPresent?: number;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent?: number;

  /**
   * 储罐个数
   */
  storageAreaNum?: number;

  /**
   * 储罐区总容积
   */
  totalTankCapacity?: number;

  /**
   * 储罐区面积
   */
  storageAreaSize?: number;

  /**
   * 常规储存量
   */
  regularStorageAmount?: number;

  /**
   * 两罐间最小间距
   */
  minimumTankSpacing?: number;

  /**
   * 围堰所围面积
   */
  containmentWallArea?: number;

  /**
   * 围堰长度
   */
  containmentWallLength?: number;

  /**
   * 围堰高度
   */
  containmentWallHeight?: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel?: number;

}

export interface TankAreaQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 所属危险源
   */
  dangerId?: string | number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 储罐区名称
   */
  tankAreaName?: string;

  /**
   * 装卸方式:1=铁路装卸2=汽车装卸3=码头装卸4=管道运输
   */
  loadingUnloadingMethod?: number;

  /**
   * 有无消防通道:1=是0=否
   */
  fireAccessPathPresent?: number;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent?: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
