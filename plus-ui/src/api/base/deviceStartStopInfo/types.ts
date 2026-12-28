export interface DeviceStartStopInfoVO {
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
   * 开停车类型：1=开车2=停车
   */
  startStopType: number;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus: number;

  /**
   * 是否摘除联锁：0=否1=是
   */
  whetherRemove: number;

  /**
   * 责任人
   */
  responsiblePerson: string;

}

export interface DeviceStartStopInfoForm extends BaseEntity {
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
   * 开停车类型：1=开车2=停车
   */
  startStopType?: number;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus?: number;

  /**
   * 开始时间
   */
  startTime?: string;

  /**
   * 计划完成时间
   */
  expireTime?: string;

  /**
   * 实际完成时间
   */
  endTime?: string;

  /**
   * 是否摘除联锁：0=否1=是
   */
  whetherRemove?: number;

  /**
   * 责任人
   */
  responsiblePerson?: string;

  /**
   * 联系方式
   */
  contactInformation?: string;

  /**
   * 绑定应急预案[附件]
   */
  emergencyFile?: string;

  /**
   * 备案资料[附件]
   */
  recordName?: string;

}

export interface DeviceStartStopInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 装置id
   */
  productionFacilityId?: string | number;

  /**
   * 开停车类型：1=开车2=停车
   */
  startStopType?: number;

  /**
   * 当前状态1=进行中,2=已完成
   */
  operationStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
