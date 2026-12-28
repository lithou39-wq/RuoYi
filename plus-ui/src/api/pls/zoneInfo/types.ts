export interface ZoneInfoVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 区域名称
   */
  zoneName: string;

  /**
   * 区域类型0=临时区域1=固定区域
   */
  zoneType: number;

  /**
   * 区域负责人
   */
  leader: string;

  /**
   * 区域负责人电话
   */
  leaderTel: string;

}

export interface ZoneInfoForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 区域名称
   */
  zoneName?: string;

  /**
   * 区域类型0=临时区域1=固定区域
   */
  zoneType?: number;

  /**
   * 区域负责人
   */
  leader?: string;

  /**
   * 区域负责人电话
   */
  leaderTel?: string;

  /**
   * 坐标面
   */
  geo?: string;

}

export interface ZoneInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 区域名称
   */
  zoneName?: string;

  /**
   * 区域类型0=临时区域1=固定区域
   */
  zoneType?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
