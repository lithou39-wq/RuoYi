export interface EquipmentRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 设备名称
   */
  name: string;

  /**
   * 设备位号
   */
  machineNo: string;

  /**
   * 设备类型:1-静设备2-动设备
   */
  type: number;

  /**
   * 设备主次:1-主设备；2-附属设备；3-其他
   */
  relation: number;

  /**
   * 是否特种设备:0=否1=是
   */
  isSpecialEquipment: number;

  /**
   * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
   */
  equipmentStatus: number;

  /**
   * 是否报废 0:否  1:是
   */
  scrap: number;

  /**
   * 责任人
   */
  dutyPerson: string;

  /**
   * 责任人联系方式
   */
  dutyPersonTel: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface EquipmentRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 设备名称
   */
  name?: string;

  /**
   * 设备位号
   */
  machineNo?: string;

  /**
   * 设备类型:1-静设备2-动设备
   */
  type?: number;

  /**
   * 设备主次:1-主设备；2-附属设备；3-其他
   */
  relation?: number;

  /**
   * 是否特种设备:0=否1=是
   */
  isSpecialEquipment?: number;

  /**
   * 特种设备类型1=锅炉2=压力容器3=压力管道4=起重机械5=场（厂）内专用机动车辆6=电梯
   */
  specialCategory?: number;

  /**
   * 是否安全附件:0=否1=是
   */
  isSafetyAccessory?: number;

  /**
   * 安全附件类型1=安全阀2=爆破片装置3=紧急切断阀4=压力表5=液位计6=温度计7=减压阀8=止回阀9=阻火器10=呼吸阀11=紧急泄放装置12=联锁保护装置13=防雷防静电装置14=可燃 / 有毒气体检测报警器15=火焰探测器16=其他安全附件
   */
  safetyCategory?: number;

  /**
   * 设备等级:3-核心设备，2-关键设备，1-一般设备
   */
  level?: number;

  /**
   * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
   */
  equipmentStatus?: number;

  /**
   * 规格型号
   */
  model?: string;

  /**
   * 生产日期
   */
  produceDate?: string;

  /**
   * 生产厂家
   */
  produceManufacturers?: string;

  /**
   * 出厂编号
   */
  manufacturesNum?: string;

  /**
   * 设备重量(顿)
   */
  weight?: string;

  /**
   * 使用年限(年)
   */
  useYear?: number;

  /**
   * 固定资产编号
   */
  fixedAssetsNum?: string;

  /**
   * 安装日期
   */
  installDate?: string;

  /**
   * 安装单位
   */
  installManufactures?: string;

  /**
   * 安装位置
   */
  location?: string;

  /**
   * 启用日期
   */
  useDate?: string;

  /**
   * 是否报废 0:否  1:是
   */
  scrap?: number;

  /**
   * 材质
   */
  texture?: string;

  /**
   * 责任人
   */
  dutyPerson?: string;

  /**
   * 责任人联系方式
   */
  dutyPersonTel?: string;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface EquipmentRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 设备名称
   */
  name?: string;

  /**
   * 设备位号
   */
  machineNo?: string;

  /**
   * 设备类型:1-静设备2-动设备
   */
  type?: number;

  /**
   * 设备主次:1-主设备；2-附属设备；3-其他
   */
  relation?: number;

  /**
   * 是否特种设备:0=否1=是
   */
  isSpecialEquipment?: number;

  /**
   * 是否报废 0:否  1:是
   */
  scrap?: number;

  /**
   * 责任人
   */
  dutyPerson?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
