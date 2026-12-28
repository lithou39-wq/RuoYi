export interface DeviceMaintenanceInfoVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 装置id
   */
  productionFacilityId: string | number;

  /**
   * 装置编号
   */
  productionFacilityCode: string;

  /**
   * 装置名称
   */
  productionFacilityName: string;

  /**
   * 重大危险源编码
   */
  hazardCode: string;

  /**
   * 装置责任人
   */
  deviceOwner: string;

  /**
   * 检修名称
   */
  maintenanceName: string;

  /**
   * 大检修开始时间
   */
  maintenanceStartTime: string;

  /**
   * 大检修计划结束时间
   */
  maintenanceExpireTime: string;

  /**
   * 大检修实际结束时间
   */
  maintenanceEndTime: string;

  /**
   * 大检修责任人
   */
  maintenanceResponsiblePerson: string;

  /**
   * 是否摘除联锁：0=否1=是
   */
  whetherRemove: number;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus: number;

}

export interface DeviceMaintenanceInfoForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 装置id
   */
  productionFacilityId?: string | number;

  /**
   * 装置编号
   */
  productionFacilityCode?: string;

  /**
   * 装置名称
   */
  productionFacilityName?: string;

  /**
   * 重大危险源编码
   */
  hazardCode?: string;

  /**
   * 装置责任人
   */
  deviceOwner?: string;

  /**
   * 联系方式
   */
  deviceOwnerTelephone?: string;

  /**
   * 检修名称
   */
  maintenanceName?: string;

  /**
   * 检修内容
   */
  maintenanceContent?: string;

  /**
   * 大检修开始时间
   */
  maintenanceStartTime?: string;

  /**
   * 大检修计划结束时间
   */
  maintenanceExpireTime?: string;

  /**
   * 大检修实际结束时间
   */
  maintenanceEndTime?: string;

  /**
   * 大检修责任人
   */
  maintenanceResponsiblePerson?: string;

  /**
   * 联系方式
   */
  contactInformation?: string;

  /**
   * 是否摘除联锁：0=否1=是
   */
  whetherRemove?: number;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus?: number;

  /**
   * 应急预案文件
   */
  emergencyFile?: string;

  /**
   * 大检修方案
   */
  planFile?: string;

}

export interface DeviceMaintenanceInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 装置id
   */
  productionFacilityId?: string | number;

  /**
   * 检修名称
   */
  maintenanceName?: string;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
