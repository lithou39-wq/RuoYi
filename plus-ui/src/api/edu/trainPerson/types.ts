export interface TrainPersonVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 培训计划id
   */
  trainId: string | number;

  /**
   * 培训人员
   */
  personName: string;

  /**
   * 培训考试时间
   */
  examDate: string;

  /**
   * 考核结果01=优秀02=良好03=合格04=不合格
   */
  exameResult: number;

  /**
   * 考试总分
   */
  totalScore: number;

  /**
   * 及格分数
   */
  passScore: number;

  /**
   * 考试得分
   */
  exameScore: number;

}

export interface TrainPersonForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 培训计划id
   */
  trainId?: string | number;

  /**
   * 培训人员
   */
  personName?: string;

  /**
   * 培训考试时间
   */
  examDate?: string;

  /**
   * 考核结果01=优秀02=良好03=合格04=不合格
   */
  exameResult?: number;

  /**
   * 考试总分
   */
  totalScore?: number;

  /**
   * 及格分数
   */
  passScore?: number;

  /**
   * 考试得分
   */
  exameScore?: number;

}

export interface TrainPersonQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 培训计划id
   */
  trainId?: string | number;

  /**
   * 培训人员
   */
  personName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
