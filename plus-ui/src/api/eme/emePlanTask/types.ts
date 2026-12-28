export interface EmePlanTaskVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 预案ID
   */
  planId: string | number;

  /**
   * 任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止
   */
  taskType: number;

  /**
   * 任务名称
   */
  taskName: string;

  /**
   * 类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径
   */
  type: number;

  /**
   * 关联id，根据type不同，关联不同
   */
  relationId: string | number;

  /**
   * 数量
   */
  goodsNum: number;

  /**
   * 主要责任
   */
  duty: string;

  /**
   * 备注
   */
  remark: string;

  /**
   * 任务接收人
   */
  issueId: string | number;

}

export interface EmePlanTaskForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 预案ID
   */
  planId?: string | number;

  /**
   * 任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止
   */
  taskType?: number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径
   */
  type?: number;

  /**
   * 关联id，根据type不同，关联不同
   */
  relationId?: string | number;

  /**
   * 数量
   */
  goodsNum?: number;

  /**
   * 主要责任
   */
  duty?: string;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 任务接收人
   */
  issueId?: string | number;

}

export interface EmePlanTaskQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 预案ID
   */
  planId?: string | number;

  /**
   * 任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止
   */
  taskType?: number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径
   */
  type?: number;

  /**
   * 关联id，根据type不同，关联不同
   */
  relationId?: string | number;

  /**
   * 数量
   */
  goodsNum?: number;

  /**
   * 主要责任
   */
  duty?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
