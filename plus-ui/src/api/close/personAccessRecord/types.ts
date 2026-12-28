export interface PersonAccessRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 卡口名称
   */
  barriergateName: string;

  /**
   * 人员名称
   */
  personName: string;

  /**
   * 工作单位
   */
  workOrg: string;

  /**
   * 进出类型1=进2出
   */
  inOrOut: number;

  /**
   * 进出时间
   */
  time: string;

}

export interface PersonAccessRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 卡口名称
   */
  barriergateName?: string;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 工作单位
   */
  workOrg?: string;

  /**
   * 进出类型1=进2出
   */
  inOrOut?: number;

  /**
   * 进出时间
   */
  time?: string;

  /**
   * 进出图片
   */
  pic?: string;

}

export interface PersonAccessRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 卡口名称
   */
  barriergateName?: string;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 工作单位
   */
  workOrg?: string;

  /**
   * 进出类型1=进2出
   */
  inOrOut?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
