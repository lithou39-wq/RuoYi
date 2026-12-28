export interface EmeShelterVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 所属行政区划
   */
  areaCode: string;

  /**
   * 避难场所编码
   */
  shelterCode: string;

  /**
   * 避难场所名称
   */
  shelterName: string;

  /**
   * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
   */
  shelterLevel: number;

  /**
   * 避难场所类型
   */
  shelterType: number;

  /**
   * 地址
   */
  address: string;

  /**
   * 容纳人数
   */
  capacity: number;

  /**
   * 有效避难面积(㎡)
   */
  area: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

}

export interface EmeShelterForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 所属行政区划
   */
  areaCode?: string;

  /**
   * 避难场所编码
   */
  shelterCode?: string;

  /**
   * 避难场所名称
   */
  shelterName?: string;

  /**
   * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
   */
  shelterLevel?: number;

  /**
   * 避难场所类型
   */
  shelterType?: number;

  /**
   * 地址
   */
  address?: string;

  /**
   * 容纳人数
   */
  capacity?: number;

  /**
   * 有效避难面积(㎡)
   */
  area?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeShelterQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 避难场所名称
   */
  shelterName?: string;

  /**
   * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
   */
  shelterLevel?: number;

  /**
   * 避难场所类型
   */
  shelterType?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
