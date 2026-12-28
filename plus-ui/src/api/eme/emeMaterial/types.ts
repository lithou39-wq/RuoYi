export interface EmeMaterialVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 物资名称
   */
  materialName: string;

  /**
   * 物资编码
   */
  materialCode: string;

  /**
   * 所属行政区划
   */
  areaCode: string;

  /**
   * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
   */
  materialUse: number;

  /**
   * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
   */
  materialStatus: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

}

export interface EmeMaterialForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 物资名称
   */
  materialName?: string;

  /**
   * 物资编码
   */
  materialCode?: string;

  /**
   * 所属行政区划
   */
  areaCode?: string;

  /**
   * 物资大类。参考物资在GB/T 38565 中的分类信息。
   */
  materialOneType?: number;

  /**
   * 物资小类。参考物资在GB/T 38565 中的分类信息。
   */
  materialTwoType?: number;

  /**
   * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
   */
  materialUse?: number;

  /**
   * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
   */
  materialStatus?: number;

  /**
   * 数量
   */
  number?: number;

  /**
   * 物资仓库ID
   */
  emeWarehouseId?: string | number;

  /**
   * 应急队伍ID
   */
  emeTeamId?: string | number;

  /**
   * 存储和运输要求
   */
  storageTransportRequirement?: string;

  /**
   * 存放位置。物资存放位置信息描述。
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

}

export interface EmeMaterialQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 物资名称
   */
  materialName?: string;

  /**
   * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
   */
  materialUse?: number;

  /**
   * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
   */
  materialStatus?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
