export interface GatherAlarmVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 聚集区域名称
   */
  gatherAreaName: string;

  /**
   * 聚集报警等级1=黄色2=橙色3=红色
   */
  gatherLevel: number;

  /**
   * 聚集报警时间
   */
  time: string;

}

export interface GatherAlarmForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 聚集区域名称
   */
  gatherAreaName?: string;

  /**
   * 聚集报警等级1=黄色2=橙色3=红色
   */
  gatherLevel?: number;

  /**
   * 聚集报警时间
   */
  time?: string;

  /**
   * 坐标面
   */
  geo?: string;

}

export interface GatherAlarmQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 聚集区域名称
   */
  gatherAreaName?: string;

  /**
   * 聚集报警等级1=黄色2=橙色3=红色
   */
  gatherLevel?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
