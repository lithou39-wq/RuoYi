export interface TankVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 储罐名称
   */
  tankName: string;

  /**
   * 储罐编码
   */
  tankCode: string;

  /**
   * 所属罐区
   */
  tankAreaId: string | number;

  /**
   * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
   */
  tankType: number;

  /**
   * 储罐位置分类：1=地上储罐2=地下储罐3=其他
   */
  tankLocationCategory: number;

  /**
   * 所属重大危险源编码
   */
  dangerId: string | number;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent: number;

  /**
   * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
   */
  materialCategory: number;

  /**
   * 介质形态：1=液态2=气态
   */
  mediumStatus: number;

  /**
   * 储罐形式：1=立式储罐2=卧式储罐3=其他
   */
  tankForm: number;

  /**
   * 储罐容积(m³)
   */
  tankCapacity: number;

  /**
   * 建造日期
   */
  buildDate: string;

  /**
   * 投用日期
   */
  useDate: string;

  /**
   * 最近检维修日期
   */
  maintenanceDate: string;

  /**
   * 温度类型：1=常温罐2=低温罐
   */
  temperatureType: number;

  /**
   * 压力类型：1=常压罐2=低压罐3=高压罐
   */
  pressureType: number;

  /**
   * 运行状态：0=停用1=在用
   */
  equipStatus: number;

  /**
   * 所属部门
   */
  deptId: string | number;

}

export interface TankForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 储罐名称
   */
  tankName?: string;

  /**
   * 储罐编码
   */
  tankCode?: string;

  /**
   * 所属罐区
   */
  tankAreaId?: string | number;

  /**
   * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
   */
  tankType?: number;

  /**
   * 储罐位置分类：1=地上储罐2=地下储罐3=其他
   */
  tankLocationCategory?: number;

  /**
   * 工作温度区间
   */
  workingTemperatureRange?: string;

  /**
   * 所属重大危险源编码
   */
  dangerId?: string | number;

  /**
   * 进出料方式
   */
  loadingUnloadingMethod?: string;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent?: number;

  /**
   * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
   */
  materialCategory?: number;

  /**
   * 介质形态：1=液态2=气态
   */
  mediumStatus?: number;

  /**
   * 储罐形式：1=立式储罐2=卧式储罐3=其他
   */
  tankForm?: number;

  /**
   * 储罐容积(m³)
   */
  tankCapacity?: number;

  /**
   * 设计储量(t/m³)
   */
  reserves?: number;

  /**
   * 操作温度上限（℃）
   */
  temperatureMax?: number;

  /**
   * 操作压力上限（kPa）
   */
  pressureMax?: number;

  /**
   * 设计压力（kPa）
   */
  pressureDesign?: number;

  /**
   * 设计液位高度（m）
   */
  liquidLevel?: number;

  /**
   * 液位最高值（m）
   */
  liquidMaxLevel?: number;

  /**
   * 储量(t/m³)
   */
  reservesNow?: number;

  /**
   * 最高工作压力（kPa）
   */
  pressureDesignMax?: number;

  /**
   * 设计温度高限（℃）
   */
  designTemperatureMandatory?: number;

  /**
   * 设计温度低限（℃）
   */
  temperatureMin?: number;

  /**
   * 围堰所围面积
   */
  containmentWallArea?: number;

  /**
   * 实际操作温度（℃）
   */
  actualOperatingTemperature?: number;

  /**
   * 实际操作压力（kPa）
   */
  actualOperatingPressure?: number;

  /**
   * 建造日期
   */
  buildDate?: string;

  /**
   * 投用日期
   */
  useDate?: string;

  /**
   * 最近检维修日期
   */
  maintenanceDate?: string;

  /**
   * 温度类型：1=常温罐2=低温罐
   */
  temperatureType?: number;

  /**
   * 压力类型：1=常压罐2=低压罐3=高压罐
   */
  pressureType?: number;

  /**
   * 坐标
   */
  geo?: string;

  /**
   * 运行状态：0=停用1=在用
   */
  equipStatus?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

}

export interface TankQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 储罐名称
   */
  tankName?: string;

  /**
   * 储罐编码
   */
  tankCode?: string;

  /**
   * 所属罐区
   */
  tankAreaId?: string | number;

  /**
   * 储罐类型：1=固定罐2=外浮顶3=内浮顶4=球罐5=卧罐6=储槽
   */
  tankType?: number;

  /**
   * 储罐位置分类：1=地上储罐2=地下储罐3=其他
   */
  tankLocationCategory?: number;

  /**
   * 所属重大危险源编码
   */
  dangerId?: string | number;

  /**
   * 有无围堰:1=是0=否
   */
  containmentWallPresent?: number;

  /**
   * 物质类别：1=易燃液体2=易燃气体3=毒性气体4=其他
   */
  materialCategory?: number;

  /**
   * 介质形态：1=液态2=气态
   */
  mediumStatus?: number;

  /**
   * 储罐形式：1=立式储罐2=卧式储罐3=其他
   */
  tankForm?: number;

  /**
   * 温度类型：1=常温罐2=低温罐
   */
  temperatureType?: number;

  /**
   * 压力类型：1=常压罐2=低压罐3=高压罐
   */
  pressureType?: number;

  /**
   * 运行状态：0=停用1=在用
   */
  equipStatus?: number;

  /**
   * 所属部门
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
