export interface PersonAlarmVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 区域id
   */
  zoneId: string | number;

  /**
   * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
   */
  alarmType: number;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType: number;

  /**
   * 人员ID
   */
  personId: string | number;

  /**
   * 人员名称
   */
  personName: string;

  /**
   * 报警时间
   */
  alarmTime: string;

  /**
   * 销警时间
   */
  dispelTime: string;

  /**
   * 报警描述
   */
  describe: string;

}

export interface PersonAlarmForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 区域id
   */
  zoneId?: string | number;

  /**
   * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
   */
  alarmType?: number;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 人员ID
   */
  personId?: string | number;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 报警时间
   */
  alarmTime?: string;

  /**
   * 销警时间
   */
  dispelTime?: string;

  /**
   * 报警描述
   */
  describe?: string;

  /**
   * 坐标面
   */
  geo?: string;

}

export interface PersonAlarmQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 区域id
   */
  zoneId?: string | number;

  /**
   * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
   */
  alarmType?: number;

  /**
   * 人员类型1=企业人员2=承包商3=访客
   */
  personType?: number;

  /**
   * 人员名称
   */
  personName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
