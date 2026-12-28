export interface WarehouseAreaVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 所属重大危险源
   */
  dangerId: string | number;

  /**
   * 库房个数
   */
  warehouseHouseCount: number;

  /**
   * 库区面积
   */
  warehouseAreaSize: number;

  /**
   * 库区名称
   */
  warehouseAreaName: string;

  /**
   * 所处环境功能区
   */
  warehouseAreaFunctional: string;

  /**
   * 库区编码
   */
  warehouseAreaCode: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel: number;

  /**
   * 所属部门
   */
  deptId: string | number;

}

export interface WarehouseAreaForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 相邻库房最小间距（米）
   */
  minDistance?: number;

  /**
   * 库房个数
   */
  warehouseHouseCount?: number;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 坐标面
   */
  geo?: string;

  /**
   * 库区面积
   */
  warehouseAreaSize?: number;

  /**
   * 库区名称
   */
  warehouseAreaName?: string;

  /**
   * 所处环境功能区
   */
  warehouseAreaFunctional?: string;

  /**
   * 库区编码
   */
  warehouseAreaCode?: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

}

export interface WarehouseAreaQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 库区名称
   */
  warehouseAreaName?: string;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  riskLevel?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
