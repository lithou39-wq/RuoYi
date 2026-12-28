export interface EmeWarehouseVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 物资仓库编码
   */
  warehouseCode: string;

  /**
   * 物资仓库名称
   */
  warehouseName: string;

  /**
   * 所属行政区划
   */
  areaCode: string;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk: number;

  /**
   * 储量(m³)
   */
  capacity: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

  /**
   * 地址
   */
  address: string;

}

export interface EmeWarehouseForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 物资仓库编码
   */
  warehouseCode?: string;

  /**
   * 物资仓库名称
   */
  warehouseName?: string;

  /**
   * 所属行政区划
   */
  areaCode?: string;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 储量(m³)
   */
  capacity?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 地址
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeWarehouseQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 物资仓库名称
   */
  warehouseName?: string;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
