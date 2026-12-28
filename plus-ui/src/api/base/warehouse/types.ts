export interface WarehouseVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 仓库名称
   */
  warehouseName: string;

  /**
   * 仓库编号
   */
  warehouseNo: string;

  /**
   * 所属库区
   */
  warehouseAreaId: string | number;

  /**
   * 所属危险源ID
   */
  dangerId: string | number;

  /**
   * 仓库的投产日期
   */
  startDate: string;

  /**
   * 设计储量(m³)
   */
  designCapacity: number;

  /**
   * 运行状态：0=停用，1=运行
   */
  runningStatus: number;

  /**
   * 有无防火墙：0=无，1=有
   */
  firewallStatus: number;

  /**
   * 层数
   */
  floorNum: number;

  /**
   * 仓库形式:1=普通仓储型2=物流中转型3=冷链仓储型4=危化品专用型5=保税仓储型6=立体智能型7=堆场露天型8=储罐区型9=原料筒仓型10=综合仓储型
   */
  warehouseForm: number;

  /**
   * 仓库结构:1=砖混结构2=框架结构3=排架结构4=钢结构5=钢混结构（型钢混凝土）6=砖木结构7=简易结构（彩钢棚 / 轻钢结构）8=拱式结构9=壳体结构10=储罐 / 构筑物（罐区专用）
   */
  warehouseStructure: number;

  /**
   * 仓库管理员
   */
  manager: string;

  /**
   * 联系方式
   */
  contact: string;

  /**
   * 所属部门
   */
  deptId: string | number;

}

export interface WarehouseForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 仓库名称
   */
  warehouseName?: string;

  /**
   * 仓库编号
   */
  warehouseNo?: string;

  /**
   * 所属库区
   */
  warehouseAreaId?: string | number;

  /**
   * 所属危险源ID
   */
  dangerId?: string | number;

  /**
   * 仓库的建设日期
   */
  buildDate?: string;

  /**
   * 仓库的投产日期
   */
  startDate?: string;

  /**
   * 设计储量(m³)
   */
  designCapacity?: number;

  /**
   * 占地面积(㎡)
   */
  storageArea?: number;

  /**
   * 运行状态：0=停用，1=运行
   */
  runningStatus?: number;

  /**
   * 有无防火墙：0=无，1=有
   */
  firewallStatus?: number;

  /**
   * 火灾危险性:1=甲,2=乙,3=丙,4=丁,5=戊
   */
  fireRisk?: number;

  /**
   * 层数
   */
  floorNum?: number;

  /**
   * 仓库形式:1=普通仓储型2=物流中转型3=冷链仓储型4=危化品专用型5=保税仓储型6=立体智能型7=堆场露天型8=储罐区型9=原料筒仓型10=综合仓储型
   */
  warehouseForm?: number;

  /**
   * 仓库结构:1=砖混结构2=框架结构3=排架结构4=钢结构5=钢混结构（型钢混凝土）6=砖木结构7=简易结构（彩钢棚 / 轻钢结构）8=拱式结构9=壳体结构10=储罐 / 构筑物（罐区专用）
   */
  warehouseStructure?: number;

  /**
   * 仓库用途
   */
  useType?: string;

  /**
   * 仓库管理员
   */
  manager?: string;

  /**
   * 联系方式
   */
  contact?: string;

  /**
   * 坐标
   */
  geo?: string;

  /**
   * 所在位置
   */
  location?: string;

  /**
   * 所属部门
   */
  deptId?: string | number;

}

export interface WarehouseQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 仓库名称
   */
  warehouseName?: string;

  /**
   * 所属库区
   */
  warehouseAreaId?: string | number;

  /**
   * 所属危险源ID
   */
  dangerId?: string | number;

  /**
   * 运行状态：0=停用，1=运行
   */
  runningStatus?: number;

  /**
   * 仓库管理员
   */
  manager?: string;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
