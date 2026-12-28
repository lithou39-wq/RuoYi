export interface TrainPlanVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 培训名称
   */
  trainName: string;

  /**
   * 培训类型01=入司培训02=转岗培训03=复岗培
训04=日常培训05=新工艺培训06=新技术
培训07=新设 备培训
   */
  trainType: number;

  /**
   * 培训方式01=脱产02=业余
   */
  trainWay: number;

  /**
   * 培训途径01=线上02=线下
   */
  trainApproach: number;

  /**
   * 培训级别01=厂级02=车间工段03=班组
   */
  trainLevel: number;

  /**
   * 参加人数
   */
  participantNum: number;

  /**
   * 培训合格人数
   */
  qualifyTrainNum: number;

  /**
   * 培训不合格人数
   */
  unqualifyTrainNum: number;

  /**
   * 考核人
   */
  assessor: string;

  /**
   * 考核日期
   */
  exameDate: string;

}

export interface TrainPlanForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 培训名称
   */
  trainName?: string;

  /**
   * 培训类型01=入司培训02=转岗培训03=复岗培
训04=日常培训05=新工艺培训06=新技术
培训07=新设 备培训
   */
  trainType?: number;

  /**
   * 培训方式01=脱产02=业余
   */
  trainWay?: number;

  /**
   * 培训途径01=线上02=线下
   */
  trainApproach?: number;

  /**
   * 培训学时
   */
  trainStudyHour?: number;

  /**
   * 培训开始日期
   */
  trainDateStart?: string;

  /**
   * 培训结束日期
   */
  trainDateEnd?: string;

  /**
   * 培训级别01=厂级02=车间工段03=班组
   */
  trainLevel?: number;

  /**
   * 培训组织单位
   */
  trainOrgnizeDepart?: string;

  /**
   * 培训地点
   */
  trainLocate?: string;

  /**
   * 参加人数
   */
  participantNum?: number;

  /**
   * 培训合格人数
   */
  qualifyTrainNum?: number;

  /**
   * 培训不合格人数
   */
  unqualifyTrainNum?: number;

  /**
   * 培训资料附
   */
  trainMaterialDocument?: string;

  /**
   * 考核结果01=优秀02=良好03=合格04=不合格
   */
  exameResult?: number;

  /**
   * 考核人
   */
  assessor?: string;

  /**
   * 考核日期
   */
  exameDate?: string;

}

export interface TrainPlanQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 培训名称
   */
  trainName?: string;

  /**
   * 培训类型01=入司培训02=转岗培训03=复岗培
训04=日常培训05=新工艺培训06=新技术
培训07=新设 备培训
   */
  trainType?: number;

  /**
   * 培训方式01=脱产02=业余
   */
  trainWay?: number;

  /**
   * 培训途径01=线上02=线下
   */
  trainApproach?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
