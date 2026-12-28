export interface ZoneAlarmVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 区域ID
   */
  zoneId: string | number;

  /**
   * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
   */
  alarmType: number;

  /**
   * 报警时间
   */
  time: string;

  /**
   * 销警时间
   */
  dispelTime: string;

  /**
   * 报警描述
   */
  describe: string;

}

export interface ZoneAlarmForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 区域ID
   */
  zoneId?: string | number;

  /**
   * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
   */
  alarmType?: number;

  /**
   * 报警时间
   */
  time?: string;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 销警时间
   */
  dispelTime?: string;

  /**
   * 报警描述
   */
  describe?: string;

}

export interface ZoneAlarmQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
   */
  alarmType?: number;

  /**
   * 区域ID
   */
  zoneId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
