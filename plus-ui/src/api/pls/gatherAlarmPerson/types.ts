export interface GatherAlarmPersonVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 人员ID
   */
  personId: string | number;

  /**
   * 聚集报警ID
   */
  gatherAlarmId: string | number;

  /**
   * 人员名称
   */
  personName: string;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType: number;

}

export interface GatherAlarmPersonForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 人员ID
   */
  personId?: string | number;

  /**
   * 聚集报警ID
   */
  gatherAlarmId?: string | number;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface GatherAlarmPersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 聚集报警ID
   */
  gatherAlarmId?: string | number;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
