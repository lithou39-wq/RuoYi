export interface EquipmentVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 设备编号
   */
  equipmentCode: string;

  /**
   * 设备名称
   */
  equipmentName: string;

  /**
   * 设备类型1=锅炉设备
2=制冷冷水设备3=
冷却循环设备
4=空压及气体设备5=
给排水水泵设备
6=纯水 / 水处理设备7=
变配电电气设备8=
通风除尘设备9=
环保废气污水设备10=
消防公用设备
11=采暖换热设备12=其他设备
   */
  equipmentType: number;

  /**
   * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
   */
  equipmentStatus: number;

  /**
   * 责任人
   */
  leaderPerson: string;

  /**
   * 联系方式
   */
  leaderTel: string;

}

export interface EquipmentForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 设备编号
   */
  equipmentCode?: string;

  /**
   * 设备名称
   */
  equipmentName?: string;

  /**
   * 设备类型1=锅炉设备
2=制冷冷水设备3=
冷却循环设备
4=空压及气体设备5=
给排水水泵设备
6=纯水 / 水处理设备7=
变配电电气设备8=
通风除尘设备9=
环保废气污水设备10=
消防公用设备
11=采暖换热设备12=其他设备
   */
  equipmentType?: number;

  /**
   * 设备位置
   */
  equipmentLocation?: string;

  /**
   * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
   */
  equipmentStatus?: number;

  /**
   * 设备厂家
   */
  equipmentFactory?: string;

  /**
   * 设备型号
   */
  equipmentModel?: string;

  /**
   * 责任人
   */
  leaderPerson?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EquipmentQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 设备名称
   */
  equipmentName?: string;

  /**
   * 设备类型1=锅炉设备
2=制冷冷水设备3=
冷却循环设备
4=空压及气体设备5=
给排水水泵设备
6=纯水 / 水处理设备7=
变配电电气设备8=
通风除尘设备9=
环保废气污水设备10=
消防公用设备
11=采暖换热设备12=其他设备
   */
  equipmentType?: number;

  /**
   * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
   */
  equipmentStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
