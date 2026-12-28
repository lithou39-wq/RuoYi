export interface EmeConsumptionFacilityVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 设施编码
   */
  facilityCode: string;

  /**
   * 设施名称
   */
  facilityName: string;

  /**
   * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=消防及给水5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
   */
  facilityType: number;

  /**
   * 数量
   */
  number: number;

  /**
   * 单位1=个2=袋3=包4=件5=套6=公斤7=其他
   */
  unit: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

}

export interface EmeConsumptionFacilityForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 设施编码
   */
  facilityCode?: string;

  /**
   * 设施名称
   */
  facilityName?: string;

  /**
   * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=消防及给水5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
   */
  facilityType?: number;

  /**
   * 数量
   */
  number?: number;

  /**
   * 单位1=个2=袋3=包4=件5=套6=公斤7=其他
   */
  unit?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 出厂日期
   */
  manufacturingDate?: string;

  /**
   * 使用期限
   */
  validityDate?: string | number;

  /**
   * 生产厂家
   */
  manufacturer?: string;

  /**
   * 详细地址
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeConsumptionFacilityQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 设施名称
   */
  facilityName?: string;

  /**
   * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=消防及给水5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
   */
  facilityType?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
