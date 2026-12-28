export interface UnitsSafetyTrainingVO {
  /**
   * 主键
   */
  id?: string | number;
  /**
   * 第三方单位
   */
  thirdUnitId: string | number;

  /**
   * 第三方人员
   */
  thirdPersonId: string | number;

  /**
   * 培训类型：1=入场培训2=车间培训3=班组培训
   */
  trainType: number;

  /**
   * 培训名称
   */
  trainName: string;

  /**
   * 是否合格：1=是0=否
   */
  whetherValid: string | number;

}

export interface UnitsSafetyTrainingForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 第三方人员
   */
  thirdPersonId?: string | number;

  /**
   * 培训类型：1=入场培训2=车间培训3=班组培训
   */
  trainType?: number;

  /**
   * 培训名称
   */
  trainName?: string;

  /**
   * 培训内容
   */
  trainContent?: string;

  /**
   * 培训时间
   */
  trainTimed?: string;

  /**
   * 培训成绩
   */
  trainScore?: number;

  /**
   * 是否合格：1=是0=否
   */
  whetherValid?: string | number;

}

export interface UnitsSafetyTrainingQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 培训类型：1=入场培训2=车间培训3=班组培训
   */
  trainType?: number;

  /**
   * 是否合格：1=是0=否
   */
  whetherValid?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
